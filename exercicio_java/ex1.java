import java.util.Scanner;

public class VerificadorVotacao {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite seu nome: ");
        String nome = leitor.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = leitor.nextInt();

        // Processamento da maioridade
        String statusIdade = (idade >= 18) ? "maior de idade" : "menor de idade";

        // Lógica da votação
        String statusVoto;
        if (idade < 16) {
            statusVoto = "não pode votar";
        } else if ((idade >= 16 && idade <= 17) || idade > 70) {
            statusVoto = "tem voto opcional";
        } else {
            statusVoto = "tem voto obrigatório";
        }

        // Saída formatada
        System.out.printf("Olá %s! Você é %s e %s.%n", nome, statusIdade, statusVoto);

        leitor.close();
    }
}