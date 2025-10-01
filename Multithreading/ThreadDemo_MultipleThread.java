package com.ak.Multithreading;

class MyThread3 extends Thread
{
    SynchronizeDemo sd = new SynchronizeDemo();

    @Override
    public void run() {

        sd.print();
    }
}
class SynchronizeDemo
{
    public synchronized void print()
    {
        int[] arr = {1,2,3,4,5};
        int sum = 0;

        for (int i=0; i<5; i++)
        {
            System.out.println(Thread.currentThread().getName() + " "+i);
            sum = sum + arr[i];
            //System.out.println("Sum of array " + sum +" for thread "+Thread.currentThread().getName());
        }
        System.out.println("Sum of array " + sum);

    }
}

public class ThreadDemo_MultipleThread {

    public static void main(String[] args) {

        MyThread3 t1 = new MyThread3();
        MyThread3 t2 = new MyThread3();

        t1.start();
        t2.start();
    }
}
