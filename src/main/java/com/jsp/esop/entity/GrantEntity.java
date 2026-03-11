package com.jsp.esop.entity;

import com.jsp.esop.dto.GrantDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;

@Data
@Entity
@NoArgsConstructor
@Table(name = "grant_master")
public class GrantEntity {

    @Id
    @Column(name = "alt_key")
    private BigInteger altKey = primaryKey();

    @Column(name = "emp_id")
    private BigInteger empId;

    @Column(name = "grant_number")
    private Long grantNumber;

    @Column(name = "grant_price")
    private Double grantPrice;

    @Column(name = "grant_status")
    private String grantStatus = "PENDING";

    @Column(name = "allocation_status")
    private String allocationStatus = "PENDING";

    @Column(name = "is_accepted")
    private String isAccepted;

    @Column(name = "accepted_data")
    private Date acceptedDate;

    @Column(name = "frequency")
    private Long frequency;

    @Column(name = "plan_id")
    private BigInteger planId;

    @Column(name = "grant_date")
    private BigInteger grantDate;

    @Column(name = "create_date")
    private Date createDate = new Date();

    @Column(name = "modified_date")
    private Date modifiedDate;

    public GrantEntity(GrantDTO grantDTO) {
        this.grantPrice = grantDTO.getGrantPrice();
        this.grantNumber = grantDTO.getGrantNumber();
        this.empId = grantDTO.getEmpId();
        this.frequency = grantDTO.getFrequency();
        this.planId = grantDTO.getPlanId();
    }

    private BigInteger primaryKey() {
        return BigInteger.valueOf(ThreadLocalRandom.current().nextLong(Long.MAX_VALUE));
    }

}