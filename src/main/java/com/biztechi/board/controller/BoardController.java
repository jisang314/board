package com.biztechi.board.controller;

import com.biztechi.board.dto.BoardDTO;
import com.biztechi.board.dto.BoardResponse;
import com.biztechi.board.service.BoardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/board")
public class BoardController {

    private final BoardService boardService;

    public BoardController(BoardService boardService) {
        this.boardService = boardService;
    }

    // 게시글 목록 조회
    @GetMapping
    public BoardResponse boardList(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        int offset = page * size;
        int limit = size;
        List<BoardDTO> boardList = boardService.boardList(offset, limit);
        int totalCount = boardService.totalCount();
        return new BoardResponse(boardList, totalCount);
    }

    // 게시글 단건 조회
    @GetMapping("/{id}")
    public BoardDTO selectBoard(@PathVariable Long id) {
        return boardService.selectBoard(id);
    }

    // 게시글 생성
    @PostMapping
    public void insertBoard(@RequestBody BoardDTO boardDTO) {
        boardService.insertBoard(boardDTO);
    }

    // 게시글 수정
    @PutMapping("/{id}")
    public void updateBoard(@RequestBody BoardDTO boardDTO) {
        boardService.updateBoard(boardDTO);
    }

    // 게시글 삭제
    @DeleteMapping("/{id}")
    public void deleteBoard(@PathVariable Long id) {
        boardService.deleteBoard(id);
    }

}
