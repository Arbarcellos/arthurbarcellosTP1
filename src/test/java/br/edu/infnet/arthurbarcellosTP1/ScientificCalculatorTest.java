package br.edu.infnet.arthurbarcellosTP1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.edu.infnet.arthurbarcellosTP1.model.domain.ScientificCalculator;

public class ScientificCalculatorTest {

	//Exercício 04 - Test Fixture e BeforeEach
	ScientificCalculator scientificCalculator;
	double positivoPar;
	double positivoImpar;
	double negativoPar;
	double zero;
	
	
	//Exercício 03 - Aplicando as 4 fases de um teste
	@BeforeEach
	void setUp() {
		//Setup: Preparação dos objetos e variáveis para o teste.
		scientificCalculator = new ScientificCalculator();
		positivoPar = 4.0;
		positivoImpar = 3.0;
		negativoPar = -2.0;
		zero = 0.0;
	}
	
	//Exercício 02 - Escrevendo o primeiro teste
	@Test
	public void testAddition() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.add(positivoPar, positivoImpar);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(7, resultado);
	}
	
	//Exercício 03 - Aplicando as 4 fases de um teste
	@Test
	public void testSubtraction() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.subtract(positivoPar, positivoPar);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(0, resultado);
	}
	
	//Exercício 05 - Testando um cenário de sucesso (Happy Path)
	@Test
	public void testSquareRootPositive() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.squareRoot(positivoPar);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(2, resultado);
	}
	
	//Exercício 06 - Testando um cenário patológico (Corner Case)
	@Test
	public void testSquareRootNegative() {
		//Execution e Assertion
        assertThrows(IllegalArgumentException.class, () -> {
        	scientificCalculator.squareRoot(negativoPar);
        }, "Deve lançar exceção para números negativos.");
	}
	
	//Exercício 07 - Cenário de exceção (divisão por zero)
	@Test
	public void testDivideByZero() {
		//Execution e Assertion
        assertThrows(IllegalArgumentException.class, () -> {
        	scientificCalculator.divide(positivoPar, zero);
        }, "Deve lançar exceção para divisão por zero.");
	}
	
	//Exercício 08 - Combinando múltiplas entradas (log e seno)
	@Test
	public void log_NumeroPositivoPar_ResultadoCorreto() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.log(positivoPar);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(0.602, resultado);
	}
	
	
}
