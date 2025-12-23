/**
 * Calculadora Simples
 * Versão: 1.0
 * Autor: AlvD
 * Data: 23/12/2025
 *
 * Este programa é uma calculadora simples em Java.
 */
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Digite o primeiro número (ou 's' para sair):");
            String input = scanner.next();
            if (input.equalsIgnoreCase("q")) break;
            double num1 = Double.parseDouble(input);

            System.out.println("Digite o segundo número:");
            double num2 = scanner.nextDouble();

            System.out.println("Escolha a operação (+, -, *, /):");
            char operador = scanner.next().charAt(0);

            double result;
            switch (operador) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
                default: System.out.println("Operador Inválido"); continue;
            }
            System.out.println("Result: " + result);
        }
    }
}