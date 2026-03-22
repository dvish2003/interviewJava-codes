package org.example;

public class ArithmeticException {
    public static void main(String[] args) {
        try{
            int num = 10/0;
            System.out.println(num);
        }catch(java.lang.ArithmeticException e){
            System.out.println("Can't divide by zero");
        }finally{
            System.out.println("finally");
        }
        System.out.println("Program continue");
    }
}
