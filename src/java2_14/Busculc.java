package java2_14;

public class Busculc {

	void fare(double age,double distance){
		double busFare =0;
		if(age < 6) {
			 busFare = 0;
		}if(age < 12 && age > 6) {
			busFare = (100 * distance) / 2;
		}if(age >= 65) {
			busFare = (100 * distance) -150;
			if(busFare < 0) {
				busFare = 0;
			}
		}else {
			busFare = 100*distance;
		}
		System.out.println(busFare + "円");
	}
}
