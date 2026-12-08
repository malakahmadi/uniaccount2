package uniaccounts.decorator;

/** Pattern: DECORATOR (ConcreteDecorator). */
public class LibraryService extends ServiceDecorator {
    public LibraryService(StudentService s) { super(s); }
    @Override public String getDescription() { return wrapped.getDescription() + " + Library"; }
}
