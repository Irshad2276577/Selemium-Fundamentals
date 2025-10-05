package TESTListner;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyListner implements ITestListener{
	public void onStart(ITestContext context) {
	    System.out.println("this is on start");
	 }
	public void onTestStart(ITestResult result) {
	   System.out.println("test start.");
	}
	   
	public void onTestSkipped(ITestResult result) {
		    System.out.println("this collect skip");
	}
	
	public void onTestFailure(ITestResult result) {
		    System.out.println("this collect failure");
	}
	
	public void onTestSuccess(ITestResult result) {
	    System.out.println("on success");
	}
	
	public void onFinish(ITestContext context) {
	   System.out.println("on finish");
	 }
}
