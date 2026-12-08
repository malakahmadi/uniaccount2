package uniaccounts.adapter;

import java.util.List;
import uniaccounts.model.StudentAccount;

/** Pattern: ADAPTER (Target) - the interface our system expects. */
public interface StudentSource {
    List<StudentAccount> fetchAccounts();
}
