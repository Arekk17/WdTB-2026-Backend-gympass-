package pl.wsb.gympass.member.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.gympass.member.dto.GymMemberResponseDTO;
import pl.wsb.gympass.member.dto.MemberPhoneRequestDTO;
import pl.wsb.gympass.member.entity.GymMember;
import pl.wsb.gympass.member.repository.GymMemberRepository;
import pl.wsb.gympass.schedule.entity.BookingStatus;

import java.util.List;

/** Serwis klubowiczów: wyszukiwanie po statusie zapisu (P2) i zmiana telefonu. */
@Service
@Transactional(readOnly = true)
public class GymMemberService {

    private final GymMemberRepository members;

    public GymMemberService(GymMemberRepository members) {
        this.members = members;
    }

    // GET /api/members/search?status=WAITLIST: P2 z LAB 04
    public List<GymMemberResponseDTO> withBookingStatus(BookingStatus status) {
        return members.membersWithBookingStatus(status).stream().map(GymMemberResponseDTO::from).toList();
    }

    // PATCH /api/members/{id}/phone: zmiana jednego pola; brak klubowicza → 404
    // encja jest zarządzana w transakcji, więc zmiana trafia do bazy przy commicie (bez save)
    @Transactional
    public GymMemberResponseDTO changePhone(Long id, MemberPhoneRequestDTO request) {
        GymMember member = members.findById(id).orElseThrow(() -> new GymMemberNotFoundException(id));
        member.changePhone(request.getPhone());
        return GymMemberResponseDTO.from(member);
    }
}
