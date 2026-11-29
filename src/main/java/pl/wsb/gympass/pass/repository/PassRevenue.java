package pl.wsb.gympass.pass.repository;

import java.math.BigDecimal;

/**
 * Projekcja: jeden wiersz zestawienia „przychód według rodzaju karnetu” (P3). To nie encja, tylko kształt wyniku zapytania;
 * Spring Data wypełnia gettery wartościami kolumn o tych samych aliasach (as passTypeName -> getPassTypeName()).
 */
public interface PassRevenue {

    String getPassTypeName();

    long getSold();             // count(…) -> long

    BigDecimal getRevenue();    // sum(…) po polu BigDecimal -> BigDecimal
}
