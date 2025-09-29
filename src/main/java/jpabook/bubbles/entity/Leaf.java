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
public class Leaf {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String leafId; // 식별자
    private String leafName; // 표시되는 이름
    private String url;
    private List<String> related = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "STEM_ID") // STEM_ID라는 이름으로 조인 컬럼을 생성
    private Stem stem;
}
