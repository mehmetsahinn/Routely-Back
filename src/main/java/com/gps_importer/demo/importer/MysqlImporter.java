package com.gps_importer.demo.importer;

import com.gps_importer.demo.model.GpsRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

@Component
public class MysqlImporter {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String kullanici;

    @Value("${spring.datasource.password}")
    private String sifre;

    private static final int BATCH_BOYUTU = 500;

    public void aktar(List<GpsRecord> kayitlar) throws SQLException {
        String sql = "INSERT INTO gps_data (enlem, boylam, tarih, plaka) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, kullanici, sifre);
                PreparedStatement ps = conn.prepareStatement(sql)) {

            conn.setAutoCommit(false); // Hepsini tek transaction'da gönder

            int sayac = 0;
            for (GpsRecord kayit : kayitlar) {
                ps.setDouble(1, kayit.getEnlem());
                ps.setDouble(2, kayit.getBoylam());
                ps.setTimestamp(3, Timestamp.valueOf(kayit.getTarih()));
                ps.setString(4, kayit.getPlaka());
                ps.addBatch();
                sayac++;

                if (sayac % BATCH_BOYUTU == 0) {
                    ps.executeBatch();
                    System.out.println("  → " + sayac + " kayıt gönderildi...");
                }
            }

            ps.executeBatch(); // Kalanları gönder
            conn.commit();
            System.out.println("✔ Toplam aktarılan kayıt: " + sayac);

        } catch (SQLException e) {
            System.err.println("✘ Veritabanı hatası: " + e.getMessage());
            throw e;
        }
    }

}
