package com.group.libraryapp.dto.calculator.request;

public class CalculatorAddRequest {
    private final int num1;
    private final int num2;

    // Alt + Insert => 생성자
    // 생성자
    public CalculatorAddRequest(int num1, int num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    // Alt + Insert => Getter
    // Getter는 private와 같이 접근 불가능한 변수에 접근하여 Read하는 데 이용
    public int getNum1() {
        return num1;
    }

    public int getNum2() {
        return num2;
    }
}
