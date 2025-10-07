import java.util.ArrayList;


//LỚP CHA SẢN PHẨM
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


//LỚP CON 1: SẢN PHẨM ĐIỆN TỬ
class spDienTu extends sanPham {
    private String imei;
    private int baoHanh; // số tháng


    public spDienTu(String maSP, String tenSP, double gia, String imei, int baoHanh) {
        super(maSP, tenSP, gia);
        this.imei = imei;
        this.baoHanh = baoHanh;
    }


    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("   IMEI: " + imei + ", Bảo hành: " + baoHanh + " tháng");
    }
}


//LỚP CON 2: SẢN PHẨM THỰC PHẨM
class spThucPham extends sanPham {
    private String hanSuDung;


    public spThucPham(String maSP, String tenSP, double gia, String hanSuDung) {
        super(maSP, tenSP, gia);
        this.hanSuDung = hanSuDung;
    }


    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("   Hạn sử dụng: " + hanSuDung);
    }
}


//INTERFACE PHƯƠNG THỨC THANH TOÁN
interface PaymentMethod {
    void pay(double amount, String tenKH);
}


// Tiền mặt
class CashPayment implements PaymentMethod {
    public void pay(double amount, String tenKH) {
        System.out.println("Khách hàng: " + tenKH + ". Tổng tiền: " + amount + ". Thanh toán tiền mặt thành công.");
    }
}


// Thẻ tín dụng
class CreditCardPayment implements PaymentMethod {
    public void pay(double amount, String tenKH) {
        System.out.println("Khách hàng: " + tenKH + ". Tổng tiền: " + amount + ". Thanh toán bằng thẻ tín dụng thành công.");
    }
}


// Ví Momo
class MomoPayment implements PaymentMethod {
    public void pay(double amount, String tenKH) {
        System.out.println("Khách hàng: " + tenKH + ". Tổng tiền: " + amount + ". Thanh toán bằng ví Momo thành công.");
    }
}


//LỚP ORDER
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


    public void checkout(PaymentMethod pm, String tenKH) {
        double tongTien = tinhTong();
        pm.pay(tongTien, tenKH);
    }


    public void hienThiDonHang(String tenKH) {
        System.out.println("Đơn hàng của " + tenKH + ":");
        for (sanPham p : danhSachSanPham) {
            p.hienThiThongTin();
        }
        System.out.println("Tổng cộng: " + tinhTong() + " VND\n");
    }
}


public class main {
    public static void main(String[] args) {
        // Tạo sản phẩm
        sanPham dienThoai = new spDienTu("E01", "Điện thoại XYZ", 100000, "IMEI12345", 12);
        sanPham laptop = new spDienTu("E02", "Laptop ABC", 200000, "IMEI67890", 24);
        sanPham banhMi = new spThucPham("F01", "Bánh mì", 10000, "31/12/2025");
        sanPham suaTuoi = new spThucPham("F02", "Sữa tươi", 15000, "30/10/2025");


        //Ví dụ 1
        Order orderA = new Order("O01");
        orderA.addProduct(dienThoai);
        orderA.addProduct(dienThoai);
        orderA.hienThiDonHang("Nguyễn Văn A");
        orderA.checkout(new CashPayment(), "Nguyễn Văn A");


        //Ví dụ 2
        Order orderB = new Order("O02");
        orderB.addProduct(laptop);
        orderB.addProduct(laptop);
        orderB.addProduct(banhMi);
        orderB.addProduct(banhMi);
        orderB.addProduct(suaTuoi);
        orderB.addProduct(suaTuoi);
        orderB.hienThiDonHang("Nguyễn Văn B");
        orderB.checkout(new CreditCardPayment(), "Nguyễn Văn B");


        //Ví dụ 3
        Order orderC = new Order("O03");
        orderC.addProduct(banhMi);
        orderC.addProduct(suaTuoi);
        orderC.hienThiDonHang("Trần Thị C");
        orderC.checkout(new MomoPayment(), "Trần Thị C");
    }
}
