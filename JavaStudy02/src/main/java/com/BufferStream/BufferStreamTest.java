package com.BufferStream;

import org.junit.Test;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class BufferStreamTest {
    @Test
    public void testBufferStream() throws IOException {
        File file = new File("abc.txt");
        FileInputStream fos = null;
        fos = new FileInputStream(file);
        BufferedInputStream bos = new BufferedInputStream(fos);
        byte[] bytes = new byte[1024];
        int len = 0;
        while ((len = bos.read(bytes))!=-1)
        {
            System.out.println(new String(bytes,0,len));
        }
    }
    @Test
    public void testBufferStream1() throws IOException {
        File file = new File("abc.txt");
        File file2= new File("abcd.txt");
        FileInputStream fos = null;
        FileOutputStream fos2 = null;
        fos = new FileInputStream(file);
        fos2 = new FileOutputStream(file2);
        BufferedInputStream bos = new BufferedInputStream(fos);
        BufferedOutputStream bos2 = new BufferedOutputStream(fos2);
        byte[] bytes = new byte[1024];
        int len = 0;
        while ((len = bos.read(bytes))!=-1)
        {
            bos2.write(bytes,0,len);
            bos2.flush();
        }
    }
    @Test
    public void Test()
    {
        MedianFinder m = new MedianFinder();
        m.canJump(new int[]{1,0,8,0});
    }

}
