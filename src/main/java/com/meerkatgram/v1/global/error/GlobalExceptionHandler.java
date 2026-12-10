package com.meerkatgram.v1.global.error;

import com.meerkatgram.v1.global.error.constant.CustomErrorCode;
import com.meerkatgram.v1.global.error.custom.BusinessException;
import com.meerkatgram.v1.global.response.GlobalResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MultipartException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * Meerkatgram 커스텀 예외처리
     * @param  e BusinessException
     * @return  응답
     */

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<GlobalResponseDTO<Void>> handle(BusinessException e ){
        //서버의 문제 (5XX=is5xxServerError)는 운영 설정의 로그에 남겨야한다
        if (e.getCustomErrorCode().getHttpStatus().is5xxServerError()) {// true : getHttpStatus / false: is5xxServerError
            log.error(e.getMessage(), e);
        }else {
            log.debug(e.getMessage(),e);
        }// 왜 debug를 쓴이유 디버그이상이 잇을경우에 찍겟다 라는 말 어플리케이션.야물에 디버그가 잇음

        return ResponseEntity
            .status(e.getCustomErrorCode().getHttpStatus())
            .body(GlobalResponseDTO.error(e.getCustomErrorCode()));

    }


    // --------------------------------
    // 유효성 관련 핸들링
    // --------------------------------
    @ExceptionHandler({
        //유효성검사에 넘어올수있는 Exception

        MethodArgumentNotValidException.class,//@RequestBody에서  DTO객체 내에서 유효성 체크 예외가 발생했을 때 사용
        //DTO 안에서 유효성 체크하는데 예외가 발생할때 실행되는
        HandlerMethodValidationException.class,//@pathVariable,@RequestParam에서 선언한 제약조건들 위반했을때 사용
        //컨트롤러에 파라미터 체크햇던곳
        HttpMessageNotReadableException.class,//RequestBody가 없거나 JSON형식이 잘못되어있을 때 사용
        //리퀘스트 바디가 없는경우.
        MultipartException.class,// 형식이 잘못된 multipart 요청에서 사용
        org.apache.tomcat.util.http.InvalidParameterException.class,// 인코딩이 깨졋거나 or 파라미터의 개수 초과
        //InvalidParameterException 는 패키지경로까지 적은이유가 무엇?:  기본적으로 import에서 제외가 됨
        //동명의 InvalidParameterException 가있기 때문에 import를 주게되면
        // 다른 InvalidParameterException 사용할수가없기때문에 패키지명까지 직접 적어서 경로를 잡아주는게 좋다
        //.class를 붙이는 이유가 언어테이션은  우리가 객체에서 바로 보낼수 없기 때문이라고.. 같은형태인지 아닌지 알아야지 핸들러를 실행시킬수있다.
        // 이번엔 데이터타입만 보내는게 아니라서..객체의 리터널을 전달해주는건데 객체의 형태의 자체만 전달함(틀!) 인스턴스를 전달할수없기때문에,.,..??
        //아무튼 ExceptionHandler 를 쓸대 class을 써야한다는건가?>
        MethodArgumentTypeMismatchException.class // 컨트롤러 메소드의 파라미터에 전달된 값이 기대하는 타입으로 변환되지 못할 경우 (예: /api/posts/a -> Long id 에 문자 "a")
    })
    //하나로 뭉쳐서 할꺼라고함..? 이걸 아래에 ..?

    public ResponseEntity<GlobalResponseDTO<Void>> handle(Exception e){ // Exception e 상위 부모 객체로 받아와야한다고함
    //최상위 예외 객체인 Exception 불러올거임 MethodArgumentNotValidException이 아닌! 왱?
        log.debug(CustomErrorCode.INVALID_PARAMETER_ERROR.name(),e); // log칠때 모양이 빨간고추모양이 나와믐 뭐지뭐징 3번사진
        //CustomErrorCode 에  있는 E 21 번 짜리를 불러볼거임
        //여기에 있는 name 어디 메서드냐 반환 타입이 현재 string이다 그럼 몰 반환함 ?이넘 개체의 상수 'INVALID_PARAMETER_ERROR' 문자열로 !

        return ResponseEntity
            .status(CustomErrorCode.INVALID_PARAMETER_ERROR.getHttpStatus())
            // CustomErrorCode  E21에서 마우스를 올릴때   정보 '400Bad Request' 가 나오는걸 알수잇음
            .body(GlobalResponseDTO.error(CustomErrorCode.INVALID_PARAMETER_ERROR));//response.GlobalResponseDTO를 사용할거임
    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<GlobalResponseDTO<Void>> otherHandle(Exception e){
        log.error(e.getMessage(),e);

        return ResponseEntity
            .status(CustomErrorCode.SYSTEM_ERROR.getHttpStatus())
            .body(GlobalResponseDTO.error(CustomErrorCode.SYSTEM_ERROR));

    }
}
