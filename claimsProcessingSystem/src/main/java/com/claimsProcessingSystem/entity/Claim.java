package com.claimsProcessingSystem.entity;

import java.time.LocalDate;

import com.claimsProcessingSystem.enums.ClaimStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "claims")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double claimAmount;

    private String claimReason;

    private LocalDate claimDate;

    @Enumerated(EnumType.STRING)
    private ClaimStatus status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private User customer;

    @ManyToOne
    @JoinColumn(name = "policy_id")
    private Policy policy;

    @ManyToOne
    @JoinColumn(name = "claims_officer_id")
    private User claimsOfficer;

    public Claim() {
    }

    public Claim(Long id, Double claimAmount, String claimReason,
                 LocalDate claimDate, ClaimStatus status,
                 User customer, Policy policy, User claimsOfficer) {

        this.id = id;
        this.claimAmount = claimAmount;
        this.claimReason = claimReason;
        this.claimDate = claimDate;
        this.status = status;
        this.customer = customer;
        this.policy = policy;
        this.claimsOfficer = claimsOfficer;
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Double getClaimAmount() {
		return claimAmount;
	}

	public void setClaimAmount(Double claimAmount) {
		this.claimAmount = claimAmount;
	}

	public String getClaimReason() {
		return claimReason;
	}

	public void setClaimReason(String claimReason) {
		this.claimReason = claimReason;
	}

	public LocalDate getClaimDate() {
		return claimDate;
	}

	public void setClaimDate(LocalDate claimDate) {
		this.claimDate = claimDate;
	}

	public ClaimStatus getStatus() {
		return status;
	}

	public void setStatus(ClaimStatus status) {
		this.status = status;
	}

	public User getCustomer() {
		return customer;
	}

	public void setCustomer(User customer) {
		this.customer = customer;
	}

	public Policy getPolicy() {
		return policy;
	}

	public void setPolicy(Policy policy) {
		this.policy = policy;
	}

	public User getClaimsOfficer() {
		return claimsOfficer;
	}

	public void setClaimsOfficer(User claimsOfficer) {
		this.claimsOfficer = claimsOfficer;
	}

    
}