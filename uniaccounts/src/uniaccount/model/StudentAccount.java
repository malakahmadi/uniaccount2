package uniaccounts.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import uniaccounts.state.AccountState;
import uniaccounts.state.PendingState;

/**
 * Pattern: PROTOTYPE (ConcretePrototype) + BUILDER (Product) + STATE (Context).
 * Work 2 modification: only the "state" field and its methods were added
 * (needed by the State pattern). The Builder/Prototype code is unchanged.
 */
public class StudentAccount implements Prototype<StudentAccount> {

    private static final List<String> LEVELS = Arrays.asList("L1", "L2", "L3", "M1", "M2");

    private final String id;
    private final String fullName;
    private final String email;
    private final String phone;
    private final String level;
    private final String major;
    private final boolean scholarship;
    private final List<String> courses;

    // ---- Work 2: STATE (Context) ----
    private AccountState state = new PendingState();

    private StudentAccount(Builder b) {
        this.id = b.id;
        this.fullName = b.fullName;
        this.email = b.email;
        this.phone = b.phone;
        this.level = b.level;
        this.major = b.major;
        this.scholarship = b.scholarship;
        this.courses = new ArrayList<>(b.courses);
    }

    // ---------- Prototype ----------
    @Override
    public StudentAccount copyWithIdentity(String newId, String newName, String newEmail) {
        return new Builder(newId, newName, newEmail)
                .level(level).major(major).scholarship(scholarship)
                .courses(courses).build();          // new copy, state = PENDING
    }

    // ---------- State: delegation to the current state ----------
    public void activate() { state.activate(this); }
    public void suspend()  { state.suspend(this); }
    public void close()    { state.close(this); }
    public boolean canLogin() { return state.canLogin(); }
    public void setState(AccountState s) { this.state = s; }
    public String getStatus() { return state.name(); }

    // ---------- Getters ----------
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getLevel() { return level; }
    public String getMajor() { return major; }
    public boolean hasScholarship() { return scholarship; }
    public List<String> getCourses() { return Collections.unmodifiableList(courses); }

    @Override
    public String toString() {
        return id + " | " + fullName + " | " + level + " | " + getStatus();
    }

    // ================= Pattern: BUILDER =================
    public static class Builder {
        private final String id, fullName, email;
        private String phone = null;
        private String level = "L1";
        private String major;
        private boolean scholarship = false;
        private List<String> courses = new ArrayList<>();

        public Builder(String id, String fullName, String email) {
            this.id = id; this.fullName = fullName; this.email = email;
        }
        public Builder phone(String v) { this.phone = v; return this; }
        public Builder level(String v) { this.level = v; return this; }
        public Builder major(String v) { this.major = v; return this; }
        public Builder scholarship(boolean v) { this.scholarship = v; return this; }
        public Builder courses(List<String> v) { this.courses = new ArrayList<>(v); return this; }

        public StudentAccount build() {
            if (id == null || id.trim().isEmpty())
                throw new IllegalArgumentException("id is required");
            if (fullName == null || fullName.trim().isEmpty())
                throw new IllegalArgumentException("fullName is required");
            if (email == null || !email.contains("@"))
                throw new IllegalArgumentException("invalid email: " + email);
            if (!LEVELS.contains(level))
                throw new IllegalArgumentException("invalid level: " + level);
            return new StudentAccount(this);
        }
    }
}
