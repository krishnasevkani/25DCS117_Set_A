package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays = 0;

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    public PremiumMembership(String name) {
        this(name, 1);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500.0;
    }

    @Override
    public double totalFee() {
        double amount = super.totalFee();
        if (getMonths() >= 6) {
            amount = amount - (amount * 0.10);
        }
        return amount;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        int daysLeft = MAX_FREEZE_DAYS - frozenDays;
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                "Freeze limit exceeded: only " + daysLeft + " day(s) left"
            );
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
