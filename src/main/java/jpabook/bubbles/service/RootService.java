package jpabook.bubbles.service;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jpabook.bubbles.entity.Root;
import jpabook.bubbles.entity.dto.RootCreateDTO;
import jpabook.bubbles.entity.dto.RootGetDto;
import jpabook.bubbles.repository.RootRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RootService {

    private final RootRepository rootRepository;

    public Long createRoot(@RequestBody RootCreateDTO rootCreateDTO) {
        Root root = rootCreateDTO.toEntity();
        rootRepository.save(root);
        return root.getId();
    }

    public List<RootGetDto> getRoots(String userId) {
        List<Root> roots = rootRepository.findByUserName(userId);
        List<RootGetDto> rootGetDtos = new ArrayList<>();

        for (Root root : roots) {
            rootGetDtos.add(root.toGetDto());
        }
        return rootGetDtos;
    }
}
