package com.TestHashCode;

public class Parent {
    String name;
    int age;
    public Parent() {};
    public Parent(String name, int age) {
        this.name = name;
    }
    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
