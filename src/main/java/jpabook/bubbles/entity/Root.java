package jpabook.bubbles.entity;

import jakarta.persistence.*;
import jpabook.bubbles.entity.dto.RootGetDto;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.springframework.context.annotation.Description;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Root {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String rootId;
    private String rootName;

    // 사용자 연관관계
    private String userName;

    @OneToMany(mappedBy = "root")
    private List<Stem> children = new ArrayList<>();

    public void addChild(Stem child) {
        this.children.add(child);
        child.setRoot(this);
    }

    public void removeChild(Stem child) {
        this.children.remove(child);
        child.setRoot(null);
    }

    public RootGetDto toGetDto(){
        return RootGetDto.builder()
                .rootId(rootId)
                .rootName(rootName)
                .userName(userName)
                .children(children)
                .build();
    }
}
