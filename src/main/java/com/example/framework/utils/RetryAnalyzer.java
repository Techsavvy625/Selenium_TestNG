package com.example.framework.utils;

import com.example.framework.config.ConfigManager;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private final int maxRetryCount = ConfigManager.getInt("retry.count", 0);
    private int currentCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (currentCount < maxRetryCount) {
            currentCount++;
            return true;
        }
        return false;
    }
}

