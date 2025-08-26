package shoppingMall.project.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "review")
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="review_id")
    private Long id;
    @ManyToOne()
    @JoinColumn(name = "item_id")
    private Item item;
    @ManyToOne()
    @JoinColumn(name = "member_id")
    private User user;
    @Column(name ="itematr_id")
    private int itemAtr;

    @Column(nullable = false)
    private String context; //내용
    private LocalDateTime regDateTime;
    @Column(nullable = false)
    private int star; //별점
    @Builder
    public Review(Item item,User user,int atr,String context,int star){
        this.item=item;
        this.user=user;
        this.itemAtr = atr;
        this.star=star;
        this.context =context;
        this.regDateTime = LocalDateTime.now();
    }
}
