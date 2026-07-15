package com.lucasmoraes.carepawsapi.repository;

import com.lucasmoraes.carepawsapi.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ServiceRepository extends JpaRepository<Service, UUID> {
}
