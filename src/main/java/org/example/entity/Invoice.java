package org.example.entity;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "INVOICES")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "invoice_seq")
    @SequenceGenerator(name = "invoice_seq", sequenceName = "INVOICE_SEQ", allocationSize = 1)
    @Column(name = "ID")
    private Long id;

    @Column(name = "INVOICE_NUMBER", nullable = false, unique = true, length = 20)
    private String invoiceNumber;

    @ManyToOne
    @JoinColumn(name = "CLIENT_ID", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "CONTRACT_ID", nullable = false)
    private Contract contract;

    @Column(name = "ISSUE_DATE", nullable = false)
    private LocalDate issueDate;

    @Column(name = "DUE_DATE", nullable = false)
    private LocalDate dueDate;

    @Column(name = "PERIOD_START", nullable = false)
    private LocalDate periodStart;

    @Column(name = "PERIOD_END", nullable = false)
    private LocalDate periodEnd;

    @Column(name = "CONSUMPTION_KWH", precision = 10, scale = 3)
    private BigDecimal consumptionKwh;

    @Column(name = "UNIT_PRICE", precision = 8, scale = 4)
    private BigDecimal unitPrice;

    @Column(name = "SUBTOTAL", precision = 10, scale = 2)
    private BigDecimal subtotal;

    @Column(name = "TAX_AMOUNT", precision = 10, scale = 2)
    private BigDecimal taxAmount;

    @Column(name = "TOTAL_AMOUNT", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false, length = 20)
    private InvoiceStatus status;

    @Column(name = "PDF_URL", length = 500)
    private String pdfUrl;

    @OneToMany(mappedBy = "invoice", cascade = CascadeType.ALL)
    private List<Payment> payments;
}

enum InvoiceStatus {
    DRAFT, SENT, PAID, OVERDUE
}