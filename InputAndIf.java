import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class InputAndIf {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // =========================
        // รับข้อมูลจากผู้ใช้
        // =========================
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter gender (M/F): ");
        String gender = sc.nextLine();

        System.out.print("Enter birth year (AD): ");
        int birthYear = sc.nextInt();

        // =========================
        // คำนวณอายุ
        // =========================
        int currentYear = LocalDateTime.now().getYear();
        int age = currentYear - birthYear;

        System.out.println("\n===== USER INFORMATION =====");
        System.out.println("Name : " + name);
        System.out.println("Age  : " + age);

        // =========================
        // ตรวจสอบสิทธิ์การเลือกตั้ง
        // =========================
        System.out.println("\n===== RESULT =====");

        if (age >= 18) {
            if (gender.equalsIgnoreCase("M")) {
                System.out.println("You can vote and serve nation");
            } else {
                System.out.println("You can vote");
            }
        } else {
            System.out.println("You can not vote");
        }

        // =========================
        // แสดงวันเวลาปัจจุบัน
        // =========================
        LocalDateTime now = LocalDateTime.now();
        System.out.println("\n===== CURRENT TIME =====");

        System.out.println("Now       : " + now);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String formattedDate = now.format(formatter);
        System.out.println("Formatted : " + formattedDate);

        sc.close();
    }
}