package lista02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {

		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Variáveis para contar as pessoas com as faixas etárias definidas.
        int menoresDe21 = 0;
        int maioresDe50 = 0;
        int idade;
        
        System.out.println("Programa para análise de idades. Digite idades positivas.");
        System.out.println("Para finalizar, digite um número negativo (ex: -1).");

        // O laço infinito "while(true)" será interrompido apenas quando uma idade negativa for digitada.
        while (true) {
            
            // Bloco try-catch para lidar com entradas não numéricas.
            try {
                System.out.print("Digite uma idade: ");
                idade = leia.nextInt();
                
                // Se a idade for negativa, a leitura é finalizada.
                if (idade < 0) {
                    break;
                }
                
                // Condição para contar pessoas com idade menor que 21.
                if (idade < 21) {
                    menoresDe21++;
                }

                // Condição para contar pessoas com idade maior que 50.
                if (idade > 50) {
                    maioresDe50++;
                }
                
            } catch (InputMismatchException e) {
                // Captura a exceção caso o usuário digite um valor não-numérico.
                System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
            }
        }

        // Exibe o resultado final.
        System.out.println("\n--- Resultado ---");
        System.out.println("Total de pessoas menores de 21 anos: " + menoresDe21);
        System.out.println("Total de pessoas maiores de 50 anos: " + maioresDe50);
        
        // Fecha o objeto Scanner para liberar recursos.
        leia.close();

	}

}
