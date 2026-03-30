package com.gps_importer.demo.model;

import java.time.LocalDateTime;

public class GpsRecord {

    private Double enlem;
    private Double boylam;
    private LocalDateTime tarih;
    private String plaka;

    public GpsRecord() {
    }

    public GpsRecord(Double enlem, Double boylam, LocalDateTime tarih, String plaka) {
        this.enlem = enlem;
        this.boylam = boylam;
        this.tarih = tarih;
        this.plaka = plaka;
    }

    public Double getEnlem() {
        return enlem;
    }

    public void setEnlem(Double enlem) {
        this.enlem = enlem;
    }

    public Double getBoylam() {
        return boylam;
    }

    public void setBoylam(Double boylam) {
        this.boylam = boylam;
    }

    public LocalDateTime getTarih() {
        return tarih;
    }

    public void setTarih(LocalDateTime tarih) {
        this.tarih = tarih;
    }

    public String getPlaka() {
        return plaka;
    }

    public void setPlaka(String plaka) {
        this.plaka = plaka;
    }

    @Override
    public String toString() {
        return "Gps{" +
                "enlem=" + enlem +
                ", boylam=" + boylam +
                ", tarih=" + tarih +
                ", plaka='" + plaka + '\'' +
                '}';
    }
}
