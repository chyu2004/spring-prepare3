package com.example.springprepare;

import org.apache.catalina.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.net.UnknownServiceException;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    @DisplayName("더하기 테스트")
    void test1() {
        Calculator calulator = new Calculator();  // 계산기 인스턴스(=객체) 생성
        Double result = calulator.operate(8, "+", 2);  // = 10

        System.out.println("result = " + result);

        Assertions.assertEquals(10, result);
    }

    @Test
    @DisplayName("나누기 테스트")
    void test2() {
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "/", 2);

        System.out.println("result = " + result);
        Assertions.assertEquals(4, result);
    }

    @Test
    @DisplayName("나누기(0) 테스트")
    void test21() {
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "/", 0);

        System.out.println("result = " + result);
        Assertions.assertEquals(null, result);
    }

    @Test
    @DisplayName("곱셈 테스트")
    void test3() {
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "*", 2);

        System.out.println("result = " + result);
        Assertions.assertEquals(16, result);
    }

    @Test
    @DisplayName("빼기 테스트")
    void test4() {
        Calculator calculator = new Calculator();
        Double result = calculator.operate(8, "-", 2);

        System.out.println("result = " + result);
        Assertions.assertEquals(6, result);
    }

    @Test
    void invalidOperator_throwsException() {
        Calculator calculator = new Calculator();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            calculator.operate(1, "%", 2);  // 정의되지 않은 연산자
        });
    }
}