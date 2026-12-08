package uniaccounts.composite;

import java.util.ArrayList;
import java.util.List;

/** Pattern: COMPOSITE (Composite) - University / Faculty / Department / Group. */
public class OrganizationUnit implements UniversityComponent {
    private final String type;
    private final String name;
    private final List<UniversityComponent> children = new ArrayList<>();

    public OrganizationUnit(String type, String name) { this.type = type; this.name = name; }

    public void add(UniversityComponent c)    { children.add(c); }
    public void remove(UniversityComponent c) { children.remove(c); }

    @Override public String getName() { return name; }

    @Override public int countAccounts() {
        int total = 0;
        for (UniversityComponent c : children) total += c.countAccounts();
        return total;
    }

    @Override public void print(String indent) {
        System.out.println(indent + "+ " + type + ": " + name + " [" + countAccounts() + " accounts]");
        for (UniversityComponent c : children) c.print(indent + "    ");
    }
}
