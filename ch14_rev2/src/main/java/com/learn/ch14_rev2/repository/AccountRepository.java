package com.learn.ch14_rev2.repository;

import com.learn.ch14_rev2.model.Account;

public interface AccountRepository extends CrudRepository<Account, Long> {
    List<Account> findAccountsByName(String name);
}
