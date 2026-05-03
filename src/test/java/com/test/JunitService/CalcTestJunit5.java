package com.test.JunitService;

import org.junit.jupiter.api.*;

import java.util.Date;

public class CalcTestJunit5 {

    @BeforeAll
    public static void init(){
        System.out.println("this is single time logic ");
    }

    @BeforeEach
    public void beforeEach(){
        System.out.println("Before");

    }

    @AfterEach
    public void afterEach(){
        System.out.println("After");
    }

    @Test
    @DisplayName("This is Addition")
    public void add(){
        System.out.println("1st test case");
        int result = Calc.add(12, 12);
        int expected=24;
        Assertions.assertEquals(expected,result,"Test failed");
    }

    @Test
    @Disabled
    public void sumAnynum(){
        System.out.println("2nd test case");
        int result = Calc.sumAnynum(2, 2, 2, 20);
        int expected=26;
        Assertions.assertEquals(expected,result,"Test failed");
    }

    @AfterAll
    public static void cleanUp(){
        System.out.println("cleaning up ");
    }
}
