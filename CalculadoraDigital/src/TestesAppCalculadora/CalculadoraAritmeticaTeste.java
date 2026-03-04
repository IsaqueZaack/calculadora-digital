package TestesAppCalculadora;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import FontesAppCalculadora.CalculadoraAritmetica;

public class CalculadoraAritmeticaTeste {

	// Cada teste rodado é gerado um novo objeto
	// Atributos de controle do teste
	private static int numeroTeste = 0;
	private String nomeTeste = "";
	private double resultadoReal = 0;
	
	// PREPARAÇÃO DO TESTE
	@Before
	public void preparaTeste() {
		numeroTeste = numeroTeste + 1;
		System.out.print("Iniciando o teste número: ");
		System.out.println(numeroTeste);
	}
	
	// ENCERRAMENTO DO TESTE
	@After
	public void encerraTeste() {
		System.out.print(nomeTeste);
		System.out.print(" - resultado = ");		
		System.out.println(resultadoReal);	
	}
	
	//Atributos de comparação de resultado
	private double resultadoEsperado;	
	
	@Test
	public void testeSomar2com3() {
		nomeTeste = "Teste de soma de 5 com 5";
		
		resultadoEsperado = 5;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.somar(2, 3);
			
		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	@Test
	public void testeSubtrair3de3() {
		nomeTeste = "Teste de subtrair 5 de 5";
		
		resultadoEsperado = 0;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.subtrair(3, 3);

		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	
	@Test
	public void testeMultiplicar5por3() {
		nomeTeste = "Teste de multiplicar de 5 por 5";
		
		resultadoEsperado = 15;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.multiplicar(5, 3);
		
		assertEquals(resultadoEsperado, resultadoReal, 0);
	}
	
	@Test
	public void testeDividir3por7() {
		nomeTeste = "Teste de soma de 3 por 7";
		
		resultadoEsperado = 0.4285;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.dividir(3, 7);
		
		assertEquals(resultadoEsperado, resultadoReal, 0.0001);
	}
	
	@Test
	public void testeDividir3por2() {
		nomeTeste = "Teste de soma de 3 por 2";
	
		resultadoEsperado = 1.5;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.dividir(3, 2);
		
		assertEquals(resultadoEsperado, resultadoReal, 0.1);
	}
	

}
