package bst;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;

import org.junit.Before;
import org.junit.Test;

/**
 * Testes unitários (JUnit 4) para a BSTImpl.
 *
 * Árvore usada na maioria dos testes (inserção na ordem 50,30,70,20,40,60,80,35,45,65):
 *
 *             50
 *           /    \
 *         30      70
 *        /  \    /  \
 *      20   40  60   80
 *          /  \   \
 *        35   45   65
 */
public class BSTImplTest {

	private BSTImpl empty;
	private BSTImpl tree;

	@Before
	public void setUp() {
		empty = new BSTImpl();
		tree = new BSTImpl();
		for (int v : new int[] { 50, 30, 70, 20, 40, 60, 80, 35, 45, 65 }) {
			tree.insert(v);
		}
	}

	// ---------- isEmpty / size / height ----------

	@Test
	public void isEmpty_arvoreNovaEstaVazia() {
		assertTrue(empty.isEmpty());
	}

	@Test
	public void isEmpty_aposInserirNaoEstaVazia() {
		empty.insert(1);
		assertFalse(empty.isEmpty());
	}

	@Test
	public void isEmpty_aposRemoverTudoVoltaAFicarVazia() {
		empty.insert(1);
		empty.remove(1);
		assertTrue(empty.isEmpty());
	}

	@Test
	public void size_arvoreVaziaTemZeroNos() {
		assertEquals(0, empty.size());
	}

	@Test
	public void size_contaTodosOsNos() {
		assertEquals(10, tree.size());
	}

	@Test
	public void size_naoContaDuplicatas() {
		tree.insert(50);
		tree.insert(20);
		assertEquals(10, tree.size());
	}

	@Test
	public void size_diminuiAposRemocao() {
		tree.remove(50);
		assertEquals(9, tree.size());
	}

	@Test
	public void height_arvoreVaziaEMenosUm() {
		assertEquals(-1, empty.height());
	}

	@Test
	public void height_apenasRaizEZero() {
		empty.insert(10);
		assertEquals(0, empty.height());
	}

	@Test
	public void height_arvoreBalanceada() {
		assertEquals(3, tree.height());
	}

	@Test
	public void height_arvoreDegeneradaDireita() {
		for (int i = 1; i <= 5; i++) {
			empty.insert(i);
		}
		assertEquals(4, empty.height());
	}

	@Test
	public void height_arvoreDegeneradaEsquerda() {
		for (int i = 5; i >= 1; i--) {
			empty.insert(i);
		}
		assertEquals(4, empty.height());
	}

	// ---------- insert ----------

	@Test
	public void insert_primeiroValorViraRaiz() {
		empty.insert(42);
		assertEquals(Arrays.asList(42), empty.bfs());
		assertNull(empty.search(42).getParent());
	}

	@Test
	public void insert_menorVaiParaEsquerdaEMaiorParaDireita() {
		empty.insert(10);
		empty.insert(5);
		empty.insert(15);
		Node root = empty.search(10);
		assertEquals(Integer.valueOf(5), root.getLeft().getValue());
		assertEquals(Integer.valueOf(15), root.getRight().getValue());
	}

	@Test
	public void insert_defineOPaiCorretamente() {
		Node n35 = tree.search(35);
		Node n40 = tree.search(40);
		assertSame(n40, n35.getParent());
		assertSame(tree.search(30), n40.getParent());
		assertNull(tree.search(50).getParent());
	}

	@Test
	public void insert_ignoraDuplicata() {
		tree.insert(40);
		assertEquals(10, tree.size());
		assertArrayEquals(new Integer[] { 20, 30, 35, 40, 45, 50, 60, 65, 70, 80 }, tree.order());
	}

	@Test
	public void insert_ignoraNull() {
		empty.insert(null);
		assertTrue(empty.isEmpty());
	}

	@Test
	public void insert_estruturaPorNiveis() {
		assertEquals(Arrays.asList(50, 30, 70, 20, 40, 60, 80, 35, 45, 65), tree.bfs());
	}

	// ---------- search ----------

	@Test
	public void search_encontraRaiz() {
		Node n = tree.search(50);
		assertNotNull(n);
		assertEquals(Integer.valueOf(50), n.getValue());
	}

	@Test
	public void search_encontraFolha() {
		Node n = tree.search(65);
		assertNotNull(n);
		assertEquals(Integer.valueOf(65), n.getValue());
	}

	@Test
	public void search_encontraTodosOsValores() {
		for (int v : new int[] { 50, 30, 70, 20, 40, 60, 80, 35, 45, 65 }) {
			assertNotNull("deveria achar " + v, tree.search(v));
			assertEquals(Integer.valueOf(v), tree.search(v).getValue());
		}
	}

	@Test
	public void search_valorInexistenteRetornaNull() {
		assertNull(tree.search(99));
		assertNull(tree.search(0));
		assertNull(tree.search(55));
	}

	@Test
	public void search_emArvoreVaziaRetornaNull() {
		assertNull(empty.search(1));
	}

	@Test
	public void search_nullRetornaNull() {
		assertNull(tree.search(null));
	}

	// ---------- minimum / maximum ----------

	@Test
	public void minimum_daArvoreInteira() {
		assertEquals(Integer.valueOf(20), tree.minimum(tree.search(50)).getValue());
	}

	@Test
	public void minimum_deSubarvore() {
		assertEquals(Integer.valueOf(60), tree.minimum(tree.search(70)).getValue());
		assertEquals(Integer.valueOf(35), tree.minimum(tree.search(40)).getValue());
	}

	@Test
	public void minimum_deFolhaEElaMesma() {
		Node leaf = tree.search(20);
		assertSame(leaf, tree.minimum(leaf));
	}

	@Test
	public void minimum_deNullRetornaNull() {
		assertNull(tree.minimum(null));
	}

	@Test
	public void maximum_daArvoreInteira() {
		assertEquals(Integer.valueOf(80), tree.maximum(tree.search(50)).getValue());
	}

	@Test
	public void maximum_deSubarvore() {
		assertEquals(Integer.valueOf(65), tree.maximum(tree.search(60)).getValue());
		assertEquals(Integer.valueOf(45), tree.maximum(tree.search(30)).getValue());
	}

	@Test
	public void maximum_deFolhaEElaMesma() {
		Node leaf = tree.search(80);
		assertSame(leaf, tree.maximum(leaf));
	}

	@Test
	public void maximum_deNullRetornaNull() {
		assertNull(tree.maximum(null));
	}

	// ---------- sucessor ----------

	@Test
	public void sucessor_comFilhoDireitoEMinimoDaSubarvoreDireita() {
		assertEquals(Integer.valueOf(60), tree.sucessor(tree.search(50)).getValue());
		assertEquals(Integer.valueOf(35), tree.sucessor(tree.search(30)).getValue());
	}

	@Test
	public void sucessor_semFilhoDireitoSobeAteAncestral() {
		assertEquals(Integer.valueOf(50), tree.sucessor(tree.search(45)).getValue());
		assertEquals(Integer.valueOf(40), tree.sucessor(tree.search(35)).getValue());
		assertEquals(Integer.valueOf(70), tree.sucessor(tree.search(65)).getValue());
		assertEquals(Integer.valueOf(30), tree.sucessor(tree.search(20)).getValue());
	}

	@Test
	public void sucessor_domaiorValorEhNull() {
		assertNull(tree.sucessor(tree.search(80)));
	}

	@Test
	public void sucessor_deNullEhNull() {
		assertNull(tree.sucessor(null));
	}

	@Test
	public void sucessor_percorrendoTudoGeraOrdemCrescente() {
		Node n = tree.minimum(tree.search(50));
		Integer[] esperado = { 20, 30, 35, 40, 45, 50, 60, 65, 70, 80 };
		for (Integer v : esperado) {
			assertNotNull(n);
			assertEquals(v, n.getValue());
			n = tree.sucessor(n);
		}
		assertNull(n);
	}

	// ---------- predecessor ----------

	@Test
	public void predecessor_comFilhoEsquerdoEMaximoDaSubarvoreEsquerda() {
		assertEquals(Integer.valueOf(45), tree.predecessor(tree.search(50)).getValue());
		assertEquals(Integer.valueOf(20), tree.predecessor(tree.search(30)).getValue());
	}

	@Test
	public void predecessor_semFilhoEsquerdoSobeAteAncestral() {
		assertEquals(Integer.valueOf(30), tree.predecessor(tree.search(35)).getValue());
		assertEquals(Integer.valueOf(50), tree.predecessor(tree.search(60)).getValue());
		assertEquals(Integer.valueOf(60), tree.predecessor(tree.search(65)).getValue());
		assertEquals(Integer.valueOf(70), tree.predecessor(tree.search(80)).getValue());
	}

	@Test
	public void predecessor_domenorValorEhNull() {
		assertNull(tree.predecessor(tree.search(20)));
	}

	@Test
	public void predecessor_deNullEhNull() {
		assertNull(tree.predecessor(null));
	}

	@Test
	public void predecessor_percorrendoTudoGeraOrdemDecrescente() {
		Node n = tree.maximum(tree.search(50));
		Integer[] esperado = { 80, 70, 65, 60, 50, 45, 40, 35, 30, 20 };
		for (Integer v : esperado) {
			assertNotNull(n);
			assertEquals(v, n.getValue());
			n = tree.predecessor(n);
		}
		assertNull(n);
	}

	// ---------- remove ----------

	@Test
	public void remove_folha() {
		tree.remove(20);
		assertNull(tree.search(20));
		assertNull(tree.search(30).getLeft());
		assertEquals(9, tree.size());
		assertArrayEquals(new Integer[] { 30, 35, 40, 45, 50, 60, 65, 70, 80 }, tree.order());
	}

	@Test
	public void remove_noComApenasFilhoDireito() {
		tree.remove(60); // tem somente o filho 65 à direita
		assertNull(tree.search(60));
		Node n70 = tree.search(70);
		Node n65 = tree.search(65);
		assertSame(n65, n70.getLeft());
		assertSame(n70, n65.getParent());
		assertArrayEquals(new Integer[] { 20, 30, 35, 40, 45, 50, 65, 70, 80 }, tree.order());
	}

	@Test
	public void remove_noComApenasFilhoEsquerdo() {
		empty.insert(10);
		empty.insert(5);
		empty.insert(3);
		empty.remove(5);
		assertSame(empty.search(3), empty.search(10).getLeft());
		assertSame(empty.search(10), empty.search(3).getParent());
		assertArrayEquals(new Integer[] { 3, 10 }, empty.order());
	}

	@Test
	public void remove_noComDoisFilhos() {
		tree.remove(30);
		assertNull(tree.search(30));
		assertEquals(9, tree.size());
		assertArrayEquals(new Integer[] { 20, 35, 40, 45, 50, 60, 65, 70, 80 }, tree.order());
		assertEquals(Arrays.asList(50, 35, 70, 20, 40, 60, 80, 45, 65), tree.bfs());
	}

	@Test
	public void remove_raizComDoisFilhos() {
		tree.remove(50);
		assertNull(tree.search(50));
		assertEquals(Arrays.asList(60, 30, 70, 20, 40, 65, 80, 35, 45), tree.bfs());
		assertNull(tree.search(60).getParent());
	}

	@Test
	public void remove_raizSemFilhosEsvaziaArvore() {
		empty.insert(7);
		empty.remove(7);
		assertTrue(empty.isEmpty());
		assertEquals(0, empty.size());
		assertEquals(-1, empty.height());
	}

	@Test
	public void remove_raizComApenasUmFilho() {
		empty.insert(10);
		empty.insert(5);
		empty.remove(10);
		assertEquals(Arrays.asList(5), empty.bfs());
		assertNull(empty.search(5).getParent());
	}

	@Test
	public void remove_valorInexistenteNaoAlteraArvore() {
		tree.remove(999);
		assertEquals(10, tree.size());
		assertArrayEquals(new Integer[] { 20, 30, 35, 40, 45, 50, 60, 65, 70, 80 }, tree.order());
	}

	@Test
	public void remove_emArvoreVaziaNaoFalha() {
		empty.remove(1);
		assertTrue(empty.isEmpty());
	}

	@Test
	public void remove_nullNaoFalha() {
		tree.remove(null);
		assertEquals(10, tree.size());
	}

	@Test
	public void remove_todosOsNosAteEsvaziar() {
		for (int v : new int[] { 50, 30, 70, 20, 40, 60, 80, 35, 45, 65 }) {
			tree.remove(v);
			assertNull(tree.search(v));
		}
		assertTrue(tree.isEmpty());
		assertEquals(0, tree.size());
	}

	@Test
	public void remove_mantemPropriedadeDaBSTEPonteirosDePai() {
		tree.remove(30);
		tree.remove(70);
		Integer[] ordem = tree.order();
		Integer[] ordenado = ordem.clone();
		Arrays.sort(ordenado);
		assertArrayEquals(ordenado, ordem);
		for (Integer v : ordem) {
			Node n = tree.search(v);
			if (n.getLeft() != null) {
				assertSame(n, n.getLeft().getParent());
			}
			if (n.getRight() != null) {
				assertSame(n, n.getRight().getParent());
			}
		}
	}

	@Test
	public void remove_podeReinserirValorRemovido() {
		tree.remove(40);
		tree.insert(40);
		assertNotNull(tree.search(40));
		assertEquals(10, tree.size());
	}

	// ---------- percursos ----------

	@Test
	public void preOrder_correto() {
		assertArrayEquals(new Integer[] { 50, 30, 20, 40, 35, 45, 70, 60, 65, 80 }, tree.preOrder());
	}

	@Test
	public void order_correto() {
		assertArrayEquals(new Integer[] { 20, 30, 35, 40, 45, 50, 60, 65, 70, 80 }, tree.order());
	}

	@Test
	public void postOrder_correto() {
		assertArrayEquals(new Integer[] { 20, 35, 45, 40, 30, 65, 60, 80, 70, 50 }, tree.postOrder());
	}

	@Test
	public void percursos_arvoreVaziaRetornamVetorVazio() {
		assertEquals(0, empty.preOrder().length);
		assertEquals(0, empty.order().length);
		assertEquals(0, empty.postOrder().length);
	}

	@Test
	public void percursos_umUnicoNo() {
		empty.insert(9);
		assertArrayEquals(new Integer[] { 9 }, empty.preOrder());
		assertArrayEquals(new Integer[] { 9 }, empty.order());
		assertArrayEquals(new Integer[] { 9 }, empty.postOrder());
	}

	@Test
	public void order_semprePodeSerOrdenadoMesmoComInsercaoAleatoria() {
		int[] valores = { 8, 3, 10, 1, 6, 14, 4, 7, 13, 2, 9, 5, 12, 11 };
		for (int v : valores) {
			empty.insert(v);
		}
		Integer[] esperado = new Integer[valores.length];
		int[] copia = valores.clone();
		Arrays.sort(copia);
		for (int i = 0; i < copia.length; i++) {
			esperado[i] = copia[i];
		}
		assertArrayEquals(esperado, empty.order());
		assertEquals(valores.length, empty.size());
	}

	// ---------- bfs (método brinde) ----------

	@Test
	public void bfs_arvoreVaziaRetornaListaVazia() {
		assertTrue(empty.bfs().isEmpty());
	}
}