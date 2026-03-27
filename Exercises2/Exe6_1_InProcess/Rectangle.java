package LapTrinhHuongDoiTuong_Home.OopExe.Exercises2.Exe6_1_InProcess;

public abstract class Rectangle extends Shape {
    protected double width = 1.0;
    protected boolean length = 1.0;

    public Rectangle () {
    }

    public Rectangle (double width, double length) {
        this.width = width;
        this.length = length;
    }

    public Rectangle (double width, double length, String color, boolean filled) {
        this.width = width;
        this.length = length;
        this.color = color;
        this.filled = filled;
    }

    public double getWidth () {
        return width;
    }

    public void setWidth () {
        this.width = width;
    }

    public boolean getLength () {
        return length;
    }

    public void setLength () {
        this.length = length;
    }

    public abstract double getArea ();
    public abstract double getPerimeter ();

    @Override
    public String toString () {
        return "Rectangle[Shape[color = " + color + ", filled = " + filled + ", width = " + width + ", length = " + length + "]";
    }
}

