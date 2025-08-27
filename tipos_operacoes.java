package Classe_e_metodos;

public class tipos_operacoes {
    public static void main(String[] agrs){
        //Tipos Numericos ==
        int a = 10;
        int b = 5;
        int c = 20;
        int d = 12;

        // operaçoes basicas co minteiros
        int soma = a + b;
        int subtracao = a - b;
        int divisao = a / b;
        int multiplicacao = a * b;

        //Tipo real
        double x = 7.5;
        double y = 2.5;

        double resultado = x / y;

        // tipo logico
        boolean maior = (a > b);
         boolean igual = (a == b);

         //Tipo caractere e String
         char letra = 'J';
         String nome = "Java";
        
        // media
        double media = a + b + c + d + x + y/ 6;

// saida dos resultados 
System.out.println("\n ");
System.out.println(" \n");
System.out.println("RESULTADOS OPERAÇÃO BASICAS");
System.out.println(" \n");

System.out.println("SOMA: " + soma);
System.out.println("SUBTRAÇÃO: " + subtracao);
System.out.println("DIVISÃO: " + divisao);
System.out.println("MULTIPLICAÇÃO: " + multiplicacao);

System.out.println("\n ");
System.out.println("RESULTADO DOUBLE");
System.out.println(" \n");
System.out.println("RESULTADO DO DOUBLE: " + resultado);

System.out.println("\n ");
System.out.println("RESULTADO CARACTERE");
System.out.println(" \n");
System.out.println("RESULTADO DA STRING: " + nome);
System.out.println("RESULTADO DA CHAR: " + letra);

System.out.println(" \n");
System.out.println("RESULTADO LOGICO");
System.out.println(" \n");
System.out.println(" BOOLEANDO MAIOR: " + maior);
System.out.println(" BOOLEANDO IGUAL: " + igual);

System.out.println(" \n");
System.out.println("RESULTADO MEDIA");
System.out.println(" \n");
System.out.println(" \n a media foi: " + media );


    }
    
}
