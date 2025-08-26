package shoppingMall.project.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LikesDto {
    private Long LikedId;
    private String itemNm;
    private String imgUrl;
    private int price;
    private LocalDateTime date;

    public LikesDto(Long id, String itemNm, String imgUrl,int price,LocalDateTime date) {
        this.LikedId = id;
        this.itemNm = itemNm;
        this.imgUrl = imgUrl;
        this.price = price;
        this.date = date;
    }
}
