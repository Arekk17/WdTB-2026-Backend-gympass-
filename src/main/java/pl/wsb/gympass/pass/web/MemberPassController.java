package pl.wsb.gympass.pass.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.gympass.pass.application.MemberPassService;
import pl.wsb.gympass.pass.dto.MemberPassResponseDTO;
import pl.wsb.gympass.pass.dto.PassRevenueResponseDTO;

import java.util.List;

/** API sprzedanych karnetów: jeden karnet i raport przychodów dla inwestora. */
@RestController
@RequestMapping("/api/member-passes")
public class MemberPassController {

    private final MemberPassService service;

    public MemberPassController(MemberPassService service) {
        this.service = service;
    }

    // raport P3: przychód według rodzaju karnetu, od największego
    @GetMapping("/revenue")
    public List<PassRevenueResponseDTO> revenue() {
        return service.revenueByPassType();
    }

    // 200: jeden karnet; brak → 404 (ApiErrors)
    @GetMapping("/{id}")
    public MemberPassResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }
}
