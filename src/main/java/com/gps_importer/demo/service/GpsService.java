package com.gps_importer.demo.service;

import com.gps_importer.demo.importer.MysqlImporter;
import com.gps_importer.demo.model.GpsRecord;
import com.gps_importer.demo.parser.TxtParser;
import com.gps_importer.demo.repository.GpsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;
import java.util.Map;

@Service
public class GpsService {

    @Autowired
    private TxtParser txtParser;

    @Autowired
    private MysqlImporter mysqlImporter;

    @Autowired
    private GpsRepository gpsRepository;

    public int dosyaAktar(MultipartFile file) throws Exception {
        File tempFile = File.createTempFile("gps_", ".txt");
        try {
            file.transferTo(tempFile);
            List<GpsRecord> kayitlar = txtParser.parse(tempFile.getAbsolutePath());
            if (kayitlar.isEmpty()) throw new Exception("Hiç geçerli kayıt bulunamadı.");
            mysqlImporter.aktar(kayitlar);
            return kayitlar.size();
        } finally {
            tempFile.delete();
        }
    }

    public Map<String, List<GpsRecord>> tumRotalariGetir() throws Exception {
        return gpsRepository.tumRotalariSorgula();
    }
}