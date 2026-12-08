package uniaccounts.model;

/** Pattern: PROTOTYPE (Prototype interface). */
public interface Prototype<T> {
    /** Clones the object and changes only the identity. */
    T copyWithIdentity(String id, String fullName, String email);
}
