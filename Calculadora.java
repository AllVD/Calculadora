/**
 * Calculadora Simples
 * Versão: 1.1
 * Autor: AlvD
 * Data: 23/12/2025
 *
 * Este programa é uma calculadora simples em Java.
 */

// A classe Scanner lê entradas do usuário pelo console.
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {

        // Cria objeto Scanner que captura a entrada do usuário.
        Scanner scanner = new Scanner(System.in);

        // Loop infinito.
        while (true) {
            // Solicita o primeiro número e se digitar 's' sai do programa.
            System.out.println("Digite o primeiro número (ou 's' para sair):");

            //Leitura da entrada como string
            String input = scanner.next();

            // Se digitar s sai do propgrama.
            if (input.equalsIgnoreCase("s")) break;

            // Converte a entrada para double.
            double num1 = Double.parseDouble(input);
            
            // Solicita o segundo número.
            System.out.println("Digite o segundo número:");
            
            // Converte a entrada para double.
            double num2 = scanner.nextDouble();

            // Solicita a operação matemática
            System.out.println("Escolha a operação (+, -, *, /):");

            //
            char operador = scanner.next().charAt(0);

            // Variável que armazena o resultado.
            double resultado;

            // Decisão escolha referente operação.
            switch (operador) {
                case '+': resultado = num1 + num2; break;
                case '-': resultado = num1 - num2; break;
                case '*': resultado = num1 * num2; break;
                case '/': resultado = num1 / num2; break;

                // evitar operador inválido.
                default: System.out.println("Operador Inválido"); continue;
            }
            
             // Verifica se o resultado é infinito ex: divisão por zero.
             if (Double.isInfinite(resultado)) 
             { System.out.println("Resultado: \nInfinito"); } 
            
            // Verifica se o resultado é indefinido ex: 0/0 gera NaN 
            else if (Double.isNaN(resultado)) 
            { System.out.println("Resultado: \nIndefinido"); }

            // Caso normal imprime o resultado 
            else { System.out.println("Resultado: \n" + resultado); }
        }
        //fechamento do scanner por padrão.
        scanner.close();
        
        // adicionada mensagem de até logo.
        System.out.println("Programa encerrado. Até logo!");
    }
}