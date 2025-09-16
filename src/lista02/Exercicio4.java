package lista02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio4 {

	public static void main(String[] args) {
		
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Variáveis para armazenar os dados e contadores.
        int idade, genero, categoria,
            totalPessoas = 0,
            backend = 0,
            mulheresFrontend = 0,
            homensMobile40mais = 0,
            naoBinariosFullStack30menos = 0,
            somaIdades = 0;
        char continuar = 'S';

        System.out.println("Início da Pesquisa de Desenvolvedores.");
        System.out.println("Siga as instruções para preencher os dados. Digite 'N' para finalizar.");

        // O laço de repetição WHILE continuará enquanto a resposta for 'S' ou 's'.
        while (continuar == 'S' || continuar == 's') {

            // Bloco try-catch para lidar com possíveis erros de entrada (ex: texto em vez de número).
            try {
                // Lê a idade do colaborador e valida a entrada.
                while (true) {
                    System.out.print("\nDigite a Idade: ");
                    idade = leia.nextInt();
                    if (idade > 0) {
                        break;
                    }
                    System.out.println("Idade inválida! Por favor, digite um número positivo.");
                }

                // Lê a identidade de gênero e valida a entrada.
                while (true) {
                    System.out.print("Digite a Identidade de Gênero (1-6): ");
                    genero = leia.nextInt();
                    if (genero >= 1 && genero <= 6) {
                        break;
                    }
                    System.out.println("Opção de gênero inválida! Digite um número de 1 a 6.");
                }

                // Lê a categoria de pessoa desenvolvedora e valida a entrada.
                while (true) {
                    System.out.print("Digite a Pessoa Desenvolvedora (1-4): ");
                    categoria = leia.nextInt();
                    if (categoria >= 1 && categoria <= 4) {
                        break;
                    }
                    System.out.println("Opção de categoria inválida! Digite um número de 1 a 4.");
                }

                // Lógica de contagem com base nas condições da pesquisa[cite: 74, 75, 76, 77].
                totalPessoas++; // Incrementa o total de pessoas que responderam[cite: 78].
                somaIdades += idade; // Acumula a idade para calcular a média[cite: 79].

                if (categoria == 1) { // 1-Backend
                    backend++; // O número de pessoas desenvolvedoras Backend[cite: 74].
                }
                if ((genero == 1 || genero == 4) && categoria == 2) { // Mulheres Cis e Trans desenvolvedoras Frontend[cite: 75].
                    mulheresFrontend++;
                }
                if ((genero == 2 || genero == 5) && categoria == 3 && idade > 40) { // Homens Cis e Trans Mobile maiores de 40 anos[cite: 76].
                    homensMobile40mais++;
                }
                if (genero == 3 && categoria == 4 && idade < 30) { // Não Binários Full Stack menores de 30 anos[cite: 77].
                    naoBinariosFullStack30menos++;
                }
                
                // Pergunta ao usuário se ele quer continuar.
                System.out.print("\nDeseja continuar (S/N)? ");
                continuar = leia.next().charAt(0);
                
            } catch (InputMismatchException e) {
                // Captura a exceção caso o usuário digite um valor não-numérico.
                System.out.println("Entrada inválida! Por favor, digite apenas números.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
            }
        }

        // Exibe os resultados finais.
        System.out.println("\n*** Resultados da Pesquisa ***");
        System.out.println("Total de pessoas desenvolvedoras Backend: " + backend);
        System.out.println("Total de Mulheres Cis e Trans desenvolvedoras Frontend: " + mulheresFrontend);
        System.out.println("Total de Homens Cis e Trans desenvolvedores Mobile maiores de 40 anos: " + homensMobile40mais);
        System.out.println("Total de Pessoas Não Binárias desenvolvedoras FullStack menores de 30 anos: " + naoBinariosFullStack30menos);
        System.out.println("O número total de pessoas que responderam à pesquisa: " + totalPessoas);
        
        // Calcula a média das idades apenas se houve participantes para evitar divisão por zero.
        if (totalPessoas > 0) {
            double mediaIdades = (double) somaIdades / totalPessoas;
            System.out.printf("A média de idade das pessoas que responderam à pesquisa: %.2f\n", mediaIdades);
        } else {
            System.out.println("Nenhum participante respondeu à pesquisa.");
        }
        
        // Fecha o objeto Scanner.
        leia.close();

	}

}
