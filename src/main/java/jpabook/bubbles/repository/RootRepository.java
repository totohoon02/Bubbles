package jpabook.bubbles.repository;

import jpabook.bubbles.entity.Root;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RootRepository extends JpaRepository<Root, Long> {
    Optional<Root> findByRootId(String rootId);
}
