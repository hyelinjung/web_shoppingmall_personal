package shoppingMall.project.domain;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

//상품 옵션 데이터 클래스
@Data
@NoArgsConstructor
public class ItemAtrDTO {
    private String color;
    private String color_text;
    private String size;
    private int stock_count;
    private int atr_id;

   //화면 - 색상만
    public ItemAtrDTO(String color, String color_text, String size, int stock_count) {
        this.color = color;
        this.color_text = color_text;
        this.size = size;
        this.stock_count = stock_count;
    }

    //컬러 text(디테일) 또는 컬러팔렛트
    public ItemAtrDTO(int atr_id,String color_text, String size, int stock_count) {
        this.atr_id = atr_id;
        this.color_text = color_text;
        this.size = size;
        this.stock_count = stock_count;
    }
}
