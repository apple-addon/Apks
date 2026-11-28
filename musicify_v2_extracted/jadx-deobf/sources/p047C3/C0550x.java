package p047C3;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: C3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0550x {

    /* JADX INFO: renamed from: a */
    public static final Object f1826a = new Object();

    /* JADX INFO: renamed from: a */
    public static void m1056a(String str, Throwable th2) {
        String strReplace;
        String str2;
        if (th2 == null) {
            str2 = null;
        } else {
            synchronized (f1826a) {
                Throwable cause = th2;
                while (true) {
                    if (cause == null) {
                        strReplace = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (cause instanceof UnknownHostException) {
                            strReplace = "UnknownHostException (no network)";
                            break;
                        }
                        cause = cause.getCause();
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            str2 = strReplace;
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        str2.replace("\n", "\n  ");
    }

    /* JADX INFO: renamed from: b */
    public static void m1057b(String str) {
        synchronized (f1826a) {
            m1056a(str, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m1058c(String str, Exception exc) {
        synchronized (f1826a) {
            m1056a(str, exc);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1059d(String str) {
        synchronized (f1826a) {
            m1056a(str, null);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1060e(String str, Throwable th2) {
        synchronized (f1826a) {
            m1056a(str, th2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1061f(String str) {
        synchronized (f1826a) {
            m1056a(str, null);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m1062g(String str) {
        synchronized (f1826a) {
            m1056a(str, null);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m1063h(String str, Throwable th2) {
        synchronized (f1826a) {
            m1056a(str, th2);
        }
    }
}
