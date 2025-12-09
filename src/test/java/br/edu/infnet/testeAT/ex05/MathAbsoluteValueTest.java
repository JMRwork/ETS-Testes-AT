package br.edu.infnet.testeAT.ex05;

import br.edu.infnet.testeAT.AbsoluteValue;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

public class MathAbsoluteValueTest {
	@Property
	void absolutoParaValoresPositivos(@ForAll @IntRange(min = 0)int numero) {
		assertEquals(numero, AbsoluteValue.getAbsValue(numero));
	}
	
	@Property
	void absolutoParaValoresNegativos(@ForAll @IntRange(max = 0)int numero) {
		int absolutoNegativo = 0;
		absolutoNegativo = 0 - numero;
		assertEquals(absolutoNegativo, AbsoluteValue.getAbsValue(numero));
	}
	
	@Test
	void absolutoParaZero() {
		assertEquals(0, AbsoluteValue.getAbsValue(0));
	}
}
