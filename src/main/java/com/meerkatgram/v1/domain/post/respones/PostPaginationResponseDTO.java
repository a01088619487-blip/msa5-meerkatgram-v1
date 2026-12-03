package com.meerkatgram.v1.domain.post.respones;

import com.meerkatgram.v1.domain.post.entity.Post;

import java.util.List;

public record PostPaginationResponseDTO(
     List<Post> posts,
     int page,
     boolean hasNext
) {
    //정적 팩토리 메소드

}
