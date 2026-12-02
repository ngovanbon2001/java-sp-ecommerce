package chinese_learning_app.job;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MyJob {
    @Value("${app.jobs.my-job.enabled:true}")
    private boolean jobEnabled;

    @Scheduled(fixedRate = 50000)
    public void run() {
        System.out.println("Run every 5 seconds");
    }
}
