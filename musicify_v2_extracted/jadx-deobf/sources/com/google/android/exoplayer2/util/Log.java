package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import p195J3.C2495e;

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
    }

    private static String appendThrowableMessage(String str, Throwable th2) {
        if (th2 != null) {
            String message = th2.getMessage();
            if (!TextUtils.isEmpty(message)) {
                return C2495e.m3980a(str, " - ", message);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public static void m20250d(String str, String str2) {
    }

    /* JADX INFO: renamed from: e */
    public static void m20252e(String str, String str2) {
    }

    public static int getLogLevel() {
        return logLevel;
    }

    /* JADX INFO: renamed from: i */
    public static void m20254i(String str, String str2) {
    }

    public static void setLogLevel(int i10) {
        logLevel = i10;
    }

    public static void setLogStackTraces(boolean z10) {
        logStackTraces = z10;
    }

    /* JADX INFO: renamed from: w */
    public static void m20256w(String str, String str2) {
    }

    public boolean getLogStackTraces() {
        return logStackTraces;
    }

    /* JADX INFO: renamed from: d */
    public static void m20251d(String str, String str2, Throwable th2) {
        if (logStackTraces) {
            return;
        }
        m20250d(str, appendThrowableMessage(str2, th2));
    }

    /* JADX INFO: renamed from: e */
    public static void m20253e(String str, String str2, Throwable th2) {
        if (logStackTraces) {
            return;
        }
        m20252e(str, appendThrowableMessage(str2, th2));
    }

    /* JADX INFO: renamed from: i */
    public static void m20255i(String str, String str2, Throwable th2) {
        if (logStackTraces) {
            return;
        }
        m20254i(str, appendThrowableMessage(str2, th2));
    }

    /* JADX INFO: renamed from: w */
    public static void m20257w(String str, String str2, Throwable th2) {
        if (logStackTraces) {
            return;
        }
        m20256w(str, appendThrowableMessage(str2, th2));
    }
}
