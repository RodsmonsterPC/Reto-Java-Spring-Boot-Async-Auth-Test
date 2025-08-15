package com.ejemplo.facturacion.controllers;

import java.net.URI;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.facturacion.services.FacturaService;
import com.ejemplo.facturacion.valueobjects.Factura;
import com.ejemplo.facturacion.valueobjects.Orden;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class FacturacionV2Controller {
    @Autowired FacturaService facturaService;

    @PostMapping("/v2/factura")
    public ResponseEntity<String> calcularFactura(@RequestBody Orden orden, HttpServletRequest request)  {

        String id = facturaService.iniciarFacturaAsincrona(orden);
        String baseUrl = request.getRequestURL().toString(); 
        URI location = URI.create(baseUrl.endsWith("/") ? baseUrl + id : baseUrl + "/" + id);


        return ResponseEntity.accepted()
                .header(HttpHeaders.LOCATION, location.toString()) 
                .header(HttpHeaders.RETRY_AFTER, "5")           
                .header("X-Factura-Id", id)                  
                .build();
    }

    @GetMapping("/v2/factura/{idFactura}")
    public ResponseEntity<Factura> buscarFactura(@PathVariable String idFactura) {

          if (!facturaService.existeIdFactura(idFactura)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

         Optional<Factura> posible = facturaService.obtenerFacturaAsincrona(idFactura);
        if (posible != null && posible.isPresent()) {
            return ResponseEntity.ok(posible.get()); 
        }

       
        return ResponseEntity.noContent().build();
    }
}
