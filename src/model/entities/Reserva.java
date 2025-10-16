package model.entities;

import model.exceptions.DomainException;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class Reserva {
    private Integer numQuarto;
    private Date checkIn;
    private Date checkOut;

    private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    //propagando a excessao ao invés de trata-la
    public Reserva(Integer numQuarto, Date checkIn, Date checkOut) throws DomainException {
        if (!checkOut.after(checkIn)) {
            throw new DomainException("Erro na reserva: a data de check-out deve ser posterior à data de check-in");
        }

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
    // o throw propaga a excessao na assinatura do metodo
    public void atualizarData(Date checkIn, Date checkOut) throws DomainException {

        Date now = new Date();
        if (this.checkIn.before(now) || this.checkOut.before(now)) {
            //esse metodo do java, é usado para qndo os argumentos q vc passa p/ um metodo, sao invalidos
            throw new DomainException("Erro na reserva: as datas de reserva para atualização devem ser datas futuras");
        }

        this.checkIn = this.checkOut;
        this.checkOut = this.checkIn;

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

