package lab_ordenacao;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;

import org.junit.Before;
import org.junit.Test;

public class Teste{

	private Ordenacao ordenacao;

	@Before
	public void setUp() {
		ordenacao = new Ordenacao();
	}

	// ---------------------------------------------------------------
	// Auxiliares
	// ---------------------------------------------------------------

	private Pessoa p(String nome, int idade, String cor) {
		return new Pessoa(nome, idade, cor);
	}

	/** Vetor do exemplo do enunciado. */
	private Pessoa[] vetorEnunciado() {
		return new Pessoa[] { p("Tereza", 22, "Amarelo"), p("Millena", 20, "Preto"),
				p("Andre", 20, "Vermelho"), p("Rafael", 19, "Verde") };
	}

	private Pessoa[] vetorEnunciadoOrdenado() {
		return new Pessoa[] { p("Rafael", 19, "Verde"), p("Andre", 20, "Vermelho"),
				p("Millena", 20, "Preto"), p("Tereza", 22, "Amarelo") };
	}

	/** Compara nome, idade e cor, posição por posição. */
	private void assertMesmoConteudo(Pessoa[] esperado, Pessoa[] atual) {
		assertEquals("tamanho diferente", esperado.length, atual.length);
		for (int i = 0; i < esperado.length; i++) {
			assertEquals("nome na posição " + i, esperado[i].getNome(), atual[i].getNome());
			assertEquals("idade na posição " + i, esperado[i].getIdade(), atual[i].getIdade());
			assertEquals("cor na posição " + i, esperado[i].getCorFavorita(), atual[i].getCorFavorita());
		}
	}

	private Pessoa[] aleatorio(Random r, int n, int faixaIdades) {
		String[] nomes = { "Ana", "Andre", "Bia", "Carlos", "Millena", "Rafael", "Tereza" };
		Pessoa[] v = new Pessoa[n];
		for (int i = 0; i < n; i++) {
			// a cor guarda a posição original, para testar estabilidade
			v[i] = p(nomes[r.nextInt(nomes.length)], 18 + r.nextInt(faixaIdades), "cor" + i);
		}
		return v;
	}

	// ---------------------------------------------------------------
	// Cenários genéricos (rodam para cada algoritmo)
	// ---------------------------------------------------------------

	private void testaExemploEnunciado(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = vetorEnunciado();
		algoritmo.accept(v);
		assertMesmoConteudo(vetorEnunciadoOrdenado(), v);
		assertTrue(ordenacao.checaVetorOrdenado(v));
	}

	private void testaVetorVazio(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = new Pessoa[0];
		algoritmo.accept(v);
		assertEquals(0, v.length);
	}

	private void testaUmElemento(Consumer<Pessoa[]> algoritmo) {
		Pessoa unica = p("Ana", 30, "Azul");
		Pessoa[] v = { unica };
		algoritmo.accept(v);
		assertEquals(1, v.length);
		assertSame(unica, v[0]);
	}

	private void testaJaOrdenado(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = vetorEnunciadoOrdenado();
		algoritmo.accept(v);
		assertMesmoConteudo(vetorEnunciadoOrdenado(), v);
	}

	private void testaOrdemInversa(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = vetorEnunciadoOrdenado();
		for (int i = 0; i < v.length / 2; i++) {
			Pessoa tmp = v[i];
			v[i] = v[v.length - 1 - i];
			v[v.length - 1 - i] = tmp;
		}
		algoritmo.accept(v);
		assertMesmoConteudo(vetorEnunciadoOrdenado(), v);
	}

	private void testaMesmaIdadeOrdenaPorNome(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = { p("Carlos", 25, "a"), p("Ana", 25, "b"), p("Bia", 25, "c"), p("Andre", 25, "d") };
		algoritmo.accept(v);
		String[] nomes = new String[v.length];
		for (int i = 0; i < v.length; i++) {
			nomes[i] = v[i].getNome();
		}
		assertArrayEquals(new String[] { "Ana", "Andre", "Bia", "Carlos" }, nomes);
	}

	private void testaIdadeTemPrioridadeSobreNome(Consumer<Pessoa[]> algoritmo) {
		// "Zeca" é mais novo que "Ana", então deve vir antes apesar do nome
		Pessoa[] v = { p("Ana", 30, "a"), p("Zeca", 18, "b") };
		algoritmo.accept(v);
		assertEquals("Zeca", v[0].getNome());
		assertEquals("Ana", v[1].getNome());
	}

	private void testaElementosIguais(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = { p("Ana", 20, "a"), p("Ana", 20, "b"), p("Ana", 20, "c") };
		algoritmo.accept(v);
		assertEquals(3, v.length);
		assertTrue(ordenacao.checaVetorOrdenado(v));
	}

	private void testaAleatoriosContraArraysSort(Consumer<Pessoa[]> algoritmo) {
		Random r = new Random(42);
		for (int rodada = 0; rodada < 200; rodada++) {
			Pessoa[] v = aleatorio(r, r.nextInt(60), 5);
			Pessoa[] referencia = v.clone();
			Arrays.sort(referencia); // usa o compareTo de Pessoa
			algoritmo.accept(v);
			assertTrue("vetor não ordenado na rodada " + rodada, ordenacao.checaVetorOrdenado(v));
			// compara só idade e nome, que são os critérios de ordenação
			for (int i = 0; i < v.length; i++) {
				assertEquals(referencia[i].getNome(), v[i].getNome());
				assertEquals(referencia[i].getIdade(), v[i].getIdade());
			}
		}
	}

	private void testaPreservaOsMesmosObjetos(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = aleatorio(new Random(7), 30, 4);
		Pessoa[] copia = v.clone();
		algoritmo.accept(v);
		// o vetor ordenado deve conter exatamente as mesmas referências (nada perdido ou duplicado)
		Pessoa[] a = v.clone();
		Pessoa[] b = copia.clone();
		Arrays.sort(a, (x, y) -> Integer.compare(System.identityHashCode(x), System.identityHashCode(y)));
		Arrays.sort(b, (x, y) -> Integer.compare(System.identityHashCode(x), System.identityHashCode(y)));
		for (int i = 0; i < a.length; i++) {
			assertSame(b[i], a[i]);
		}
	}

	/** Pessoas iguais em idade e nome devem manter a ordem original (identificada pela cor). */
	private void testaEstabilidade(Consumer<Pessoa[]> algoritmo) {
		Pessoa[] v = { p("Ana", 20, "1"), p("Bia", 19, "2"), p("Ana", 20, "3"), p("Bia", 19, "4"),
				p("Ana", 20, "5"), p("Ana", 18, "6"), p("Bia", 19, "7") };
		algoritmo.accept(v);
		Pessoa[] esperado = { p("Ana", 18, "6"), p("Bia", 19, "2"), p("Bia", 19, "4"), p("Bia", 19, "7"),
				p("Ana", 20, "1"), p("Ana", 20, "3"), p("Ana", 20, "5") };
		assertMesmoConteudo(esperado, v);
	}

	private void testaEstabilidadeAleatoria(Consumer<Pessoa[]> algoritmo) {
		Random r = new Random(123);
		for (int rodada = 0; rodada < 100; rodada++) {
			Pessoa[] v = aleatorio(r, 5 + r.nextInt(50), 3);
			Pessoa[] referencia = v.clone();
			Arrays.sort(referencia); // Arrays.sort em objetos é estável
			algoritmo.accept(v);
			assertMesmoConteudo(referencia, v);
		}
	}

	// ---------------------------------------------------------------
	// Bubble Sort
	// ---------------------------------------------------------------

	@Test
	public void bubbleSort_exemploEnunciado() {
		testaExemploEnunciado(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_vetorVazio() {
		testaVetorVazio(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_umElemento() {
		testaUmElemento(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_jaOrdenado() {
		testaJaOrdenado(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_ordemInversa() {
		testaOrdemInversa(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_mesmaIdadeOrdenaPorNome() {
		testaMesmaIdadeOrdenaPorNome(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_idadeTemPrioridadeSobreNome() {
		testaIdadeTemPrioridadeSobreNome(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_elementosIguais() {
		testaElementosIguais(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_aleatoriosContraArraysSort() {
		testaAleatoriosContraArraysSort(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_preservaOsMesmosObjetos() {
		testaPreservaOsMesmosObjetos(ordenacao::bubbleSort);
	}

	@Test
	public void bubbleSort_estavel() {
		testaEstabilidade(ordenacao::bubbleSort);
		testaEstabilidadeAleatoria(ordenacao::bubbleSort);
	}

	// ---------------------------------------------------------------
	// Selection Sort (sem teste de estabilidade: o algoritmo clássico não é estável)
	// ---------------------------------------------------------------

	@Test
	public void selectionSort_exemploEnunciado() {
		testaExemploEnunciado(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_vetorVazio() {
		testaVetorVazio(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_umElemento() {
		testaUmElemento(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_jaOrdenado() {
		testaJaOrdenado(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_ordemInversa() {
		testaOrdemInversa(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_mesmaIdadeOrdenaPorNome() {
		testaMesmaIdadeOrdenaPorNome(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_idadeTemPrioridadeSobreNome() {
		testaIdadeTemPrioridadeSobreNome(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_elementosIguais() {
		testaElementosIguais(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_aleatoriosContraArraysSort() {
		testaAleatoriosContraArraysSort(ordenacao::selectionSort);
	}

	@Test
	public void selectionSort_preservaOsMesmosObjetos() {
		testaPreservaOsMesmosObjetos(ordenacao::selectionSort);
	}

	// ---------------------------------------------------------------
	// Insertion Sort
	// ---------------------------------------------------------------

	@Test
	public void insertionSort_exemploEnunciado() {
		testaExemploEnunciado(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_vetorVazio() {
		testaVetorVazio(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_umElemento() {
		testaUmElemento(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_jaOrdenado() {
		testaJaOrdenado(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_ordemInversa() {
		testaOrdemInversa(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_mesmaIdadeOrdenaPorNome() {
		testaMesmaIdadeOrdenaPorNome(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_idadeTemPrioridadeSobreNome() {
		testaIdadeTemPrioridadeSobreNome(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_elementosIguais() {
		testaElementosIguais(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_aleatoriosContraArraysSort() {
		testaAleatoriosContraArraysSort(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_preservaOsMesmosObjetos() {
		testaPreservaOsMesmosObjetos(ordenacao::insertionSort);
	}

	@Test
	public void insertionSort_estavel() {
		testaEstabilidade(ordenacao::insertionSort);
		testaEstabilidadeAleatoria(ordenacao::insertionSort);
	}

	// ---------------------------------------------------------------
	// Merge Sort
	// ---------------------------------------------------------------

	@Test
	public void mergeSort_exemploEnunciado() {
		testaExemploEnunciado(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_vetorVazio() {
		testaVetorVazio(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_umElemento() {
		testaUmElemento(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_jaOrdenado() {
		testaJaOrdenado(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_ordemInversa() {
		testaOrdemInversa(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_mesmaIdadeOrdenaPorNome() {
		testaMesmaIdadeOrdenaPorNome(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_idadeTemPrioridadeSobreNome() {
		testaIdadeTemPrioridadeSobreNome(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_elementosIguais() {
		testaElementosIguais(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_aleatoriosContraArraysSort() {
		testaAleatoriosContraArraysSort(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_preservaOsMesmosObjetos() {
		testaPreservaOsMesmosObjetos(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_estavel() {
		testaEstabilidade(ordenacao::mergeSort);
		testaEstabilidadeAleatoria(ordenacao::mergeSort);
	}

	@Test
	public void mergeSort_vetorGrande() {
		Pessoa[] v = aleatorio(new Random(99), 5000, 40);
		Pessoa[] referencia = v.clone();
		Arrays.sort(referencia);
		ordenacao.mergeSort(v);
		assertMesmoConteudo(referencia, v);
	}

	// ---------------------------------------------------------------
	// checaVetorOrdenado (método brinde): garante que o auxiliar de teste é confiável
	// ---------------------------------------------------------------

	@Test
	public void checaVetorOrdenado_detectaVetorDesordenado() {
		assertTrue(!ordenacao.checaVetorOrdenado(vetorEnunciado()));
		assertTrue(ordenacao.checaVetorOrdenado(vetorEnunciadoOrdenado()));
	}
}