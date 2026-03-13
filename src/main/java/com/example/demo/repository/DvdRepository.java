package com.example.demo.repository;

import com.example.demo.entity.Dvd;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//Model/DAO（資料存取層）/Repository(倉儲) 呼叫DB的介面
//這裡使用JpaRepository,Service＆資料庫之間的通道
//使用JPA不用自寫CRUD(save(entity),findAll(),findAll(pageable),existsById(id),count())
@Repository
public interface DvdRepository extends JpaRepository<Dvd, Long> {
}