package org.example;

public class Calculadora {

    // RF01 - Soma
    public double somar(double a, double b) {
        return a + b;
    }

    // RF02 - Subtração
    public double subtrair(double a, double b) {
        return a - b;
    }

    // RF03 - Multiplicação
    public double multiplicar(double a, double b) {
        return a * b;
    }

    // RF04 e RF05 - Divisão e impedir divisão por zero
    public double dividir(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException("Erro: divisão por zero não permitida.");
        }

        return a / b;
    }

    // RF06 - Validar entradas inválidas
    public boolean validarNumero(double numero) {

        if (Double.isNaN(numero) || Double.isInfinite(numero)) {
            return false;
        }

        return true;
    }
}