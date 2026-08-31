package br.com.julianunes.garage.service;

import br.com.julianunes.garage.enums.StatusCarro;
import br.com.julianunes.garage.specification.CarroSpecification;
import org.springframework.data.jpa.domain.Specification;
import br.com.julianunes.garage.repository.CarroRepository;
import org.springframework.stereotype.Service;
import br.com.julianunes.garage.entity.Carro;
import java.util.List;
import br.com.julianunes.garage.exception.CarroNaoEncontradoException;


@Service
public class CarroService {

    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    public  Carro salvar(Carro carro) {
        if (carroRepository.existsByPlaca(carro.getPlaca())) {
            throw new IllegalArgumentException(
                    "Já existe um carro cadastrado com a placa " + carro.getPlaca() + "."
            );
        }
        return carroRepository.save(carro);
    }

    public List<Carro> listarTodos() {
        return carroRepository.findAll();
    }

    public List<Carro> buscarPorMarca(String marca) {
        return carroRepository.findByMarca(marca);
    }

    public List<Carro> buscarPorModelo(String modelo) {
        return carroRepository.findByModelo(modelo);
    }

    public List<Carro> buscarPorStatus(StatusCarro status) {
        return carroRepository.findByStatus(status);
    }

    public List<Carro> buscarPorAno(Integer ano) {
        return carroRepository.findByAno(ano);
    }

    public List<Carro> buscarComFiltros(
            String marca,
            String modelo,
            Integer ano,
            StatusCarro status) {

        Specification<Carro> specification = Specification
                .where(CarroSpecification.comMarca(marca))
                .and(CarroSpecification.comModelo(modelo))
                .and(CarroSpecification.comAno(ano))
                .and(CarroSpecification.comStatus(status));

        return carroRepository.findAll(specification);
    }
    public Carro buscarPorId(Long id) {
        return carroRepository.findById(id)
                .orElseThrow(() -> new CarroNaoEncontradoException("Carro com ID " + " não encontrado."));
    }

    public Carro atualizar(Long id, Carro dadosAtualizados) {
        Carro carro = carroRepository.findById(id)
                .orElseThrow(() -> new CarroNaoEncontradoException(
                        "Carro com ID " + id + " não encontrado."
                ));

        if (carroRepository.existsByPlacaAndIdNot(
                dadosAtualizados.getPlaca(), id)) {
            throw new IllegalArgumentException(
                    "Já existe outro carro cadastrado com a placa "
                            + dadosAtualizados.getPlaca() + "."
            );
        }

        carro.setMarca(dadosAtualizados.getMarca());
        carro.setModelo(dadosAtualizados.getModelo());
        carro.setAno(dadosAtualizados.getAno());
        carro.setPlaca(dadosAtualizados.getPlaca());
        carro.setStatus(dadosAtualizados.getStatus());

        return carroRepository.save(carro);
    }

    public void deletar(Long id) {
        Carro carro = carroRepository.findById(id)
                .orElseThrow(() -> new CarroNaoEncontradoException(
                        "Carro com ID " + id + "não encontrado. "
                ));

        if (carro.getStatus() != StatusCarro.DISPONIVEL) {
            throw new IllegalArgumentException(
                    "Não é possível excluir carro que não está disponível."
            );
        }

        carroRepository.delete(carro);
    }
}


