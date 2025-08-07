public class MortgageRequest {
    private int yearOfBirth;
    private int monthOfBirth;
    private int dayOfBirth;
    private double monthlyIncome;
    private boolean married;
    private double monthlyIncomePartner;
    private String profession;

    // Constructor
    public MortgageRequest(int yearOfBirth, int monthOfBirth, int dayOfBirth,
                           double monthlyIncome, boolean married,
                           double monthlyIncomePartner, String profession) {
        this.yearOfBirth = yearOfBirth;
        this.monthOfBirth = monthOfBirth;
        this.dayOfBirth = dayOfBirth;
        this.monthlyIncome = monthlyIncome;
        this.married = married;
        this.monthlyIncomePartner = monthlyIncomePartner;
        this.profession = profession;
    }

    // Getters
    public int getYearOfBirth() { return yearOfBirth; }
    public int getMonthOfBirth() { return monthOfBirth; }
    public int getDayOfBirth() { return dayOfBirth; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public boolean isMarried() { return married; }
    public double getMonthlyIncomePartner() { return monthlyIncomePartner; }
    public String getProfession() { return profession; }
}
