package jpabook.bubbles.entity.dto;

import jpabook.bubbles.entity.Root;
import lombok.Getter;

import java.util.UUID;

@Getter
public class RootCreateDTO {
    private String rootName;
    private String userName;

    public Root toEntity() {
        return Root.builder()
                .rootId(UUID.randomUUID().toString())
                .rootName(rootName)
                .userName(userName)
                .build();
    }
}
