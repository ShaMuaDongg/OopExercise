package LapTrinhHuongDoiTuong_Home.OopExe.Exercises2.Exe6_1_InProcess;

public abstract class Square extends Rectangle {

    public Square () {
    }

    public Square (double side) {
        super (side, side);
    }

    public Square (double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getSide();
    }

    public void setSide (double side) {
        setLength(length);
        setWidth(width);
    }

    protected abstract void setWidth(double width);
    protected abstract void setLength(double length);

    @Override
    public String toString () {
        return "Square[Rectangle[color = " + color + ", filled = " + filled + ", width = " + width + ", length = " + length + "]";
    }
}
