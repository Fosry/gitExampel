package com.ObjectStream;

import org.junit.Test;

import java.io.*;
import java.util.Scanner;

public class ObjectStreamTest2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        System.out.println(str.length());
    }
    @Test
    public void test1() throws IOException {
        File file = new File("object.txt");
        ObjectOutputStream oos = null;
        oos = new ObjectOutputStream(new FileOutputStream(file));
        oos.writeUTF("江山如此多娇");
        oos.flush();
        oos.writeObject("轻轻的我走了");
        oos.flush();
        oos.close();
    }
    @Test
    public void test2() throws IOException, ClassNotFoundException {
        File file = new File("object.txt");
        ObjectInputStream oos = null;
        oos = new ObjectInputStream(new FileInputStream(file));
        System.out.println(oos.readUTF());
        System.out.println(oos.readObject());
    }
    @Test
    public void test3() throws IOException, ClassNotFoundException {
        File file = new File("object1.txt");
        ObjectOutputStream oos = null;
        oos = new ObjectOutputStream(new FileOutputStream(file));
        Person person = new Person("2222",22);
        oos.writeObject(person);
        oos.close();
    }
    @Test
    public void test4() throws IOException, ClassNotFoundException {
        File file = new File("object1.txt");
        ObjectInputStream oos = null;
        oos = new ObjectInputStream(new FileInputStream(file));
        Person person = (Person) oos.readObject();
        System.out.println(person); 
        oos.close();
    }
}
