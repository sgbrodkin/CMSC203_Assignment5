
public class HolidayBonus{
//Three constant values of bonus amounts; the bonus amount for the store with the highest sales in a category, the bonus amount for the store with the lowest sales in a category and bonus amount for all other stores.
	static final double BIG_BONUS = 5000;
	static final double DEFAULT_BONUS = 2000;
	static final double SMALL_BONUS = 1000;
	//	1.	Method calculateHolidayBonus – pass in a two-dimensional ragged array of doubles. It will return an array of doubles which represents the holiday bonuses for each of the stores in the district. The first entry in the returned array [0] will represent the holiday bonus for the store at [0] in the two-dimensional ragged array of doubles. You will be using methods from the TwoDimRaggedArrayUtility when needed.
	public static double[] calculateHolidayBonus(double[][] arr) {
		double[] bonuses = new double[arr.length];
		for(int i = 0; i<arr.length; i++) {
			bonuses[i] = 0;
			for(int j = 0; j<arr[i].length; j++) {
				if(arr[i][j]>0) {
					if(arr[i][j]==TwoDimRaggedArrayUtility.getHighestInColumn(arr, j)) {
						bonuses[i]+=BIG_BONUS;
					} else if(arr[i][j]==TwoDimRaggedArrayUtility.getLowestInColumn(arr, j)) {
						bonuses[i]+=SMALL_BONUS;
					} else {
						bonuses[i]+=DEFAULT_BONUS;
					}
				}
			}
		}
		return bonuses;
	}
	//2.	Method calculateTotalHolidayBonus – pass in a two-dimensional ragged array of doubles. It will return a double which represents the total of all Holiday Bonuses for the District. You will be using methods from the TwoDimRaggedArrayUtility when needed.
	public static double calculateTotalHolidayBonus(double[][] arr){
		double[] bonuses = calculateHolidayBonus(arr);
		double total = 0;
		for(int i = 0; i<bonuses.length; i++) {
			total+=bonuses[i];
		}
		return total;
	}
}