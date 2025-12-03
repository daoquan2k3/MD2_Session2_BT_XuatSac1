import java.util.Scanner;

public class Xx1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số: ");
        int n = sc.nextInt();
        if (n < 100 || n > 999) {
            System.out.println("Số nhâp không hợp lệ.");
        }else {
            int unit = n % 10;
            int ten = (n % 100)/ 10;
            int hundreds = n / 100;
            String result = "";

            // Xử lý hàng trăm
            switch (hundreds) {
                case 1:
                    result += "Một trăm";
                    break;
                case 2:
                    result += "Hai trăm";
                    break;
                case 3:
                    result += "Ba trăm";
                    break;
                case 4:
                    result += "Bốn trăm";
                    break;
                case 5:
                    result += "Năm trăm";
                    break;
                case 6:
                    result += "Sáu trăm";
                    break;
                case 7:
                    result += "Bảy trăm";
                    break;
                case 8:
                    result += "Tám trăm";
                    break;
                case 9:
                    result += "Chín trăm";
                    break;
            }

            // Xử lý hàng chục
            // Nếu hàng chục khác 0, thêm khoảng trắng để tách phần trăm và phần chục/đơn vị
            if (ten != 0 || unit != 0) {
                result += " ";
            }

            switch (ten) {
                case 0:
                    // Đọc là "linh" nếu hàng chục là 0 và hàng đơn vị khác 0
                    if (unit != 0) {
                        result += "linh";
                    }
                    break;
                case 1:
                    result += "mười";
                    break;
                case 2:
                    result += "hai mươi";
                    break;
                case 3:
                    result += "ba mươi";
                    break;
                case 4:
                    result += "bốn mươi";
                    break;
                case 5:
                    result += "năm mươi";
                    break;
                case 6:
                    result += "sáu mươi";
                    break;
                case 7:
                    result += "bảy mươi";
                    break;
                case 8:
                    result += "tám mươi";
                    break;
                case 9:
                    result += "chín mươi";
                    break;
            }

            // Xử lý hàng đơn vị
            // Nếu hàng đơn vị khác 0 và hàng chục không phải là 0, thêm khoảng trắng
            if (unit != 0 && ten != 0) {
                result += " ";
            } else if (unit != 0 && ten == 0) {
                // Nếu hàng đơn vị khác 0 và hàng chục là 0, đã thêm "linh " trước đó, nên thêm khoảng trắng
                result += " ";
            }

            if (unit != 0) {
                switch (unit) {
                    case 1:
                        if (ten == 1 || ten > 1) {
                            result += "mốt";
                        } else {
                            result += "một";
                        }
                        break;
                    case 2:
                        result += "hai";
                        break;
                    case 3:
                        result += "ba";
                        break;
                    case 4:
                        result += "bốn";
                        break;
                    case 5:
                        if (ten != 0) {
                            result += "lăm";
                        } else {
                            result += "năm";
                        }
                        break;
                    case 6:
                        result += "sáu";
                        break;
                    case 7:
                        result += "bảy";
                        break;
                    case 8:
                        result += "tám";
                        break;
                    case 9:
                        result += "chín";
                        break;
                }
            }

            System.out.println(result.trim());
        }
        sc.close();
    }
}
