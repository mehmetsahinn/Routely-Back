package com.gps_importer.demo.parser;

import com.gps_importer.demo.model.GpsRecord;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class TxtParser {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public List<GpsRecord> parse(String dosyaYolu) throws IOException {
        List<GpsRecord> liste = new ArrayList<>();
        int satirNo = 0;

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(dosyaYolu), "UTF-8"))) {

            String satir;
            while ((satir = br.readLine()) != null) {
                satirNo++;
                satir = satir.trim();
                if (satir.isEmpty())
                    continue;

                String[] parcalar = satir.split("\\|");
                if (parcalar.length < 4) {
                    System.out.println("⚠ Satır " + satirNo + " atlandı (eksik alan): " + satir);
                    continue;
                }

                try {
                    double enlem = Double.parseDouble(parcalar[0].trim());
                    double boylam = Double.parseDouble(parcalar[1].trim());
                    LocalDateTime tarih = LocalDateTime.parse(parcalar[2].trim(), FORMATTER);
                    String plaka = parcalar[3].trim().replaceAll("[-\\s]+$", "");

                    liste.add(new GpsRecord(enlem, boylam, tarih, plaka));

                } catch (Exception e) {
                    System.out.println("⚠ Satır " + satirNo + " parse hatası: " + e.getMessage());
                }
            }
        }

        System.out.println("✔ Toplam okunan kayıt: " + liste.size());
        return liste;
    }
}
