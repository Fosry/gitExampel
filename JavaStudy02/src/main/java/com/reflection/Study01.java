package com.reflection;

import org.junit.Test;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Study01 {
    @Test
    public void test() throws InstantiationException, IllegalAccessException, NoSuchFieldException, NoSuchMethodException, InvocationTargetException {
        Class<Person> clazz = Person.class;
        Person o = clazz.newInstance();//仅限于调用空参构造器
        System.out.println(o);
        Field ageFiled =  clazz.getField("age");
        ageFiled.set(o,18);
        System.out.println(ageFiled.get(o));
        Method show = clazz.getMethod("show");
        show.invoke(o);
    }
    @Test
    public void test2() throws NoSuchFieldException, IllegalAccessException, NoSuchMethodException, InvocationTargetException, InstantiationException {
        Class<Person> clazz = Person.class;
        Constructor<Person> declaredConstructor = clazz.getDeclaredConstructor(String.class, int.class);
        declaredConstructor.setAccessible(true);
        Person person = declaredConstructor.newInstance("tom", 12);
        System.out.println(person);
        Field name = clazz.getDeclaredField("name");
        name.setAccessible(true);
        name.set(person, "Son");
        System.out.println(name.get(person));
        Method show1 = clazz.getDeclaredMethod("show1", String.class);
        show1.setAccessible(true);
        show1.invoke(person, "哈哈哈哈"); 
    }
    @Test
    public void test3() throws NoSuchFieldException, IllegalAccessException, NoSuchMethodException, InvocationTargetException, InstantiationException, ClassNotFoundException {
        //1.调用运行时类的静态属性
        Class clazz1 = Person.class;

        //2.调用运行时类的对象的getclass()方法
        Person person = new Person();
        Class clazz2 = person.getClass();

        //3.调用Class的静态方法forname
        String classname = "com.ObjectStream.Person";
        Class clazz3 = Class.forName(classname);
        //4.使用类的加载器
        Class calszz4 = ClassLoader.getSystemClassLoader().loadClass("com.ObjectStream.Pe·rson");

    }
}
