package amedeo.mignano.U5_W3_D3_22_10_2025.adapterpattern;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class AdapterRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Info info = new Info("Amedeo", "Mignano", LocalDate.of(1995,1,9));
        InfoAdapter infoAdapter = new InfoAdapter(info);
        UserData userData = new UserData("",0);
        userData.getData(infoAdapter);
        System.out.println("UserData: \n Nome completo: " + userData.getNomeCompleto() + "\n Età: " + userData.getEta());
    }
}
