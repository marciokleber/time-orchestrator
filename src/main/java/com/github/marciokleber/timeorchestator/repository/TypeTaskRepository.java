package com.github.marciokleber.timeorchestator.repository;

import com.github.marciokleber.timeorchestator.domain.TypeTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface TypeTaskRepository extends JpaRepository<TypeTask, UUID> {
}
