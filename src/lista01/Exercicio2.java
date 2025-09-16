package lista01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {

		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Variáveis para contar os números pares e ímpares.
        int pares = 0;
        int impares = 0;
        int numero;

        System.out.println("Programa para contar números pares e ímpares.");
        System.out.println("Você precisará digitar 10 números inteiros.");

        // Laço de repetição FOR para ler exatamente 10 números.
        for (int i = 1; i <= 10; i++) {
            
            // Loop para garantir uma entrada válida para o número atual.
            while (true) {
                try {
                    // Solicita e lê o número na iteração atual.
                    System.out.print("Digite o " + i + "º número: ");
                    numero = leia.nextInt();
                    
                    // Se a entrada foi válida, sai do loop de validação e continua.
                    break;
                } catch (InputMismatchException e) {
                    // Captura a exceção caso o usuário digite um valor não-numérico.
                    System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                    leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
                }
            }

            // Verifica se o número é par usando o operador de módulo (%).
            // Se o resto da divisão por 2 for 0, o número é par.
            if (numero % 2 == 0) {
                pares++; // Incrementa o contador de números pares.
            } else {
                impares++; // Incrementa o contador de números ímpares.
            }
        }

        // Exibe o resultado final com um espaçamento para melhor visualização.
        System.out.println("\n--- Resultado ---");
        System.out.println("Total de números pares: " + pares);
        System.out.println("Total de números ímpares: " + impares);
        
        // Fecha o objeto Scanner para liberar recursos.
        leia.close();

	}

}
