package org.mbc.czo.function.boardAdmin.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mbc.czo.function.boardAdmin.domain.BoardAdmin;
import org.mbc.czo.function.boardAdmin.dto.BoardAdminDTO;
import org.mbc.czo.function.boardAdmin.dto.PageAdminRequestDTO;
import org.mbc.czo.function.boardAdmin.dto.PageAdminResponseDTO;
import org.mbc.czo.function.boardAdmin.repository.BoardAdminRepository;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@Log4j2
@RequiredArgsConstructor
@Transactional
public class BoardAdminServiceImpl implements BoardAdminService {

    private final ModelMapper modelMapper;
    private final BoardAdminRepository boardAdminRepository;

    @Override
    public Long register(BoardAdminDTO boardAdminDTO) {
        BoardAdmin boardAdmin = modelMapper.map(boardAdminDTO, BoardAdmin.class);
        Long bno = boardAdminRepository.save(boardAdmin).getBno();

        return bno;
    }

    @Override
    public BoardAdminDTO readOne(Long bno) {
        BoardAdmin board = boardAdminRepository.findById(bno)
                .orElseThrow(() -> new RuntimeException("Not found"));

        // 조회수 증가
        board.increaseViewCount();  // 엔티티 메서드
        boardAdminRepository.save(board); // DB 반영

        return modelMapper.map(board, BoardAdminDTO.class);
    }


    @Override
    public BoardAdminDTO get(Long bno) {
        return boardAdminRepository.findById(bno)
                .map(entity -> BoardAdminDTO.builder()
                        .bno(entity.getBno())
                        .title(entity.getTitle())
                        .content(entity.getContent())
                        .writer(entity.getWriter())
                        .build()
                )
                .orElseThrow(() -> new IllegalArgumentException("해당 글이 없습니다 bno=" + bno));
    }



    // 글 수정(POST)
    @Override
    public void modify(BoardAdminDTO dto) {
        BoardAdmin entity = boardAdminRepository.findById(dto.getBno())
                .orElseThrow(() -> new IllegalArgumentException("해당 글이 없습니다 bno=" + dto.getBno()));
        entity.change(dto.getTitle(), dto.getContent());
        boardAdminRepository.save(entity); // JPA는 save로 update
    }



    @Override
    public void remove(Long bno) {
        boardAdminRepository.deleteById(bno);
    }


    @Override
    public PageAdminResponseDTO<BoardAdminDTO> list(PageAdminRequestDTO pageAdminRequestDTO) {
        String[] types = pageAdminRequestDTO.getTypes();
        String keyword = pageAdminRequestDTO.getKeyword();
        Pageable pageable = pageAdminRequestDTO.getPageable("bno");

        Page<BoardAdmin> result = boardAdminRepository.searchAll1(types, keyword, pageable);
        /*return null;*/

        List<BoardAdminDTO> dtoList = result.getContent().stream()
                .map(boardAdmin -> {
                    BoardAdminDTO dto = modelMapper.map(boardAdmin, BoardAdminDTO.class);
                    dto.setViewCount(boardAdmin.getViewCount()); // 조회수 추가
                    return dto;
                })
                .collect(Collectors.toList());

        PageAdminResponseDTO<BoardAdminDTO> responseDTO = PageAdminResponseDTO.<BoardAdminDTO>withAll()
                .pageAdminRequestDTO(pageAdminRequestDTO)
                .dtoList(dtoList)
                .total((int) result.getTotalElements())
                .build();

        responseDTO.makePageList(); // 페이지 계산

        return responseDTO;
    }

    @Override
    public BoardAdmin getBoard(Long bno) {
        // 조회수 증가
        boardAdminRepository.increaseViewCount(bno);

        // DB 반영 후 엔티티 다시 조회
        return boardAdminRepository.findById(bno)
                .orElseThrow(() -> new RuntimeException("게시글이 없습니다."));
    }

  /*  @Override
    public void save(String title, String content) {

    }*/


}





