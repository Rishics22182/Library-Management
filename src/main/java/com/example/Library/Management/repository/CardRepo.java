package com.example.Library.Management.repository;

import com.example.Library.Management.model.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepo extends JpaRepository<Card,Integer> {
}
