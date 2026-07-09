public class A4 {
    private int a = 10;
    int b = 20;
    void display()
    { 
        System.out.println(a);
    }
}
class B4 extends A4
{ 
    void show()
    { 
     //  System.out.println(a);  // can't access as a is private
      System.out.println(b);   
    }
    public static void main(String[] args) {
        B4 b = new B4();
        b.show();
        b.display();
    }
}
