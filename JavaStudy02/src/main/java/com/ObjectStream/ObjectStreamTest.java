package com.ObjectStream;

import org.junit.Test;

import java.io.*;

public class ObjectStreamTest {
    @Test
    public void test() {
        File file  = new File("abc.txt");
        FileInputStream fis = null;
        InputStreamReader isr = null;
        try {
            fis = new FileInputStream(file);
            isr = new InputStreamReader(fis, "UTF-8");
            BufferedReader br = new BufferedReader(isr);
           char[] ch = new char[5];
            int len = 0;
            while ((len = br.read(ch))!=-1)
            {
                System.out.println(new String(ch,0,len));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if(fis!=null)
                    fis.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
