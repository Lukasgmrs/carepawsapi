package com.lucasmoraes.carepawsapi.repository;

import com.lucasmoraes.carepawsapi.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PetRepository extends JpaRepository<Pet, UUID> {
}
