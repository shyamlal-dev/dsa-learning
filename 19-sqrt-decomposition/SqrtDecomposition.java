import java.util.Arrays;

public class SqrtDecomposition {
	public static void main(String[] args) {
		//given array
		int[] arr = {1, 3, 5, 2, 7, 6, 3, 1, 4, 8};
		int n = arr.length;
		
		//creating block array
		int sqrt = (int)Math.sqrt(n);
		int[] block = new int[sqrt + 1];
		
		//preprocessing : to find the sum in the given array from index 2 to 7
		int block_id = -1;
		int index = 0;
		while(block_id <= sqrt && index < n) {
			if(index % sqrt == 0) {
				block_id++;
			}
			block[block_id] += arr[index];
			index++;
		}
		System.out.println(Arrays.toString(block));
		System.out.println(sumQuery(arr, block, sqrt, 2, 7));
		update(arr, block, sqrt, 4, 10);
		System.out.println(Arrays.toString(block));
		System.out.println(sumQuery(arr, block, sqrt, 2, 7));
		
	}
	
	public static int sumQuery(int[] arr, int[] block, int sqrt, int left, int right) {
		int sum = 0;
		int index = left;
		//left 
		while(index >= 0 && index % sqrt != 0) {
			sum += arr[index];
			index++;
		}
		
		//middle
		while(index % sqrt == 0 && (index + sqrt - 1) <= right) {
			int block_id = index / sqrt;
			sum += block[block_id];
			index += sqrt;
		}
		
		//right
		while(index <= right) {
			sum += arr[index];
			index++;
		}
		
		return sum;
	}
	
	public static void update(int[] arr, int[] block, int sqrt, int index, int val) {
		int block_id = index / sqrt;
		block[block_id] += (val - arr[index]);
		arr[index] = val;
	}
	
}
