package jpabook.bubbles.service;

import jpabook.bubbles.entity.dto.LeafCreateDto;
import jpabook.bubbles.entity.dto.RootCreateDTO;
import jpabook.bubbles.entity.dto.RootGetDto;
import jpabook.bubbles.entity.dto.StemCreateDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BubbleService {

    private final RootService rootService;
    private final StemService stemService;
    private final LeafService leafService;

    public Long createRoot(RootCreateDTO rootCreateDTO) {
        return rootService.createRoot(rootCreateDTO);
    }

    public Long createStem(StemCreateDTO stemCreateDTO) {
        return stemService.createStem(stemCreateDTO);
    }

    public Long createLeaf(LeafCreateDto leafCreateDto) {
        return leafService.createLeaf(leafCreateDto);
    }

    public List<RootGetDto> getRoots(String userId) {
        return rootService.getRoots(userId);
    }
}
