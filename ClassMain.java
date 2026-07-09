package mathematics;
class ClassMain
{
  public static void main(String args[])
  {
    Arithmetic a = new Arithmetic();
    System.out.println(a.sum(56,4));
    System.out.println(a.subtract(65,8));
    System.out.println(a.multiply(55,7));
    
    Area ar = new Area();
    System.out.println(ar.squareArea(5.0));
    System.out.println(ar.rectangleArea(10.0 , 5.0));
  }
}