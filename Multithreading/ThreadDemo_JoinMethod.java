package com.ak.Multithreading;

class MyRunnable1 implements Runnable
{
    @Override
    public void run() {

        for (int i=0; i<5; i++)
        {
            System.out.println(Thread.currentThread().getName() + " "+ i + " Ladki Pasand");
            try {

                Thread.sleep(100);
            }
            catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }
    }
}

public class ThreadDemo_JoinMethod {

    public static void main(String[] args) throws InterruptedException {

        MyRunnable1 m = new MyRunnable1();

        //Creating a thread using Runnable interface
        Thread t = new Thread(m);

        //Start Thread
        t.start();
        t.join();   //Main thread is waiting to complete the child thread

        System.out.println("Card print karwa do");

    }
}
