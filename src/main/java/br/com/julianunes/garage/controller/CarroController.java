package br.com.julianunes.garage.controller;

import br.com.julianunes.garage.entity.Carro;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import br.com.julianunes.garage.service.CarroService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import jakarta.validation.Valid;
import br.com.julianunes.garage.enums.StatusCarro;

import java.util.List;

@RestController
@RequestMapping("/carros")
public class CarroController {
    
    private final CarroService carroService;

    public CarroController(CarroService carroService) {
        this.carroService = carroService;
    }

    @PostMapping
    public Carro salvar(@Valid @RequestBody Carro carro) {
        return carroService.salvar(carro);
    }

    @GetMapping
    public List<Carro> listarTodos() {
        return carroService.listarTodos();
    }

    @GetMapping("/marca/{marca}")
    public List<Carro> buscarPorMarca(@PathVariable String marca) {
        return carroService.buscarPorMarca(marca);
    }

    @GetMapping("/modelo/{modelo}")
        public List<Carro> buscarPorModelo(@PathVariable String modelo) {
        return carroService.buscarPorModelo(modelo);
    }

    @GetMapping("/status/{status}")
    public List<Carro> buscarPorStatus(@PathVariable StatusCarro status) {
        return carroService.buscarPorStatus(status);
    }

    @GetMapping("/ano/{ano}")
    public List<Carro> buscarPorAno(@PathVariable Integer ano) {
        return carroService.buscarPorAno(ano);
    }

    @GetMapping("/filtros")
    public List<Carro> buscarComFiltros(
            @RequestParam(required = false) String marca,
            @RequestParam(required = false) String modelo,
            @RequestParam(required = false) Integer ano,
            @RequestParam(required = false) StatusCarro status) {

        return carroService.buscarComFiltros(
                marca,
                modelo,
                ano,
                status
        );
    }

    @GetMapping("/{id}")
    public Carro buscarPorId(@PathVariable Long id) {
        return carroService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Carro atualizar(@PathVariable Long id, @Valid @RequestBody Carro dadosAtualizados) {
        return carroService.atualizar(id, dadosAtualizados);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        carroService.deletar(id);
    }

}
