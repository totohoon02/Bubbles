package jpabook.bubbles.service;

import jakarta.persistence.EntityNotFoundException;
import jpabook.bubbles.entity.Root;
import jpabook.bubbles.entity.Stem;
import jpabook.bubbles.entity.dto.StemCreateDTO;
import jpabook.bubbles.repository.RootRepository;
import jpabook.bubbles.repository.StemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StemService {

    private final RootRepository rootRepository;
    private final StemRepository stemRepository;

    public Long createStem(StemCreateDTO stemCreateDTO) {
        String rootId = stemCreateDTO.getRootId();
        Optional<Root> optionalRoot = rootRepository.findByRootId(rootId);

        if (optionalRoot.isEmpty()) {
            throw new EntityNotFoundException("Root not found");
        }
        Root root = optionalRoot.get();

        Stem stem = Stem.builder()
                .stemId(UUID.randomUUID().toString())
                .stemName(stemCreateDTO.getStemName())
                .root(root)
                .build();

        root.addChild(stem);

        stemRepository.save(stem);
        return stem.getId();
    }
}
