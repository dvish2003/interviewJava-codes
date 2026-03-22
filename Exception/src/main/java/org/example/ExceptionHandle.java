package org.example;

import java.lang.ArithmeticException;

public class ExceptionHandle {
    public static void main(String[] args) {
        try{
            int a =10/0;
            System.out.println(a);
        }catch(ArithmeticException e){
            System.out.println("Can not divided by 0");
        }
    }
}
