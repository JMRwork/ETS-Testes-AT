package br.edu.infnet.testeAT.ex01;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import br.edu.infnet.testeAT.CalculoIMC;

public class CalculoIMCTests {
	@Test
	@DisplayName("Teste com Peso negativo")
	public void testCalcularIMCPesoNegativo() {
		assertThrows(IllegalArgumentException.class, () -> {CalculoIMC.calcularPeso(-10D,1D);}, "O Peso não pode ser negativo");
	}
	
	@Test
	@DisplayName("Teste com Peso zero")
	public void testCalcularIMCPesoZero() {
		assertThrows(IllegalArgumentException.class, () -> {CalculoIMC.calcularPeso(0D,1D);}, "O Peso não pode ser zero");
	}
	
	@Test
	@DisplayName("Teste com Peso positivo")
	public void testCalcularIMCPesoPositivo() {
		assertEquals(30D, CalculoIMC.calcularPeso(30D,1D));
	}
	
	@Test
	@DisplayName("Teste com Altura negativo")
	public void testCalcularIMCAlturaNegativo() {
		assertThrows(IllegalArgumentException.class,() -> {CalculoIMC.calcularPeso(30D,-1D);}, "A altura não pode ser negativa");
	}
	
	@Test
	@DisplayName("Teste com Altura zero")
	public void testCalcularIMCAlturaZero() {
		assertThrows(IllegalArgumentException.class, () -> {CalculoIMC.calcularPeso(30D,0D);}, "A altura não pode ser zero");
	}
	
	@Test
	@DisplayName("Teste com Altura positivo")
	public void testCalcularIMCAlturaPositivo() {
		assertEquals(20D, CalculoIMC.calcularPeso(80D,2D));
	}
	
	@Test
	@DisplayName("Teste de classificação do IMC Magreza grave")
	public void testClassificacaoIMCMagrezaGrave() {
		assertEquals("Magreza grave", CalculoIMC.classificarIMC(15D));
	}
	
	@Test
	@DisplayName("Teste de classificação do IMC Magreza moderada")
	public void testClassificacaoIMCMagrezaModerada() {
		assertEquals("Magreza moderada", CalculoIMC.classificarIMC(16D));
	}
	
	@Test
	@DisplayName("Teste de classificação do IMC Magreza leve")
	public void testClassificacaoIMCMagrezaLeve() {
		assertEquals("Magreza leve", CalculoIMC.classificarIMC(17D));
	}
	@Test
	@DisplayName("Teste de classificação do IMC Saudável")
	public void testClassificacaoIMCSaudavel() {
		assertEquals("Saudável", CalculoIMC.classificarIMC(19D));
	}
	@Test
	@DisplayName("Teste de classificação do IMC Sobrepeso")
	public void testClassificacaoIMCSobrepeso() {
		assertEquals("Sobrepeso", CalculoIMC.classificarIMC(25D));
	}
	@Test
	@DisplayName("Teste de classificação do IMC Obesidade Grau I")
	public void testClassificacaoIMCObesidadeGrauI() {
		assertEquals("Obesidade Grau I", CalculoIMC.classificarIMC(30D));
	}
	@Test
	@DisplayName("Teste de classificação do IMC Obesidade Grau II")
	public void testClassificacaoIMCObesidadeGrauII() {
		assertEquals("Obesidade Grau II", CalculoIMC.classificarIMC(35D));
	}
	@Test
	@DisplayName("Teste de classificação do IMC Obesidade Grau III")
	public void testClassificacaoIMCObesidadeGrauIII() {
		assertEquals("Obesidade Grau III", CalculoIMC.classificarIMC(40D));
	}
}
