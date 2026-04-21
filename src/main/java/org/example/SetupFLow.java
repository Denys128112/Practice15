package org.example;

public class SetupFLow {
    @Step(order=5)
    public void method5(){
        System.out.println("5");
    }
    @Step(order=1)
    public void method1(){
        System.out.println("1");
    }
    @Step(order=3)
    public void method3(){
       System.out.println("3");
    }
   @Step(order=7)
    public void method2(int a){
        System.out.println(a);
    }
    @Step(order=4)
    public void method4(){
        System.out.println("4");

    }
}
