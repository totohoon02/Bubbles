package jpabook.bubbles.repository;

import jpabook.bubbles.entity.Leaf;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeafRepository extends JpaRepository<Leaf, Long> {
}
