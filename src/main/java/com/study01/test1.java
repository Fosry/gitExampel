package com.study01;

public class test1 {
    int i;
    String s;

    public test1(int i, String s) {
        this.i = i;
        this.s = s;
    }

    public test1() {
    }


    @Override
    public int hashCode() {
        int j  = s.hashCode();
        return j+i;
    }
}
