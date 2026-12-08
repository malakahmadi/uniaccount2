package uniaccounts.export;

import java.util.List;
import uniaccounts.model.StudentAccount;

/** Pattern: STRATEGY (ConcreteStrategy) - CSV: header line then one line per account. */
public class CsvExport implements ExportStrategy {
    @Override
    public String export(List<StudentAccount> accounts) {
        StringBuilder sb = new StringBuilder("id,name,level,status\n");
        for (StudentAccount a : accounts) {
            sb.append(esc(a.getId())).append(',')
              .append(esc(a.getFullName())).append(',')
              .append(esc(a.getLevel())).append(',')
              .append(esc(a.getStatus())).append('\n');
        }
        return sb.toString();
    }

    private String esc(String s) {
        if (s.contains(",") || s.contains("\"") || s.contains("\n"))
            return "\"" + s.replace("\"", "\"\"") + "\"";
        return s;
    }
}
