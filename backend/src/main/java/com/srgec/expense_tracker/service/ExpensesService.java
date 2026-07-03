package com.srgec.expense_tracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.srgec.expense_tracker.model.Expenses;
import com.srgec.expense_tracker.repository.ExpensesRepository;


@Service
public class ExpensesService {
    public final ExpensesRepository repository;
     public ExpensesService(ExpensesRepository repository) {
        this.repository = repository;
    }
     public List<Expenses> getAllExpenses() {
        return repository.findAll();
    }
    public Expenses createExpenses(Expenses expenses) {
        return repository.save(expenses);
    }
    public Expenses getExpenseById(int id){
        return repository.findById(id).orElse(null);
    }
      public Expenses updateExpenses(int id, Expenses expenses) {
        expenses.setId(id);
        return repository.save(expenses);
}
    public String deleteExpenses(int id) {

    System.out.println("Deleting ID: " + id);

    if (!repository.existsById(id)) {
        System.out.println("Expense not found!");
        return "Expense not found";
    }

    repository.deleteById(id);

    System.out.println("Deleted successfully");

    return "Deleted";
}
  
    
}
