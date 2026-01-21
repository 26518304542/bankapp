package com.example.bankapp.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.bankapp.entity.MusteriTanim;
import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;




@Entity
@Table(name = "musteri_fatura_table")
public class MusteriFatura {

    @Id
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "musteri_id")
    @JsonBackReference
    private MusteriTanim musteri;

    @Column(name = "fatura_tarihi")
    private LocalDate faturaTarihi;

    @Column(name = "fatura_tutari", precision = 18, scale = 2)
    private BigDecimal faturaTutari;

    @Column(name = "odeme_tarihi")
    private LocalDate odemeTarihi;

    public MusteriFatura() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public MusteriTanim getMusteri() {
        return musteri;
    }

    public void setMusteri(MusteriTanim musteri) {
        this.musteri = musteri;
    }

    public LocalDate getFaturaTarihi() {
        return faturaTarihi;
    }

    public void setFaturaTarihi(LocalDate faturaTarihi) {
        this.faturaTarihi = faturaTarihi;
    }

    public BigDecimal getFaturaTutari() {
        return faturaTutari;
    }

    public void setFaturaTutari(BigDecimal faturaTutari) {
        this.faturaTutari = faturaTutari;
    }

    public LocalDate getOdemeTarihi() {
        return odemeTarihi;
    }

    public void setOdemeTarihi(LocalDate odemeTarihi) {
        this.odemeTarihi = odemeTarihi;
    }

}

