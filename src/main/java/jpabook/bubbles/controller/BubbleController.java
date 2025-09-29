package jpabook.bubbles.controller;

import jpabook.bubbles.entity.dto.LeafCreateDto;
import jpabook.bubbles.entity.dto.RootCreateDTO;
import jpabook.bubbles.entity.dto.StemCreateDTO;
import jpabook.bubbles.service.BubbleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bubble")
@RequiredArgsConstructor
public class BubbleController {

    private final BubbleService bubbleService;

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

}
