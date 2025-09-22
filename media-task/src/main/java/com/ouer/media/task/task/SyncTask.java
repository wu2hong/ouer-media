package com.ouer.media.task.task;

import com.ouer.media.task.controller.CityController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class SyncTask {
    private static final Logger logger = LoggerFactory.getLogger(CityController.class);

    @Scheduled(fixedRate = 60 * 1000)
    public void syncMysqlToHbase() {
        logger.info("syncMysqlToHbase_finished");
    }
}
