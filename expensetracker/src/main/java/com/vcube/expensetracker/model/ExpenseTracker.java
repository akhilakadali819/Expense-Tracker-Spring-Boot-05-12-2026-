package com.vcube.expensetracker.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;


@Entity
@Table(name = "expansetracker81")
@Setter
@Getter
public class ExpenseTracker {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	Long expenseId;
	String title;
	String discripion;
	BigDecimal amount;
	String category;
	String paymentMode;
	LocalDate expenseDate;
	String merchantName;
	String location;
	public Long getExpenseId() {
		return expenseId;
	}
	public void setExpenseId(Long expenseId) {
		this.expenseId = expenseId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDiscripion() {
		return discripion;
	}
	public void setDiscripion(String discripion) {
		this.discripion = discripion;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getPaymentMode() {
		return paymentMode;
	}
	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}
	public LocalDate getExpenseDate() {
		return expenseDate;
	}
	public void setExpenseDate(LocalDate expenseDate) {
		this.expenseDate = expenseDate;
	}
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public Object getDescription() {
		// TODO Auto-generated method stub
		return null;
	}
	public LocalDate getEpenseDate() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setDescription(Object description) {
		// TODO Auto-generated method stub
		
	}
	public Object getmerchantName() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setmerchantName(Object getmerchantName) {
		// TODO Auto-generated method stub
		
	}
	public Object getlocation() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getpaymentMode() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getdiscripion() {
		// TODO Auto-generated method stub
		return null;
	}
	public Object getamount() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setamount(Object getamount) {
		// TODO Auto-generated method stub
		
	}
	public Object getcategory() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setcategory(Object getcategory) {
		// TODO Auto-generated method stub
		
	}
	public void setdiscripion(Object getdiscripion) {
		// TODO Auto-generated method stub
		
	}
	public Object getexpenseDate() {
		// TODO Auto-generated method stub
		return null;
	}
	public void setexpenseDate(Object getexpenseDate) {
		// TODO Auto-generated method stub
		
	}
	public void setlocation(Object getlocation) {
		// TODO Auto-generated method stub
		
	}
	public void setpaymentMode(Object getpaymentMode) {
		// TODO Auto-generated method stub
		
	}
	public Object gettitle() {
		// TODO Auto-generated method stub
		return null;
	}
	public void settitle(Object gettitle) {
		// TODO Auto-generated method stub
		
	}

	
	
	
}
