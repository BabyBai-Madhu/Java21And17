package org.example;

public class StringTemplateEg {
        public static void main(String[] args) {

            String name = "John";
            int age = 25;

            String result = STR."My name is \{name} and my age is \{age}";   //no contact needed like old style
            //old style
            //String result = "My name is " + name +
            //                        " and my age is " + age;

            System.out.println(result);
        }
    }

