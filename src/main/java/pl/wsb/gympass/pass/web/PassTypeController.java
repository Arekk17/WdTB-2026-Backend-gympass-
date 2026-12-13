package pl.wsb.gympass.pass.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.gympass.pass.application.PassTypeService;
import pl.wsb.gympass.pass.dto.PassTypeRequestDTO;
import pl.wsb.gympass.pass.dto.PassTypeResponseDTO;

import java.net.URI;
import java.util.List;

/** API cennika karnetów. Cienki kontroler: przyjmuje żądanie, woła serwis, oddaje DTO. */
@RestController
@RequestMapping("/api/pass-types")
public class PassTypeController {

    private final PassTypeService service;

    public PassTypeController(PassTypeService service) {
        this.service = service;
    }

    // 200: lista rodzajów karnetów
    @GetMapping
    public List<PassTypeResponseDTO> all() {
        return service.all();
    }

    // 200: jeden rodzaj karnetu; brak → 404
    @GetMapping("/{id}")
    public PassTypeResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    // 201 + nagłówek Location; błędne dane → 400 (@Valid), zajęta nazwa → 409
    @PostMapping
    public ResponseEntity<PassTypeResponseDTO> create(@Valid @RequestBody PassTypeRequestDTO request) {
        PassTypeResponseDTO created = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(created);
    }
}
