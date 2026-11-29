
package com.example.logging;

import org.apache.logging.log4j.Logger;

public class SampleApplication {

    private static final Logger logger =
            LoggerFactory.getLogger(SampleApplication.class);

    public static void main(String[] args) {

        LoggingConfig.configure();

        logger.info("Application started successfully.");
        logger.warn("This is a warning message.");
        logger.error("This is an error message.");

        System.out.println("Logging demonstration completed.");
    }
}
