package LapTrinhHuongDoiTuong_Home.OopExe.Exercises1.Exe1_5;

public class InvoiceItem {
    public String id;
    public String desc;
    public int qty;
    public double UnitPrice;

    public InvoiceItem (String id, String desc, int qty, double UntiPrice) {
        this.desc = desc;
        this.id = id;
        this.qty = qty;
        this.UnitPrice = UntiPrice;
    }

    public String getId () {
        return id;
    }

    public String getDesc () {
        return desc;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public double getUnitPrice() {
        return UnitPrice;
    }

    public void setUnitPrice(double UnitPrice) {
        this.UnitPrice = UnitPrice;
    }

    public double getTotal () {
        return UnitPrice * qty;
    }

    @Override
    public String toString () {
        return "InvoiceItem[id = " + id + ", desc = " + desc + ", qty = " + qty + ", unitPrice = " + UnitPrice;
    }
}
