package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f24175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.ArrayDeque f24176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24177c;

    public C() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f24175a = r0
            return
    }

    public final void a(Ve.B r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24175a
            monitor-enter(r0)
            java.util.ArrayDeque r1 = r2.f24176b     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            java.util.ArrayDeque r1 = new java.util.ArrayDeque     // Catch: java.lang.Throwable -> Lf
            r1.<init>()     // Catch: java.lang.Throwable -> Lf
            r2.f24176b = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r2 = move-exception
            goto L18
        L11:
            java.util.ArrayDeque r2 = r2.f24176b     // Catch: java.lang.Throwable -> Lf
            r2.add(r3)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }

    public final void b(Ve.k r3) {
            r2 = this;
            java.lang.Object r0 = r2.f24175a
            monitor-enter(r0)
            java.util.ArrayDeque r1 = r2.f24176b     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L2d
            boolean r1 = r2.f24177c     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto Lc
            goto L2d
        Lc:
            r1 = 1
            r2.f24177c = r1     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
        L10:
            java.lang.Object r1 = r2.f24175a
            monitor-enter(r1)
            java.util.ArrayDeque r0 = r2.f24176b     // Catch: java.lang.Throwable -> L22
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L22
            Ve.B r0 = (Ve.B) r0     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L24
            r3 = 0
            r2.f24177c = r3     // Catch: java.lang.Throwable -> L22
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            return
        L22:
            r2 = move-exception
            goto L29
        L24:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            r0.a(r3)
            goto L10
        L29:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L22
            throw r2
        L2b:
            r2 = move-exception
            goto L2f
        L2d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            return
        L2f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r2
    }
}
