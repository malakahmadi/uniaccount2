package uniaccounts.decorator;

/** Pattern: DECORATOR (ConcreteDecorator). */
public class RestaurantService extends ServiceDecorator {
    public RestaurantService(StudentService s) { super(s); }
    @Override public String getDescription() { return wrapped.getDescription() + " + Restaurant"; }
}
