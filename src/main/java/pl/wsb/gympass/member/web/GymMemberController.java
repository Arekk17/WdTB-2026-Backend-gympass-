package pl.wsb.gympass.member.web;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.gympass.member.application.GymMemberService;
import pl.wsb.gympass.member.dto.GymMemberResponseDTO;
import pl.wsb.gympass.member.dto.MemberPhoneRequestDTO;
import pl.wsb.gympass.schedule.entity.BookingStatus;

import java.util.List;

/** API klubowiczów. */
@RestController
@RequestMapping("/api/members")
public class GymMemberController {

    private final GymMemberService service;

    public GymMemberController(GymMemberService service) {
        this.service = service;
    }

    // 200: klubowicze z co najmniej jednym zapisem o statusie, np. /api/members/search?status=WAITLIST
    @GetMapping("/search")
    public List<GymMemberResponseDTO> search(@RequestParam BookingStatus status) {
        return service.withBookingStatus(status);
    }

    // 200: zmiana telefonu; zły format → 400, brak klubowicza → 404
    @PatchMapping("/{id}/phone")
    public GymMemberResponseDTO changePhone(@PathVariable Long id, @Valid @RequestBody MemberPhoneRequestDTO request) {
        return service.changePhone(id, request);
    }
}
