package com.example.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.bankapp.entity.MusteriFatura;

@Repository
public interface MusteriFaturaRepository extends JpaRepository<MusteriFatura, Long> {

	java.util.List<MusteriFatura> findByMusteri_Id(Long musteriId);


}
