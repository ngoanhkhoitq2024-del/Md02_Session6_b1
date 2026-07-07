import java.util.Scanner;

public class Session_6_b1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(scanner.nextLine());
        double[] scores = new double[n];
        double sum = 0;

        do {
            System.out.println("\n********************QUẢN LÝ ĐIỂM SV********************");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    for (int i = 0; i<n; i++) {
                        do {
                            System.out.printf("Nhập điểm cho sinh viên %d: ", i + 1);
                            scores[i] = Double.parseDouble(scanner.nextLine());
                            sum += scores[i];
                            if (scores[i] < 0 || scores[i] > 10)
                                System.out.println("Điểm không hợp lệ. Vui lòng nhập lại");
                        } while (scores[i] < 0 || scores[i] > 10);
                    }
                    break;
                case 2:
                    for (int i = 0; i<n; i++) {
                        System.out.printf("Điểm của sinh viên %d: %.2f ", i+1, scores[i]);
                        System.out.println();
                    }
                    break;
                case 3:  // Tính điểm trung bình của các sinh viên
                    double avgScore = sum / n;
                    System.out.printf("Điểm trung bình của các sinh viên là: %.2f", avgScore);
                    System.out.println();
                    break;
                case 4:  // Tìm điểm cao nhất và thấp nhất
                    double maxScore = scores[0];
                    double minScore = scores[0];
                    for (int i = 0; i<n; i++) {
                        if (scores[i] >= maxScore)
                            maxScore = scores[i];
                        if (scores[i] <= minScore)
                            minScore = scores[i];
                    }
                    System.out.println("Điểm cao nhất là: " + maxScore);
                    System.out.println("Điểm thấp nhất là: " + minScore);
                    break;
                case 5:  // Đếm số lượng sinh viên đạt và trượt
                    int countPass = 0;
                    int countFail = 0;
                    for (int i = 0; i<n; i++) {
                        if (scores[i] >= 5) countPass++;
                        else countFail++;
                    }
                    System.out.println("Số lượng sinh viên đạt là: " + countPass);
                    System.out.println("Số lượng sinh viên trượt là: " + countFail);
                    break;
                case 6:  // Sắp xếp điểm tăng dần
                    for (int i = 0; i<n-1; i++) {
                        for (int j = i+1; j<n; j++) {
                            if (scores[i] >= scores[j]) {
                                double temp = scores[i];
                                scores[i] = scores[j];
                                scores[j] = temp;
                            }
                        }
                    }
                    System.out.print("Điểm sau khi sắp xếp tăng dần là: ");
                    for (int i = 0; i<n; i++)
                      System.out.print(scores[i] + "   ");
                    System.out.println();
                    break;
                case 7:  // Thống kê số lượng sinh viên giỏi và xuất sắc
                    int cntGoodScore = 0;
                    for (int i = 0; i<n; i++) {
                        if (scores[i] >= 8) cntGoodScore++;
                    }
                    System.out.println("Số lượng sinh viên giỏi và xuất sắc là: " + cntGoodScore);
                    break;
                case 8:
                    System.out.println("Thoát chương trình");
                    return;
            }
        } while (true);
    }
}
