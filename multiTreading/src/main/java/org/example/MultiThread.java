package org.example;


 class MThreads extends Thread{
    @Override
    public void run() {
        System.out.println("Hi");
    }
}
public class MultiThread {
    public static void main(String[] args) {
        MThreads mThreads = new MThreads();
        mThreads.start();
    }
}
