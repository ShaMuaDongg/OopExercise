package LapTrinhHuongDoiTuong_Home.OopExe.Exercises2.Exe6_1_InProcess;

public abstract class Shape {
    protected String color = "red";
    protected boolean filled = true;

    public Shape () {
    }

    public Shape (String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor () {
        return color;
    }

    public void setColor (String color) {
        this.color = color;
    }

    public boolean isFilled () {
        return filled;
    }

    public void setFilled (boolean filled) {
        this.filled = filled;
    }

    public abstract double getArea ();
    public abstract double getPerimeter ();

    @Override
    public String toString() {
        return "Shape[color = " + color + ", filled = " + filled + "]";
    }

    public abstract boolean getRadius();

    public abstract boolean getLength();

    public abstract boolean getSide();
}
