package shoppingMall.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import shoppingMall.project.domain.ItemAtrDTO;
import shoppingMall.project.entity.ItemAtr;

import java.util.List;

public interface ItemAtrRepository extends JpaRepository<ItemAtr,Long> {
    //상세 상품의 옵션가지고 오기
    @Query("SELECT new shoppingMall.project.domain.ItemAtrDTO(i.id,i.color_text,i.size,i.count) FROM ItemAtr i WHERE i.item.id = :id")
    List<ItemAtrDTO> getDetailItemAtr(@Param("id")Long id);
}
