package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    public String getPagination(PostIndexRequestDTO postIndexRequestDTO
    ){  //page가 `0`일 경우 1page 반환
        //int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();

        //이 위에껄 가독성을 높이기위해
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();
        int offset = page * limit;

        return String.format("서비스:%d",postIndexRequestDTO.page());
    }
}
