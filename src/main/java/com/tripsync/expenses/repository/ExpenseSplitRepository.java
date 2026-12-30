package com.tripsync.expenses.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tripsync.expenses.entity.ExpenseSplit;

import java.util.List;

public interface ExpenseSplitRepository extends JpaRepository<ExpenseSplit,Long> {

    List<ExpenseSplit> findByExpenseId(Long expenseId);
    List<ExpenseSplit> findByUserId(Long userId);
    List<ExpenseSplit> findByExpenseTripIdAndUserId(Long tripId,Long userId);
}