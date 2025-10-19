package com.NetCode;

import java.util.Scanner;

public class SingelTest {

    private SingelTest() {}
    public static SingelTest getInstance(){
        return GetInstance.SINGELINSTANCE.getSingelTest();
    }

     private enum GetInstance{
        SINGELINSTANCE;
        private final SingelTest singelTest;
        GetInstance(){
            this.singelTest = new SingelTest();
        }
        public SingelTest getSingelTest(){
            return singelTest;
        }
    }
    private class InnnerClass{
        private static final int i = 1;
        private InnnerClass() {}
    }

    public void print(){
        int i = InnnerClass.i;
        System.out.println("你构建了一个单例的我");
    }
}
