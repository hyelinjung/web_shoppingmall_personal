package shoppingMall.project.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import shoppingMall.project.domain.ReviewDto;
import shoppingMall.project.entity.Review;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review,Long> {

    @Query("select new shoppingMall.project.domain.ReviewDto(r.id, ri.imgUrl, r.context, r.star, r.user.username, ia.color_text, ia.size) "+
            "from Review r left join RevImg ri on r.id = ri.review.id "+
            "left join ItemAtr ia on r.itemAtr = ia.id "+
            "where r.item.id = :id "+
            "order by r.regDateTime desc")
    List<ReviewDto> findReview(@Param("id") Long id, Pageable page);

    @Query("select count(*) from Review q " +
            "where q.item.id = :id")
    Long findReviewCount(@Param("id") Long id);
}
