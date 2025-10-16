package application;

import model.entities.Reserva;
import model.exceptions.DomainException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            System.out.print("Número do quarto: ");
            int numero = sc.nextInt();
            System.out.print("Data do check-in (DD/MM/YYYY): ");
            Date checkIn = sdf.parse(sc.next());
            System.out.print("Data do check-out (DD/MM/YYYY): ");
            Date checkOut = sdf.parse(sc.next());

            Reserva reserva = new Reserva(numero, checkIn, checkOut);
            System.out.println("Reserva: " + reserva);

            System.out.println();
            System.out.println("Digite os dados para atualizar sua reserva");
            System.out.print("Data do check-in (DD/MM/YYYY): ");
            checkIn = sdf.parse(sc.next());
            System.out.print("Data do check-out (DD/MM/YYYY): ");
            checkOut = sdf.parse(sc.next());

            reserva.atualizarData(checkIn, checkOut);
            System.out.println("Reserva: " + reserva);
        }
        catch (ParseException e) {
            System.out.println("Formato de data inválido");
        }
        // excesssao personalizada
        catch (DomainException e) {
            System.out.println("Erro na reserva: " + e.getMessage());
        }
        sc.close();
    }
}