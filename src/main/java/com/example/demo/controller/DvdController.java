package com.example.demo.controller;

//會用到的 class
import com.example.demo.dto.UploadResponse;
import com.example.demo.exception.InvalidFileException;
import com.example.demo.service.DvdService;

//Spring 提供的功能
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

//分頁
import com.example.demo.entity.Dvd;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

//API 入口
//接 request>把資料交給 service>回傳 responsem 使用 JSON 傳給前端
@RestController
@RequestMapping("/api/dvds")
@CrossOrigin(origins = "http://localhost:4200")
public class DvdController {

    @Autowired
    private DvdService dvdService;
    
    //查詢 DVD 分頁資料的 API
    @GetMapping
    public Page<Dvd> getDvds(
            //預設參數
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        //分頁設定
        Pageable pageable = PageRequest.of(page, size);
        return dvdService.getDvdPage(pageable);
    }

    //上傳檔案的 API
    @PostMapping("/upload")
    public ResponseEntity<UploadResponse> uploadFile(@RequestParam("file") MultipartFile file) {
        UploadResponse response = dvdService.uploadFile(file);
        return ResponseEntity.ok(response);
    }

    // PDF 報表 API
    // Service 查最新SQL → JasperReports 產PDF→ 轉 Base64→ 包成 JSON 回前端
    @GetMapping("/report/pdf")
    public ResponseEntity<UploadResponse> exportPdfReport() {
        String pdfBase64 = dvdService.exportUploadHistoryPdfBase64();
        UploadResponse response = new UploadResponse(
                true,
                "upload_history_report.pdf",
                pdfBase64
        );
        return ResponseEntity.ok(response);
    }
    
    //錯誤處理
    @ExceptionHandler(InvalidFileException.class)
    public ResponseEntity<UploadResponse> handleInvalidFileException(InvalidFileException e) {
        UploadResponse response = new UploadResponse(false, e.getMessage(), 0);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    //一般例外
    @ExceptionHandler(Exception.class)
    public ResponseEntity<UploadResponse> handleException(Exception e) {
        UploadResponse response = new UploadResponse(false, "上傳失敗：" + e.getMessage(), 0);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}