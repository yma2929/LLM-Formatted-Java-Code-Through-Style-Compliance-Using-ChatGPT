abstract class Shape {
  abstract double area();
}

class Circle extends Shape {
  private double r;

  Circle(double r) {
    this.r = r;
  }

  double area() {
    return Math.PI * r * r;
  }
}

class Rectangle extends Shape {
  private double w, h;

  Rectangle(double w, double h) {
    this.w = w;
    this.h = h;
  }

  double area() {
    return w * h;
  }
}