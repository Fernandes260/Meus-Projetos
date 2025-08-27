package Classe_e_metodos;

public class tiposprimitivos {
    public static void main(String[] agrs){
        String nome = "Allen Fernandes";
        // Tipos numericos inteiros
        byte idade = 25;//ocupa 1 bytes
        short ano = 2025;// ocupa 2 bytes
        int populacao = 1000000;// ocupa 4 bytes
        long estrelas = 10000000000L;//ocupa 8 bytes

        // Tipos numericos e pontos flutuantes
        float altura = 1.75f; // ocupa 4 bytes
        double salario = 2500.50; // ocupa 8 bytes

        // Tipo caractere
        char genero = 'M'; // char e quando e usado para 1 caractere / ocupa 2 bytes

        // Tipo logico (booleando)
        boolean ativo = true;

        //exibindo valores
        System.out.println(" " );
        System.out.println(" " );
        System.out.println("TABELA DE IMFORMAÇOES" );
        System.out.println(" " );
        System.out.println("Nome é: " + nome);
        System.out.println("idade é: " + idade);
        System.out.println("O Ano de Aprovado é: " + ano);
        System.out.println("Em uma cidade de uma população de um pouco mais de: " + populacao);
        System.out.println("numero de estrelas na noite e de:: " + estrelas);
        System.out.println("altura de : " + altura);
        System.out.println("Salario de : " + salario);
        System.out.println("Gênero: " + genero);
        System.out.println("Fato: " + ativo + " tecnico em imformatica de 1200 horas bo senac Concluido com Sucesso ");
        System.out.println(" " );
        System.out.println(" " );
    }
    
}
