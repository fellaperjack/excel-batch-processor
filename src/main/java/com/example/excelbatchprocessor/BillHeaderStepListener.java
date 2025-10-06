package com.example.excelbatchprocessor.listener;

import com.example.excelbatchprocessor.service.BillHeaderService;
import org.springframework.batch.core.StepExecution;
import org.springframework.batch.core.annotation.AfterStep;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BillHeaderStepListener {

    @Autowired
    private BillHeaderService headerService;

    @AfterStep
    public void afterBillHeaderStep(StepExecution stepExecution) {
        System.out.println("🏁 BILL-HEADER-STEP COMPLETED. NOW LOADING CACHE...");
        headerService.loadHeadersIntoCache();
        System.out.println("✅ CACHE RELOADED. SIZE: " + headerService.getHeaderCacheSize()); // ← Add this method too
    }
}