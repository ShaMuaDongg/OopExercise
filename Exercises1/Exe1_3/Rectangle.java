package LapTrinhHuongDoiTuong_Home.OopExe.Exercises1.Exe1_3;

public class Rectangle {
    public float length = 1.0f;

    public float width = 1.0f;

    public Rectangle () {
    }

    public Rectangle (float length, float width){
        this.length = length;
        this.width = width;
    }

    public float getLength () {
        return length;
    }

    public void setLength (float length) {
        this.length = length;
    }

    public float getWidth () {
        return width;
    }

    public void setWidth (float width) {
        this.width = width;
    }

    public double getArea () {
        return width * length;
    }

    public double getPerimeter () {
        return 2 * (length + width);
    }

    @Override
    public String toString () {
        return "Rectangle[length = " + length + ",width = " + width + "]";
    }
}