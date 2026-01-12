package com.biztechi.board.dao;

import com.biztechi.board.dto.BoardDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface BoardDao {

    int totalCount();

    List<BoardDTO> boardList(@Param("offset") int offset, @Param("limit") int limit);

    BoardDTO selectBoard(@Param("id") Long id);

    void insertBoard(BoardDTO boardDTO);

    void updateBoard(BoardDTO boardDTO);

    void deleteBoard(Long id);

}
