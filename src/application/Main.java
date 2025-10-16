package application;

import model.entities.Reserva;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {

        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Número do quarto: ");
        int numero = sc.nextInt();
        System.out.print("Data do check-in (DD/MM/YYYY): ");
        Date checkIn = sdf.parse(sc.next());
        System.out.print("Data do check-out (DD/MM/YYYY): ");
        Date checkOut = sdf.parse(sc.next());

        if (!checkOut.after(checkIn)) {
            System.out.println("Erro na reserva: a data de check-out deve ser posterior à data de check-in");
        } else {
            Reserva reserva = new Reserva(numero, checkIn, checkOut);
            System.out.println("Reserva: " + reserva);

            System.out.println();
            System.out.println("Digite os dados para atualizar sua reserva");
            System.out.print("Data do check-in (DD/MM/YYYY): ");
            checkIn = sdf.parse(sc.next());
            System.out.print("Data do check-out (DD/MM/YYYY): ");
            checkOut = sdf.parse(sc.next());

            Date now = new Date();
            if (checkIn.before(now) || checkOut.before(now)) {
                System.out.println("Erro na reserva: as datas de reserva para atualização devem ser datas futuras");
            } else if (!checkOut.after(checkIn)) {
                System.out.println("Erro na reserva: a data de check-out deve ser posterior à data de check-in");
            } else {
                reserva.atualizarData();
                System.out.println("Reserva: " + reserva);
            }
        }

        sc.close();
    }
}