package com.group.libraryapp.controller.calculator;

import com.group.libraryapp.dto.calculator.request.CalculatorAddRequest;
import com.group.libraryapp.dto.calculator.request.CalculatorMultiplyRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController // RestController는 Class를 API의 진입 지점으로 만들어줌.
public class CalculatorController {

    @GetMapping("/add") // HTTP GET 메서드 => GET /add
    public int addTwoNumbers(CalculatorAddRequest request) {
        return request.getNum1()+request.getNum2();
    }

    @PostMapping("/multiply")  // POST /multiply
    public int MultiplyTwoNumbers(@RequestBody CalculatorMultiplyRequest request) {
        return request.getNum1()*request.getNum2();
    }
}
// 쿼리를 통해서 넘어온 데이터를 함수에 연결해줄 때는 @RequestParam 사용
// CalculatorAddRequest request  <<< 이 객체에 있는 값이 들어감
// Ctrl + W => 자동선택, Ctrl + Alt + O => 자동 import 정리
// RequestBody 어노테이션이 있어야 Body안에 담긴 JSON을 해당 객체로 전달 가능함