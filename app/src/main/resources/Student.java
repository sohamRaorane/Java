package org.example.Reflection.Code;

public class Student {
    private  String name;
    private  int age;
    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public Student() {}
    public void study(){
        System.out.println("Student is studying");
    }
    public void sleep(){
        System.out.println("Student is sleeping");
    }
}
