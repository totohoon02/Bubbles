package jpabook.bubbles.entity.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class LeafCreateDto {
    private String stemId;
    private String leafName;
    private String url;
    private List<String> related;
}
