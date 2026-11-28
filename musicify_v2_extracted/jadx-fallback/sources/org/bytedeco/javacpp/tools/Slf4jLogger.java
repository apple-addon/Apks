package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Slf4jLogger extends org.bytedeco.javacpp.tools.Logger {
    final org.slf4j.Logger logger;

    public Slf4jLogger(java.lang.Class r1) {
            r0 = this;
            r0.<init>()
            org.slf4j.Logger r1 = org.slf4j.LoggerFactory.getLogger(r1)
            r0.logger = r1
            return
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void debug(java.lang.String r1) {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            r0.debug(r1)
            return
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void error(java.lang.String r1) {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            r0.error(r1)
            return
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void info(java.lang.String r1) {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            r0.info(r1)
            return
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isDebugEnabled() {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            boolean r0 = r0.isDebugEnabled()
            return r0
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isErrorEnabled() {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            boolean r0 = r0.isErrorEnabled()
            return r0
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isInfoEnabled() {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            boolean r0 = r0.isInfoEnabled()
            return r0
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public boolean isWarnEnabled() {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            boolean r0 = r0.isWarnEnabled()
            return r0
    }

    @Override // org.bytedeco.javacpp.tools.Logger
    public void warn(java.lang.String r1) {
            r0 = this;
            org.slf4j.Logger r0 = r0.logger
            r0.warn(r1)
            return
    }
}
