package com.vcube.expensetracker.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.expensetracker.model.ExpenseTracker;
import com.vcube.expensetracker.repo.ExpenseTrackerRepo;

//Implementing Business logics in Service Layer
@Service
public class ExpenseTrackerServiceImpl implements ExpenseTrackerService{
	 
	@Autowired
	ExpenseTrackerRepo expenseTrackerRepo;
	
	public List<ExpenseTracker>getAllExpenses(){
		return expenseTrackerRepo.findAll();//Reading all the rows
	}

	@Override
	public ExpenseTracker createExpense(ExpenseTracker expenseTracker) {
		return expenseTrackerRepo.save(expenseTracker);//Insertion
	}

	@Override
	public ExpenseTracker getExpenseByID(Long expenseId) {
		return expenseTrackerRepo.findById(expenseId).get();//Read the Expense Based on ID
		
	}


	@SuppressWarnings("unchecked")
	@Override
	public List<ExpenseTracker> getExpense(String category) {
		  return expenseTrackerRepo.findByCategory(category);
	    
	}
	@Override
	public ExpenseTracker updateExpense(ExpenseTracker expenseTracker, Long expenseId) {
		ExpenseTracker dbExpenseTracker = getExpenseByID(expenseId);
		dbExpenseTracker.setamount(expenseTracker.getamount());
		dbExpenseTracker.setcategory(expenseTracker.getcategory());
		dbExpenseTracker.setdiscripion(expenseTracker.getdiscripion());
		dbExpenseTracker.setexpenseDate(expenseTracker.getexpenseDate());
		dbExpenseTracker.setmerchantName(expenseTracker.getmerchantName());
		dbExpenseTracker.setlocation(expenseTracker.getlocation());
		dbExpenseTracker.setpaymentMode(expenseTracker.getpaymentMode());
		dbExpenseTracker.settitle(expenseTracker.gettitle());
		
		return expenseTrackerRepo.save(dbExpenseTracker);
	}

	@Override
	public void deleteExpense(Long expenseId) {
		expenseTrackerRepo.deleteById(expenseId);
		
	}

	@Override
	public ExpenseTracker getExpense(Long expenseId) {
		// TODO Auto-generated method stub
		return null;
	}

}
