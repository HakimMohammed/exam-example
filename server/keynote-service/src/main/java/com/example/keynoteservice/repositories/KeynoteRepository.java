package com.example.keynoteservice.repositories;

import com.example.keynoteservice.entities.Keynote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.security.Key;

@Repository
public interface KeynoteRepository extends JpaRepository<Keynote, String> {
}
