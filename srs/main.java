import figures.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Созд фигуры
            Rectangle rectangle = new Rectangle(5, 3);
            Circle circle = new Circle(4);
            Triangle triangle = new Triangle(3, 4, 5);

            // инф о фигурах
            System.out.println("=== Прямоугольник ===");
            System.out.println("Длина: " + rectangle.getLength());
            System.out.println("Ширина: " + rectangle.getWidth());
            System.out.println("Площадь: " + rectangle.getArea());
            System.out.println("Периметр: " + rectangle.getPerimeter());

            System.out.println("\n=== Круг ===");
            System.out.println("Радиус: " + circle.getRadius());
            System.out.println("Площадь: " + circle.getArea());
            System.out.println("Периметр: " + circle.getPerimeter());

            System.out.println("\n=== Треугольник ===");
            System.out.println("Стороны: " + triangle.getSideA() + ", " +
                    triangle.getSideB() + ", " + triangle.getSideC());
            System.out.println("Площадь: " + triangle.getArea());
            System.out.println("Периметр: " + triangle.getPerimeter());

        } catch (RuntimeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}