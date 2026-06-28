package com.example.medicinereminder.service;

import com.example.medicinereminder.model.Medicine;
import com.example.medicinereminder.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicineService {

    @Autowired
    private MedicineRepository repository;

    public Medicine saveMedicine(Medicine medicine) {
        return repository.save(medicine);
    }

    public List<Medicine> getAllMedicines() {
        return repository.findAll();
    }

    public void deleteMedicine(Long id) {
        repository.deleteById(id);
    }
}