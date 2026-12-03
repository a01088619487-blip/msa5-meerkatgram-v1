package com.meerkatgram.v1.domain.post.service;

import com.meerkatgram.v1.domain.post.entity.Post;
import com.meerkatgram.v1.domain.post.mapper.PostMapper;
import com.meerkatgram.v1.domain.post.request.PostIndexRequestDTO;
import com.meerkatgram.v1.domain.post.respones.PostPaginationResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostMapper postMapper;
    // PostMapper.xml 호출?
    //public PostService(PostMapper postMapper){
        //(PostMapper postMapper)를 DI 라고 불림
    //    this.postMapper = postMapper;
    //} //초기화 하는 방식으로 가져온다
    // new post();  자동으로 주입할수잇도록 함! 자바한테 빈등록을 해서 니가 알아서 등록해줘!
    // 그걸 자바가 전달받아서 만들어주고 해당객체를 프라이빗 파이널 필드에 저장해서 사용함.
    //@RequiredArgsConstructor 사용으로 인해서 위에잇는 public PostService부터
    // 주석 처리를 함 private final PostMapper postMapper; 이것만 사용

    //public String getPagination(PostIndexRequestDTO postIndexRequestDTO
    public PostPaginationResponseDTO getPagination(PostIndexRequestDTO postIndexRequestDTO // return postPaginationResponseDTO;을 사용하기위해 바꿈
    ){  //page가 `0`일 경우 1page 반환
        //int offset = postIndexRequestDTO.page() * postIndexRequestDTO.limit();

        //이 위에껄 가독성을 높이기위해
        int page = postIndexRequestDTO.page();
        int limit = postIndexRequestDTO.limit();
        int offset = page * limit;


        // List<Post> pagination = postMapper.pagination(offset,limit);
        //postMapper.pagination(offset,limit)에 결과를 변수에 담아서 사용할꺼임 그걸  앞에서 List<Post> pagination =  적으면 됨
        //pagination 는 결과 엔티티결과를 담기위한 객체?값이름?

        // 다음페이지 여부 확인을 위해 'limit + 1' 해서 조회하는 방법
        // 밑에 방식은 효율성이 떨어짐
        //int nextOffset = (page + 1 ) * limit;
        //List<Post> nextPagination = postMapper.pagination(offset,limit);
        //밑에 가 그걸 효율성이 높여주는 방식
        //조회 결과의 갯수가 'limit' 보다 클경우, 다음 페이지 정보가 있다.
        List<Post> pagination = postMapper.pagination(offset,limit +1 );
        boolean hasNext = pagination.size() > limit;

        PostPaginationResponseDTO postPaginationResponseDTO =
            new PostPaginationResponseDTO(pagination,page,hasNext);

        // return String.format("서비스:%d", page);
        // return postPaginationResponseDTO; // 이렇게 하면 리턴 값이 안맞음 왜냐 우리가 스트링을 햇기 때문임!
            return postPaginationResponseDTO;// public PostPaginationResponseDTO 로변경함
    }
}

