abstract class AbstactDemo
{ 
  abstract void show();
}
class MyCls extents AbstractDemo
{
 void show()
 {
  System.out,println("Show call");
 }
 public static void main(String args[])
 {
  MyCls m = new MyCls();
  m,show();
 }
}