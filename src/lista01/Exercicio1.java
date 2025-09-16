package lista01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		
		// Criação de um Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);
        
        // Declaração das variáveis para armazenar os números do intervalo.
        int primeiroNumero;
        int ultimoNumero;

        // Laço de repetição para garantir que o usuário digite um intervalo válido.
        while (true) {
            // Bloco try-catch para lidar com possíveis erros de entrada (ex: texto em vez de número).
            try {
                // Solicita e lê o primeiro número do intervalo.
                System.out.println("Digite o primeiro número do intervalo:");
                primeiroNumero = leia.nextInt();

                // Solicita e lê o último número do intervalo.
                System.out.println("Digite o último número do intervalo:");
                ultimoNumero = leia.nextInt();

                // Verifica se o primeiro número é menor que o segundo.
                if (primeiroNumero >= ultimoNumero) {
                    System.out.println("Intervalo inválido! O primeiro número deve ser menor que o último. Tente novamente.");
                } else {
                    // Se o intervalo for válido, o laço é interrompido.
                    break;
                }
            } catch (InputMismatchException e) {
                // Captura a exceção caso o usuário digite algo que não seja um número inteiro.
                System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
            }
        }
        
        // Exibe o intervalo que será analisado.
        System.out.println("\nNo Intervalo entre " + primeiroNumero + " e " + ultimoNumero + ":");

        // Loop FOR para iterar por todos os números no intervalo.
        // A variável 'i' começa no 'primeiroNumero' e vai até o 'ultimoNumero',
        // incrementando de 1 em 1.
        for (int i = primeiroNumero; i <= ultimoNumero; i++) {
            // Condição para verificar se o número é múltiplo de 3 e 5 ao mesmo tempo.
            // O operador '%' (módulo) retorna o resto da divisão. Se o resto for 0, o número é divisível.
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + " é múltiplo de 3 e 5");
            }
        }

        // Fecha o Scanner para liberar recursos.
        leia.close();
    }
}

