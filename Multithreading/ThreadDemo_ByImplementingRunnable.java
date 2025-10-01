package com.ak.Multithreading;

class MyRunnable implements Runnable
{
    @Override
    public void run() {

        for (int i=0; i<5; i++)
        {
            System.out.println("Child Thread : "+i);
        }
    }
}

public class ThreadDemo_ByImplementingRunnable {

    public static void main(String[] args) {

        MyRunnable mr = new MyRunnable();
        Thread t = new Thread(mr);
        t.start();

        for(int i=0; i<5; i++)
        {
            System.out.println("Main Thread : "+i);
        }

    }
}
