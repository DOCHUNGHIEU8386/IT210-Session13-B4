package com.example.it210session13b4.service;

import com.example.entity.Medicine;
import com.example.repository.MedicineRepository;

import java.time.LocalDate;
import java.util.List;

public class MedicineService {

    private final MedicineRepository repo;

    public MedicineService(MedicineRepository repo) {
        this.repo = repo;
    }

    public List<Medicine> getExpiredMedicines() {
        return repo.findExpiredMedicines(LocalDate.now());
    }
}