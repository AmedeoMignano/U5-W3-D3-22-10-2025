package amedeo.mignano.U5_W3_D3_22_10_2025.adapterpattern;

import java.time.LocalDate;
import java.time.Period;

public class InfoAdapter implements DataSource{
    private Info info;

    public InfoAdapter(Info info){
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        return this.info.getNome() + " " + this.info.getCognome();
    }

    @Override
    public int getEta() {
        LocalDate dataDiNascita = info.getDataDiNascita();
        LocalDate dataAttuale = LocalDate.now();
        Period period = Period.between(dataDiNascita,dataAttuale);
        int eta = period.getYears();
        return eta;

    }
}
