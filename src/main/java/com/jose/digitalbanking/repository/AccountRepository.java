package com.jose.digitalbanking.repository;

import com.jose.digitalbanking.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    // Aqui poderei adicionar consultas personalizadas futuramente
}
