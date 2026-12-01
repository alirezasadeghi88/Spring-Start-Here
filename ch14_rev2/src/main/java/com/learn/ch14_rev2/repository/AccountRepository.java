package com.learn.ch14_rev2.repository;

import com.learn.ch14_rev2.model.Account;

public interface AccountRepository extends CrudRepository<Account, Long> {

    @Query("SELECT * FROM account WHERE name = :name")
    List<Account> findAccountsByName(String name);
}
