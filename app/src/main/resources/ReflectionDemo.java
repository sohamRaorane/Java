package org.example.Reflection.Code;

import org.example.Reflection.Student;

public class ReflectionDemo {
    //Get the class object in three different ways
    public static void main(String[] args) throws Exception {
        Student student = new Student();

        Class<?> c1 = student.getClass();
        Class<?> c2 = Student.class;
        Class<?> c3 = Class.forName("org.example.Reflection.Student");

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}
