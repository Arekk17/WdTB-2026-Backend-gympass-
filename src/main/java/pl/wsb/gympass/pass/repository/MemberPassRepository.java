package pl.wsb.gympass.pass.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.gympass.pass.entity.MemberPass;

import java.util.List;

/**
 * Repozytorium zakupionych karnetów. Odpowiada na pytania inwestora o sprzedaż karnetów (P1, P3).
 */
public interface MemberPassRepository extends JpaRepository<MemberPass, Long> {

    // P1: karnety sprzedane w rodzaju o podanej nazwie, od najnowszego zakupu
    // (zapytanie pochodne, podkreślnik = przejście przez relację member_pass -> pass_type)
    List<MemberPass> findByPassType_NameOrderByPurchasedOnDesc(String name);

    // P3: przychód według rodzaju karnetu (suma cen zapłaconych przy zakupie, nie ceny z cennika), od największej sumy;
    // wynik to projekcja PassRevenue, aliasy w select = nazwy getterów projekcji
    @Query("""
            select pt.name as passTypeName, count(mp) as sold, sum(mp.pricePaid) as revenue
            from MemberPass mp join mp.passType pt
            group by pt.name
            order by sum(mp.pricePaid) desc
            """)
    List<PassRevenue> revenueByPassType();
}
