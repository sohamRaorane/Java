package org.example.Reflection;

import java.io.FileDescriptor;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class Demo {

    public static void main(String[] args) throws Exception {
        //Get the class object in three different ways
        Student student = new Student();

        Class<?> c1 = student.getClass();
        Class<?> c2 = Student.class;
        Class<?> c3 = Class.forName("org.example.Reflection.Student");

        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);

        //Comapre the class objects
        System.out.println(c1 == c2);
        System.out.println(c2 == c3);
        System.out.println(c1 == c3);
        //So actually student class 3 obj are created but only one Class<Student> object therefore all values are equal

        //Class Info
        System.out.println("Class Name: " + c1.getName());
        System.out.println("Simple Name: " + c1.getSimpleName());
        System.out.println("Package: " + c1.getPackageName ());
        System.out.println("Super Class: " + c1.getSuperclass()); // class java.lang.Object

        //print all methods of the class
        Method[] methods = c1.getDeclaredMethods();
        for (Method method : methods) {
            System.out.println("Method Name: " + method.getName());
        }
        /*
                    | getMethods()               | getDeclaredMethods()              |
            | -------------------------- | --------------------------------- |
            | Public methods only        | All methods declared in the class |
            | Includes inherited methods | Doesn't include inherited methods |
            | Excludes private methods   | Includes private methods          |

         */
        //print fields
        Field[] fields = c1.getDeclaredFields();
        for (Field field : fields) {
            System.out.println("Field Name: " + field.getName());
        }

        //Print constructors
        Constructor<?>[] constructors = c1.getDeclaredConstructors();
        for (Constructor<?> constructor : constructors) {
            System.out.println("Constructor Name: " + constructor.getName());
        }


        //Create the object without new
        //Normally -> Student student = new Student();
        //asks the JVM to invoke the constructor represented by the Construtor obj and create the object
        Student student1 = (Student)c1
                                    .getDeclaredConstructor()
                                    .newInstance();
        student1.study();

        // Invoke the method Dynamically
        Method method = c1.getDeclaredMethod("study");
        method.invoke(student1);
        method.invoke(student);

        //Access the private field
        Field field = c1.getDeclaredField("name");
        field.setAccessible(true);
        System.out.println("Private Field Value: " + field.get(student1));
        field.set(student  , "OM");


    }
}
