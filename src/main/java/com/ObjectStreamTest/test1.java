package com.ObjectStreamTest;

import org.junit.Test;

import java.io.File;

public class test1 {
     @Test
    public void test() {
         File file  = new File("test1.txt");
         System.out.println(file.getAbsolutePath());
     }
}
