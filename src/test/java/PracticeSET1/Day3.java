package PracticeSET1;
import org.testng.annotations.*;

public class Day3 {
		@DataProvider(name="loginData")
		public Object[][] testLogin(){
			return new Object[][] {
				{"Hello","Rising"},
				{"In the","Sky"}
			};
		}
		
		@Test(dataProvider="loginData")
		public void testLoginData(String name,String prespective) {
			System.out.println(name +"\t"+ prespective);
		}
		
}
