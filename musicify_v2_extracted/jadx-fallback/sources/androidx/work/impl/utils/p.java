package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p {
    static {
            java.lang.String r0 = "WakeLocks"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public static final android.os.PowerManager.WakeLock a(android.content.Context r3) {
            java.lang.String r0 = "ProcessorForegroundLck"
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.g(r3, r1)
            android.content.Context r3 = r3.getApplicationContext()
            java.lang.String r1 = "power"
            java.lang.Object r3 = r3.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.os.PowerManager"
            kotlin.jvm.internal.l.e(r3, r1)
            android.os.PowerManager r3 = (android.os.PowerManager) r3
            java.lang.String r1 = "WorkManager: "
            java.lang.String r0 = r1.concat(r0)
            r1 = 1
            android.os.PowerManager$WakeLock r3 = r3.newWakeLock(r1, r0)
            androidx.work.impl.utils.q r1 = androidx.work.impl.utils.q.f34116a
            monitor-enter(r1)
            java.util.WeakHashMap<android.os.PowerManager$WakeLock, java.lang.String> r2 = androidx.work.impl.utils.q.f34117b     // Catch: java.lang.Throwable -> L33
            java.lang.Object r0 = r2.put(r3, r0)     // Catch: java.lang.Throwable -> L33
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L33
            monitor-exit(r1)
            kotlin.jvm.internal.l.d(r3)
            return r3
        L33:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
    }
}
