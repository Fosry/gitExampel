package com.fileio;

import org.junit.Test;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;

public class FileTest {
    @Test
    public void test2() throws IOException {
        File file1 = new File("hello.txt");
        System.out.println(file1.getAbsoluteFile().getParent());
        File file2 = new File(file1.getAbsoluteFile().getParent(),"adb.txt");
        file2.createNewFile();
    }
}
