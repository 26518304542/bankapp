package com.example.bankapp.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.bankapp.dto.MaxBalanceDto;
import com.example.bankapp.entity.MusteriFatura;
import com.example.bankapp.repository.MusteriFaturaRepository;

@Service
public class BalanceService {

    private final MusteriFaturaRepository faturaRepo;

    public BalanceService(MusteriFaturaRepository faturaRepo) {
        this.faturaRepo = faturaRepo;
    }

    public MaxBalanceDto calculateMaxBalance(Long musteriId, LocalDate start, LocalDate end) {
        List<MusteriFatura> faturalar = faturaRepo.findByMusteri_Id(musteriId);
        if (faturalar == null || faturalar.isEmpty()) {
            return null;
        }


        Set<LocalDate> events = new TreeSet<>();
        for (MusteriFatura f : faturalar) {
            if (f.getFaturaTarihi() != null) events.add(f.getFaturaTarihi());
            if (f.getOdemeTarihi() != null) events.add(f.getOdemeTarihi());
        }

        if (start != null) events = events.stream().filter(d -> !d.isBefore(start)).collect(Collectors.toCollection(TreeSet::new));
        if (end != null) events = events.stream().filter(d -> !d.isAfter(end)).collect(Collectors.toCollection(TreeSet::new));

        if (events.isEmpty()) {

            LocalDate min = faturalar.stream().map(MusteriFatura::getFaturaTarihi).filter(Objects::nonNull).min(Comparator.naturalOrder()).orElse(null);
            if (min != null) events.add(min);
        }

        BigDecimal maxAmount = BigDecimal.ZERO;
        LocalDate maxDate = null;

        for (LocalDate d : events) {
            BigDecimal sum = faturalar.stream()
                    .filter(f -> f.getFaturaTarihi() != null && !f.getFaturaTarihi().isAfter(d))
                    .filter(f -> f.getOdemeTarihi() == null || f.getOdemeTarihi().isAfter(d))
                    .map(MusteriFatura::getFaturaTutari)
                    .filter(Objects::nonNull)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            if (sum.compareTo(maxAmount) > 0) {// yeni maksimum bulundu
                maxAmount = sum;
                maxDate = d;
            }
        }

        return new MaxBalanceDto(musteriId, maxDate, maxAmount);
    }

}
