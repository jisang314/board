package com.biztechi.board.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class BoardResponse {

    private List<BoardDTO> boardList;
    private int totalCount;

}
