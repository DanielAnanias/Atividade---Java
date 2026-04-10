package collections.atividade;

import java.util.Scanner;

public class deStringParaInt {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número qualquer: ");
        String texto = sc.nextLine();

        try {
            int numero = Integer.parseInt(texto);
            System.out.println("String convertido para Inteiro: " +numero);
        }catch (NumberFormatException e){
            System.out.println("Já não pode ser transformada em Inteiro");
        }
    }
}
