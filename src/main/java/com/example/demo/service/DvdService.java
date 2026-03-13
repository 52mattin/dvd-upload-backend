package com.example.demo.service;

import com.example.demo.dto.UploadResponse;
import com.example.demo.entity.Dvd;
import com.example.demo.exception.InvalidFileException;
import com.example.demo.repository.DvdRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

//讀檔功能
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

//分頁功能
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

// PDF
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperReport;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

// Base64 編碼 
import java.util.Base64;

//Model/Service/業務邏輯
@Service
public class DvdService {

    //注入Repository
    @Autowired
    private DvdRepository dvdRepository;

    //資料庫連線
    @Autowired
    private DataSource dataSource;

    //轉手查分頁
    public Page<Dvd> getDvdPage(Pageable pageable) {
        return dvdRepository.findAll(pageable);
    }

    public UploadResponse uploadFile(MultipartFile file) {

        //檢查檔案是否為空
        if (file == null || file.isEmpty()) {
            throw new InvalidFileException("檔案不可為空");
        }
        // 檢查檔名是否異常
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.equals("dvd-library.txt")) {
            throw new InvalidFileException("只能上傳檔名為 dvd-library.txt 的檔案");
        }

        int count = 0;

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 3) {
                    throw new InvalidFileException("檔案內容格式錯誤，必須為 title,year,genre");
                }

                String title = data[0].trim();
                String yearText = data[1].trim();
                String genre = data[2].trim();

                Integer year;
                try {
                    year = Integer.parseInt(yearText);
                } catch (NumberFormatException e) {
                    throw new InvalidFileException("year 欄位必須是數字：" + yearText);
                }

                Dvd dvd = new Dvd();
                dvd.setTitle(title);
                dvd.setYear(year);
                dvd.setGenre(genre);

                dvdRepository.save(dvd);
                count++;
            }

        } catch (InvalidFileException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("檔案處理失敗：" + e.getMessage(), e);
        }

        return new UploadResponse(true, "上傳成功", count);
    }
 //產生 PDF 並轉 Base64
 //讀取 PDF設計模板（jrxml）>取得資料來源>讀jrxml>報表參數（目前沒用到）>資料填入報表>匯出 PDF byte[]>轉 Base64
 public String exportUploadHistoryPdfBase64() {

     try (
             InputStream reportStream = getClass()
                     .getResourceAsStream("/reports/upload_history_report.jrxml");
             
             Connection conn = dataSource.getConnection()
     ) {

         if (reportStream == null) {
             throw new RuntimeException("找不到報表檔 upload_history_report.jrxml");
         }
         JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
         Map<String, Object> params = new HashMap<>();
         JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, conn);
         byte[] pdfBytes = JasperExportManager.exportReportToPdf(jasperPrint);
         return Base64.getEncoder().encodeToString(pdfBytes);
     } catch (Exception e) {
         throw new RuntimeException("產生 PDF 報表失敗：" + e.getMessage(), e);
     }
 }
}