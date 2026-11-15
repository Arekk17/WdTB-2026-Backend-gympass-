package pl.wsb.gympass.schedule.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.gympass.schedule.entity.ClassBooking;

import java.util.List;

public interface ClassBookingRepository extends JpaRepository<ClassBooking, Long> {

    // zapisy na zajęcia o danej nazwie, np. "Crossfit" (join przez gym_class)
    List<ClassBooking> findByGymClass_Name(String name);

    // zapisy klubowicza po e-mailu (join przez gym_member)
    List<ClassBooking> findByMember_Email(String email);
}
