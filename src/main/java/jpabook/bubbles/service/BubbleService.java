package jpabook.bubbles.service;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.persistence.EntityNotFoundException;
import jpabook.bubbles.entity.Leaf;
import jpabook.bubbles.entity.Root;
import jpabook.bubbles.entity.Stem;
import jpabook.bubbles.entity.dto.LeafCreateDto;
import jpabook.bubbles.entity.dto.RootCreateDTO;
import jpabook.bubbles.entity.dto.StemCreateDTO;
import jpabook.bubbles.repository.LeafRepository;
import jpabook.bubbles.repository.RootRepository;
import jpabook.bubbles.repository.StemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class BubbleService {

    private final RootRepository rootRepository;
    private final StemRepository stemRepository;
    private final LeafRepository leafRepository;

    public Long createRoot(@RequestBody RootCreateDTO rootCreateDTO) {
        Root root = Root.builder()
                .rootId(UUID.randomUUID().toString())
                .rootName(rootCreateDTO.getRootName())
                .build();

        rootRepository.save(root);
        return root.getId();
    }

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
