package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTest {

    Calculadora calc = new Calculadora();

    // RF01
    @Test
    void testSomar() {
        assertEquals(10, calc.somar(4, 6));
    }

    // RF02
    @Test
    void testSubtrair() {
        assertEquals(5, calc.subtrair(10, 5));
    }

    // RF03
    @Test
    void testMultiplicar() {
        assertEquals(5.0, calc.multiplicar(2.5, 2), 0.0001);
    }

    // RF04
    @Test
    void testDividir() {
        assertEquals(5, calc.dividir(10, 2));
    }

    // RF05
    @Test
    void testDividirPorZero() {

        assertThrows(ArithmeticException.class, () -> {
            calc.dividir(10, 0);
        });
    }

    // RF07 - números negativos
    @Test
    void testNumerosNegativos() {
        assertEquals(1, calc.somar(-2, 3));
    }

    // RF08 - números decimais
    @Test
    void testNumerosDecimais() {
        assertEquals(5.0, calc.multiplicar(2.5, 2), 0.0001);
    }

    // RF06 - entradas inválidas
    @Test
    void testNumeroInvalido() {

        assertFalse(calc.validarNumero(Double.NaN));
    }
}