package uniaccounts.decorator;

/** Pattern: DECORATOR (ConcreteComponent) - the base service every student has. */
public class BasicService implements StudentService {
    @Override public String getDescription() { return "Account access"; }
}
