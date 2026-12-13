package tn.esprit.onsnagara4cce19.Scheduler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AlertScheduler {

    @Scheduled(cron = "*/15 * * * * *")
    public void alert() {
        log.info("alert");
    }
}