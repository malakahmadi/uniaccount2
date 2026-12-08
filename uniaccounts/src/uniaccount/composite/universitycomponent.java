package uniaccounts.composite;

/** Pattern: COMPOSITE (Component). */
public interface UniversityComponent {
    String getName();
    int countAccounts();
    void print(String indent);
}
