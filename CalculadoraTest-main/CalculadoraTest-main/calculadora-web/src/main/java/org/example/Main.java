package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CALCULADORA ===");

        try {

            // Entrada do primeiro número
            System.out.print("Digite o primeiro número: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida!");
                return;
            }

            double a = scanner.nextDouble();

            // Entrada do segundo número
            System.out.print("Digite o segundo número: ");

            if (!scanner.hasNextDouble()) {
                System.out.println("Entrada inválida!");
                return;
            }

            double b = scanner.nextDouble();

            // Validação RF06
            if (!calc.validarNumero(a) || !calc.validarNumero(b)) {
                System.out.println("Número inválido!");
                return;
            }

            // Menu
            System.out.println("\nEscolha a operação:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");

            int opcao = scanner.nextInt();

            double resultado;

            switch (opcao) {

                case 1:
                    resultado = calc.somar(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 2:
                    resultado = calc.subtrair(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 3:
                    resultado = calc.multiplicar(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;

                case 4:
                    resultado = calc.dividir(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;

                default:
                    System.out.println("Operação inválida!");
            }

        } catch (ArithmeticException e) {

            System.out.println(e.getMessage());

        } catch (Exception e) {

            System.out.println("Erro: entrada inválida.");

        } finally {

            scanner.close();
        }
    }
}