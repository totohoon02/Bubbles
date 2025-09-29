package jpabook.bubbles.repository;

import jpabook.bubbles.entity.Stem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StemRepository extends JpaRepository<Stem, Long> {
    Optional<Stem> findByStemId(String stemId);
}
