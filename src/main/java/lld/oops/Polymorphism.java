
package lld.oops;

//overriding -> run time 
//overloading -> compile time 
class A
{
    public int add(int a , int b)
    {
        return a + b;
    }
}
class B extends A
{
     public int add(int a , int b ,int c) //overloading
    {
        return a + b + c;
    }
}
class C extends A
{
    @Override
     public int add(int a , int b)
    {
        return a + b;
    }
}
public class Polymorphism {
    
}
