package Agent.Boleto.Service;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.core.step.tasklet.Tasklet;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BoletoBatchService {

    private final BoletoService boletoService;

    public BoletoBatchService(BoletoService boletoService) {
        this.boletoService = boletoService;
    }

    @Bean
    public Tasklet boletoTasklet() {
        return (contribution, chunkContext) -> {
            boletoService.verificarBoleto();
            return null;
        };
    }

    @Bean
    public Job boletoJob(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager
    ) {

        Step step = new StepBuilder("boletoStep", jobRepository)
                .tasklet(boletoTasklet(), transactionManager)
                .build();

        return new JobBuilder("boletoJob", jobRepository)
                .start(step)
                .build();
    }
}