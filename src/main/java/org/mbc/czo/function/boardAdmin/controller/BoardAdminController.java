package org.mbc.czo.function.boardAdmin.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.mbc.czo.function.boardAdmin.domain.BoardAdmin;
import org.mbc.czo.function.boardAdmin.dto.BoardAdminDTO;
import org.mbc.czo.function.boardAdmin.dto.PageAdminRequestDTO;
import org.mbc.czo.function.boardAdmin.dto.PageAdminResponseDTO;
import org.mbc.czo.function.boardAdmin.repository.BoardAdminRepository;
import org.mbc.czo.function.boardAdmin.service.BoardAdminService;
import org.mbc.czo.function.product.domain.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/board")
@Log4j2
@RequiredArgsConstructor
public class BoardAdminController {


    private final BoardAdminService boardAdminService;
    private final BoardAdminRepository boardAdminRepository;


    @GetMapping("/list")
    public void list(PageAdminRequestDTO pageAdminRequestDTO, Model model, Pageable pageable) {
        PageAdminResponseDTO<BoardAdminDTO> responseDTO = boardAdminService.list(pageAdminRequestDTO);
        log.info(responseDTO);
        Page<BoardAdmin> result = boardAdminRepository.findAllOrderByNotice(pageable);
        model.addAttribute("responseDTO", responseDTO);
        model.addAttribute("dtoList", responseDTO.getDtoList());

    }

/*  // 페이지 음수 방지
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {

        if (page < 0) page = 0; // 음수 페이지 방어

        PageRequest pageRequest = PageRequest.of(page, size);
        Page<BoardAdmin> items = boardAdminRepository.findAll(pageRequest);

        model.addAttribute("items", items);
        return "main";
    }*/



        @GetMapping("/register")
        public String registerGet(Model model) {
            model.addAttribute("dto", new BoardAdminDTO());
            return "board/register";
    }

    @PostMapping("/register")
    public String registerPost(@Valid BoardAdminDTO boardAdminDTO, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        log.info("보드 포스트 레지스터................");
        if (bindingResult.hasErrors()){
            log.info("하스 에러......");
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/board/register";
        }
        log.info(boardAdminDTO);
        Long bno = boardAdminService.register(boardAdminDTO);
        redirectAttributes.addFlashAttribute("result", bno);
        return "redirect:/board/list";
    }

    @GetMapping("/read")
    public String read(@RequestParam(required=false) Long bno,
                       PageAdminRequestDTO pageAdminRequestDTO,
                       Model model) {
        if(bno == null) {
            // bno가 없으면 목록 페이지로 리다이렉트하거나 기본 처리
            return "redirect:/board/list";
        }

        BoardAdminDTO boardAdminDTO = boardAdminService.readOne(bno);
        model.addAttribute("dto", boardAdminDTO);
        model.addAttribute("PageAdminRequestDTO", pageAdminRequestDTO);

        return "board/read";
    }


    @GetMapping("/modify")
    public String modifyForm(@RequestParam("bno") Long bno, Model model) {
        BoardAdminDTO dto = boardAdminService.get(bno);
        model.addAttribute("dto", dto);
        return "board/modify"; // modify.html
    }

    @PostMapping("/modify")
    public String modify(PageAdminRequestDTO pageAdminRequestDTO, @Valid BoardAdminDTO boardAdminDTO,
                         BindingResult bindingResult, RedirectAttributes redirectAttributes){
        log.info("보드 수정 포스트....." + boardAdminDTO);
        if(bindingResult.hasErrors()){
            log.info("에러,,");
            String link = pageAdminRequestDTO.getLink();
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            redirectAttributes.addFlashAttribute("bno", boardAdminDTO.getBno());
            return "redirect:/board/modify?"+link;
        }
        boardAdminService.modify(boardAdminDTO);
        redirectAttributes.addFlashAttribute("result", "modified");
        redirectAttributes.addFlashAttribute("bno", boardAdminDTO.getBno());
        return "redirect:/board/read?bno=" + boardAdminDTO.getBno();
    }

    @PostMapping("/remove")
    public String remove(Long bno, RedirectAttributes redirectAttributes){
        log.info("지운다 포스트.." + bno);
        boardAdminService.remove(bno);
        redirectAttributes.addFlashAttribute("result", "removed");
        return "redirect:/board/list";
    }

    @GetMapping("/read/{bno}")
    public String read(@PathVariable Long bno, Model model, PageAdminRequestDTO pageAdminRequestDTO) {
        BoardAdmin dto = boardAdminService.getBoard(bno);
        model.addAttribute("dto", dto);
        model.addAttribute("pageAdminRequestDTO", pageAdminRequestDTO);
        return "board/read";  // Thymeleaf 템플릿
    }




}
