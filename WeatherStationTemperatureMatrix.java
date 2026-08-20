package vn.edu.rikkei.session04.ex03;
import java.util.Scanner;
public class WeatherStationTemperatureMatrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[][] tempMatrix = new double[7][3];

        System.out.println("--- NHẬP DỮ LIỆU QUAN TRẮC NHIỆT ĐỘ 7 NGÀY (7x3) ---");
        for (int i = 0; i < 7; i++) {
            String dayName = (i == 6) ? "Chủ nhật" : "Thứ " + (i + 2);
            System.out.printf("[Ngày %d - %s]\n", i + 1, dayName);

            System.out.print("Sáng: ");
            tempMatrix[i][0] = Double.parseDouble(scanner.nextLine());
            System.out.print("Trưa: ");
            tempMatrix[i][1] = Double.parseDouble(scanner.nextLine());
            System.out.print("Tối: ");
            tempMatrix[i][2] = Double.parseDouble(scanner.nextLine());
        }

        System.out.println("\n+---------------------------------------------------------------+");
        System.out.println("|              BẢN ĐỒ NHIỆT ĐỘ KHÍ TƯỢNG TUẦN (7x3)             |");
        System.out.println("+---------------------------------------------------------------+");
        System.out.printf("| %-10s | %-10s | %-10s | %-10s | %-10s |\n", "Ngày", "Sáng 06h", "Trưa 12h", "Tối 18h", "TB Ngày");
        System.out.println("+---------------------------------------------------------------+");

        double[] colSum = new double[3];
        double totalSum = 0;

        for (int i = 0; i < 7; i++) {
            String dayName = (i == 6) ? "Chủ nhật" : "Thứ " + (i + 2);
            double rowSum = 0;

            for (int j = 0; j < 3; j++) {
                rowSum += tempMatrix[i][j];
                colSum[j] += tempMatrix[i][j];
                totalSum += tempMatrix[i][j];
            }

            double rowAvg = rowSum / 3;
            System.out.printf("| %-10s | %6.2f °C | %6.2f °C | %6.2f °C | %6.2f °C |\n",
                    dayName, tempMatrix[i][0], tempMatrix[i][1], tempMatrix[i][2], rowAvg);
        }

        System.out.println("+---------------------------------------------------------------+");

        double avgMorning = colSum[0] / 7;
        double avgNoon = colSum[1] / 7;
        double avgEvening = colSum[2] / 7;
        double avgTotal = totalSum / 21;

        System.out.printf("| %-10s | %6.2f °C | %6.2f °C | %6.2f °C | %6.2f °C |\n",
                "TB CẢ TUẦN", avgMorning, avgNoon, avgEvening, avgTotal);
        System.out.println("+---------------------------------------------------------------+");

        scanner.close();
    }
}
