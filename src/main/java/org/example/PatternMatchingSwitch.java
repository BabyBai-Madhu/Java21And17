package org.example;


// No break; stmts
// Matches all datatypes
//Easy - no type casting for object
//old - object data type were not supporting directly (string, enum, wrapper classes)- we have do type casting
public class PatternMatchingSwitch {
    public static void main(String[] args) {

        Object obj = "Hello";

        switch (obj) {   // supports all Datatypes

            case String s ->
                    System.out.println("String: " + s);

            case Integer i ->
                    System.out.println("Integer: " + i);

            case Double d ->
                    System.out.println("Double: " + d);

            default ->
                    System.out.println("Unknown type");
        }
    }
}


/////////////old switch stmt---------

//public class Main {
//    public static void main(String[] args) {
//
//        Object obj = "Hello";
//
//        switch (obj.getClass().getSimpleName()) {
//            case "String":
//                System.out.println("String value");
//                break;
//
//            case "Integer":
//                System.out.println("Integer value");
//                break;
//
//            default:
//                System.out.println("Unknown type");
//        }
//    }
//}