package uniaccounts.composite;

import uniaccounts.model.StudentAccount;

/** Pattern: COMPOSITE (Leaf) - a student account. */
public class AccountLeaf implements UniversityComponent {
    private final StudentAccount account;

    public AccountLeaf(StudentAccount account) { this.account = account; }

    @Override public String getName() { return account.getFullName(); }
    @Override public int countAccounts() { return 1; }
    @Override public void print(String indent) {
        System.out.println(indent + "- " + account.getId() + " " + account.getFullName());
    }
}
