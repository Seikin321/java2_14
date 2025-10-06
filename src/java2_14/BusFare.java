package java2_14;
import java.util.Scanner;
public class BusFare {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		Busculc busculc = new Busculc();
		System.out.println("年齢を入力してください");
		int inputAge = scanner.nextInt();
		System.out.println("移動距離を入力してください");
		double inputDistance = scanner.nextDouble();
		busculc.fare(inputAge,inputDistance);
		scanner.close();
	}

}
