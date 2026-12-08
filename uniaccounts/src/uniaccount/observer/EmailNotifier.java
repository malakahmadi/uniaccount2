package uniaccounts.observer;

import uniaccounts.model.StudentAccount;

/** Pattern: OBSERVER (ConcreteObserver) - prints an email message to the student. */
public class EmailNotifier implements AccountObserver {
    @Override
    public void onEvent(EventType type, StudentAccount a) {
        System.out.println("[EMAIL] To: " + a.getEmail()
                + " | Dear " + a.getFullName() + ", your account event: " + type);
    }
}
