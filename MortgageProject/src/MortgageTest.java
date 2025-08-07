import static org.junit.Assert.*;

import org.junit.Test;

public class MortgageTest {

	@Test
	public void test1() {
		MortgageCalculatorRefactor mc = new MortgageCalculatorRefactor();
		double result = mc.computeMaxMortgage(new MortgageRequest(1967,5,2,3000,false,0,"Architect"));
	    assertEquals(180000, result, 0.001);
	}
	
	@Test
	public void test2() {
		MortgageCalculatorRefactor mc = new MortgageCalculatorRefactor();
		double result = mc.computeMaxMortgage(new MortgageRequest(2001, 5, 2, 3000, false, 0, "Architect"));
	    assertEquals(0, result, 0.001);
	}
	
	@Test
	public void test3() {
		MortgageCalculatorRefactor mc = new MortgageCalculatorRefactor();
		double result = mc.computeMaxMortgage(new MortgageRequest(1977, 12, 2, 4000, true, 2000, "Developer"));
	    assertEquals(220000, result, 0.001);
	}
	
	@Test
	public void test4() {
		MortgageCalculatorRefactor mc = new MortgageCalculatorRefactor();
		double result = mc.computeMaxMortgage(new MortgageRequest(1954, 5, 12, 5500, false, 0, "Professor"));
	    assertEquals(280000, result, 0.001);
	}

}
