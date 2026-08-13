package com.instaProject;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryPro implements IRetryAnalyzer {

	int current_count =0;
	int max_count=1;
	public boolean retry(ITestResult result) {
		if(current_count<max_count) {
			current_count++;
			return true;
		}else {
		return false;
		}
	}

}
