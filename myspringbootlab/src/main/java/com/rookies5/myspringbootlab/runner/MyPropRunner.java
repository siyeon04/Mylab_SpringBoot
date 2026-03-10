package com.rookies5.myspringbootlab.runner;

import com.rookies5.myspringbootlab.properties.MyPropProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyPropRunner implements ApplicationRunner {

    // slf4j Logger 선언
    private static final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    // @Value 어노테이션으로 직접 주입
    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    // MyPropProperties 객체 주입(Injection)
    @Autowired
    private MyPropProperties myPropProperties;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        //@Value 결과 출력 (logger로 변경)
        logger.info("===== [@Value] application.properties 환경변수 =====");
        logger.info("  @Value myprop.username = {}", username);
        logger.info("  @Value myprop.port     = {}", port);

        //MyPropProperties getter 메서드로 출력
        logger.info("===== [MyPropProperties] ConfigurationProperties =====");
        logger.info("  MyPropProperties.getUsername() = {}", myPropProperties.getUsername());
        logger.info("  MyPropProperties.getPort()     = {}", myPropProperties.getPort());

        // DEBUG 레벨 출력 - test 프로파일에서만 보임
        logger.debug("===== [DEBUG] 디버그 레벨 로그 (test 프로파일에서 확인) =====");
        logger.debug("  [DEBUG] username = {}", myPropProperties.getUsername());
        logger.debug("  [DEBUG] port     = {}", myPropProperties.getPort());
    }
}
