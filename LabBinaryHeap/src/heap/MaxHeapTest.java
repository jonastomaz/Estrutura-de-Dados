package heap;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Random;

import org.junit.Test;

public class MaxHeapTest {

	/** Verifica se nenhum filho é maior que o seu pai. */
	private void assertMaxHeap(int[] a) {
		for (int i = 1; i < a.length; i++) {
			assertTrue("Violação no índice " + i, a[(i - 1) / 2] >= a[i]);
		}
	}

	@Test
	public void novaHeapEstaVazia() {
		MaxHeap heap = new MaxHeap(10);
		assertTrue(heap.isEmpty());
		assertArrayEquals(new int[0], heap.toArray());
	}

	@Test(expected = IllegalArgumentException.class)
	public void capacidadeNegativaLancaExcecao() {
		new MaxHeap(-1);
	}

	@Test(expected = NoSuchElementException.class)
	public void peekEmHeapVaziaLancaExcecao() {
		new MaxHeap(1).peek();
	}

	@Test(expected = NoSuchElementException.class)
	public void extractMaxEmHeapVaziaLancaExcecao() {
		new MaxHeap(1).extractMax();
	}

	@Test
	public void calculaIndicesDeFilhosEPai() {
		MaxHeap heap = new MaxHeap(1);
		assertEquals(1, heap.left(0));
		assertEquals(2, heap.right(0));
		assertEquals(7, heap.left(3));
		assertEquals(8, heap.right(3));
		assertEquals(1, heap.parent(3));
		assertEquals(1, heap.parent(4));
		assertEquals(0, heap.parent(0));
	}

	@Test
	public void insertMantemOMaximoNaRaiz() {
		MaxHeap heap = new MaxHeap(5);
		heap.insert(10);
		heap.insert(30);
		heap.insert(20);
		heap.insert(40);
		assertFalse(heap.isEmpty());
		assertEquals(40, heap.peek());
		assertArrayEquals(new int[] { 40, 30, 20, 10 }, heap.toArray());
	}

	@Test
	public void insertRedimensionaInclusiveComCapacidadeZero() {
		MaxHeap heap = new MaxHeap(0);
		for (int i = 1; i <= 100; i++) {
			heap.insert(i);
		}
		assertEquals(100, heap.toArray().length);
		assertEquals(100, heap.peek());
		assertMaxHeap(heap.toArray());
	}

	@Test
	public void extractMaxRetornaEmOrdemDecrescente() {
		MaxHeap heap = new MaxHeap(new int[] { 5, -2, 9, 5, 0 });
		for (int esperado : new int[] { 9, 5, 5, 0, -2 }) {
			assertEquals(esperado, heap.extractMax());
			assertMaxHeap(heap.toArray());
		}
		assertTrue(heap.isEmpty());
	}

	@Test
	public void construtorComArrayNaoAlteraOOriginal() {
		int[] original = { 4, 1, 3, 2, 16, 9, 10, 14, 8, 7 };
		int[] copia = original.clone();
		MaxHeap heap = new MaxHeap(original);
		assertArrayEquals(new int[] { 16, 14, 10, 8, 7, 9, 3, 2, 4, 1 }, heap.toArray());
		assertArrayEquals(copia, original);
		heap.insert(20);
		assertEquals(20, heap.peek());
	}

	@Test
	public void buildMaxHeapSubstituiOConteudo() {
		MaxHeap heap = new MaxHeap(new int[] { 100, 200 });
		heap.buildMaxHeap(new int[] { 1, 3, 2 });
		assertArrayEquals(new int[] { 3, 1, 2 }, heap.toArray());
	}

	@Test
	public void toArrayDevolveCopia() {
		MaxHeap heap = new MaxHeap(new int[] { 1, 2, 3 });
		heap.toArray()[0] = -50;
		assertEquals(3, heap.peek());
	}

	@Test
	public void heapsortOrdenaSemAlterarEntradaNemHeap() {
		MaxHeap heap = new MaxHeap(new int[] { 7, 8 });
		int[] entrada = { 3, -1, 3, 10, 0 };
		assertArrayEquals(new int[] { -1, 0, 3, 3, 10 }, heap.heapsort(entrada));
		assertArrayEquals(new int[] { 3, -1, 3, 10, 0 }, entrada);
		assertArrayEquals(new int[] { 8, 7 }, heap.toArray());
	}

	@Test
	public void heapsortTrataVazioEUnitario() {
		MaxHeap heap = new MaxHeap(0);
		assertArrayEquals(new int[0], heap.heapsort(new int[0]));
		assertArrayEquals(new int[] { 1 }, heap.heapsort(new int[] { 1 }));
	}

	@Test
	public void heapsortComArraysAleatorios() {
		Random random = new Random(42);
		MaxHeap heap = new MaxHeap(0);
		for (int caso = 0; caso < 200; caso++) {
			int[] entrada = random.ints(random.nextInt(100)).toArray();
			int[] esperado = entrada.clone();
			Arrays.sort(esperado);
			assertArrayEquals(esperado, heap.heapsort(entrada));
		}
	}
}