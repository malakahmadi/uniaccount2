package uniaccounts.export;

import java.util.List;
import uniaccounts.model.StudentAccount;

/** Pattern: STRATEGY (ConcreteStrategy) - JSON array of objects. */
public class JsonExport implements ExportStrategy {
    @Override
    public String export(List<StudentAccount> accounts) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < accounts.size(); i++) {
            StudentAccount a = accounts.get(i);
            sb.append("  {\"id\": \"").append(esc(a.getId()))
              .append("\", \"name\": \"").append(esc(a.getFullName()))
              .append("\", \"level\": \"").append(esc(a.getLevel()))
              .append("\", \"status\": \"").append(esc(a.getStatus())).append("\"}");
            sb.append(i < accounts.size() - 1 ? ",\n" : "\n");
        }
        return sb.append("]").toString();
    }

    private String esc(String s) {
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
