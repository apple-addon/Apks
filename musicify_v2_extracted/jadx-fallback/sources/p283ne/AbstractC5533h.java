package p283ne;

/* JADX INFO: renamed from: ne.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5533h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f66017a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p283ne.f0 f66018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static android.os.HandlerThread f66019c;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            p283ne.AbstractC5533h.f66017a = r0
            return
    }

    public static p283ne.f0 a(android.content.Context r3) {
            java.lang.Object r0 = p283ne.AbstractC5533h.f66017a
            monitor-enter(r0)
            ne.f0 r1 = p283ne.AbstractC5533h.f66018b     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L19
            ne.f0 r1 = new ne.f0     // Catch: java.lang.Throwable -> L17
            android.content.Context r2 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L17
            android.os.Looper r3 = r3.getMainLooper()     // Catch: java.lang.Throwable -> L17
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L17
            p283ne.AbstractC5533h.f66018b = r1     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r3 = move-exception
            goto L1d
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            ne.f0 r3 = p283ne.AbstractC5533h.f66018b
            return r3
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r3
    }
}
