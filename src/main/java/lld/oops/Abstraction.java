/*
abstraction - hides unnecessary details from the client
and only shows or let it access whats necessary
*/
package lld.oops;

abstract class Car
{
    abstract public void method1();
    public void method2()
    {
        //concrete
    }
}

class Car1 extends Car
{
    @Override
    public void method1()
    {
        //overridden
    }
}
public class Abstraction {
     public static void main(String[] args) {

        Car obj = new Car1(); //runtime 

        obj.method1();
        obj.method2();
    }
}
