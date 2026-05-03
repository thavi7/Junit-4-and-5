package com.test.JunitService;

public class Calc {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int sub(int a, int b) {
        return a - b;
    }

    public static int mul(int a, int b) {
        return a * b;
    }

    public static int divide(int a, int b) {
        return a / b;
    }

    public static int sumAnynum(int ...a){
        int s=0;
        for(int n:a){
            s+=n;
        }
        return s;
    }



}
