package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static String hoTen = "";
    static String email = "";
    static String sdt = "";
    static String matKhau = "";

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n************** QUẢN LÝ NGƯỜI DÙNG **************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    nhapThongTin();
                    break;
                case 2:
                    chuanHoaHoTen();
                    break;
                case 3:
                    kiemTraEmail();
                    break;
                case 4:
                    kiemTraSDT();
                    break;
                case 5:
                    kiemTraMatKhau();
                    break;
                case 6:
                    System.out.println("Đã thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    // Nhập thông tin
    static void nhapThongTin() {
        System.out.print("Nhập họ tên: ");
        hoTen = sc.nextLine();

        System.out.print("Nhập email: ");
        email = sc.nextLine();

        System.out.print("Nhập số điện thoại: ");
        sdt = sc.nextLine();

        System.out.print("Nhập mật khẩu: ");
        matKhau = sc.nextLine();
    }

    // Chuẩn hóa họ tên
    static void chuanHoaHoTen() {

        if (hoTen.isEmpty()) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        hoTen = hoTen.trim().replaceAll("\\s+", " ");

        String[] arr = hoTen.split(" ");
        StringBuilder sb = new StringBuilder();

        for (String s : arr) {

            sb.append(Character.toUpperCase(s.charAt(0)));

            if (s.length() > 1) {
                sb.append(s.substring(1).toLowerCase());
            }

            sb.append(" ");
        }

        hoTen = sb.toString().trim();

        System.out.println("Họ tên sau khi chuẩn hóa: " + hoTen);
    }

    // Kiểm tra Email
    static void kiemTraEmail() {

        if (email.isEmpty()) {
            System.out.println("Chưa có email!");
            return;
        }

        String regex = "^[A-Za-z0-9._]+@[A-Za-z0-9.]+\\.[A-Za-z]{2,6}$";

        if (email.matches(regex)) {
            System.out.println("Email hợp lệ.");
        } else {
            System.out.println("Email không hợp lệ.");
        }
    }

    // Kiểm tra số điện thoại Việt Nam
    static void kiemTraSDT() {

        if (sdt.isEmpty()) {
            System.out.println("Chưa có số điện thoại!");
            return;
        }

        String regex = "^(03|05|07|08|09)\\d{8}$";

        if (sdt.matches(regex)) {
            System.out.println("Số điện thoại hợp lệ.");
        } else {
            System.out.println("Số điện thoại không hợp lệ.");
        }
    }

    // Kiểm tra mật khẩu
    static void kiemTraMatKhau() {

        if (matKhau.isEmpty()) {
            System.out.println("Chưa có mật khẩu!");
            return;
        }

        String regex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";

        if (matKhau.matches(regex)) {
            System.out.println("Mật khẩu hợp lệ.");
        } else {
            System.out.println("Mật khẩu không hợp lệ.");
        }
    }

}