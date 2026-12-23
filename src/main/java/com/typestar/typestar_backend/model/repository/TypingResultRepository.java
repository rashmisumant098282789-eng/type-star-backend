package com.typestar.typestar_backend.model.repository;
import com.typestar.typestar_backend.model.TypingResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TypingResultRepository
        extends JpaRepository<TypingResult, Long> {
}
