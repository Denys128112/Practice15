package org.example;

import java.lang.reflect.InvocationTargetException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        ClassInfoPrinter cip=new ClassInfoPrinter();
        Book book=new Book("A1","ME",123);
        cip.print(book.getClass());
        ServiceFactory sf=new ServiceFactory();
        PaymentService s1 = sf.create("CardPaymentService");
        PaymentService s2 = sf.create("CashPaymentService");
        if (s1 != null) s1.pay();
        if (s2 != null) s2.pay();
        try {
            SetupFLow flow = new SetupFLow();
            Steprunner.run(flow);

        }
        catch (StepException e){
            System.out.println(e.getMessage()+e.getCause());
        }
    }
}