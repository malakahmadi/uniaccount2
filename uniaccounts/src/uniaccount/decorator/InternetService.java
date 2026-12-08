package uniaccounts.decorator;

/** Pattern: DECORATOR (ConcreteDecorator). */
public class InternetService extends ServiceDecorator {
    public InternetService(StudentService s) { super(s); }
    @Override public String getDescription() { return wrapped.getDescription() + " + Internet"; }
}
