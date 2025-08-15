package com.ejemplo.facturacion.services;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import com.ejemplo.facturacion.valueobjects.Articulo;
import com.ejemplo.facturacion.valueobjects.Factura;
import com.ejemplo.facturacion.valueobjects.Orden;

import org.awaitility.Awaitility;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class FacturasServiceTest {
    

    @Autowired
    private FacturaService facturaService;

    private Orden ordenDePrueba;

    @BeforeEach
    void setUp() {
        Articulo a1 = new Articulo("Laptop", 1, new BigDecimal("15000.00"));
        Articulo a2 = new Articulo("Mouse", 2, new BigDecimal("300.00"));
        ordenDePrueba = new Orden();
        ordenDePrueba.setArticulos(Arrays.asList(a1, a2));
    }

     @Test
    void generarFactura_DeberiaCrearFacturaConTotalesCorrectos() throws Exception {
        Factura factura = facturaService.generarFactura(ordenDePrueba);

        assertNotNull(factura.getId());
        assertEquals(2, factura.getArticulos().size());

        BigDecimal esperadoSubtotal = new BigDecimal("15600.00");
        BigDecimal esperadoIva = esperadoSubtotal.multiply(BigDecimal.valueOf(0.16)).setScale(2);
        BigDecimal esperadoTotal = esperadoSubtotal.add(esperadoIva);

        assertEquals(esperadoSubtotal, factura.getSubtotal());
        assertEquals(esperadoIva, factura.getIva());
        assertEquals(esperadoTotal, factura.getTotal());
    }

     @Test
    void iniciarFacturaAsincrona_DeberiaCrearFacturaDespuesDeUnTiempo() {
        String id = facturaService.iniciarFacturaAsincrona(ordenDePrueba);

       
        Optional<Factura> enProceso = facturaService.obtenerFacturaAsincrona(id);
        assertNotNull(enProceso);          
        assertTrue(enProceso.isEmpty());   

        Awaitility.await().atMost(6, TimeUnit.SECONDS).untilAsserted(() -> {
            Optional<Factura> generada = facturaService.obtenerFacturaAsincrona(id);
            assertNotNull(generada);
            assertTrue(generada.isPresent());
            assertEquals(id, generada.get().getId());
        });
    }

    @Test
    void obtenerFacturaAsincrona_IdInexistenteDebeRegresarNull() {
        Optional<Factura> resultado = facturaService.obtenerFacturaAsincrona("id-que-no-existe");
        assertNull(resultado);
    }

}
