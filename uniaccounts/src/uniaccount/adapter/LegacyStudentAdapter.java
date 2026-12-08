package uniaccounts.adapter;

import java.util.ArrayList;
import java.util.List;
import uniaccounts.core.AuditLogger;
import uniaccounts.legacy.LegacyStudentSystem;
import uniaccounts.model.StudentAccount;

/**
 * Pattern: ADAPTER (Adapter) - converts the text lines of the legacy system
 * (ID;LASTNAME;FIRSTNAME;EMAIL;LEVEL) into StudentAccount objects.
 * LegacyStudentSystem (Adaptee) is wrapped, never modified.
 */
public class LegacyStudentAdapter implements StudentSource {
    private final LegacyStudentSystem legacy;

    public LegacyStudentAdapter(LegacyStudentSystem legacy) { this.legacy = legacy; }

    @Override
    public List<StudentAccount> fetchAccounts() {
        List<StudentAccount> result = new ArrayList<>();
        for (String line : legacy.fetchRecords()) {
            String[] p = line.split(";", -1);
            if (p.length != 5) {
                AuditLogger.getInstance().log("LEGACY line skipped (bad format): " + line);
                continue;
            }
            try {
                String id = p[0].trim();
                String fullName = normalize(p[2]) + " " + normalize(p[1]);   // first + last
                String email = p[3].replaceAll("\\s+", "");                  // "y. Rida@.." -> "y.Rida@.."
                String level = p[4].trim().toUpperCase();
                result.add(new StudentAccount.Builder(id, fullName, email).level(level).build());
            } catch (IllegalArgumentException e) {
                AuditLogger.getInstance().log("LEGACY line skipped (" + e.getMessage() + "): " + line);
            }
        }
        return result;
    }

    private String normalize(String s) {
        s = s.trim();
        if (s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }
}
