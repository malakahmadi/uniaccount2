package uniaccounts.observer;

import uniaccounts.core.AuditLogger;
import uniaccounts.model.StudentAccount;

/** Pattern: OBSERVER (ConcreteObserver) - writes every event in the AuditLogger. */
public class AuditObserver implements AccountObserver {
    @Override
    public void onEvent(EventType type, StudentAccount a) {
        AuditLogger.getInstance().log(type + " -> " + a.getId() + " (" + a.getFullName() + ")");
    }
}
