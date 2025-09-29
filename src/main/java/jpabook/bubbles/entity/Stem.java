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
public class Stem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String stemId;
    private String stemName;

    @ManyToOne
    @JoinColumn(name = "ROOT_ID")
    private Root root;
    @OneToMany(mappedBy = "stem") // Leaf의 stem 필드 참조
    private List<Leaf> children = new ArrayList<>();

    public void addLeaf(Leaf leaf) {
        this.children.add(leaf);
        leaf.setStem(this);
    }

    public void removeLeaf(Leaf leaf) {
        this.children.remove(leaf);
        leaf.setStem(null);
    }
}
