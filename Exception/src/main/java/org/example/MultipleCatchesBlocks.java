package org.example;

import java.lang.ArithmeticException;

public class MultipleCatchesBlocks {
    public static void main(String[] args) {
        try{
            int a =10/6;
            int[] arr = new int[2];
            arr[5] = 10;
        }catch (ArithmeticException e){
            System.out.println("Can't divide by zero");
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index out of bounds");
        }finally {
            System.out.println("Program continue");
        }
    }
}
