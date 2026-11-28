package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N5.C1665p f34112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final N5.C1670v f34113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34115d;

    public o(N5.C1665p r2, N5.C1670v r3, boolean r4, int r5) {
            r1 = this;
            java.lang.String r0 = "processor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f34112a = r2
            r1.f34113b = r3
            r1.f34114c = r4
            r1.f34115d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r6 = this;
            boolean r0 = r6.f34114c
            if (r0 == 0) goto L20
            N5.p r0 = r6.f34112a
            N5.v r1 = r6.f34113b
            int r2 = r6.f34115d
            r0.getClass()
            U5.r r1 = r1.f13121a
            java.lang.String r1 = r1.f22155a
            java.lang.Object r3 = r0.f13109k
            monitor-enter(r3)
            N5.j0 r0 = r0.b(r1)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            N5.C1665p.d(r0, r2)
            goto L5e
        L1d:
            r6 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            N5.p r0 = r6.f34112a
            N5.v r1 = r6.f34113b
            int r2 = r6.f34115d
            r0.getClass()
            U5.r r3 = r1.f13121a
            java.lang.String r3 = r3.f22155a
            java.lang.Object r4 = r0.f13109k
            monitor-enter(r4)
            java.util.HashMap r5 = r0.f13104f     // Catch: java.lang.Throwable -> L41
            java.lang.Object r5 = r5.get(r3)     // Catch: java.lang.Throwable -> L41
            if (r5 == 0) goto L43
            M5.r r0 = M5.r.a()     // Catch: java.lang.Throwable -> L41
            r0.getClass()     // Catch: java.lang.Throwable -> L41
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            goto L5e
        L41:
            r6 = move-exception
            goto L71
        L43:
            java.util.HashMap r5 = r0.f13106h     // Catch: java.lang.Throwable -> L41
            java.lang.Object r5 = r5.get(r3)     // Catch: java.lang.Throwable -> L41
            java.util.Set r5 = (java.util.Set) r5     // Catch: java.lang.Throwable -> L41
            if (r5 == 0) goto L5d
            boolean r1 = r5.contains(r1)     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L54
            goto L5d
        L54:
            N5.j0 r0 = r0.b(r3)     // Catch: java.lang.Throwable -> L41
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            N5.C1665p.d(r0, r2)
            goto L5e
        L5d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
        L5e:
            M5.r r0 = M5.r.a()
            java.lang.String r1 = "StopWorkRunnable"
            M5.r.b(r1)
            N5.v r6 = r6.f34113b
            U5.r r6 = r6.f13121a
            java.lang.String r6 = r6.f22155a
            r0.getClass()
            return
        L71:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            throw r6
    }
}
