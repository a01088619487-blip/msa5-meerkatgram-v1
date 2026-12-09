package com.meerkatgram.v1.domain.post.mapper;

import com.meerkatgram.v1.domain.post.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper // 추상메소드만 만들어주면됨 내부?외부?
public interface PostMapper {
    // 삭제 되지 않은 게시글 목록 조회
    List<Post> pagination(@Param("offset") int offset, @Param("limit") int limit);
    // 파라미터 앞에 offset,limit 인식 시킬것다 이건 나중에 쿼리문으로 만들어서 사용할수있게 할예쩡
    //#{offset} 이라 만들면서 연결 시킬 예정 ->그럼 현재는 값이 지정되어잇는게 아닌건가?
}

