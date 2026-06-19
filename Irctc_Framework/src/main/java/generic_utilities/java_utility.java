package generic_utilities;

import java.util.Random;

public class java_utility {

		public int getRandomNumber() {
			Random random = new Random();
			int randomcount = random.nextInt(1000);
			return randomcount;

	}
		public long getTenDigitRandomNumber() {
			Random ran = new Random();
			long number = 10000000L + (long) (ran.nextDouble()* 9000000000L);
			return number;
}
}
