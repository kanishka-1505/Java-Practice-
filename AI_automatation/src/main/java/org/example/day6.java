//package org.example;
//
//interface hello{
//    void sayhello();
//}
//public class day6{
//    public static void main(String[] args) {
//        hello h = new hello() {
//            @Override
//            public void sayhello() {
//                System.out.println("Hello world ");
//            }
//        };
//        h.sayhello();
//
//        ///USING LAMBDA EXPRESSION
//        hello h2 = () -> System.out.println("Hello, World!");
//
//        ///() ->{} SYNTAX OF LAMBDA EXPRESSION
//        h2.sayhello();
//    }
//}
@FunctionalInterface
interface Welcome {
    void sayWelcome(String name);
}

@FunctionalInterface
interface Add {
    int add(int a, int b);
}

public class day6 {
    public static void main(String[] args) {
        Add a = (int x, int y) -> x + y;
        System.out.println("Addition of two numbers is: " + a.add(10, 20));

        Welcome w = (String name) -> System.out.println("Welcome, " + name + "!");
        w.sayWelcome("This is Lambda Expression");
    }
}