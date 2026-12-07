package heap;

public interface Heap_IF {
	public int peek();
	public boolean isEmpty();
	public int left(int i);
	public int right(int i);
	public int parent(int i);
	public void insert(int valor);
	public int extractMax();
	public int[] heapsort(int[] array);
	public void buildMaxHeap(int[] array);
	public int[] toArray();
}
