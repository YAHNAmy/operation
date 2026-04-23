package com.securities.operation.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "operation")
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "deal_id", nullable = false)
    private Deal deal;

    @ManyToOne
    @JoinColumn(name = "sub_account_id", nullable = false)
    private SubAccount subAccount;

    @Column(nullable = false)
    private String number;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private String type; // 'покупка' или 'продажа'

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal sum;

    @Column(name = "saldo_input", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoInput;

    @Column(name = "saldo_output", nullable = false, precision = 15, scale = 2)
    private BigDecimal saldoOutput;

    // Constructors
    public Operation() {}

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Deal getDeal() {
        return deal;
    }

    public void setDeal(Deal deal) {
        this.deal = deal;
    }

    public SubAccount getSubAccount() {
        return subAccount;
    }

    public void setSubAccount(SubAccount subAccount) {
        this.subAccount = subAccount;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public BigDecimal getSum() {
        return sum;
    }

    public void setSum(BigDecimal sum) {
        this.sum = sum;
    }

    public BigDecimal getSaldoInput() {
        return saldoInput;
    }

    public void setSaldoInput(BigDecimal saldoInput) {
        this.saldoInput = saldoInput;
    }

    public BigDecimal getSaldoOutput() {
        return saldoOutput;
    }

    public void setSaldoOutput(BigDecimal saldoOutput) {
        this.saldoOutput = saldoOutput;
    }
}