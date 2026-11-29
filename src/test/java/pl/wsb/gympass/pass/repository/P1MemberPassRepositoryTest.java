package pl.wsb.gympass.pass.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.gympass.pass.entity.MemberPass;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1MemberPassRepositoryTest {

    @Autowired
    private MemberPassRepository passes;

    @Test
    @DisplayName("P1 Jakie karnety sprzedano w rodzaju o podanej nazwie? Od najnowszego zakupu.")
    void p1PassesOfTypeNewestFirst() {
        List<MemberPass> found = passes.findByPassType_NameOrderByPurchasedOnDesc("Open miesięczny");

        // data.sql: Katarzyna kupiła „Open miesięczny” dwa razy (2026-09-15 i 2026-10-14)
        assertThat(found)
                .extracting(MemberPass::getPurchasedOn)
                .containsExactly(LocalDate.of(2026, 10, 14), LocalDate.of(2026, 9, 15));
    }

    @Test
    @DisplayName("P1 Rodzaj karnetu, którego nikt nie kupił: pusty wynik")
    void p1UnknownPassTypeGivesEmptyList() {
        assertThat(passes.findByPassType_NameOrderByPurchasedOnDesc("Karnet nieistniejący")).isEmpty();
    }
}
