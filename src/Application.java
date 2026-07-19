import dao.IMoviesDao;
import dao.MoveisImplement;
import model.Movies;
import util.ConnectionDB;

import java.sql.Connection;
import java.sql.SQLOutput;
import java.time.Year;
import java.util.List;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        IMoviesDao movieDao = new MoveisImplement();
        while (choice != 5){
            System.out.println("=============");
            System.out.println("Chức năng: ");
            System.out.println("1. Thêm phim");
            System.out.println("2. Liệt kê phim");
            System.out.println("3. Sửa phim");
            System.out.println("4. Xóa phim");
            System.out.println("5. Thoát");
            System.out.println("=============");

            while (true) {
                try {
                    System.out.print("Mời nhập chức năng: ");
                    choice = Integer.parseInt(sc.nextLine());
                    break;
                } catch (Exception e) {
                    System.out.println("Vui lòng nhập vào số nguyên.");
                }
            }

            switch (choice) {

                case 1:
                    System.out.print("Mời nhập tên phim: ");
                    String new_title = sc.nextLine();
                    java.time.Year new_year;
                    while (true) {
                        try {
                            System.out.print("nhập năm phát hành: ");
                            new_year = Year.parse(sc.nextLine());
                            if(new_year.getValue() < 1000 || new_year.getValue() > 2026) {
                                throw new Exception();
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("Vui lÒng nhập vào năm");
                        }
                    }

                    System.out.print("tác giả: ");
                    String new_derector = sc.nextLine();
                    System.out.print("thể loại: ");
                    String new_genre = sc.nextLine();
                    Movies movie = new Movies(null, new_title, new_year, new_derector, new_genre);
                    movieDao.addMovie(movie);
                    System.out.println("Thêm mới thành công!");
                    break;
                case 2:
                    List<Movies> movieArr = movieDao.listMovies();
                    for (Movies x : movieArr) {
                        x.showProfile();
                    }
                    break;
                case 3:
                    System.out.print("Mời nhập mã phim cần sửa: ");
                    int updateId = Integer.parseInt(sc.nextLine());
                    System.out.print("tên phim: ");
                    String updateName = sc.nextLine();
                    System.out.print("năm phát hành: ");
                    java.time.Year updateYear = Year.parse(sc.nextLine());
                    System.out.print("tác giả: ");
                    String updateDerector = sc.nextLine();
                    System.out.print("thể loại: ");
                    String updateGenre = sc.nextLine();
                    Movies updateMovie = new Movies(updateId, updateName, updateYear, updateDerector, updateGenre);
                    movieDao.updateMovies(updateMovie);
                    System.out.println("Sửa thành công!");
                    break;
                case 4:
                    int deleteId;
                    while (true) {
                        try {
                            System.out.print("Mời nhập mã phim cần xóa: ");
                            deleteId = Integer.parseInt(sc.nextLine());
                            List<Movies> arr = movieDao.listMovies();
                            for (Movies x : arr) {
                                if(x.getId() == deleteId) {
                                    break;
                                } else {
                                    throw new Exception();
                                }
                            }
                            break;
                        } catch (Exception e) {
                            System.out.println("id không hợp lệ");
                        }
                    }
                    movieDao.deleteMovie(deleteId);
                    System.out.println("Xóa thành công!");
                    break;
                case 5:
                    System.out.println("Thoát chương trình");
                    break;
                default:
                    System.out.println("Lựa chọn không chính xác.");
                    break;
            }
        }



    }
}
