package uniaccounts.observer;

import java.util.ArrayList;
import java.util.List;
import uniaccounts.model.StudentAccount;

/** Pattern: OBSERVER (Subject) - keeps the observers and notifies them. */
public class AccountEventManager {
    private final List<AccountObserver> observers = new ArrayList<>();

    public void subscribe(AccountObserver o)   { observers.add(o); }
    public void unsubscribe(AccountObserver o) { observers.remove(o); }

    public void publish(EventType type, StudentAccount account) {
        for (AccountObserver o : observers) o.onEvent(type, account);
    }
}
