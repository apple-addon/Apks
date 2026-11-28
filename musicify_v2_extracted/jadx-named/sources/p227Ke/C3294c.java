package p227Ke;

import android.os.StrictMode;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: Ke.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3294c {
    /* JADX INFO: renamed from: a */
    public static <T> T m5173a(Callable<T> callable) throws Exception {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        try {
            StrictMode.setThreadPolicy(StrictMode.ThreadPolicy.LAX);
            return callable.call();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}
