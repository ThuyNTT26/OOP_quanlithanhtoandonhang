import java.util.ArrayList;

// LỚP CHA SẢN PHẨM
abstract class sanPham {
    protected String maSP;
    protected String tenSP;
    protected double gia;

    public sanPham(String maSP, String tenSP, double gia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
    }

    public double getGia() {
        return gia;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void hienThiThongTin() {
        System.out.println("- " + tenSP + " (" + maSP + "), giá: " + gia + " VND");
    }
}

// LỚP CON 1: SẢN PHẨM ĐIỆN TỬ
class spDienTu extends sanPham {
    private String imei;
    private int baoHanh;

    public spDienTu(String maSP, String tenSP, double gia, String imei, int baoHanh) {
        super(maSP, tenSP, gia);
        this.imei = imei;
        this.baoHanh = baoHanh;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("   (Thông tin điện tử)");
    }
}

// LỚP CON 2: SẢN PHẨM THỰC PHẨM
class spThucPham extends sanPham {
    private String hanSuDung;

    public spThucPham(String maSP, String tenSP, double gia, String hanSuDung) {
        super(maSP, tenSP, gia);
        this.hanSuDung = hanSuDung;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("   (Thông tin thực phẩm)");
    }
}

// INTERFACE PHƯƠNG THỨC THANH TOÁN
interface PaymentMethod {
    void pay(double amount, String tenKH);
}

// LỚP ORDER
class Order {
    private String maDon;
    private ArrayList<sanPham> danhSachSanPham;

    public Order(String maDon) {
        this.maDon = maDon;
        danhSachSanPham = new ArrayList<sanPham>();
    }

    public void addProduct(sanPham p) {
        danhSachSanPham.add(p);
    }

    public double tinhTong() {
        double tong = 0;
        for (sanPham p : danhSachSanPham) {
            tong += p.getGia();
        }
        return tong;
    }

    public void hienThiDonHang() {
        System.out.println("Đơn hàng: " + maDon);
        //hiển thị danh sách sản phẩm
    }
    //checkout
}

public class main {
    public static void main(String[] args) {
        //tạo sản phẩm
        System.out.println("...");
    }
}
