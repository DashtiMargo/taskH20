package com.example.taskh20.repository;

import com.example.taskh20.entity.BaseProduct;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<BaseProduct, Long> { ;
}
