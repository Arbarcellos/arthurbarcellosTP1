package br.edu.infnet.arthurbarcellosTP1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.edu.infnet.arthurbarcellosTP1.model.domain.ScientificCalculator;

public class ScientificCalculatorTest {

	//Exercício 04 - Test Fixture e BeforeEach
	ScientificCalculator scientificCalculator;
	double quatroPositivo;
	double tresPositivo;
	double doisNegativo;
	double zero;
	double noventaPositivo;
	
	
	//Exercício 03 - Aplicando as 4 fases de um teste
	@BeforeEach
	void setup() {
		//Setup: Preparação dos objetos e variáveis para o teste.
		scientificCalculator = new ScientificCalculator();
		quatroPositivo = 4.0;
		tresPositivo = 3.0;
		doisNegativo = -2.0;
		zero = 0.0;
		noventaPositivo = 90.0;
	}
	
    // -----------------------TESTES DE OPERAÇÕES BÁSICAS---------------------------------
	
	
	//Exercício 02 - Escrevendo o primeiro teste
	@Test
	public void deveSomar_QuandoNumeros_EntaoRetornaSomaCorreta() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.add(quatroPositivo, tresPositivo);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(7, resultado, "O somatório dos dois números não está correto.");
	}
	
	//Exercício 03 - Aplicando as 4 fases de um teste
	@Test
	public void deveSubtrair_QuandoNumeros_EntaoRetornaSubtracaoCorreta() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.subtract(quatroPositivo, quatroPositivo);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(0, resultado, "A subtração dos dois números não está correta.");
	}
	
	//Exercício 05 - Testando um cenário de sucesso (Happy Path)
	@Test
	public void deveRaizQuadrada_QuandoNumeros_EntaoRetornaRaizQuadradaCorreta() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.squareRoot(quatroPositivo);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(2, resultado, "O cálculo da raiz quadrada não está correto.");
	}
	
    @Test
    public void deveMultiplicar_QuandoNumerosPositivos_EntaoRetornaValorCorreto() {
		//Execution: Execução do método a ser testado.
        double resultado = scientificCalculator.multiply(quatroPositivo, quatroPositivo);
        
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
        assertEquals(16.0, resultado, "O cálculo da multiplicação não está correto.");
    }
	

    // -----------------------TESTES DE FUNÇÕES MATEMÁTICAS---------------------------------
    
	//Exercício 08 - Combinando múltiplas entradas (log e seno)
	@Test
	public void deveLog_QuandoNumeroPositivoPar_EntaoResultadoCorreto() {
		//Execution: Execução do método a ser testado.
		double resultado = scientificCalculator.log(quatroPositivo);
		
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
		assertEquals(1.386, resultado, 0.001,"O cálculo do Log não está correto.");
	}
	
    @Test
    public void deveSeno_Quando90Graus_EntaoRetornaValorCorreto() {
		//Execution: Execução do método a ser testado.
        double resultado = scientificCalculator.sin(noventaPositivo);
        
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
        assertEquals(1.0, resultado, "O cálculo do seno não está correto.");
    }

    @Test
    public void deveElevar_QuandoNumeros_EntãoRetornaValorCorreto() {
		//Execution: Execução do método a ser testado.
        double resultado = scientificCalculator.power(quatroPositivo, quatroPositivo);
        
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
        assertEquals(256.0, resultado, "O cálculo da potência não está correto.");
    }
    
    
    @Test
    public void deveCosseno_QuandoZeroGraus_EntaoRetornaValorCorreto() {
		//Execution: Execução do método a ser testado.
        double resultado = scientificCalculator.cos(zero);
        
		//Assertion: validação do resultado através do assertEquals do JUnit 5.
        assertEquals(1.0, resultado, "O cálculo do cosseno não está correto.");
    }
    
    
    // -----------------------TESTES DE EXCEÇÕES---------------------------------
    
	//Exercício 06 - Testando um cenário patológico (Corner Case)
	@Test
	public void deveRaizQuadrada_QuantoNumerosNegativos_EntaoRetornaMensagem() {
		//Execution e Assertion
        assertThrows(IllegalArgumentException.class, () -> {
        	scientificCalculator.squareRoot(doisNegativo);
        }, "Negative number");
	}
	
	//Exercício 07 - Cenário de exceção (divisão por zero)
	@Test
	public void deveDividir_QuandoDivisaoPorZero_EntaoRetornaMensagem() {
		//Execution e Assertion
        assertThrows(IllegalArgumentException.class, () -> {
        	scientificCalculator.divide(quatroPositivo, zero);
        }, "Division by zero");
	}
	
}
