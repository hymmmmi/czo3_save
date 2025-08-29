package org.mbc.czo.function.boardAdmin.dto;

import lombok.*;

import java.util.List;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageAdminResponseDTO<E> {

    private int page;   // 현재 페이지,
    private int size;   // 페이지당 게시물 수
    private int total;  //  총 게시물

    private int start;  // 시작 페이지
    private int end;  // 끝 페이지

    private boolean prev;  // 이전 페이지 존재 여부
    private boolean next;  // 다음 페이지 존재 여부

    private List<E> dtoList;

    private PageAdminRequestDTO pageAdminRequestDTO;

    @Builder(builderMethodName = "withAll")
    public PageAdminResponseDTO(PageAdminRequestDTO pageAdminRequestDTO, List<E> dtoList, int total){

        if (total <= 0){
            return;
        }
        this.page = pageAdminRequestDTO.getPage();
        this.size = pageAdminRequestDTO.getSize();

        this.total = total;
        this.dtoList = dtoList;

        int currentPage = Math.max(this.page, 1);
        this.end = (int)(Math.ceil(this.page / 10.0)) * 10;  // 화면에서 마지막 번호
        this.start = this.end - 9; // 화면에서의 시작 번호
        if (this.start < 1) this.start = 1; // start가 1보다 작으면 1로 고정


        int last = (int)Math.ceil(total / (double)size);
        if(last < 1) last = 1;
        this.start = Math.max(this.end - 9, 1);// 데이터 계수를 계산한 마지막 페이지

        this.end = Math.min(end, last);  // 존재하지 않는 페이지는 안 보여 줌
        this.prev = this.start > 1;  // 이전 페이지 보여 줄지 여부
        this.next = this.end < last;
    }

    public void makePageList() {
        int tempEnd = (int)(Math.ceil(page / 10.0)) * 10; // 10 단위로 끝페이지
        this.start = tempEnd - 9;
        this.prev = this.start > 1;

        int last = (int)(Math.ceil((total * 1.0) / size));
        this.end = Math.min(last, tempEnd);
        this.next = this.end < last;
    }
}
