package model.entities;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Reserva {
    private Integer numQuarto;
    private Date checkIn;
    private Date checkOut;

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public Reserva(Integer numQuarto, Date checkIn, Date checkOut) {
        this.numQuarto = numQuarto;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public Integer getNumQuarto() {
        return numQuarto;
    }

    public void setNumQuarto(Integer numQuarto) {
        this.numQuarto = numQuarto;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public long duracao() {
        long diferenca = checkOut.getTime() - checkIn.getTime();
        return TimeUnit.DAYS.convert(diferenca, TimeUnit.MILLISECONDS);
    }

    // delegando a lógica de atualizacao na classe Reserva, na funcao de atualizaar
    public String atualizarData() {

        Date now = new Date();
        if (checkIn.before(now) || checkOut.before(now)) {
            return "Erro na reserva: as datas de reserva para atualização devem ser datas futuras";
        }
        if (!checkOut.after(checkIn)) {
            return "Erro na reserva: a data de check-out deve ser posterior à data de check-in";
        }
        this.checkIn = checkOut;
        this.checkOut = checkIn;

        // se retornar nulo, nao ocorreu nenhum erro
        return null;
    }

    @Override
    public String toString() {
        return "Quarto "
                + numQuarto
                + ", checkIn: "
                + sdf.format(checkIn)
                + ", checkOut: "
                + sdf.format(checkOut)
                + ", "
                + duracao()
                + " noites";
    }
}

