package jpabook.bubbles.service;

import jakarta.persistence.EntityNotFoundException;
import jpabook.bubbles.entity.Leaf;
import jpabook.bubbles.entity.Stem;
import jpabook.bubbles.entity.dto.LeafCreateDto;
import jpabook.bubbles.repository.LeafRepository;
import jpabook.bubbles.repository.StemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LeafService {

    private final StemRepository stemRepository;
    private final LeafRepository leafRepository;

    public Long createLeaf(LeafCreateDto leafCreateDto) {
        String stemId = leafCreateDto.getStemId();
        Optional<Stem> optionalStem = stemRepository.findByStemId(stemId);

        if (optionalStem.isEmpty()) {
            throw new EntityNotFoundException("Stem not found");
        }
        Stem stem = optionalStem.get();

        Leaf leaf = Leaf.builder()
                .leafId(UUID.randomUUID().toString())
                .leafName(leafCreateDto.getLeafName())
                .stem(stem)
                .url(leafCreateDto.getUrl())
                .related(leafCreateDto.getRelated())
                .build();

        stem.addLeaf(leaf);

        leafRepository.save(leaf);
        return leaf.getId();
    }
}
