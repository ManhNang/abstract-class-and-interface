abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double getArea();
}

class Circle extends Shape {
    double radius = 1f;

    Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double getArea() {
        return radius * radius * 3.14;
    }
}

class Rectangle extends Shape {
    double w = 1f;
    double l = 1f;

    Rectangle(String color, double w, double l) {
        super(color);
        this.w = w;
        this.l = l;
    }

    @Override
    double getArea() {
        return w * l;
    }
}

class Square extends Shape implements IColorable {
    double side = 1f;

    Square(String color, double side) {
        super(color);
        this.side = side;
    }

    @Override
    double getArea() {
        return side * side;
    }

    @Override
    public void howToColor() {
        System.out.println("Tô màu tất cả các cạnh bằng màu " + color);
    }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle("pink", 3), new Square("yellow", 4), new Rectangle("black", 5, 4) };

        for (Shape s : shapes) {
            System.out.println("Diện tích: " + s.getArea());
            if (s instanceof IColorable) {
                ((IColorable) s).howToColor();
            }
        }
    }
}
