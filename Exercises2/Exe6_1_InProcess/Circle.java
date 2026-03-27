package LapTrinhHuongDoiTuong_Home.OopExe.Exercises2.Exe6_1_InProcess;

public abstract class Circle extends Shape {
    protected double radius = 1.0;


    public Circle() {
    }

    public Circle (double radius) {
        this.radius = radius;
    }

    public Circle (double radius, String color, boolean filled) {
        this.radius = radius;
        this.color = color;
        this.filled = filled;
    }

    public double getRadius () {
        return radius;
    }

    public void setRadius (double radius) {
        this.radius = radius;
    }

    public abstract double getArea ();
    public abstract double getPerimeter ();

    @Override
    public String toString () {
        return "Circle[Shape[color = " + color + ", filled = " + filled + ", radius = " + radius + "]";
    }
}





