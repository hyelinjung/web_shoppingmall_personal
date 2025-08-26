package shoppingMall.project.domain;

import jakarta.validation.constraints.Min;
import lombok.Data;

import java.util.List;


//해당상품 장바구니에 담는 dto
@Data
public class CartOrderDto {
    private Long itemId;
    private int count;
    private List<CartOrderDto> opt_list;
}
