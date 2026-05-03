package com.test.JunitService;

import org.junit.*;

import java.util.Date;

public class CalcTestJunit4 {

    int c=0;

    @BeforeClass
    public static void init(){
        System.out.println("before all test cases :");
        System.out.println("Started date : "+new Date().toString().toUpperCase());
        //connection open and file open
    }

    @Before //execute before each test case
    public void beforeEach(){
        System.out.println("Before");
        c=0;
    }
    @After //execute before each test case
    public void afterEach(){
        System.out.println("After");
    }

    @Test(timeout = 600) //more than this time will failed test..
    public void addTest(){
        System.out.println("test for adding");
        int result = Calc.add(12, 45);
        int expected=57;
        Assert.assertEquals(expected,result);
        for (int i = 1; i <=200; i++) {
            c+=i;
        }
        System.out.println("1st test "+c);
    }

    @Test
    public void sumAnynum(){
        System.out.println("test for add all nums");
        int result = Calc.sumAnynum(2,8,5,10,5,1,4);
        int expected=35;
        Assert.assertEquals(expected,result);
        System.out.println("2nd test "+ ++c );
    }

    @AfterClass
    public static void cleanUp(){
        System.out.println("After all test cases");
        System.out.println("Ended date : "+new Date().toString().toUpperCase());
    }
}
