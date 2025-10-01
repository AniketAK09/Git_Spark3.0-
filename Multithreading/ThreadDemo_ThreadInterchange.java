package com.ak.Multithreading;

public class ThreadDemo_ThreadInterchange {

    public static void main(String[] args) throws InterruptedException {

        ThreadDemo t1 = new ThreadDemo();
        t1.start();

        synchronized (t1)
        {
            System.out.println("Main Thread Calling Wait() Method");
            t1.wait();
            System.out.println("Main Thread Got Notification");
        }
    }
}
class ThreadDemo extends Thread
{
    int sum = 0;
    @Override
    public void run() {

        synchronized (this)
        {
            System.out.println("Child Thread Calculation Start...");
            for (int i=0; i<=10; i++)
            {
                sum = sum + i;
            }
            System.out.println("Sum is : "+sum);

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }

            System.out.println("Child Thread Will Give Notification");
            this.notify();
            this.notifyAll();  //Notify send to all the object
        }
    }
}