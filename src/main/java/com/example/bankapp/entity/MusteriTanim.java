package com.example.bankapp.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "musteri_tanim_table")
public class MusteriTanim {

	@Id
	@Column(name = "id")
	private Long id;

	@Column(name = "unvan")
	private String unvan;

	@OneToMany(mappedBy = "musteri", cascade = CascadeType.ALL, orphanRemoval = true)
	@JsonManagedReference
	private List<MusteriFatura> faturalar = new ArrayList<>();

	public MusteriTanim() {
	}

	public MusteriTanim(Long id, String unvan) {
		this.id = id;
		this.unvan = unvan;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUnvan() {
		return unvan;
	}

	public void setUnvan(String unvan) {
		this.unvan = unvan;
	}

	public List<MusteriFatura> getFaturalar() {
		return faturalar;
	}

	public void setFaturalar(List<MusteriFatura> faturalar) {
		this.faturalar = faturalar;
	}

	public void addFatura(MusteriFatura f) {
		faturalar.add(f);
		f.setMusteri(this);
	}

	public void removeFatura(MusteriFatura f) {
		faturalar.remove(f);
		f.setMusteri(null);
	}

}
