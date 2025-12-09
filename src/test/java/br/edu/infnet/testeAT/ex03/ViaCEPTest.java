package br.edu.infnet.testeAT.ex03;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class ViaCEPTest {
	private String URL_VIACEP = "https://viacep.com.br/ws/%s/json/";
	private HttpClient cliente = HttpClient.newHttpClient();
	
	@BeforeAll
	static void setupCliente() {
	}
	
	HttpRequest RequestBuilderCep(String cep) {
		URI uri = URI.create(String.format(URL_VIACEP, cep));
		return HttpRequest.newBuilder().uri(uri).GET().build();
	}
	
	@ParameterizedTest
	@NullAndEmptySource
	@CsvSource({
		"abcdefgh",
		"ABC!@#*&",
		"123a567B",
		"0100-1000"
	})
	void cepsInvalidos(String cep) throws IOException, InterruptedException {
		HttpRequest request = RequestBuilderCep(cep);
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		assertEquals(400, response.statusCode());
	}
	@Test
	void cepNaoPodeTerMenosDeOitoNumeros() throws IOException, InterruptedException {
		HttpRequest request = RequestBuilderCep("1234567");
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		assertEquals(400, response.statusCode());
	}
	
	@Test
	void cepNaoPodeTerMaisDeOitoNumeros() throws IOException, InterruptedException {
		HttpRequest request = RequestBuilderCep("123456789");
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		assertEquals(400, response.statusCode());
	}
	
	@ParameterizedTest
	@CsvSource({
		"00000000",
		"99999999",
		"11223344",
		"12345678"
	})
	void cepValidosMasNaoEncontrados(String cep) throws IOException, InterruptedException {
		HttpRequest request = RequestBuilderCep(cep);
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		if(response.statusCode() == 200) {
			Endereco endereco = new Gson().fromJson(response.body(), Endereco.class);
			assertTrue(endereco.isErro());
		} else {
			throw new IllegalArgumentException("CEP inválido.");
		}
	}
	
	@ParameterizedTest
	@CsvSource({
		"01001000",
		"01001-000"
	})
	void cepValidoParticao(String cep) throws IOException, InterruptedException {
		HttpRequest request = RequestBuilderCep(cep);
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		if(response.statusCode() == 200) {
			Endereco endereco = new Gson().fromJson(response.body(), Endereco.class);
			assertTrue(!endereco.isErro());
			assertEquals("São Paulo", endereco.getLocalidade());
			assertEquals("Praça da Sé", endereco.getLogradouro());
			assertEquals("SP", endereco.getUf());
		} else {
			throw new IllegalArgumentException("CEP inválido.");
		}
	}
	
	@ParameterizedTest
	@CsvSource({
		"SP/São%20Paulo/Praça%20da%20Sé",
		"SP/Sao%20Paulo/Praca%20da%20Se",
		"SP/Sao%20Paulo/Rua+Cobra"
	})
	void buscaEnderecoValidoEncontrado(String buscaEndereco) throws Exception {
		HttpRequest request = RequestBuilderCep(buscaEndereco);
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		if(response.statusCode() == 200) {
			List<Endereco> enderecos = new Gson().fromJson(response.body(), new TypeToken<List<Endereco>>(){}.getType());
			if(!enderecos.isEmpty()) {
				enderecos.stream().forEach(endereco -> {assertEquals("São Paulo", endereco.getLocalidade());});
			} else {
				throw new Exception("Nenhum endereço encontrado.");
			}
		} else{
			throw new IllegalArgumentException("Endereço inválido.");
		}
	}
	@ParameterizedTest
	@CsvSource({
		"SP/Sao%20Paulo/Rua%20Cobra",
		"SP/Saopaulo/Praça%20da%20Sé"
	})
	void buscaEnderecoValidoNaoEncontrado(String buscaEndereco) throws IOException, InterruptedException {
		HttpRequest request = RequestBuilderCep(buscaEndereco);
		HttpResponse<String> response = cliente.send(request, HttpResponse.BodyHandlers.ofString());
		if(response.statusCode() == 200) {
			List<Endereco> enderecos = new Gson().fromJson(response.body(), new TypeToken<List<Endereco>>(){}.getType());
			assertTrue(enderecos.isEmpty());
		} else {
			throw new IllegalArgumentException("CEP inválido.");
		}
	}
}
