package uniaccounts.export;

import java.util.List;
import uniaccounts.model.StudentAccount;

/** Pattern: STRATEGY (Strategy interface). */
public interface ExportStrategy {
    String export(List<StudentAccount> accounts);
}
