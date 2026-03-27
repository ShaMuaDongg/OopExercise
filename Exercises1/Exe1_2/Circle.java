package LapTrinhHuongDoiTuong_Home.OopExe.Exercises1.Exe1_2;

public class Circle {
    public double radius = 1.0;

    public Circle () {
    }

    public Circle (double radius) {
        this.radius = radius;
    }

    public double getRadius () {
        return radius;
    }

    public void setRadius (double radius) {
        this.radius = radius;
    }

    public double getArea () {
        return Math.PI * radius * radius;
    }

    public double getCircumference () {
        return Math.PI * 2 * radius;
    }
    @Override
    public String toString() {
        return "Circle[radius = " + radius + "]";
    }
}

