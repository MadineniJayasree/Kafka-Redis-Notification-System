package com.jayasree.policy_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
public class Policy implements Serializable {
    @Id
    private String policyId;
    private String policyType;
    private String policyHolder;
    @Column(name = "premium_amount")
    private Double premiumAmount;
    private LocalDate expiryDate;
    private String status;

    public Policy(String policyId, String policyType, String policyHolder, Double premiumAmount, LocalDate expiryDate, String status, String userEmail, String userPhone) {
        this.policyId = policyId;
        this.policyType = policyType;
        this.policyHolder = policyHolder;
        this.premiumAmount = premiumAmount;
        this.expiryDate = expiryDate;
        this.status = status;
        this.userEmail = userEmail;
        this.userPhone = userPhone;
    }

    public Policy() {
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(String userPhone) {
        this.userPhone = userPhone;
    }
    @Column(name = "user_email")
    private String userEmail;   // add this
    @Column(name = "user_phone")
    private String userPhone;   // add this

    public String getPolicyId() {
        return policyId;
    }

    public void setPolicyId(String policyId) {
        this.policyId = policyId;
    }

    public String getPolicyType() {
        return policyType;
    }

    public void setPolicyType(String policyType) {
        this.policyType = policyType;
    }

    public String getPolicyHolder() {
        return policyHolder;
    }

    public void setPolicyHolder(String policyHolder) {
        this.policyHolder = policyHolder;
    }

    public Double getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(Double premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Policy{" +
                "policyId='" + policyId + '\'' +
                ", policyType='" + policyType + '\'' +
                ", policyHolder='" + policyHolder + '\'' +
                ", premiumAmount=" + premiumAmount +
                ", expiryDate=" + expiryDate +
                ", status='" + status + '\'' +
                '}';
    }
}
