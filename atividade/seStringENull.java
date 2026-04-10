package collections.atividade;

import java.util.Scanner;

public class seStringENull {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite uma frase: ");
        String texto = sc.nextLine();

        try {
            if (texto == null){
                throw new NullPointerException();
            }
        }catch (NullPointerException e){
            System.out.println("A String já é Null");
        }

//        Opção 2:

        try {
            if (texto.length() == 0){
                throw new NullPointerException();
            }
        }catch (NullPointerException e){
            System.out.println("A String já é Null");
        }
    }
}
