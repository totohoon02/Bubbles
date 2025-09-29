package jpabook.bubbles.controller;

import jpabook.bubbles.entity.dto.LeafCreateDto;
import jpabook.bubbles.entity.dto.RootCreateDTO;
import jpabook.bubbles.entity.dto.RootGetDto;
import jpabook.bubbles.entity.dto.StemCreateDTO;
import jpabook.bubbles.service.BubbleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bubble")
@RequiredArgsConstructor
public class BubbleController {

    private final BubbleService bubbleService;

    // CREATE
    @PostMapping("/root")
    public Long addRoot(@RequestBody RootCreateDTO rootCreateDTO) {
        return bubbleService.createRoot(rootCreateDTO);
    }

    @PostMapping("/stem")
    public Long addStem(@RequestBody StemCreateDTO stemCreateDTO) {
        return bubbleService.createStem(stemCreateDTO);
    }

    @PostMapping("/leaf")
    public Long addLeaf(@RequestBody LeafCreateDto leafCreateDto) {
        return bubbleService.createLeaf(leafCreateDto);
    }
    
    // READ
    @GetMapping("/root")
    public List<RootGetDto> getRoots(){
        // User 테넌시를 바탕으로 루트 목록 반환
        String userId = "string";
        return bubbleService.getRoots(userId);
    }
}
