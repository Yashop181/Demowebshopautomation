package snippet;

public class Snippet {
	[RemoteTestNG] detected TestNG version 7.10.2
	SLF4J: Failed to load class "org.slf4j.impl.StaticLoggerBinder".
	SLF4J: Defaulting to no-operation (NOP) logger implementation
	SLF4J: See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.
	Nov 15, 2025 2:33:35 PM org.openqa.selenium.devtools.CdpVersionFinder findNearestMatch
	WARNING: Unable to find CDP implementation matching 142
	Nov 15, 2025 2:33:35 PM org.openqa.selenium.chromium.ChromiumDriver lambda$new$5
	WARNING: Unable to find version of CDP to use for 142.0.7444.135. You may need to include a dependency on a specific version of the CDP using something similar to `org.seleniumhq.selenium:selenium-devtools-v86:4.22.0` where the version ("v86") matches the version of the chromium-based browser you're using and the version number of the artifact is the same as Selenium's.
	Product Name: Music 2
	Product Price: 3.00
	Product URL: https://demowebshop.tricentis.com/music-2
	Is Add To Cart Displayed: true
	Clicking Add to Cart button...
	Current Cart Count: 1
	Current Cart Count: 1
	Cart count reached expected value: true
	Current Cart Count: 1
	Product Name: 3rd Album
	Product Price: 1.00
	Product URL: https://demowebshop.tricentis.com/album-3
	Is Add To Cart Displayed: true
	Clicking Add to Cart button...
	Current Cart Count: 2
	Current Cart Count: 2
	Cart count reached expected value: true
	Current Cart Count: 2
	FAILED: tests.CategoryTest.verifyCategoriesRandomClickAndCheckout
	java.io.FileNotFoundException: src\test\resources\testdata.csv (The system cannot find the file specified)
		at java.base/java.io.FileInputStream.open0(Native Method)
		at java.base/java.io.FileInputStream.open(FileInputStream.java:219)
		at java.base/java.io.FileInputStream.<init>(FileInputStream.java:159)
		at java.base/java.io.FileInputStream.<init>(FileInputStream.java:112)
		at java.base/java.io.FileReader.<init>(FileReader.java:60)
		at tests.CategoryTest.verifyCategoriesRandomClickAndCheckout(CategoryTest.java:137)
		at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:103)
		at java.base/java.lang.reflect.Method.invoke(Method.java:580)
		at org.testng.internal.invokers.MethodInvocationHelper.invokeMethod(MethodInvocationHelper.java:141)
		at org.testng.internal.invokers.TestInvoker.invokeMethod(TestInvoker.java:686)
		at org.testng.internal.invokers.TestInvoker.invokeTestMethod(TestInvoker.java:230)
		at org.testng.internal.invokers.MethodRunner.runInSequence(MethodRunner.java:63)
		at org.testng.internal.invokers.TestInvoker$MethodInvocationAgent.invoke(TestInvoker.java:992)
		at org.testng.internal.invokers.TestInvoker.invokeTestMethods(TestInvoker.java:203)
		at org.testng.internal.invokers.TestMethodWorker.invokeTestMethods(TestMethodWorker.java:154)
		at org.testng.internal.invokers.TestMethodWorker.run(TestMethodWorker.java:134)
		at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
		at org.testng.TestRunner.privateRun(TestRunner.java:739)
		at org.testng.TestRunner.run(TestRunner.java:614)
		at org.testng.SuiteRunner.runTest(SuiteRunner.java:421)
		at org.testng.SuiteRunner.runSequentially(SuiteRunner.java:413)
		at org.testng.SuiteRunner.privateRun(SuiteRunner.java:373)
		at org.testng.SuiteRunner.run(SuiteRunner.java:312)
		at org.testng.SuiteRunnerWorker.runSuite(SuiteRunnerWorker.java:52)
		at org.testng.SuiteRunnerWorker.run(SuiteRunnerWorker.java:95)
		at org.testng.TestNG.runSuitesSequentially(TestNG.java:1274)
		at org.testng.TestNG.runSuitesLocally(TestNG.java:1208)
		at org.testng.TestNG.runSuites(TestNG.java:1112)
		at org.testng.TestNG.run(TestNG.java:1079)
		at org.testng.remote.AbstractRemoteTestNG.run(AbstractRemoteTestNG.java:115)
		at org.testng.remote.RemoteTestNG.initAndRun(RemoteTestNG.java:293)
		at org.testng.remote.RemoteTestNG.main(RemoteTestNG.java:91)
	
	
	===============================================
	    Default test
	    Tests run: 1, Failures: 1, Skips: 0
	===============================================
	
	
	===============================================
	Default suite
	Total tests run: 1, Passes: 0, Failures: 1, Skips: 0
	===============================================
	
	
}

