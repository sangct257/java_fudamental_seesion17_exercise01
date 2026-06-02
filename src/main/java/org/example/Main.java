package org.example;


import org.example.dao.MovieManagement;
import org.example.entity.Movie;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static MovieManagement movieManagement = new MovieManagement();
    public static void main(String[] args) {
        while (true){
            System.out.print("""
                    ================ MENU PHIM ================
                    1. Thêm phim
                    2. Danh sách phim
                    3. Sửa phim
                    4. Xoá phim
                    5. Thoát
                    Lựa chọn của bạn: 
                    """);
            int choice = inputInt();
            switch (choice){
                case 1:
                    insertMovie();
                    break;
                case 2:
                    showMovie();
                    break;
                case 3:
                    updateMovie();
                    break;
                case 4:
                    deleteMovie();
                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    System.exit(0);
                default:
                    System.out.println("Vui lòng chọn từ 1 đến 5");
            }
        }
    }

    public static int inputInt(){
        while (true){
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            }catch (NumberFormatException e){
                System.out.println("Vui lòng nhập một số nguyên. Vui lòng nhập lại!");
            }
        }
    }

    public static String inputNonEmptyString(String message){
        while (true){
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()){
                System.out.println("Không được để trống. Vui lòng nhập lại!");
            } else {
                return input;
            }
        }
    }

    public static void insertMovie(){
        String title = inputNonEmptyString("Nhập tiêu đề phim: ");
        String director = inputNonEmptyString("Nhập tên đạo diễn phim: ");

        System.out.print("Nhập năm phát hành: ");
        int year = inputInt();

        if (movieManagement.addMovie(title,director,year)){
            System.out.println("Thêm mới thành công!");
        } else {
            System.out.println("Thêm mới thất bại");
        }
    }

    public static void showMovie(){
        List<Movie> list = movieManagement.listMovies();

        if (list.isEmpty()){
            System.out.println("Chưa có bộ phim nào!");
        } else {
            list.stream().forEach(System.out::println);
        }
    }

    public static void updateMovie(){
        System.out.print("Nhập id của bộ phim cần sửa: ");
        int id = inputInt();

        String title = inputNonEmptyString("Nhập tiêu đề phim mới: ");
        String director = inputNonEmptyString("Nhập tên đạo diễn phim mới: ");
        System.out.print("Nhập năm phát hành mới : ");
        int year = inputInt();

        if (movieManagement.updateMovie(id,title,director,year)){
            System.out.println("Cập nhập thành công!");
        } else {
            System.out.println("Cập nhập thất bại!");
        }
    }

    public static void deleteMovie(){
        System.out.print("Nhập id của bộ phim cần xoá: ");
        int id = inputInt();

        if (movieManagement.deleteMovie(id)){
            System.out.println("Xoá thành công!");
        } else {
            System.out.println("Xoá thất bại!");
        }
    }

}