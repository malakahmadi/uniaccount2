package uniaccounts.core;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import uniaccounts.model.StudentAccount;

/** Pattern: SINGLETON - one central repository for all accounts. */
public class AccountRepository {
    private static final AccountRepository INSTANCE = new AccountRepository();
    private final Map<String, StudentAccount> accounts = new LinkedHashMap<>();

    private AccountRepository() { }
    public static AccountRepository getInstance() { return INSTANCE; }

    public void save(StudentAccount a) {
        if (accounts.containsKey(a.getId()))
            throw new IllegalStateException("Duplicate id: " + a.getId());
        accounts.put(a.getId(), a);
    }
    public Optional<StudentAccount> findById(String id) { return Optional.ofNullable(accounts.get(id)); }
    public List<StudentAccount> findAll() { return new ArrayList<>(accounts.values()); }
    public int count() { return accounts.size(); }
}
