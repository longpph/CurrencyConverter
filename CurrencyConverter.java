import java.util.Scanner;

public class CurrencyConverter {
    public static void main (String[] args){
        long rate = 23000L;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số tiền USD cần đổi sang VNĐ: ");
        long usd = scanner.nextLong();
        long vnd = usd * rate;
        System.out.println("Số tiền VNĐ: " + vnd);
        scanner.close();
    }
}
