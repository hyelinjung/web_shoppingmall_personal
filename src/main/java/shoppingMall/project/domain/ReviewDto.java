package shoppingMall.project.domain;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

//리뷰 view dto
@Data
@NoArgsConstructor
public class ReviewDto {
    private Long id;
    private String imgUrl;
    private String itemNm;
    private int attr_id; //상품 옵션 pk
    private String text;
    private int star;
    private int price;
    private String name;
    private String color;
    private String size;


    public ReviewDto(Long itemId, String imgUrl, String itemNm,int price,String color,String size) {
        this.id = itemId;
        this.imgUrl = imgUrl;
        this.itemNm = itemNm;
        this.price=price;
        this.size= size;
        this.color = color;
    }

    //서버 -> 뷰
    public ReviewDto(Long id, String imgUrl, String text, int star, String name,String color,String size) {
        this.id = id;
        this.imgUrl = imgUrl;
        this.text = text;
        this.star = star;
        this.name = name;
        this.color = color;
        this.size= size;
    }
}
