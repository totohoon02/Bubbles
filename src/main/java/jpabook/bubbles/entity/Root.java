package jpabook.bubbles.entity;

import jakarta.persistence.*;
import lombok.*;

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
}
