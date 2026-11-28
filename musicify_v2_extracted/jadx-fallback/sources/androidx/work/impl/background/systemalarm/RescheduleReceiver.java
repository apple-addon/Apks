package androidx.work.impl.background.systemalarm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends android.content.BroadcastReceiver {
    static {
            java.lang.String r0 = "RescheduleReceiver"
            M5.r.b(r0)
            return
    }

    public RescheduleReceiver() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(android.content.Context r2, android.content.Intent r3) {
            r1 = this;
            M5.r r0 = M5.r.a()
            java.util.Objects.toString(r3)
            r0.getClass()
            N5.Z r2 = N5.Z.f(r2)     // Catch: java.lang.IllegalStateException -> L32
            android.content.BroadcastReceiver$PendingResult r1 = r1.goAsync()     // Catch: java.lang.IllegalStateException -> L32
            r2.getClass()     // Catch: java.lang.IllegalStateException -> L32
            java.lang.Object r3 = N5.Z.f13008m     // Catch: java.lang.IllegalStateException -> L32
            monitor-enter(r3)     // Catch: java.lang.IllegalStateException -> L32
            android.content.BroadcastReceiver$PendingResult r0 = r2.f13017i     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L22
            r0.finish()     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r1 = move-exception
            goto L30
        L22:
            r2.f13017i = r1     // Catch: java.lang.Throwable -> L20
            boolean r0 = r2.f13016h     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L2e
            r1.finish()     // Catch: java.lang.Throwable -> L20
            r1 = 0
            r2.f13017i = r1     // Catch: java.lang.Throwable -> L20
        L2e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            return
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r1     // Catch: java.lang.IllegalStateException -> L32
        L32:
            M5.r r1 = M5.r.a()
            r1.getClass()
            return
    }
}
