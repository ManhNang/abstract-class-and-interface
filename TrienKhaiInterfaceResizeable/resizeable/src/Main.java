import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Circle implements IResizeable {
    double radius = 1f;

    Circle(double radius) {
        this.radius = radius;
    }

    double getArea() {
        return radius * radius * 3.14;
    }

    @Override
    public void resize(double percent) {
        radius += radius * percent;
        System.out.println("Diện tích hình tròn: " + getArea());
    }
}

class Rectangle implements IResizeable {
    double w = 1f;
    double l = 1f;

    Rectangle(double w, double l) {
        this.w = w;
        this.l = l;
    }

    double getArea() {
        return w * l;
    }

    @Override
    public void resize(double percent) {
        w += w * percent;
        l += l * percent;
        System.out.println("Diện tích hình chữ nhật: " + getArea());
    }
}

class Square implements IResizeable {
    double side = 1f;

    Square(double side) {
        this.side = side;
    }

    double getArea() {
        return side * side;
    }

    @Override
    public void resize(double percent) {
        side += side * percent;
        System.out.println("Diện tích hình vuông: " + getArea());
    }
}

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        List<IResizeable> resizeables = new ArrayList<IResizeable>();
        resizeables.add(new Circle(3));
        resizeables.add(new Rectangle(4, 5));
        resizeables.add(new Square(4));

        for (IResizeable resizeable : resizeables) {
            resizeable.resize(random.nextDouble());
        }
    }
}
