package com.ak.Multithreading;

class MyThread extends Thread {

    //Task/Job
    @Override
    public void run() {

        //super.run();
        for (int i=0; i<10; i++)
        {
            System.out.println("Child Thread : "+i);
        }
    }
}

public class ThreadDemo_ByExtendingThread {

    public static void main(String[] args) {

        MyThread t = new MyThread();
        t.start();

        for (int i=0; i<5; i++)
        {
            System.out.println("Piyus : "+i);
        }

    }
}
