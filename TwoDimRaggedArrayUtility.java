import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
public class TwoDimRaggedArrayUtility {
	//1.	Method readFile – pass in a file and return a two-dimensional ragged array of doubles.
	public static double[][] readFile(File file) throws FileNotFoundException {
		String fileContents = "";
		Scanner scan = new Scanner(file);
		while(scan.hasNext()) {
			fileContents+=scan.nextLine() + "\n";
		}
		String[] rowsAsString = fileContents.split("\n");
		double[][] arr = new double[rowsAsString.length][];
		for(int i = 0; i<rowsAsString.length; i++) {
			String[] Cols = rowsAsString[i].split(" ");
			arr[i] = new double[Cols.length];
			for(int j = 0; j<Cols.length; j++) {
				arr [i][j] = Double.parseDouble(Cols[j]);
			}
		}
		return arr;
	}
	//2.	Method writeToFile – pass in a two-dimensional ragged array of doubles and a file; and writes the ragged array into the file. Each row is on a separate line and each double is separated by a space.
	public static void writeToFile(double[][] arr, File file) throws FileNotFoundException {
		PrintWriter writer = new PrintWriter(file);
		for (double[] element : arr) {
			for(int j = 0; j<element.length; j++) {
				writer.print(element[j] + "");
			}
			writer.println();
		}
	}
	//3.	Method getTotal – pass in a two-dimensional ragged array of doubles and returns the total of the elements in the array.
	public static double getTotal(double[][] arr) {
		double sum = 0;
		for (double[] element : arr) {
			for(int j = 0; j<element.length; j++) {
				sum+=element[j];
			}
		}
		return sum;
	}
	//4.	Method getAverage – pass in a two-dimensional ragged array of doubles and returns the average of the elements in the array (total/num of elements).
	public static double getAverage(double[][] arr) {
		double sum = 0;
		int count = 0;
		for (double[] element : arr) {
			for(int j = 0; j<element.length; j++) {
				sum+=element[j];
				count++;
			}
		}
		return sum/count;
	}
	//5.	Method getRowTotal – pass in a two-dimensional ragged array of doubles and a row index and returns the total of that row. Row index 0 is the first row in the array.
	public static double getRowTotal(double[][] arr, int index) {
		double sum = 0;
		for(int i = 0; i<arr[index].length; i++) {
			sum+=arr[index][i];
		}
		return sum;
	}
	//6.	Method getColumnTotal - pass in a two-dimensional ragged array of doubles and a column index and returns the total of that column. Column index 0 is the first column in the array. If a row doesn’t contain that column, it is not an error, that row will not participate in this method.
	public static double getColumnTotal(double[][] arr, int index) {
		double sum = 0;
		for (int i = 0; i<arr.length; i++) {
			if(arr[i].length>index) {
				sum+=arr[i][index];
			}
		}
		return sum;
	}
	//7.	Method getHighestInRow - pass in a two-dimensional ragged array of doubles and a row index and returns the largest element in that row. Row index 0 is the first row in the array.
	public static double getHighestInRow(double[][] arr, int index) {
		return arr[index][getHighestInRowIndex(arr, index)];
	}
	//8.	Method getHighestInRowIndex - pass in a two-dimensional ragged array of doubles and a row index and returns the index of the largest element in that row. Row index 0 is the first row in the array.
	public static int getHighestInRowIndex(double[][] arr, int index) {
		double max = Integer.MIN_VALUE;
		int loc = -1;
		for(int i = 0; i<arr[index].length; i++) {
			if(arr[index][i]>max) {
				max = arr[index][i];
				loc = i;
			}
		}
		return loc;
	}
	//9.	Method getLowestInRow - a two-dimensional ragged array of doubles and a row index and returns the smallest element in that row. Row index 0 is the first row in the array.
	public static double getLowestInRow(double[][]arr, int index) {
		return arr[index][getLowestInRowIndex(arr, index)];
	}
	//10.	Method getLowestInRowIndex - a two-dimensional ragged array of doubles and a row index and returns the index of the smallest element in that row. Row index 0 is the first row in the array.
	public static int getLowestInRowIndex(double[][]arr, int index) {
		double min = Integer.MAX_VALUE;
		int loc = -1;
		for(int i = 0; i<arr.length; i++) {
			if(arr[index][i]<min) {
				min = arr[index][i];
				loc = i;
			}
		}
		return loc;
	}
	//11.	Method getHighestInColumn - pass in a two-dimensional ragged array of doubles and a column index and returns the largest element in that column. Column index 0 is the first column in the array. If a row doesn’t contain that column, it is not an error, that row will not participate in this method.
	public static double getHighestInColumn(double[][]arr, int index) {
		return arr[getHighestInColumnIndex(arr, index)][index];
	}
	//12.	Method getHighestInColumnIndex - pass in a two-dimensional ragged array of doubles and a column index and returns the index of the largest element in that column. Column index 0 is the first column in the array. If a row doesn’t contain that column, it is not an error, that row will not participate in this method.
	public static int getHighestInColumnIndex(double[][]arr, int index) {
		double max = Integer.MIN_VALUE;
		int loc = -1;
		for(int i = 0; i<arr.length; i++) {
			if(arr[i].length>index) {
				if(arr[i][index]>max) {
					max = arr[i][index];
					loc = i;
				}
			}
		}
		return loc;
	}
	//13.	Method getLowestInColumn - pass in a two-dimensional ragged array of doubles and a column index and returns the smallest element in that column. Column index 0 is the first column in the array. If a row doesn’t contain that column, it is not an error, that row will not participate in this method.
	public static double getLowestInColumn(double[][]arr, int index) {
		return arr[getLowestInColumnIndex(arr, index)][index];
	}
	//14.	Method getLowestInColumnIndex - pass in a two-dimensional ragged array of doubles and a column index and returns the index of the smallest element in that column. Column index 0 is the first column in the array. If a row doesn’t contain that column, it is not an error, that row will not participate in this method.
	public static int getLowestInColumnIndex(double[][]arr, int index) {
		double min = Integer.MAX_VALUE;
		int loc = -1;
		for(int i = 0; i<arr.length; i++) {
			if(arr[i].length>index) {
				if(arr[i][index]<min) {
					min = arr[i][index];
					loc = i;
				}
			}
		}
		return loc;
	}
	//15.	Method getHighestInArray - pass in a two-dimensional ragged array of doubles and returns the largest element in the array.
	public static double getHighestInArray(double[][]arr) {
		double max = Integer.MIN_VALUE;
		for (double[] element : arr) {
			for(int j = 0; j<element.length; j++) {
				if(element[j]>max) {
					max = element[j];
				}
			}
		}
		return max;
	}
	//16.	Method getLowestInArray - pass in a two-dimensional ragged array of doubles and returns the smallest element in the array.
	public static double getLowestInArray(double[][]arr) {
		double min = Integer.MAX_VALUE;
		for (double[] element : arr) {
			for(int j = 0; j<element.length; j++) {
				if(element[j]<min) {
					min = element[j];
				}
			}
		}
		return min;
	}
}
