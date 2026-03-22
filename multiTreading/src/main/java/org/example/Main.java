package org.example;
//interview code download simulation
class DownloadSimulayion extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println("Downloading => "+ i);
        }
    }
}
class Main {
    public static void main(String[] args) {
        DownloadSimulayion simulayion = new DownloadSimulayion();
        DownloadSimulayion simulayion2 = new DownloadSimulayion();
        simulayion.start();
        simulayion2.start();

    }
}
/*class MyThread extends Thread {

    public void run() {

        for(int i=1;i<=5;i++) {
            System.out.println(i);
        }

    }

}

public class Main {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();

    }

}*/


/*
class MultiTread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread start");    }
}
public class Main {
    public static void main(String[] args) {
  MultiTread multiTread = new MultiTread();
  multiTread.start();

    }
}*/
