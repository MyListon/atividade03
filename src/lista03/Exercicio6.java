package lista03;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio6 {

	public static void main(String[] args) {
		
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Variáveis para a soma, contagem e o número lido.
        int somaMultiplosDe3 = 0;
        int quantidadeMultiplosDe3 = 0;
        int numero = 1; // Inicializado com um valor diferente de zero para entrar no loop.

        System.out.println("Programa para calcular a média de números múltiplos de 3. Digite 0 para finalizar.");
        
        // O laço DO...WHILE garante que o código dentro do bloco será executado pelo menos uma vez.
        do {
            // Loop de validação de entrada com tratamento de exceção.
            try {
                System.out.print("Digite um número: ");
                numero = leia.nextInt();
                
                // Se a entrada for válida, a execução continua.
                // Verifica se o número é diferente de zero e é múltiplo de 3.
                if (numero != 0 && numero % 3 == 0) {
                    somaMultiplosDe3 += numero; // Adiciona o número à soma.
                    quantidadeMultiplosDe3++;   // Incrementa a contagem.
                }

            } catch (InputMismatchException e) {
                // Captura a exceção caso o usuário digite um valor não-numérico.
                System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
                numero = 1; // Define um valor para continuar o laço em caso de erro.
            }

        } while (numero != 0); // O laço continua até que o número digitado seja 0.

        // Calcula a média apenas se houver múltiplos de 3.
        System.out.println("\n--- Resultado ---");
        if (quantidadeMultiplosDe3 > 0) {
            double media = (double) somaMultiplosDe3 / quantidadeMultiplosDe3;
            System.out.printf("A média de todos os números múltiplos de 3 é: %.2f\n", media);
        } else {
            System.out.println("Nenhum múltiplo de 3 foi digitado.");
        }
        
        // Fecha o objeto Scanner para liberar recursos.
        leia.close();

	}

}
