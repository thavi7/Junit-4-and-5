package com.test.JunitService;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class AssertExample {

    @Test
    public void test1(){
        System.out.println("this is assertions method");
        int actual=12,expected=12;
        //overloaded
//        Assertions.assertEquals(expected,actual);
//        int []actualArr={1,2,3,4,56};
//        int []expectedArr={1,2,3,4,56};
//        Assertions.assertArrayEquals(expectedArr,actualArr);

//        String name=new String("Avi");
//        String newname=new String("Avi");
//        Assertions.assertSame(newname,name);

//        boolean val=true;
//        Assertions.assertTrue(val);

        Assertions.assertThrows(RuntimeException.class, ()->{
           throw new RuntimeException("this is testing exception");
        });

    }
}
