package org.example.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "METER_READINGS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeterReading {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reading_seq")
    @SequenceGenerator(name = "reading_seq", sequenceName = "READING_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "METER_ID", nullable = false)
    private ElectricMeter electricMeter;

    @ManyToOne
    @JoinColumn(name = "CONTRACT_ID", nullable = false)
    private Contract contract;

    @Column(name = "READING_DATE", nullable = false)
    private LocalDate readingDate;

    @Column(name = "INDEX_VALUE", nullable = false, precision = 10, scale = 3)
    private BigDecimal indexValue;

    @Enumerated(EnumType.STRING)
    @Column(name = "READING_TYPE", nullable = false, length = 15)
    private ReadingType readingType;

    @ManyToOne
    @JoinColumn(name = "READER_ID")
    private User reader;

    @Column(name = "PHOTO_URL", length = 500)
    private String photoUrl;

    @Column(name = "VALIDATED", nullable = false)
    private Boolean validated = false;
}

enum ReadingType {
    REEL, ESTIME, AUTO
}