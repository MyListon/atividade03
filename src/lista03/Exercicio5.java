package lista03;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio5 {

	public static void main(String[] args) {
		
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Variáveis para a soma e para o número lido.
        int somaPositivos = 0;
        int numero;
        
        System.out.println("Programa para somar números positivos. Digite 0 para finalizar.");

        // O laço DO...WHILE garante que o código dentro do bloco será executado pelo menos uma vez.
        do {
            // Bloco try-catch para lidar com entradas não numéricas.
            try {
                System.out.print("Digite um número: ");
                numero = leia.nextInt();

                // Se o número for positivo, ele é adicionado à soma.
                if (numero > 0) {
                    somaPositivos += numero;
                }
            } catch (InputMismatchException e) {
                // Captura a exceção caso o usuário digite um valor não-numérico.
                System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
                numero = -1; // Atribui um valor para continuar o laço em caso de erro.
            }

        } while (numero != 0); // O laço continua até que o número digitado seja 0.

        // Exibe o resultado final da soma.
        System.out.println("\nA soma dos números positivos é: " + somaPositivos);
        
        // Fecha o objeto Scanner para liberar recursos.
        leia.close();
	}

}
