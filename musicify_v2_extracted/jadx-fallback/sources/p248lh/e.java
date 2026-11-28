package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends android.os.Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p248lh.h f64504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p248lh.b f64506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64507d;

    public e(p248lh.b r1, android.os.Looper r2) {
            r0 = this;
            r0.<init>(r2)
            r0.f64506c = r1
            r1 = 10
            r0.f64505b = r1
            lh.h r1 = new lh.h
            r1.<init>()
            r0.f64504a = r1
            return
    }

    @Override // android.os.Handler
    public final void handleMessage(android.os.Message r7) {
            r6 = this;
            r7 = 0
            long r0 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L20
        L5:
            lh.h r2 = r6.f64504a     // Catch: java.lang.Throwable -> L20
            lh.g r2 = r2.b()     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L22
            monitor-enter(r6)     // Catch: java.lang.Throwable -> L20
            lh.h r2 = r6.f64504a     // Catch: java.lang.Throwable -> L1a
            lh.g r2 = r2.b()     // Catch: java.lang.Throwable -> L1a
            if (r2 != 0) goto L1c
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1a
            r6.f64507d = r7
            return
        L1a:
            r0 = move-exception
            goto L1e
        L1c:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1a
            goto L22
        L1e:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1a
            throw r0     // Catch: java.lang.Throwable -> L20
        L20:
            r0 = move-exception
            goto L49
        L22:
            lh.b r3 = r6.f64506c     // Catch: java.lang.Throwable -> L20
            r3.c(r2)     // Catch: java.lang.Throwable -> L20
            long r2 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> L20
            long r2 = r2 - r0
            int r4 = r6.f64505b     // Catch: java.lang.Throwable -> L20
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L20
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 < 0) goto L5
            android.os.Message r0 = r6.obtainMessage()     // Catch: java.lang.Throwable -> L20
            boolean r0 = r6.sendMessage(r0)     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L41
            r7 = 1
            r6.f64507d = r7
            return
        L41:
            lh.d r0 = new lh.d     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = "Could not send handler message"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L20
        L49:
            r6.f64507d = r7
            throw r0
    }
}
