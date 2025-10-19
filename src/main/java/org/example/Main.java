package org.example;

import org.junit.Test;

import java.io.File;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
//    public static void main(String[] args) {
//            File file = new File("hello.txt");
//            System.out.println(file.getName());
//            System.out.println(file.getPath());
//            System.out.println(file.getAbsolutePath());
//            System.out.println(file.getAbsoluteFile().getParent());
//
//    }


    @Test
    public void test2(){
        File file = new File("D:/io/io1/hello.txt");
        System.out.println(file.getName());
        System.out.println(file.getPath());
        System.out.println(file.getAbsolutePath());
        System.out.println(file.getAbsoluteFile().getParent());
    }
}