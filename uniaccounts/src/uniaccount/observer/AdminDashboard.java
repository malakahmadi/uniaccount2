package uniaccounts.observer;

import java.util.EnumMap;
import java.util.Map;
import uniaccounts.model.StudentAccount;

/** Pattern: OBSERVER (ConcreteObserver) - counts events by type and prints them. */
public class AdminDashboard implements AccountObserver {
    private final Map<EventType, Integer> counters = new EnumMap<>(EventType.class);

    public AdminDashboard() {
        for (EventType t : EventType.values()) counters.put(t, 0);
    }

    @Override
    public void onEvent(EventType type, StudentAccount a) {
        counters.put(type, counters.get(type) + 1);
        System.out.println("[DASHBOARD] " + type + " = " + counters.get(type));
    }

    public void printSummary() {
        System.out.println("[DASHBOARD] Summary: " + counters);
    }
}
