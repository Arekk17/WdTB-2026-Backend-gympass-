package pl.wsb.gympass.pass.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3MemberPassRepositoryTest {

    @Autowired
    private MemberPassRepository passes;

    @Test
    @DisplayName("P3 Które rodzaje karnetów przynoszą największy przychód? Nazwa rodzaju, liczba sprzedanych karnetów, suma zapłaconych kwot, od największej sumy.")
    void p3RevenueByPassType() {
        List<PassRevenue> rows = passes.revenueByPassType();

        // data.sql: Open roczny 1 × 1299.00, Open miesięczny 2 × 149.00, Karnet 10 wejść 1 × 120.00
        assertThat(rows)
                .extracting(PassRevenue::getPassTypeName, PassRevenue::getSold)
                .containsExactly(
                        tuple("Open roczny", 1L),
                        tuple("Open miesięczny", 2L),
                        tuple("Karnet 10 wejść", 1L));
        // BigDecimal porównujemy przez compareTo: equals uwzględnia skalę (298.0 != 298.00)
        assertThat(rows.get(0).getRevenue()).isEqualByComparingTo("1299.00");
        assertThat(rows.get(1).getRevenue()).isEqualByComparingTo("298.00");
        assertThat(rows.get(2).getRevenue()).isEqualByComparingTo("120.00");
    }
}
