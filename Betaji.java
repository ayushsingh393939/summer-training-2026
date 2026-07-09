class BadeSahab
{
 void show()
 {
  System.out.println("Message from BadeSahab");
 }
}          
class Dadaji extends BadeSahab
{
 void display()
 {
  System.out.println("Display from Dadaji");
 }
}
class Papaji extends Dadaji
{
 void output()
 {
  System.out.println("Output from Papaji");
 }
}
class Betaji extends Papaji
{
 void fun()
 {
  System.out.println("Betaji doing fun");
 }
 public static void main(String args[])
 {
  Betaji b = new Betaji();
  b.show();
  b.output();
  b.fun();
  b.display();
 }
}