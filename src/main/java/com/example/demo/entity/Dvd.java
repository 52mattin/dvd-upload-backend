package com.example.demo.entity;

import jakarta.persistence.*;

//Model/DAO（資料存取層）/Entity (實體)負責去DB撈資料或存資料。
//Entity 是 JPA ORM 的核心
//定義資料庫有哪些欄位,資料庫資料表的 Java 物件版本
@Entity
@Table(name = "dvd")
public class Dvd {

	//資料表主鍵
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    
    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private String genre;

    //建立一個無參數constructor
    public Dvd() {
    }
    //建立一個有參數constructor
    public Dvd(String title, Integer year, String genre) {
        this.title = title;
        this.year = year;
        this.genre = genre;
    }
    //JPA透過getter/setter 讀資料寫資料
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Integer getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}