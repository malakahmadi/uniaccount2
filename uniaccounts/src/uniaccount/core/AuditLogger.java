package uniaccounts.core;

import java.util.ArrayList;
import java.util.List;

/** Pattern: SINGLETON - one audit log for the whole program. */
public class AuditLogger {
    private static final AuditLogger INSTANCE = new AuditLogger();
    private final List<String> entries = new ArrayList<>();

    private AuditLogger() { }
    public static AuditLogger getInstance() { return INSTANCE; }

    public void log(String message) { entries.add(message); }
    public List<String> getEntries() { return new ArrayList<>(entries); }
}
