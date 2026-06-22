package com.kairev0.loft.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RentalRepository extends JpaRepository<com.kairev0.loft.model.Rental, Long> {
    List<com.kairev0.loft.model.Rental> findByIsReturnedFalse();
}