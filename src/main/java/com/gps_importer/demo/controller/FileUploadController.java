package com.gps_importer.demo.controller;

import com.gps_importer.demo.model.GpsRecord;
import com.gps_importer.demo.service.GpsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class FileUploadController {

    @Autowired
    private GpsService gpsService;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            int kayitSayisi = gpsService.dosyaAktar(file);
            return ResponseEntity.ok(Map.of("mesaj", "Başarılı", "kayitSayisi", kayitSayisi));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("mesaj", "Hata: " + e.getMessage()));
        }
    }

    @GetMapping("/rotalar")
    public ResponseEntity<?> tumRotalariGetir() {
        try {
            Map<String, List<GpsRecord>> rotalar = gpsService.tumRotalariGetir();
            return ResponseEntity.ok(rotalar);
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("mesaj", "Hata: " + e.getMessage()));
        }
    }
}