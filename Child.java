class Parent
{
 void show()
 {
  System.out.println("Show method from Parent");
 }
 void display(int a)
 {
  System.out.println("This is display method " + a);
 }  
}
class Child extends Parent
{
 void output()
 {
  System.out.println("Output from child");
 }
 public static void main(String args[])
 {
  Child c = new Child();
  c.output();
  c.show();
  c.display(100);
 }
}