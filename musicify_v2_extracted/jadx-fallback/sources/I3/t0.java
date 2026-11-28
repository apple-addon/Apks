package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f7160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.os.Looper f7161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.os.HandlerThread f7162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7163d;

    public t0() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f7160a = r0
            r0 = 0
            r1.f7161b = r0
            r1.f7162c = r0
            r0 = 0
            r1.f7163d = r0
            return
    }

    public final void a() {
            r3 = this;
            java.lang.Object r0 = r3.f7160a
            monitor-enter(r0)
            int r1 = r3.f7163d     // Catch: java.lang.Throwable -> L22
            r2 = 1
            if (r1 <= 0) goto La
            r1 = r2
            goto Lb
        La:
            r1 = 0
        Lb:
            F3.m.y(r1)     // Catch: java.lang.Throwable -> L22
            int r1 = r3.f7163d     // Catch: java.lang.Throwable -> L22
            int r1 = r1 - r2
            r3.f7163d = r1     // Catch: java.lang.Throwable -> L22
            if (r1 != 0) goto L24
            android.os.HandlerThread r1 = r3.f7162c     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L24
            r1.quit()     // Catch: java.lang.Throwable -> L22
            r1 = 0
            r3.f7162c = r1     // Catch: java.lang.Throwable -> L22
            r3.f7161b = r1     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            r3 = move-exception
            goto L26
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            return
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L22
            throw r3
    }
}
