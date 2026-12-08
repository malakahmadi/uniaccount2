package uniaccounts.decorator;

/** Pattern: DECORATOR (Decorator) - wraps a StudentService and adds an extra service. */
public abstract class ServiceDecorator implements StudentService {
    protected final StudentService wrapped;

    protected ServiceDecorator(StudentService wrapped) { this.wrapped = wrapped; }
}
