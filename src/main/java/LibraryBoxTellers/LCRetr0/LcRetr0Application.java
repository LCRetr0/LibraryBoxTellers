package LibraryBoxTellers.LCRetr0;
import LibraryBoxTellers.LCRetr0.Client.ChamadaDeApi;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

@SpringBootApplication
public class LcRetr0Application implements CommandLineRunner {

    public static void main(String[] args) {


        SpringApplication.run(LcRetr0Application.class, args);
    }



    @Override
    public void run(String... args) throws Exception {

    }
}