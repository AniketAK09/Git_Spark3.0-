package com.ak.Multithreading;

public class ThreadDemo_SetAndGetThreadName {

    public static void main(String[] args) {

        System.out.println("Main Thread Name : "+Thread.currentThread());

        Thread t = new Thread(new MyThread());

        String tName = t.getName();
        System.out.println("Default Thread Name : "+tName);

        t.setName("My-Thread-t1");
        System.out.println("Default New Thread Name : "+t.getName());

    }
}
