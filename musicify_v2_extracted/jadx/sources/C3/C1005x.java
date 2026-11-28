package C3;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* JADX INFO: renamed from: C3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1005x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f1832a = new Object();

    public static void a(String str, Throwable th2) {
        String strReplace;
        String str2;
        if (th2 == null) {
            str2 = null;
        } else {
            synchronized (f1832a) {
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

    public static void b(String str) {
        synchronized (f1832a) {
            a(str, null);
        }
    }

    public static void c(String str, Exception exc) {
        synchronized (f1832a) {
            a(str, exc);
        }
    }

    public static void d(String str) {
        synchronized (f1832a) {
            a(str, null);
        }
    }

    public static void e(String str, Throwable th2) {
        synchronized (f1832a) {
            a(str, th2);
        }
    }

    public static void f(String str) {
        synchronized (f1832a) {
            a(str, null);
        }
    }

    public static void g(String str) {
        synchronized (f1832a) {
            a(str, null);
        }
    }

    public static void h(String str, Throwable th2) {
        synchronized (f1832a) {
            a(str, th2);
        }
    }
}
