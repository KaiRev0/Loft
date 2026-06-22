package com.kairev0.loft.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameBoxRepository extends JpaRepository<com.kairev0.loft.model.GameBox, Long> {
    List<com.kairev0.loft.model.GameBox> findByIsRentedFalse();
}