package br.com.julianunes.garage;

import br.com.julianunes.garage.exception.CarroNaoEncontradoException;
import br.com.julianunes.garage.entity.Carro;
import br.com.julianunes.garage.enums.StatusCarro;
import br.com.julianunes.garage.service.CarroService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@Transactional
class GarageApplicationTests {

	@Autowired
	private CarroService carroService;

	@Test
	void contextLoads() {
	}

	@Test
	void deveSalvarCarro() {
		Carro carro = new Carro(
				"Toyota",
				"Corolla",
				2022,
				"QWE1A23",
				StatusCarro.DISPONIVEL
		);

		Carro salvo = carroService.salvar(carro);

		assertNotNull(salvo.getId());
	}

	@Test
	void naoDevePermitirPlacaDuplicada() {
		Carro primeiroCarro = new Carro(
				"Toyota",
				"Corolla",
				2022,
				"QAZ1A23",
				StatusCarro.DISPONIVEL
		);

		carroService.salvar(primeiroCarro);

		Carro segundoCarro = new Carro(
				"Honda",
				"Civic",
				2021,
				"QAZ1A23",
				StatusCarro.DISPONIVEL
		);

		assertThrows(
				IllegalArgumentException.class,
				() -> carroService.salvar(segundoCarro)
		);
	}

	@Test
	void deveBuscarCarroPorId() {
		Carro carro = new Carro(
				"Dodge",
				"Demon",
				2018,
				"BUS1C23",
				StatusCarro.DISPONIVEL
		);

		Carro salvo = carroService.salvar(carro);

		Carro encontrado = carroService.buscarPorId(salvo.getId());

		assertNotNull(encontrado);
		assertNotNull(encontrado.getId());
	}

	@Test
	void deveLancarExcecaoQuandoCarroNaoExistir() {
		assertThrows(
				CarroNaoEncontradoException.class,
				() -> carroService.buscarPorId(999999L)
		);
	}

	@Test
	void deveAtualizarCarro() {
		Carro carro = new Carro(
				"Toyota",
				"Corolla",
				2022,
				"COR8O54",
				StatusCarro.DISPONIVEL
		);

		Carro salvo = carroService.salvar(carro);

		Carro dadosAtualizados = new Carro(
				"Honda",
				"Civic",
				2023,
				"ATU1C09",
				StatusCarro.EM_MANUTENCAO
		);

		Carro atualizado = carroService.atualizar(
				salvo.getId(),
				dadosAtualizados
		);

		assertNotNull(atualizado);

	}

	@Test
	void deveDeletarCarroDisponivel() {
		Carro carro = new Carro(
				"FORD",
				"Mustang",
				2020,
				"DIS3P14",
				StatusCarro.DISPONIVEL
		);

		Carro salvo = carroService.salvar(carro);

		carroService.deletar(salvo.getId());

		assertThrows(
				CarroNaoEncontradoException.class,
				() -> carroService.buscarPorId(salvo.getId())
		);
	}

	@Test
	void naoDeveDeletarCarroEmManutencao() {
		Carro carro = new Carro(
				"Honda",
				"Civic",
				2021,
				"MAN1A23",
				StatusCarro.EM_MANUTENCAO
		);

		Carro salvo = carroService.salvar(carro);

		assertThrows(
				IllegalArgumentException.class,
				() -> carroService.deletar(salvo.getId())
		);
	}

	@Test
	void naoDeveAtualizarCarroParaPlacaJaExistente() {
		Carro primeiroCarro = new Carro(
				"Toyota",
				"Corolla",
				2022,
				"PLA1A23",
				StatusCarro.DISPONIVEL
		);

		Carro segundoCarro = new Carro(
				"Honda",
				"Civic",
				2021,
				"PLA2B34",
				StatusCarro.DISPONIVEL
		);

		carroService.salvar(primeiroCarro);
		Carro segundoSalvo = carroService.salvar(segundoCarro);

		Carro dadosAtualizados = new Carro(
				"Honda",
				"Civic",
				2023,
				"PLA1A23",
				StatusCarro.DISPONIVEL
		);

		assertThrows(
				IllegalArgumentException.class,
				() -> carroService.atualizar(
						segundoSalvo.getId(),
						dadosAtualizados
				)
		);
	}

	@Test
	void deveBuscarCarroPorMarca() {
		Carro carro = new Carro(
				"Fiat",
				"Argo",
				2023,
				"MAR1A23",
				StatusCarro.DISPONIVEL
		);

		carroService.salvar(carro);

		var carros = carroService.buscarPorMarca("Fiat");

		assertNotNull(carros);
	}
}