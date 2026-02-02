import java.util.Scanner;
import java.util.Random;

public class Air {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter city name: ");
        String city = sc.nextLine();

        // Generate a mock AQI value between 0 and 300
        Random rand = new Random();
        int aqi = rand.nextInt(301);

        System.out.println("Estimated AQI for " + city + ": " + aqi);

        // Classify AQI
        if (aqi <= 50) System.out.println("Air Quality: Good");
        else if (aqi <= 100) System.out.println("Air Quality: Moderate");
        else if (aqi <= 150) System.out.println("Air Quality: Unhealthy for Sensitive Groups");
        else if (aqi <= 200) System.out.println("Air Quality: Unhealthy");
        else System.out.println("Air Quality: Very Unhealthy");
    }
}