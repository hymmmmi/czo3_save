package org.mbc.czo.repository;

import lombok.extern.log4j.Log4j2;
import org.junit.jupiter.api.Test;
import org.mbc.czo.function.boarduser.domain.Board;
import org.mbc.czo.function.boarduser.dto.ReplyCountDTO;
import org.mbc.czo.function.boarduser.repository.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;

@SpringBootTest
@Log4j2
public class BoardRepositoryTest {

    @Autowired
    private BoardRepository boardRepository;

    @Test
    public void tesInsert() {  // 테이블 내용 만들기
        IntStream.rangeClosed(1, 100).forEach(i -> {
            Board board = Board.builder()
                    .title("제목: " + i)
                    .content("내용: " + i)
                    .writer("작성자: " + i)
                    .build();

            Board result = boardRepository.save(board);
            log.info("번호: " + result.getBno());
        });
    }

    @Test
    public void testSelect() {  // 테이블 보기
        long bno = 100L;
        Optional<Board> result = boardRepository.findById(bno);
        Board board = result.orElseThrow();

        log.info(board);
    }

    public void testUpdate() {  // 테이블 수정
        long bno = 100L;
        Optional<Board> result = boardRepository.findById(bno);
        Board board = result.orElseThrow();

        board.change("update 제목..100","update 내용..100");
        boardRepository.save(board);
    }

    @Test
    public void testDelete() {  // 테이블 전체 삭제
        Long id = 1L;

        boardRepository.deleteAll();
    }

    @Test
    public void testPaging(){
        Pageable pageable = PageRequest.of(0, 10, Sort.by("bno").descending());
        Page<Board> result = boardRepository.findAll(pageable);

        log.info("총합 내용: " + result.getTotalElements());
        log.info("총합 페이지 수: " + result.getTotalPages());
        log.info("페이지 번호: " + result.getNumber());
        log.info("페이지 크기: " + result.getSize());

        List<Board> todoList = result.getContent();

        todoList.forEach(board -> log.info(board));
    }

    @Test
    public void testSearch1(){
        Pageable pageable = PageRequest.of(1, 10, Sort.by("bno").descending());
        boardRepository.search(pageable);
    }

    @Test
    public void testSearchAll(){  // 전체 검색
        String[] types = {"t", "c", "w"};
        String keyword = "1";
        Pageable pageable = PageRequest.of(0,10, Sort.by("bno").descending());
        Page<Board> result = boardRepository.searchAll(types, keyword, pageable);
    }

    @Test
    public void testSearchReplyCount(){

        String[] types= {"t","c","w"};  // 제목, 내용, 작성자
        String keyword = "1";           // 제목이나 내용이나 작성자에 1값을 찾는다.

        Pageable pageable = PageRequest.of(0,10, Sort.by("bno").descending());

        Page<ReplyCountDTO> result = boardRepository.searchWithReplyCount(types, keyword, pageable);

        log.info("전체 게시물 수 : " + result.getTotalElements());  // 20
        log.info("총 페이지 수 : " + result.getTotalPages());       // 2
        log.info("현재 페이지 번호 : " + result.getNumber());       // 0
        log.info("페이지당 데이터 개수 : " + result.getSize() );     // 10
        log.info("다음페이지 여부 : " + result.hasNext());          // true
        log.info("시작페이지 여부 : " + result.isFirst());         // true

        result.getContent().forEach(board -> log.info(board));
        // BoardListReplyCountDTO(bno=100, title=제목...100(수정테스트), writer=user0, regDate=2025-07-22T11:11:46.002548, replyCount=2)
    }

}
