package br.com.julianunes.garage.specification;

import br.com.julianunes.garage.entity.Carro;
import br.com.julianunes.garage.enums.StatusCarro;
import org.springframework.data.jpa.domain.Specification;

public class CarroSpecification {

    public static Specification<Carro> comMarca(String marca) {
        return (root, query, criteriaBuilder) ->
                marca == null || marca.isBlank()
                        ? null
                        : criteriaBuilder.equal(root.get("marca"), marca);
    }

    public static Specification<Carro> comModelo(String modelo) {
        return (root, query, criteriaBuilder) ->
                modelo == null || modelo.isBlank()
                        ? null
                        : criteriaBuilder.equal(root.get("modelo"), modelo);
    }

    public static Specification<Carro> comAno(Integer ano) {
        return (root, query, criteriaBuilder) ->
                ano == null
                        ? null
                        : criteriaBuilder.equal(root.get("ano"), ano);
    }

    public static Specification<Carro> comStatus(StatusCarro status) {
        return (root, query, criteriaBuilder) ->
                status == null
                        ? null
                        : criteriaBuilder.equal(root.get("status"), status);
    }
}