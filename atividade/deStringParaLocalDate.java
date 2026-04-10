package collections.atividade;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class deStringParaLocalDate {

    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Escreva uma data completa: ");
        String dataEmText = sc.nextLine();

        DateTimeFormatter formatoData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try {
            LocalDate data = LocalDate.parse(dataEmText, formatoData);

            System.out.println("Data convertida e verificada: " +data);
        }catch (DateTimeException e){
            System.out.println("Data inválida");
        }
    }
}
