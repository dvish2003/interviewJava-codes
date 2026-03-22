package org.example;

//multiple interface
interface Animal {
    void say();
}
interface Walk {
    void walk();
}

class Animal23{
    public void say(){
        System.out.println("Animal23");
    }
}

class Cat extends Animal23{

}
class Dog implements Walk, Animal {
    @Override
    public void say() {

    }

    @Override
    public void walk() {

    }
}

//Abstract class
abstract class Animal2 {
    abstract void say();

    public void eat(){
        System.out.println("eat");
    }
}


// Polymorphism
class Calculator {
    public int sum(int a, int b)
    {
        return a+b;
    }
    public int sum(int a, int b, int c)
    {
        return a+b+c;
    }
}

//abstraction
/*abstract class Animal{
     abstract void eat();
}


class Dog extends Animal {
    @Override
    void eat() {
        System.out.println("Eat Dog");
    }
}*/
class Main{
    public static void main(String[] args) {

Cat cat = new Cat();
cat.say();

        //polymorphism
        /*Calculator calculator = new Calculator();
        int sum = calculator.sum(1,2,3);
        int sum_1 = calculator.sum(2,3,4);
        System.out.println(sum_1);
        System.out.println(sum);*/



  //abstract class
//   Dog dog = new Dog();
//   dog.eat();
    }
}