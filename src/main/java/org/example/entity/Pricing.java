package org.example.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "PRICING")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pricing {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "pricing_seq")
    @SequenceGenerator(name = "pricing_seq", sequenceName = "PRICING_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "TARIFF_NAME", nullable = false, length = 100)
    private String tariffName;

    @Enumerated(EnumType.STRING)
    @Column(name = "ENERGY_TYPE", nullable = false, length = 15)
    private EnergyType energyType;

    @Column(name = "POWER_LEVEL", nullable = false, length = 10)
    private String powerLevel;

    @Column(name = "BASE_PRICE_KWH", precision = 8, scale = 4)
    private BigDecimal basePriceKwh;

    @Column(name = "OFF_PEAK_PRICE_KWH", precision = 8, scale = 4)
    private BigDecimal offPeakPriceKwh;

    @Column(name = "PEAK_PRICE_KWH", precision = 8, scale = 4)
    private BigDecimal peakPriceKwh;

    @Column(name = "SUBSCRIPTION_PRICE", precision = 8, scale = 2)
    private BigDecimal subscriptionPrice;

    @Column(name = "EFFECTIVE_DATE", nullable = false)
    private LocalDate effectiveDate;

    @Column(name = "END_DATE")
    private LocalDate endDate;

    @Column(name = "ACTIVE", nullable = false)
    private Boolean active = true;

    @Column(name = "DESCRIPTION", length = 500)
    private String description;

    @Column(name = "CREATED_AT", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;
}