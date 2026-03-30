package com.gps_importer.demo.repository;

import com.gps_importer.demo.model.GpsRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.*;

@Repository
public class GpsRepository {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String kullanici;

    @Value("${spring.datasource.password}")
    private String sifre;

    public Map<String, List<GpsRecord>> tumRotalariSorgula() throws SQLException {
        String sql = "SELECT enlem, boylam, tarih, plaka FROM gps_data ORDER BY plaka, tarih ASC";
        Map<String, List<GpsRecord>> rotalar = new LinkedHashMap<>();

        try (Connection conn = DriverManager.getConnection(url, kullanici, sifre);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String plaka = rs.getString("plaka");
                GpsRecord kayit = new GpsRecord(
                        rs.getDouble("enlem"),
                        rs.getDouble("boylam"),
                        rs.getTimestamp("tarih").toLocalDateTime(),
                        plaka
                );
                rotalar.computeIfAbsent(plaka, k -> new ArrayList<>()).add(kayit);
            }
        }
        return rotalar;
    }
}