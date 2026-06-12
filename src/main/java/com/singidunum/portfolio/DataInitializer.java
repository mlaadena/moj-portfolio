package com.singidunum.portfolio;

import com.singidunum.portfolio.model.Akcija;
import com.singidunum.portfolio.repository.AkcijaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final AkcijaRepository akcijaRepository;

    public DataInitializer(AkcijaRepository akcijaRepository) {
        this.akcijaRepository = akcijaRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (akcijaRepository.count() > 0) {
            System.out.println("📢 Akcije već postoje u bazi, preskače se inicijalizacija.");
            return;
        }

        List<Akcija> listaAkcija = new ArrayList<>();

        listaAkcija.add(new Akcija(null, "NVDA", "Nvidia Corporation", BigDecimal.valueOf(125.50), null));
        listaAkcija.add(new Akcija(null, "AAPL", "Apple Inc.", BigDecimal.valueOf(180.20), null));
        listaAkcija.add(new Akcija(null, "META", "Meta Platforms", BigDecimal.valueOf(450.00), null));
        listaAkcija.add(new Akcija(null, "TSLA", "Tesla Inc.", BigDecimal.valueOf(175.80), null));
        listaAkcija.add(new Akcija(null, "MSFT", "Microsoft Corp.", BigDecimal.valueOf(420.30), null));
        listaAkcija.add(new Akcija(null, "GOOGL", "Alphabet Inc.", BigDecimal.valueOf(155.10), null));
        listaAkcija.add(new Akcija(null, "AMZN", "Amazon.com Inc.", BigDecimal.valueOf(178.40), null));
        listaAkcija.add(new Akcija(null, "AMD", "Advanced Micro Devices", BigDecimal.valueOf(160.90), null));

        for (int i = 9; i <= 100; i++) {
            String tiker = "COMP" + i;
            String punNaziv = "Kompanija " + i + " d.o.o.";
            double nasumicnaCena = 10 + (Math.random() * 490);
            BigDecimal cenaFormatirana = BigDecimal.valueOf(nasumicnaCena).setScale(2, RoundingMode.HALF_UP);

            listaAkcija.add(new Akcija(null, tiker, punNaziv, cenaFormatirana, null));
        }

        akcijaRepository.saveAll(listaAkcija);
        System.out.println("🚀 USPEŠNO UPUMPANO 100 AKCIJA U BAZU!");
    }
}