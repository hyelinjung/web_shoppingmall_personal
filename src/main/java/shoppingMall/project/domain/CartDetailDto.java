package shoppingMall.project.domain;

import lombok.Data;
import lombok.NoArgsConstructor;

//장바구니 상품 리스트 가져오는 DTO
@NoArgsConstructor
@Data
public class CartDetailDto {
    private Long cartItemId;
    private String itemNm;
    private String itemDtl;
    private int price;
    private int count;
    private String imgUrl;

    public CartDetailDto(Long cartItemId, String itemNm, String itemDtl, int price, int count, String imgUrl) {
        this.cartItemId = cartItemId;
        this.itemNm = itemNm;
        this.itemDtl = itemDtl;
        this.price = price;
        this.count = count;
        this.imgUrl = imgUrl;
    }
}
