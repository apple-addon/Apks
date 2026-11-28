package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f5971a = 0;

    static {
            android.os.Looper r0 = android.os.Looper.getMainLooper()     // Catch: java.lang.Exception -> Ld
            java.lang.Thread r0 = r0.getThread()     // Catch: java.lang.Exception -> Ld
            long r0 = r0.getId()     // Catch: java.lang.Exception -> Ld
            goto Lf
        Ld:
            r0 = -1
        Lf:
            H0.s.f5971a = r0
            return
    }
}
