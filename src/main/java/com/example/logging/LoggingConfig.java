
package com.example.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.LoggerConfig;
import org.apache.logging.log4j.Level;

public class LoggingConfig {

    public static void configure() {
        String profile = System.getenv("LOGGING_PROFILE");

        if (profile == null || profile.trim().isEmpty()) {
            profile = "console";
        }

        LoggerContext context =
                (LoggerContext) LogManager.getContext(false);

        Configuration config = context.getConfiguration();
        LoggerConfig rootLogger = config.getRootLogger();

        if (profile.equalsIgnoreCase("file")) {
            org.apache.logging.log4j.core.Appender fileAppender =
                    config.getAppender("FileAppender");

            if (fileAppender == null) {
                System.out.println(
                        "FileAppender not found. Check log4j2.xml.");
                return;
            }

            rootLogger.removeAppender("Console");
            rootLogger.addAppender(fileAppender, Level.INFO, null);

        } else {
            org.apache.logging.log4j.core.Appender consoleAppender =
                    config.getAppender("Console");

            if (consoleAppender == null) {
                System.out.println(
                        "Console appender not found. Check log4j2.xml.");
                return;
            }

            rootLogger.removeAppender("FileAppender");
            rootLogger.addAppender(consoleAppender, Level.INFO, null);
        }

        rootLogger.setLevel(Level.INFO);
        context.updateLoggers();
    }
}
