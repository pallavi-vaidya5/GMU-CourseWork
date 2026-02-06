import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.Collection;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

@RunWith(Parameterized.class)
public class CalMutantsParameterizedTest {

	//test inputs;
	public int month1, day1, month2, day2, year;
	public int numDays, expectedResult;
	
	
	public CalMutantsParameterizedTest(int month1, int day1, int month2, int day2, int year, int expectedResult) {
		
		this.month1 = month1;
		this.day1 = day1;
		this.month2 = month2;
		this.day2 = day2;
		this.year = year;
		this.expectedResult=expectedResult;
		
	}
	
	//static method that generates the test data
	@Parameters
	public static Collection<Object[]> params()
	{
		return Arrays.asList(new Object[][] {


{1,28,1,28,1999,0},
{1,29,2,29,2400,31},
{1,30,3,30,1996,60},
{1,31,4,10,2100,69},
{1,10,5,31,2400,142},
{1,28,6,10,1996,134},
{1,29,7,28,2100,180},
{1,30,8,29,1999,211},
{1,31,9,30,2400,243},
{1,10,10,10,1999,273},
{1,28,11,29,2100,305},
{1,29,12,31,1996,337},
{2,10,2,28,1996,18},
{2,28,3,31,1999,31},
{2,29,4,30,2400,61},
{2,28,5,10,2100,71},
{2,10,6,29,2100,139},
{2,10,7,30,1999,170},
{2,29,8,10,2400,163},
{2,10,9,28,1996,231},
{2,28,10,30,2100,244},
{2,29,11,28,2400,273},
{2,10,12,29,1996,323},
{3,31,3,31,1999,0},
{3,30,4,28,1999,29},
{3,29,5,29,1999,61},
{3,30,6,30,1999,92},
{3,28,7,10,1999,104},
{3,10,8,31,1999,174},
{3,30,9,10,1999,164},
{3,31,10,28,1999,211},
{3,31,11,29,1999,243},
{3,30,12,31,1999,276},
{4,28,4,29,1999,1},
{4,30,5,30,1999,30},
{4,29,6,28,1999,60},
{4,30,7,31,1999,92},
{4,10,8,10,1999,122},
{4,28,9,29,1999,154},
{4,29,10,31,1999,185},
{4,30,11,30,1999,214},
{4,28,12,10,1999,226},
{5,31,5,31,1999,0},
{5,31,6,28,1999,28},
{5,31,7,29,1999,59},
{5,28,8,30,1999,94},
{5,29,9,10,1999,104},
{5,30,10,29,1999,152},
{5,10,11,10,1999,184},
{5,31,12,28,1999,211},
{6,10,6,30,1999,20},
{6,29,7,31,1999,32},
{6,30,8,28,1999,59},
{6,28,9,29,1999,93},
{6,30,10,10,1999,102},
{6,30,11,10,1999,133},
{6,30,12,30,1999,183},
{7,31,7,31,1999,0},
{7,31,8,28,1999,28},
{7,10,9,30,1999,82},
{7,29,10,10,1999,73},
{7,30,11,29,1999,122},
{7,28,12,29,1999,154},
{8,31,8,31,1999,0},
{8,10,9,28,1999,49},
{8,29,10,30,1999,62},
{8,30,11,10,1999,72},
{8,28,12,29,1999,123},
{9,29,9,30,1999,1},
{9,30,10,31,1999,31},
{9,10,11,28,1999,79},
{9,28,12,29,1999,92},
{10,31,10,31,1999,0},
{10,10,11,10,1999,31},
{10,29,12,28,1999,60},
{11,30,11,30,1999,0},
{11,10,12,31,1999,51},
{12,31,12,31,1999,0},
{1,10,1,10,2100,0},
{1,10,3,28,2400,78},
{2,10,4,10,1996,60},
{1,28,2,10,2100,13},
{1,29,1,29,2400,0},
{1,29,3,29,2100,59},
{1,30,1,30,1996,0},
{1,30,2,29,2400,30},
{1,31,1,31,1996,0},
{1,31,2,10,1999,10},
{12,10,12,28,1999,18},
{10,28,11,30,1999,33},
{11,28,12,10,1999,12},
{12,28,12,29,1999,1},
{11,29,12,28,1999,29},
{12,29,12,30,1999,1},
{10,30,11,29,1999,30},
{12,30,12,30,1999,0},
{1,30,3,10,2100,39},
{2,29,5,28,1996,89},
{9,10,11,10,1999,61},
{12,10,12,10,1999,0},
{11,30,12,29,1999,29},
{1,31,8,31,2100,212},
{1,28,6,10,2400,134},
{2,10,7,10,1996,151},
{1,29,8,29,1996,213},
{1,31,10,30,1996,273},
{1,28,11,30,1996,307},
{2,10,9,29,2100,231},
{1,30,12,31,2100,335},
{2,29,7,28,2400,150},
{1,30,10,28,2400,272},
{1,29,12,30,2400,336}
			
		});
		
	}

	@Test
	public void CalMutantsTestMethod1() {
		CalMutants mutant = new CalMutants(1);
		numDays = mutant.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 1 caught");
		
	}
	@Test
	public void CalMutantsTestMethod2() {
		CalMutants mutant = new CalMutants(2);
		numDays = mutant.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 2 caught");
		
	}
	@Test
	public void CalMutantsTestMethod3() {
		CalMutants mutant1 = new CalMutants(3);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 3 caught");
		
	}
	@Test
	public void CalMutantsTestMethod4() {
		CalMutants mutant1 = new CalMutants(4);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 4 caught");
		
	}
	@Test
	public void CalMutantsTestMethod5() {
		CalMutants mutant1 = new CalMutants(5);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 5 caught");
		
	}
	@Test
	public void CalMutantsTestMethod6() {
		CalMutants mutant1 = new CalMutants(6);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 6 caught");
		
	}
	@Test
	public void CalMutantsTestMethod7() {
		CalMutants mutant1 = new CalMutants(7);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 7 caught");
		
	}
	@Test
	public void CalMutantsTestMethod8() {
		CalMutants mutant1 = new CalMutants(8);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 8 caught");
		
	}
	
	@Test
	public void CalMutantsTestMethod9() {
		CalMutants mutant1 = new CalMutants(9);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 9 caught");
		
	}
	@Test
	public void CalMutantsTestMethod10() {
		CalMutants mutant1 = new CalMutants(10);
		numDays = mutant1.cal(month1, day1, month2, day2, year);
		assertEquals(expectedResult, numDays, "mutant 10 caught");
		
	}
	
	
}
