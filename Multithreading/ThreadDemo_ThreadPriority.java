package com.ak.Multithreading;

public class ThreadDemo_ThreadPriority {

    public static void main(String[] args) {

        Thread t1 = new Thread(new MyThread(), "T1");
        Thread t2 = new Thread(new MyThread(), "T2");
        Thread t3 = new Thread(new MyThread(), "T3");

        System.out.println("Main Thread Priority : "+Thread.currentThread());
        System.out.println("Priority Of t1 : "+t1.getPriority());

        System.out.println(Thread.MIN_PRIORITY);
        System.out.println(Thread.NORM_PRIORITY);
        System.out.println(Thread.MAX_PRIORITY);

        t1.setPriority(Thread.MIN_PRIORITY);

    }
}
