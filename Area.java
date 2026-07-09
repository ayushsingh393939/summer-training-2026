package mathematics;
class Area
{
  final double PI = 3.14;
  double squareArea(double side)
  {
    return (side*side);
  }
  double rectangleArea(double length , double width)
  {
    return (length*width);
  }
  double circleArea(double radius)
  {
    return (PI * radius * radius);
  }
}