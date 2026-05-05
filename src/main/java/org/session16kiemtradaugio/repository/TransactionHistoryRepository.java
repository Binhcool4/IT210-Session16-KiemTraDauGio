package org.session16kiemtradaugio.repository;

import org.session16kiemtradaugio.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import java.math.BigDecimal;
import java.util.List;

public interface TransactionHistoryRepository
        extends JpaRepository<TransactionHistory, Long> {

    // 1. Paging theo walletId
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    // 2. Custom Query
    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findLargeTransactions(BigDecimal amount);
}
