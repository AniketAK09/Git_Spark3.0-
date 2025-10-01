package com.ak.Multithreading;

class MyThread2 extends Thread
{
    @Override
    public void run() {

        for (int i=0; i<5; i++)
        {
            System.out.println(Thread.currentThread().getName() + " "+ i);
            Thread.yield();
        }
    }
}

public class ThreadDemo_YieldAndSleepMethod {

    public static void main(String[] args) throws InterruptedException {
        MyThread2 t1 = new MyThread2();
        t1.start();

        t1.setName("t1-Thread");

        Thread.sleep(3000);
        for (int i=0; i<5; i++)
        {
            System.out.println("Main Thread : "+i);
        }
    }
}
