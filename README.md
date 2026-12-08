# UniAccounts - Work 2 (Behavioral + Structural patterns)

## Run
    mkdir out
    javac -encoding UTF-8 -d out $(find src -name "*.java")
    java -cp out uniaccounts.Main

## Patterns -> classes
| Pattern    | Classes |
|------------|---------|
| Builder (W1)   | StudentAccount.Builder |
| Singleton (W1) | AccountRepository, AuditLogger |
| Prototype (W1) | Prototype, StudentAccount.copyWithIdentity |
| State      | AccountState, BaseState, PendingState, ActiveState, SuspendedState, ClosedState (context: StudentAccount) |
| Observer   | AccountObserver, AccountEventManager, AuditObserver, EmailNotifier, AdminDashboard |
| Strategy   | ExportStrategy, CsvExport, JsonExport, AccountExporter |
| Composite  | UniversityComponent, OrganizationUnit, AccountLeaf |
| Adapter    | StudentSource, LegacyStudentAdapter (adaptee: LegacyStudentSystem) |
| Decorator  | StudentService, BasicService, ServiceDecorator, LibraryService, RestaurantService, InternetService |
| Facade     | UniAccountsFacade |
