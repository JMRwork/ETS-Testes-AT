package br.edu.infnet.testeAT.ex02;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import br.edu.infnet.testeAT.MathFunctions;
import net.jqwik.api.Arbitraries;
import net.jqwik.api.Arbitrary;
import net.jqwik.api.ForAll;
import net.jqwik.api.Group;
import net.jqwik.api.Property;
import net.jqwik.api.Provide;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.constraints.Size;

public class MathFunctionsTests {

	@Group
	public class MultiplyByTwoTest {
		// teste exclui o limite operacional do primitivo int do java.
		@Property
		void asseuguraDobroDoNumero(
				@ForAll @IntRange(min = Integer.MIN_VALUE / 2, max = Integer.MAX_VALUE / 2) int numero) {
			int resultado = MathFunctions.multiplyByTwo(numero);
			assertEquals(numero * 2, resultado);
			assertEquals(numero, resultado / 2);
			assertEquals(0, resultado % 2);
		}
	}

	@Group
	public class GenerateMultiplicationTableTest {
		@Property
		void elementosSaoMultiplosNumeroBase(@ForAll @IntRange(min = 1, max = 10000) int number,
				@ForAll @IntRange(min = 1, max = 20) int limit) {

			int[] tabela = MathFunctions.generateMultiplicationTable(number, limit);

			for (int i = 0; i < limit; i++) {
				assertEquals(0, tabela[i] % number);
				assertEquals(number * (i + 1), tabela[i]);
			}

			if (limit > 1) {
				for (int i = 1; i < limit; i++) {
					assertTrue(tabela[i] > tabela[i - 1]);
				}
			}

			assertEquals(limit, tabela.length);
		}

		@Property
		void zeroTabelaMultiplicacao(@ForAll @IntRange(min = 1, max = 10) int limit) {
			int[] tabela = MathFunctions.generateMultiplicationTable(0, limit);

			for (int i = 0; i < limit; i++) {
				assertEquals(0, tabela[i]);
			}
		}

		@Property
		void numerosNegativosTabelaMultiplicacao(@ForAll @IntRange(min = -100, max = -1) int number,
				@ForAll @IntRange(min = 1, max = 10) int limit) {
			int[] table = MathFunctions.generateMultiplicationTable(number, limit);

			if (limit > 1) {
				for (int i = 1; i < limit; i += 2) {
					assertTrue(table[i - 1] > table[i]);
				}
			}
		}
	}

	@Group
	public class isPrimeTest {
		@Provide
		Arbitrary<Integer> candidatosPrimos() {
			// Gera números que podem ser primos (incluindo alguns não-primos para
			// variedade)
			return Arbitraries.oneOf(Arbitraries.integers().between(2, 1000),
					Arbitraries.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47),
					Arbitraries.of(101, 103, 107, 109, 113, 127, 131, 137, 139, 149),
					Arbitraries.of(997, 991, 983, 977, 971));
		}

		@Property
		void naoPrimosTemAoMenosUmDivisor(@ForAll("candidatosPrimos") int candidato) {
			// Se não é primo, deve ter pelo menos um divisor entre 2 e sqrt(n)
			boolean isPrime = MathFunctions.isPrime(candidato);

			if (!isPrime && candidato > 1) {
				boolean foundDivisor = false;
				for (int i = 2; i <= Math.sqrt(candidato); i++) {
					if (candidato % i == 0) {
						foundDivisor = true;
						break;
					}
				}
				assertTrue(foundDivisor);
			}
		}
	}

	@Group
	public class CalculateAverageTest {
		@Provide
		Arbitrary<int[]> arraysNaoVazios() {
			return Arbitraries.integers().between(-1000, 1000).array(int[].class).ofMinSize(1).ofMaxSize(100);
		}

		@Property
		void mediaEntreMaximoEMinimo(@ForAll("arraysNaoVazios") int[] numbers) {
			double average = MathFunctions.calculateAverage(numbers);

			int min = Arrays.stream(numbers).min().getAsInt();
			int max = Arrays.stream(numbers).max().getAsInt();

			assertTrue(average >= min);
			assertTrue(average <= max);

			if (min == max) {
				assertTrue(average == min);
			}
		}
		
		 @Property
		    void ExcecaoArrayVazio(@ForAll @Size(0) int[] emptyArray) {
		        assertThrows(IllegalArgumentException.class, () -> MathFunctions.calculateAverage(emptyArray));
		    }
		    
		    @Property
		    void ExcecaoArrayNulo() {
		        assertThrows(IllegalArgumentException.class, () -> MathFunctions.calculateAverage(null));		    }
	}
}
