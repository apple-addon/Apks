package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Logger {
    static boolean debug = false;

    static {
            java.lang.String r0 = "org.bytedeco.javacpp.logger.debug"
            java.lang.String r1 = "false"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "true"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L27
            java.lang.String r1 = "t"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L27
            java.lang.String r1 = ""
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L25
            goto L27
        L25:
            r0 = 0
            goto L28
        L27:
            r0 = 1
        L28:
            org.bytedeco.javacpp.tools.Logger.debug = r0
            return
    }

    public Logger() {
            r0 = this;
            r0.<init>()
            return
    }

    public static org.bytedeco.javacpp.tools.Logger create(java.lang.Class r2) {
            java.lang.String r0 = "org.bytedeco.javacpp.logger"
            java.lang.String r1 = ""
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "slf4j"
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L23
            java.lang.String r1 = "slf4jlogger"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1d
            goto L23
        L1d:
            org.bytedeco.javacpp.tools.Logger r2 = new org.bytedeco.javacpp.tools.Logger
            r2.<init>()
            return r2
        L23:
            org.bytedeco.javacpp.tools.Slf4jLogger r0 = new org.bytedeco.javacpp.tools.Slf4jLogger
            r0.<init>(r2)
            return r0
    }

    public void debug(java.lang.String r3) {
            r2 = this;
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Debug: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.println(r3)
            return
    }

    public void error(java.lang.String r3) {
            r2 = this;
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.println(r3)
            return
    }

    public void info(java.lang.String r3) {
            r2 = this;
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Info: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.println(r3)
            return
    }

    public boolean isDebugEnabled() {
            r0 = this;
            boolean r0 = org.bytedeco.javacpp.tools.Logger.debug
            return r0
    }

    public boolean isErrorEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isInfoEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    public boolean isWarnEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    public void warn(java.lang.String r3) {
            r2 = this;
            java.io.PrintStream r2 = java.lang.System.err
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Warning: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.println(r3)
            return
    }
}
