//package com.example.spring_archive.batch;
//
//import org.springframework.batch.core.Job;
//import org.springframework.batch.core.JobParameters;
//import org.springframework.batch.core.JobParametersBuilder;
//import org.springframework.batch.core.launch.JobLauncher;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.scheduling.annotation.EnableScheduling;
//import org.springframework.scheduling.annotation.Scheduled;
//
//@Configuration
//@EnableScheduling
//public class JobScheduler {
//
//    private final JobLauncher jobLauncher;
//    private final Job archiveJob;
//
//    public JobScheduler(JobLauncher jobLauncher, Job archiveJob) {
//        this.jobLauncher = jobLauncher;
//        this.archiveJob = archiveJob;
//    }
//
//    /**
//     * Runs the archive job every night at 2:00 AM.
//     */
//    @Scheduled(cron = "0 0 2 * * ?")
//    public void runArchiveJob() {
//        try {
//            JobParameters params = new JobParametersBuilder()
//                    .addLong("run.id", System.currentTimeMillis()) // ensure unique run
//                    .toJobParameters();
//
//            jobLauncher.run(archiveJob, params);
//            System.out.println("Archive job executed successfully.");
//        } catch (Exception e) {
//            System.err.println("Error running archive job: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//}
