package pl.wsb.gympass.pass.dto;

import pl.wsb.gympass.pass.repository.PassRevenue;

import java.math.BigDecimal;

/** DTO odpowiedzi raportu P3: jeden wiersz „przychód według rodzaju karnetu”. */
public class PassRevenueResponseDTO {

    private final String passType;
    private final long sold;
    private final BigDecimal revenue;

    public PassRevenueResponseDTO(String passType, long sold, BigDecimal revenue) {
        this.passType = passType;
        this.sold = sold;
        this.revenue = revenue;
    }

    // projekcja z zapytania GROUP BY → DTO
    public static PassRevenueResponseDTO from(PassRevenue row) {
        return new PassRevenueResponseDTO(row.getPassTypeName(), row.getSold(), row.getRevenue());
    }

    public String getPassType() {
        return passType;
    }

    public long getSold() {
        return sold;
    }

    public BigDecimal getRevenue() {
        return revenue;
    }
}
