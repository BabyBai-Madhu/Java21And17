package org.example;


//no setters or getters
//immutable
//Record Pattern means extracting values directly from a Record object without calling getter

public class RecordPatternExample {
    record Employee(String name, int age) {}

        public static void main(String[] args) {

            Object obj = new Employee("John", 25);

            if (obj instanceof Employee(String name, int age)) {

                System.out.println("Name: " + name);
                System.out.println("Age: " + age);
            }
        }
    }




////without Record pattern getting values using emp.name/emp.age --getting.setter
//record Employee(String name, int age) {}
//
//public class Main {
//    public static void main(String[] args) {
//
//        Employee emp = new Employee("John", 25);
//
//        System.out.println(emp.name());
//        System.out.println(emp.age());
//    }
//}