import java.util.ArrayList;

public class Main {
	public static void main(String[] args) throws Exception {
		Heap<Integer> heap = new Heap<>();
		heap.insert(11);
		heap.insert(14);
		heap.insert(19);
		heap.insert(43);
		heap.insert(1);
		heap.insert(5);
		
		//System.out.println(heap.remove());

    ArrayList list = heap.heapSort();
    System.out.println(list);
	}
}
