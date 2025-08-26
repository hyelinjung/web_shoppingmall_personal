package shoppingMall.project.domain;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.util.List;

//상품페이지에서 주문 시
@Data
public class OrderDto {

    private Long itemId;
    private int count;
    private List<OrderDto> opt_list; //주문시 어떤 옵션을 몇개 주문했는지 받아오기 위해(itemId는 옵션pk,count는 갯수)
}
