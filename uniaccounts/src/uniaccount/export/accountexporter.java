package uniaccounts.export;

import java.util.List;
import uniaccounts.model.StudentAccount;

/** Pattern: STRATEGY (Context) - uses the chosen strategy without knowing its format. */
public class AccountExporter {
    private ExportStrategy strategy;

    public AccountExporter(ExportStrategy strategy) { this.strategy = strategy; }
    public void setStrategy(ExportStrategy strategy) { this.strategy = strategy; }

    public String export(List<StudentAccount> accounts) { return strategy.export(accounts); }
}
