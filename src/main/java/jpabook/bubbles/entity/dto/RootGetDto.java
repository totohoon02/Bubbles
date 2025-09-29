package jpabook.bubbles.entity.dto;

import jpabook.bubbles.entity.Stem;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
public class RootGetDto {
    private String rootId;
    private String rootName;
    private String userName;
    private List<Stem> children;
}
