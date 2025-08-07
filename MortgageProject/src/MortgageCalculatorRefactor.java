import java.time.LocalDate;
import java.time.Period;
import java.util.Set;

public class MortgageCalculatorRefactor {
    private static final double LOW_INCOME_THRESHOLD = 3000;
    private static final double MID_INCOME_THRESHOLD = 5000;

    private static final double LOW_INCOME_DEV_MORTGAGE = 160000;
    private static final double MID_INCOME_DEV_MORTGAGE = 180000;
    private static final double HIGH_INCOME_DEV_MORTGAGE = 220000;
    private static final double LOW_INCOME_TESTER_MORTGAGE = 120000;
    private static final double MID_INCOME_TESTER_MORTGAGE = 140000;
    private static final double HIGH_INCOME_TESTER_MORTGAGE = 160000;
    private static final double LOW_INCOME_MANAGEMENT = 220000;
    private static final double MID_INCOME_MANAGEMENT = 250000;
    private static final double HIGH_INCOME_MANAGEMENT = 280000;

    private static final double LOW_INCOME = 2000;
    private static final double MID_INCOME = 3000;
    private static final double HIGH_INCOME = 5000;

    private static final int AGE_18 = 18;

    private static final Set<String> HIGH = Set.of("Department head", "Professor");
    private static final Set<String> MID = Set.of("Developer", "Architect", "Scrum master");
    private static final Set<String> LOW = Set.of("Tester", "System Administrator", "Technical writer");

    public double computeMaxMortgage(MortgageRequest request) {
        int age = calculateAge(request.getYearOfBirth(), request.getMonthOfBirth(), request.getDayOfBirth());
        System.out.println(age);
        if (age < 18) return 0;

        double effectiveIncome = request.isMarried()
                ? request.getMonthlyIncome() + (request.getMonthlyIncomePartner() * 0.94)
                : request.getMonthlyIncome();

        return determineMortgageAmount(effectiveIncome, request.getProfession());
    }



    private int calculateAge(int year, int month, int day) {
        return Period.between(LocalDate.of(year, month, day), LocalDate.now()).getYears();
    }
    private double determineMortgageAmount(double income, String profession) {
        if (income < LOW_INCOME) return 0;

        if (income < MID_INCOME) return getAmountByProfession(profession, LOW_INCOME_DEV_MORTGAGE, LOW_INCOME_TESTER_MORTGAGE, LOW_INCOME_MANAGEMENT);
        if (income < HIGH_INCOME) return getAmountByProfession(profession, MID_INCOME_DEV_MORTGAGE, MID_INCOME_TESTER_MORTGAGE, MID_INCOME_MANAGEMENT);
        return getAmountByProfession(profession, HIGH_INCOME_DEV_MORTGAGE, HIGH_INCOME_TESTER_MORTGAGE, HIGH_INCOME_MANAGEMENT);
    }

    private double getAmountByProfession(String profession, double mid, double low, double high) {
        if (MID.contains(profession)) return mid;
        if (LOW.contains(profession)) return low;
        if (HIGH.contains(profession)) return high;
        return 0;
    }
}
