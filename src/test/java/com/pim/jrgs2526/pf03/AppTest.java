package com.pim.jrgs2526.pf03;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Unit test for simple App.
 */
public class AppTest {
    @ParameterizedTest
    @CsvSource({"6,1", "2,-1"})
    public void testCalcularNota(int nota, int esperado) {
        App main = new App();
        int resultado = main.calcularNota(nota);
        Assertions.assertEquals(esperado, resultado);
    }

    @ParameterizedTest
    @ValueSource(ints = {63})
    public void testCalcularError(int nota) {
        App main = new App();
        try {
            int resultado = main.calcularNota(nota);
        }
        catch (IllegalArgumentException e) {
            Assertions.assertEquals("Error al calcular nota", e.getMessage());
            return;
        }
        Assertions.fail();
    }
}
