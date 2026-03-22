package org.example;


import java.lang.ArithmeticException;

public class Throw {

    static void CheckAge(int age){
        if(age<18){
            throw new ArithmeticException("Not Allowed");
        }else {
            System.out.println("Allowed");
        }
    }
    public static void main(String[] args) {
     CheckAge(2);
    }
}

/*

package org.example;


import java.lang.ArithmeticException;

public class Throw {

    static void CheckAge(int age){
        try{
            if(age<18){
                throw new ArithmeticException("Not Allowed");
            }else {
                System.out.println("Allowed");
            }
        }catch(ArithmeticException e){
            throw new ArithmeticException();
        }
    }
    public static void main(String[] args) {
        CheckAge(2);
    }
}
*/
