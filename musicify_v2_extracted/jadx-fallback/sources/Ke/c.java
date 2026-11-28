package Ke;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static <T> T a(java.util.concurrent.Callable<T> r2) throws java.lang.Exception {
            android.os.StrictMode$ThreadPolicy r0 = android.os.StrictMode.getThreadPolicy()
            android.os.StrictMode$ThreadPolicy r1 = android.os.StrictMode.ThreadPolicy.LAX     // Catch: java.lang.Throwable -> L11
            android.os.StrictMode.setThreadPolicy(r1)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Throwable -> L11
            android.os.StrictMode.setThreadPolicy(r0)
            return r2
        L11:
            r2 = move-exception
            android.os.StrictMode.setThreadPolicy(r0)
            throw r2
    }
}
