package shoppingMall.project.domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.modelmapper.ModelMapper;
import shoppingMall.project.constant.SellStatus;
import shoppingMall.project.entity.Item;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ItemDto {
    private Long id;
    @NotBlank(message = "필수 입력값")
    private String itemNm;
    private Integer stock =0;
    @NotBlank(message = "상세명은 필수 입력값")
    private String itemDtl;
    @NotNull(message = "가격은 필수 입력값")
    private Integer price;
    @NotNull(message = "상품 상태는 필수로 지정해야합니다")
    private SellStatus sellStatus;
    @NotBlank(message = "하위 카테고리는 필수입니다")
    private String largeItemType; //O,T,P,D,ACT
    private String subItemType; //
    //private List<ItemImgDto> itemImgDtoList = new ArrayList<>();
    private List<ItemImgDto> itemImgDtoList = new ArrayList<>(5);
    private Long[] imgId; //이미지 수정 시
    @NotBlank(message = "상위 카테고리는 필수입니다")
    private String sex;
    private double discount;
    private int discountedPrice;
    private String discount_yn;
    private boolean liked;  // 좋아요 상태를 저장할 필드 추가
    //상품 옵션-컬러,사이즈,수량 - 250513추가(상품등록할 때 서버에 바인딩되는 부분)
    private List<ItemAtrDTO> atrDTOS;
    //상품 옵션 전부 가지고 오기 -추가 (상품상세보기에서 map으로 key:색상 value:사이즈,수량 으로 템플릿으로 보낼때 사용)
    private Map<String,List<ItemAtrDTO>> atrDTOMap;

}
