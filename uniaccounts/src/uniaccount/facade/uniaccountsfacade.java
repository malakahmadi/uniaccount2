package uniaccounts.facade;

import java.util.List;
import uniaccounts.adapter.StudentSource;
import uniaccounts.core.AccountRepository;
import uniaccounts.core.AuditLogger;
import uniaccounts.export.AccountExporter;
import uniaccounts.export.ExportStrategy;
import uniaccounts.model.StudentAccount;
import uniaccounts.observer.AccountEventManager;
import uniaccounts.observer.AccountObserver;
import uniaccounts.observer.EventType;

/**
 * Pattern: FACADE - one simple entry point hiding the repository, the state
 * transitions, the observers, the legacy import and the export.
 */
public class UniAccountsFacade {
    private final AccountRepository repository = AccountRepository.getInstance();
    private final AccountEventManager events = new AccountEventManager();

    public void subscribe(AccountObserver o) { events.subscribe(o); }

    public void enroll(StudentAccount account) {
        repository.save(account);
        events.publish(EventType.CREATED, account);
    }

    public void activate(String id) {
        StudentAccount a = get(id);
        a.activate();                                  // throws if the transition is illegal
        events.publish(EventType.ACTIVATED, a);
    }

    public void suspend(String id) {
        StudentAccount a = get(id);
        a.suspend();
        events.publish(EventType.SUSPENDED, a);
    }

    public void close(String id) {
        StudentAccount a = get(id);
        a.close();
        events.publish(EventType.CLOSED, a);
    }

    /** Imports accounts from any source (e.g. the legacy system through its Adapter). */
    public int importFrom(StudentSource source) {
        int imported = 0;
        for (StudentAccount a : source.fetchAccounts()) {
            try {
                repository.save(a);
                events.publish(EventType.IMPORTED, a);
                imported++;
            } catch (IllegalStateException e) {        // duplicate id
                AuditLogger.getInstance().log("IMPORT rejected: " + e.getMessage());
                System.out.println("[IMPORT] rejected: " + e.getMessage());
            }
        }
        return imported;
    }

    public String export(ExportStrategy strategy) {
        return new AccountExporter(strategy).export(repository.findAll());
    }

    public StudentAccount get(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Unknown account: " + id));
    }

    public List<StudentAccount> findAll() { return repository.findAll(); }
}
