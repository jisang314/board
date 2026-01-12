package com.biztechi.board.service;

import com.biztechi.board.dao.BoardDao;
import com.biztechi.board.dto.BoardDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BoardService {

    private final BoardDao BoardDao;

    @Autowired
    public BoardService(BoardDao BoardDao) {
        this.BoardDao = BoardDao;
    }

    public int totalCount() {
        return BoardDao.totalCount();
    }

    public List<BoardDTO> boardList(int offset, int limit) {
        return BoardDao.boardList(offset, limit);
    }

    public BoardDTO selectBoard(Long id) {
        return BoardDao.selectBoard(id);
    }

    public void insertBoard(BoardDTO boardDTO) {
        BoardDao.insertBoard(boardDTO);
    }

    public void updateBoard(BoardDTO boardDTO) {
        BoardDao.updateBoard(boardDTO);
    }

    public void deleteBoard(Long id) {
        BoardDao.deleteBoard(id);
    }

}
