package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Logger {
    static boolean debug = false;

    static {
        String lowerCase = System.getProperty("org.bytedeco.javacpp.logger.debug", "false").toLowerCase();
        debug = lowerCase.equals("true") || lowerCase.equals("t") || lowerCase.equals("");
    }

    public static Logger create(Class cls) {
        String lowerCase = System.getProperty("org.bytedeco.javacpp.logger", "").toLowerCase();
        return (lowerCase.equals("slf4j") || lowerCase.equals("slf4jlogger")) ? new Slf4jLogger(cls) : new Logger();
    }

    public void debug(String str) {
        System.err.println("Debug: " + str);
    }

    public void error(String str) {
        System.err.println("Error: " + str);
    }

    public void info(String str) {
        System.err.println("Info: " + str);
    }

    public boolean isDebugEnabled() {
        return debug;
    }

    public boolean isErrorEnabled() {
        return true;
    }

    public boolean isInfoEnabled() {
        return true;
    }

    public boolean isWarnEnabled() {
        return true;
    }

    public void warn(String str) {
        System.err.println("Warning: " + str);
    }
}
