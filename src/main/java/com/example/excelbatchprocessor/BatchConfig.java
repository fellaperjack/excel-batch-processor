package com.example.excelbatchprocessor.config;

import org.springframework.batch.core.StepExecutionListener;
import org.springframework.batch.core.ExitStatus;
import org.springframework.batch.core.StepExecution;
import com.example.excelbatchprocessor.listener.BillHeaderStepListener;
import com.example.excelbatchprocessor.mapper.*;
import com.example.excelbatchprocessor.model.*;
import com.example.excelbatchprocessor.reader.ExcelItemReader;
import com.example.excelbatchprocessor.repository.*;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.transaction.PlatformTransactionManager;
import com.example.excelbatchprocessor.service.BillHeaderService;
import com.example.excelbatchprocessor.mapper.BillShippedGoodRowMapper;
import com.example.excelbatchprocessor.repository.BillShippedGoodRepository;
import com.example.excelbatchprocessor.mapper.BillExtensionRowMapper;
import com.example.excelbatchprocessor.repository.BillExtensionRepository;

@Configuration
public class BatchConfig {

    @Autowired private JobRepository jobRepository;
    @Autowired private PlatformTransactionManager transactionManager;
    @Autowired private UserRepository userRepository;
    @Autowired private BillHeaderRepository billHeaderRepository;
    @Autowired private BillBodyRepository billBodyRepository;
    @Autowired private UserRowMapper userRowMapper;
    @Autowired private BillHeaderRowMapper billHeaderRowMapper;
    @Autowired private BillBodyRowMapper billBodyRowMapper;
    @Autowired private BillHeaderStepListener billHeaderStepListener;
    @Autowired private BillPaymentRowMapper billPaymentRowMapper;
    @Autowired private BillPaymentRepository billPaymentRepository;
    @Autowired private BillHeaderService headerService;
    @Autowired private BillShippedGoodRowMapper billShippedGoodRowMapper;
    @Autowired private BillShippedGoodRepository billShippedGoodRepository;
    @Autowired private BillExtensionRowMapper billExtensionRowMapper;
    @Autowired private BillExtensionRepository billExtensionRepository;
    // === BEAN DEFINITIONS ===

    @Bean
    public ExcelItemReader<User> userExcelReader(UserRowMapper mapper) {
        return new ExcelItemReader<>(new ClassPathResource("data.xlsx"), "Users", mapper);
    }

    @Bean
    public ExcelItemReader<BillHeader> billHeaderReader(BillHeaderRowMapper mapper) {
        return new ExcelItemReader<>(new ClassPathResource("data.xlsx"), "BillHeaders", mapper);
    }

    @Bean
    public ExcelItemReader<BillBody> billBodyReader(BillBodyRowMapper mapper) {
        return new ExcelItemReader<>(new ClassPathResource("data.xlsx"), "BillBodies", mapper);
    }

    @Bean
    public ExcelItemReader<BillPayment> billPaymentReader(BillPaymentRowMapper mapper) {
        return new ExcelItemReader<>(new ClassPathResource("data.xlsx"), "BillPayment", mapper);
    }

    @Bean
    public ExcelItemReader<BillShippedGood> billShippedGoodReader(BillShippedGoodRowMapper mapper) {
        return new ExcelItemReader<>(new ClassPathResource("data.xlsx"), "BillShippedGoods", mapper);
    }

    @Bean
    public ExcelItemReader<BillExtension> billExtensionReader(BillExtensionRowMapper mapper) {
        return new ExcelItemReader<>(new ClassPathResource("data.xlsx"), "BillExtensions", mapper);
    }

    // Writers...

    @Bean
    public RepositoryItemWriter<User> userWriter() {
        RepositoryItemWriter<User> w = new RepositoryItemWriter<>();
        w.setRepository(userRepository);
        w.setMethodName("save");
        return w;
    }

    @Bean
    public RepositoryItemWriter<BillHeader> billHeaderWriter() {
        RepositoryItemWriter<BillHeader> w = new RepositoryItemWriter<>();
        w.setRepository(billHeaderRepository);
        w.setMethodName("save");
        return w;
    }

    @Bean
    public RepositoryItemWriter<BillBody> billBodyWriter() {
        RepositoryItemWriter<BillBody> w = new RepositoryItemWriter<>();
        w.setRepository(billBodyRepository);
        w.setMethodName("save");
        return w;
    }

    @Bean
    public RepositoryItemWriter<BillPayment> billPaymentWriter() {
        RepositoryItemWriter<BillPayment> writer = new RepositoryItemWriter<>();
        writer.setRepository(billPaymentRepository);
        writer.setMethodName("save");
        return writer;
    }

    @Bean
    public RepositoryItemWriter<BillShippedGood> billShippedGoodWriter() {
        RepositoryItemWriter<BillShippedGood> writer = new RepositoryItemWriter<>();
        writer.setRepository(billShippedGoodRepository);
        writer.setMethodName("save");
        return writer;
    }

    @Bean
    public RepositoryItemWriter<BillExtension> billExtensionWriter() {
        RepositoryItemWriter<BillExtension> writer = new RepositoryItemWriter<>();
        writer.setRepository(billExtensionRepository);
        writer.setMethodName("save");
        return writer;
    }


    // Steps — call reader bean methods directly

    @Bean
    public Step userStep() {
        return new StepBuilder("user-step", jobRepository)
                .<User, User>chunk(100, transactionManager)
                .reader(userExcelReader(userRowMapper))   // ✅ This is safe
                .writer(userWriter())
                .build();
    }

    @Bean
    public Step billHeaderStep() {
        return new StepBuilder("bill-header-step", jobRepository)
                .<BillHeader, BillHeader>chunk(100, transactionManager)
                .reader(billHeaderReader(billHeaderRowMapper))
                .writer(billHeaderWriter())
                .listener(billHeaderStepListener)
                .build();
    }

    @Bean
    public Step billBodyStep() {
        return new StepBuilder("bill-body-step", jobRepository)
                .<BillBody, BillBody>chunk(100, transactionManager)
                .reader(billBodyReader(billBodyRowMapper))
                .writer(billBodyWriter())
                .build();
    }

    @Bean
    public Step billPaymentStep() {
        return new StepBuilder("bill-payment-step", jobRepository)
                .<BillPayment, BillPayment>chunk(100, transactionManager)
                .reader(billPaymentReader(billPaymentRowMapper))
                .writer(billPaymentWriter())
                .listener(new StepExecutionListener() {
                    @Override
                    public void beforeStep(StepExecution stepExecution) {
                        System.out.println("🚀 [BILL-PAYMENT-STEP] RELOADING HEADERS FROM DB...");
                        headerService.loadHeadersIntoCache();
                        System.out.println("✅ HEADERS LOADED: " + headerService.getHeaderCacheSize());
                    }
                    @Override
                    public ExitStatus afterStep(StepExecution stepExecution) {
                        return stepExecution.getExitStatus();
                    }
                })
                .build();
    }

    @Bean
    public Step billShippedGoodStep() {
        return new StepBuilder("bill-shipped-good-step", jobRepository)
                .<BillShippedGood, BillShippedGood>chunk(100, transactionManager)
                .reader(billShippedGoodReader(billShippedGoodRowMapper))
                .writer(billShippedGoodWriter())
                .listener(new StepExecutionListener() {
                    @Override
                    public void beforeStep(StepExecution stepExecution) {
                        System.out.println("🚀 [SHIPPED-GOOD-STEP] RELOADING HEADERS FROM DB...");
                        headerService.loadHeadersIntoCache();
                        System.out.println("✅ HEADERS LOADED: " + headerService.getHeaderCacheSize());
                    }
                    @Override
                    public ExitStatus afterStep(StepExecution stepExecution) {
                        return stepExecution.getExitStatus();
                    }
                })
                .build();
    }

    @Bean
    public Step billExtensionStep() {
        return new StepBuilder("bill-extension-step", jobRepository)
                .<BillExtension, BillExtension>chunk(100, transactionManager)
                .reader(billExtensionReader(billExtensionRowMapper))
                .writer(billExtensionWriter())
                .listener(new StepExecutionListener() {
                    @Override
                    public void beforeStep(StepExecution stepExecution) {
                        System.out.println("🚀 [EXTENSION-STEP] RELOADING HEADERS FROM DB...");
                        headerService.loadHeadersIntoCache();
                        System.out.println("✅ HEADERS LOADED: " + headerService.getHeaderCacheSize());
                    }
                    @Override
                    public ExitStatus afterStep(StepExecution stepExecution) {
                        return stepExecution.getExitStatus();
                    }
                })
                .build();
    }

    @Bean
    public Job importAllDataJob() {
        return new JobBuilder("import-all-data-job", jobRepository)
                .start(userStep())
                .next(billHeaderStep())
                .next(billBodyStep())
                .next(billPaymentStep())
                .next(billShippedGoodStep())
                .next(billExtensionStep())
                .build();
    }


}