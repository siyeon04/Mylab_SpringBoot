package com.rookies5.myspringbootlab.runner;

import com.rookies5.myspringbootlab.config.MyEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@Profile({"prod", "test"})
public class ProfileRunner implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(ProfileRunner.class);

    // prod / test 프로파일일 때 각 Config에서 생성된 Bean이 주입됨
    @Autowired
    private MyEnvironment myEnvironment;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        logger.info("===== [Profile] 활성 환경 정보 =====");
        logger.info("  MyEnvironment.getMode() = {}", myEnvironment.getMode());
    }
}
