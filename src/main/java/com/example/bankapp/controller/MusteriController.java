package com.example.bankapp.controller;

import com.example.bankapp.entity.MusteriTanim;
import com.example.bankapp.repository.MusteriTanimRepository;
import com.example.bankapp.dto.MaxBalanceDto;
import com.example.bankapp.service.BalanceService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/musteri")
public class MusteriController {

    private final MusteriTanimRepository repo;
    private final BalanceService balanceService;

    public MusteriController(MusteriTanimRepository repo, BalanceService balanceService) {
        this.repo = repo;
        this.balanceService = balanceService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<MusteriTanim> getMusteri(@PathVariable Long id) {
        return repo.findWithFaturalarById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/max-balance")
    public ResponseEntity<?> getMaxBalance(@PathVariable Long id,
                                           @RequestParam(required = false) String start,
                                           @RequestParam(required = false) String end) {
        LocalDate s = null;
        LocalDate e = null;
        try {
            if (start != null) s = LocalDate.parse(start);
            if (end != null) e = LocalDate.parse(end);
        } catch (DateTimeParseException ex) {
            return ResponseEntity.badRequest().body("start/end must be yyyy-MM-dd");
        }

        MaxBalanceDto dto = balanceService.calculateMaxBalance(id, s, e);
        if (dto == null || dto.getDate() == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

}
