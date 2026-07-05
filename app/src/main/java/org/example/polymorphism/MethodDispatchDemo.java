package org.example.polymorphism;

import javax.lang.model.element.AnnotationMirror;

public class MethodDispatchDemo {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.sound();

        /*
        Reflection always tell me about the actual runtime object
        Actual flow
        animal reference
        ↓
        Go to Heap
        ↓
        Find object

        Object is Do
        ↓
        Dog overrides sound()
        ↓
        Execute Dog.sound()
                 */
    }
}
