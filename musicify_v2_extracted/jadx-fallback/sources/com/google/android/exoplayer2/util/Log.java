package com.google.android.exoplayer2.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Log {
    public static final int LOG_LEVEL_ALL = 0;
    public static final int LOG_LEVEL_ERROR = 3;
    public static final int LOG_LEVEL_INFO = 1;
    public static final int LOG_LEVEL_OFF = Integer.MAX_VALUE;
    public static final int LOG_LEVEL_WARNING = 2;
    private static int logLevel = 0;
    private static boolean logStackTraces = true;

    private Log() {
            r0 = this;
            r0.<init>()
            return
    }

    private static java.lang.String appendThrowableMessage(java.lang.String r1, java.lang.Throwable r2) {
            if (r2 != 0) goto L3
            goto Ld
        L3:
            java.lang.String r2 = r2.getMessage()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto Le
        Ld:
            return r1
        Le:
            java.lang.String r0 = " - "
            java.lang.String r1 = J3.C1334e.a(r1, r0, r2)
            return r1
    }

    public static void d(java.lang.String r0, java.lang.String r1) {
            return
    }

    public static void d(java.lang.String r1, java.lang.String r2, java.lang.Throwable r3) {
            boolean r0 = com.google.android.exoplayer2.util.Log.logStackTraces
            if (r0 != 0) goto Lb
            java.lang.String r2 = appendThrowableMessage(r2, r3)
            d(r1, r2)
        Lb:
            return
    }

    public static void e(java.lang.String r0, java.lang.String r1) {
            return
    }

    public static void e(java.lang.String r1, java.lang.String r2, java.lang.Throwable r3) {
            boolean r0 = com.google.android.exoplayer2.util.Log.logStackTraces
            if (r0 != 0) goto Lb
            java.lang.String r2 = appendThrowableMessage(r2, r3)
            e(r1, r2)
        Lb:
            return
    }

    public static int getLogLevel() {
            int r0 = com.google.android.exoplayer2.util.Log.logLevel
            return r0
    }

    public static void i(java.lang.String r0, java.lang.String r1) {
            return
    }

    public static void i(java.lang.String r1, java.lang.String r2, java.lang.Throwable r3) {
            boolean r0 = com.google.android.exoplayer2.util.Log.logStackTraces
            if (r0 != 0) goto Lb
            java.lang.String r2 = appendThrowableMessage(r2, r3)
            i(r1, r2)
        Lb:
            return
    }

    public static void setLogLevel(int r0) {
            com.google.android.exoplayer2.util.Log.logLevel = r0
            return
    }

    public static void setLogStackTraces(boolean r0) {
            com.google.android.exoplayer2.util.Log.logStackTraces = r0
            return
    }

    public static void w(java.lang.String r0, java.lang.String r1) {
            return
    }

    public static void w(java.lang.String r1, java.lang.String r2, java.lang.Throwable r3) {
            boolean r0 = com.google.android.exoplayer2.util.Log.logStackTraces
            if (r0 != 0) goto Lb
            java.lang.String r2 = appendThrowableMessage(r2, r3)
            w(r1, r2)
        Lb:
            return
    }

    public boolean getLogStackTraces() {
            r0 = this;
            boolean r0 = com.google.android.exoplayer2.util.Log.logStackTraces
            return r0
    }
}
