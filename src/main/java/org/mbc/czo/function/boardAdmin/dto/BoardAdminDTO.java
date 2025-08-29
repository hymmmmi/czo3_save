package org.mbc.czo.function.boardAdmin.dto;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.mbc.czo.function.boardAdmin.domain.BoardAdmin;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
public class BoardAdminDTO {

    private Long bno;

    @NotEmpty
    @Size(min = 3, max =100)
    private String title;

    @NotEmpty
    private String content;

    @NotEmpty
    private String writer;

    private LocalDateTime regDate;

    private LocalDateTime modDate;

    private List<String> fileNames;

    private int viewCount;

    private boolean notice;  // 공지 (공지는 블론 걸어서 하기)

    }


