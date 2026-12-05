package com.group.libraryapp.domain.loanhistory;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserLoanHistoryRepository extends JpaRepository<UserLoanHistory, Long> {
    boolean existsUserLoanHistoryByBookNameAndIsReturn(String bookName, boolean isReturn);
//    Optional<UserLoanHistory> findByUserIdAndBookName(long userId, String bookName);
}
