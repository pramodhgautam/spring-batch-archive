package com.example.spring_archive.scheduler;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class ArchiveJobScheduler {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final AtomicInteger executionCount = new AtomicInteger(0);

    private final JobLauncher jobLauncher;
    private final Job archiveJob;

    public ArchiveJobScheduler(JobLauncher jobLauncher, Job archiveJob) {
        this.jobLauncher = jobLauncher;
        this.archiveJob = archiveJob;
    }

    /**
     * Run archive job every 2 minutes
     */
    @Scheduled(cron = "0 */2 * * * ?")
    public void runScheduledArchiveJob() {
        int currentExecution = executionCount.incrementAndGet();
        String startTime = LocalDateTime.now().format(formatter);

        System.out.println("=".repeat(50));
        System.out.println("🚀 Execution #" + currentExecution + " - Starting archive job at: " + startTime);
        System.out.println("=".repeat(50));

        try {
            JobParameters jobParameters = new JobParametersBuilder()
                    .addLong("startTime", System.currentTimeMillis())
                    .addString("jobType", "SCHEDULED")
                    .addLong("executionCount", (long) currentExecution)
                    .toJobParameters();

            jobLauncher.run(archiveJob, jobParameters);

            String endTime = LocalDateTime.now().format(formatter);
            System.out.println("✅ Archive job #" + currentExecution + " completed successfully at: " + endTime);

        } catch (Exception e) {
            String errorTime = LocalDateTime.now().format(formatter);
            System.err.println("❌ Archive job #" + currentExecution + " failed at " + errorTime);
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("=".repeat(50));
    }

    /**
     * Health check - runs every minute
     */
    @Scheduled(cron = "0 * * * * ?")
    public void healthCheck() {
        String currentTime = LocalDateTime.now().format(formatter);
        System.out.println("💚 Application is running - Health check at: " + currentTime +
                " | Total executions: " + executionCount.get());
    }
}