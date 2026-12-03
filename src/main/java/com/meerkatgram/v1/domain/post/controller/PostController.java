package com.meerkatgram.v1.domain.post.controller;

import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.respones.PostPaginationResponseDTO;
import com.meerkatgram.v1.domain.post.service.PostService;
import com.meerkatgram.v1.global.response.GlobalResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor // PostService 를 사용하기위해 추가
@RequestMapping("/api/posts")
// Get/api/post 목록 조회가 된다
// Get/api/posts/:id PK의 상세조회가 됨
//post/api/ posts
// put/api/posts/:id 수정
// 리소느는 중복되는게 많다 목록조회냐 상세조회냐 작성이냐 수정이냐에 따라 api의 접근방법을 설정하는거다


public class PostController {
// PostService 를 사용하기위해 추가
    private final PostService postService;

    @GetMapping()
    public ResponseEntity<GlobalResponseDTO<PostPaginationResponseDTO>>  index( // public String index를 변경함
          // public String index( // 파라미터를 불러온다
          // 일상적으로 사용하는 index :목차라는 뜻도 잇고 여러개를 나열하다 라는 의미도 있음
           @Valid PostIndexRequestDTO postIndexRequestDTO
    ){
        PostPaginationResponseDTO result =postService.getPagination(postIndexRequestDTO);

        // return  postService.getPagination(postIndexRequestDTO); // 반환하는 테스트
            return ResponseEntity
                .status(HttpStatus.OK)
                .body(GlobalResponseDTO.success(result));
    }
}
