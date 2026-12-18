package Agent.Boleto.Service;

import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.parameters.JobParameters;
import org.springframework.batch.core.job.parameters.JobParametersBuilder;
import org.springframework.batch.core.launch.JobOperator;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BatchScheduler {

    private final JobOperator jobOperator;
    private final Job boletoJob;

    public BatchScheduler(JobOperator jobOperator, Job boletoJob) {
        this.jobOperator = jobOperator;
        this.boletoJob = boletoJob;
    }

    @Scheduled(cron = "0 0 22 * * *")
    public void executarDiariamente() throws Exception {

        JobParameters params = new JobParametersBuilder()
                .addLong("timestamp", System.currentTimeMillis())
                .toJobParameters();

        jobOperator.start(boletoJob, params);
    }
}