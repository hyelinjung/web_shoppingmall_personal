package shoppingMall.project.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "item_atr")
@NoArgsConstructor
@Getter
public class ItemAtr {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "itematr_id")
    private int id;
    private String color;
    private String color_text;
    private String size;
    private int count;
    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;

    public ItemAtr(String color, String color_text, String size, int count, Item item) {
        this.color = color;
        this.color_text = color_text;
        this.size = size;
        this.count = count;
        this.item = item;
    }

    //구매하거나 장바구니에 담으면 수량변경
    public void minusStock(int count){
        this.count -= count;
    }
    public void plusStock(int count){
        this.count += count;
    }
}
