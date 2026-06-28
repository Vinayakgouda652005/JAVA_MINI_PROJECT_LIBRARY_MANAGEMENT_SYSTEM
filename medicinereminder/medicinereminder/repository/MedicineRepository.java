package com.example.medicinereminder.repository;

import com.example.medicinereminder.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
}