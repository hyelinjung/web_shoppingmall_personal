package shoppingMall.project.util;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PageUtil {
    private int pageBar; //페이징바
    private int dataCount;  //해당 페이지에 가져올 데이터 개수
    private int totalCount;
    private int startBtn ;
    private int endBtn;
    private int limit;
    private int offset;
    private int current_page;
    private double maxPageBar;

    public PageUtil() {
        this.pageBar = 5;
        this.dataCount = 5;
        this.limit = dataCount;

    }

    //현제페이지에 대한 limit, offset 구하기
    public void getLimitOffset(){
        this.limit = dataCount;
        this.offset = (current_page-1)*dataCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
        getMax();
    }

    public void getMax() {
        maxPageBar = Math.ceil((double) totalCount /dataCount);
    }
    //현제 페이지에 대한 시작과 끝 번호 구하기
    public void makeStartEndBtn(){
        startBtn = 1+((current_page-1)/pageBar)*pageBar;
        endBtn = startBtn+(pageBar-1);
    }
}
