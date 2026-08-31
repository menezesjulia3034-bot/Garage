package br.com.julianunes.garage.repository;

import br.com.julianunes.garage.entity.Carro;
import br.com.julianunes.garage.enums.StatusCarro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface CarroRepository extends JpaRepository<Carro, Long>, JpaSpecificationExecutor<Carro> {

    boolean existsByPlaca(String placa);

    boolean existsByPlacaAndIdNot(String placa, Long id);

    List<Carro> findByMarca(String marca);

    List<Carro> findByModelo(String modelo);

    List<Carro> findByStatus(StatusCarro status);

    List<Carro> findByAno(Integer ano);
}
