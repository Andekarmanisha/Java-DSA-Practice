package com.manisha.functions;

import java.util.Scanner;

public class Greetings {
    public static void main(String[] args) {

//        greeting();
//    }
//    static void greeting () {
//        System.out.println("Hello Manisha");
//        String message = greet();
//        System.out.println(message);
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name : ");
        String name = in.next();
        String personalised = myGreet(name);
        System.out.println(personalised);

    }

    static String myGreet(String name) {
        String message = "Hey Hi " + name;
        return message;
    }


//    static String greet() {
//        String greeting = "How are you? ";
//        return greeting;


    }

