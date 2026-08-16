package com.agentum.coding.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CodingRunRepository extends JpaRepository<CodingRunRecord, UUID> {
}
