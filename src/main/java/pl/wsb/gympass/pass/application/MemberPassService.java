package pl.wsb.gympass.pass.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.gympass.pass.dto.MemberPassResponseDTO;
import pl.wsb.gympass.pass.dto.PassRevenueResponseDTO;
import pl.wsb.gympass.pass.repository.MemberPassRepository;

import java.util.List;

/** Serwis sprzedanych karnetów: odczyt jednego karnetu i raport przychodów (pytanie inwestora P3). */
@Service
@Transactional(readOnly = true)
public class MemberPassService {

    private final MemberPassRepository memberPasses;

    public MemberPassService(MemberPassRepository memberPasses) {
        this.memberPasses = memberPasses;
    }

    // GET /api/member-passes/{id}: brak karnetu → MemberPassNotFoundException (404)
    public MemberPassResponseDTO byId(Long id) {
        return memberPasses.findById(id).map(MemberPassResponseDTO::from)
                .orElseThrow(() -> new MemberPassNotFoundException(id));
    }

    // GET /api/member-passes/revenue: P3 z LAB 04, @Query … GROUP BY pt.name
    public List<PassRevenueResponseDTO> revenueByPassType() {
        return memberPasses.revenueByPassType().stream().map(PassRevenueResponseDTO::from).toList();
    }
}
