/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class NewClass {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập họ và tên
        System.out.print("Nhap ho va ten: ");
        String hoTen = scanner.nextLine();

        // Nhập năm sinh
        System.out.print("Nhap nam sinh: ");
        int namSinh = scanner.nextInt();

        // In ra thông tin
        System.out.println("\n--- Thong tin ca nhan ---");
        System.out.println("Ho va ten: " + hoTen);
        System.out.println("Nam sinh: " + namSinh);

        scanner.close();
    }
}