package collections.atividade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class deStringParaData {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Digite sua data de nascimento: ");
        String dataEmText = sc.nextLine();

        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            Date data = formato.parse(dataEmText);

            System.out.println("String transformada em data: " +data);
        }catch (ParseException e){
            System.out.println("A String já não pode ser convertida para data");
        }
    }
}
