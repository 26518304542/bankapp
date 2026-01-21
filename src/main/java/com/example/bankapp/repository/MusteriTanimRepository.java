package com.example.bankapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.bankapp.entity.MusteriTanim;

@Repository
public interface MusteriTanimRepository extends JpaRepository<MusteriTanim, Long> {

    @EntityGraph(attributePaths = {"faturalar"})
    Optional<MusteriTanim> findWithFaturalarById(Long id);

}
