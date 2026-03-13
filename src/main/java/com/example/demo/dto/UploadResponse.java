package com.example.demo.dto;


//Model/DTO(資料傳輸物件)/在層與層之間傳遞資料(過濾資料)/API 傳輸資料的格式物件
//定義 API 回傳給前端的資料格式
public class UploadResponse {

	//上傳成功或失敗
    private boolean success;
    //訊息
    private String message;
    //成功寫入幾筆
    private int count;
    // PDF 檔名
    private String fileName;
    // PDF Base64 內容
    private String base64Data;



    public UploadResponse() {
    }
    //上傳用建構子（用於回傳上傳成功失敗）
    public UploadResponse(boolean success, String message, int count) {
        this.success = success;
        this.message = message;
        this.count = count;
    }

    // 報表用建構子(用於回傳 PDF 報表)
    public UploadResponse(boolean success, String fileName, String base64Data) {
        this.success = success;
        this.fileName = fileName;
        this.base64Data = base64Data;
    }

   //上傳
    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public int getCount() {
        return count;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setCount(int count) {
        this.count = count;
    }

   //PDF
    public String getFileName() {
        return fileName;
    }

    public String getBase64Data() {
        return base64Data;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setBase64Data(String base64Data) {
        this.base64Data = base64Data;
    }

}