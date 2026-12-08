package uniaccounts.observer;

import uniaccounts.model.StudentAccount;

/** Pattern: OBSERVER (Observer interface). */
public interface AccountObserver {
    void onEvent(EventType type, StudentAccount account);
}
