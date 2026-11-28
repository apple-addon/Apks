package Yh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> implements p522zh.f<T>, zk.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.f f26982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zk.c f26983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rh.a<java.lang.Object> f26985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f26986e;

    public a(p522zh.f r1) {
            r0 = this;
            r0.<init>()
            r0.f26982a = r1
            return
    }

    @Override // zk.b
    public final void b() {
            r2 = this;
            boolean r0 = r2.f26986e
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r2)
            boolean r0 = r2.f26986e     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            goto L30
        Le:
            boolean r0 = r2.f26984c     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto L24
            Rh.a<java.lang.Object> r0 = r2.f26985d     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto L1d
            Rh.a r0 = new Rh.a     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            r2.f26985d = r0     // Catch: java.lang.Throwable -> Lc
        L1d:
            Rh.g r1 = Rh.g.COMPLETE     // Catch: java.lang.Throwable -> Lc
            r0.a(r1)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            return
        L24:
            r0 = 1
            r2.f26986e = r0     // Catch: java.lang.Throwable -> Lc
            r2.f26984c = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            zh.f r2 = r2.f26982a
            r2.b()
            return
        L30:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // zk.b
    public final void c(T r7) {
            r6 = this;
            boolean r0 = r6.f26986e
            if (r0 == 0) goto L5
            return
        L5:
            if (r7 != 0) goto L16
            zk.c r7 = r6.f26983b
            r7.cancel()
            java.lang.String r7 = "onNext called with a null value."
            java.lang.NullPointerException r7 = Rh.f.a(r7)
            r6.onError(r7)
            return
        L16:
            monitor-enter(r6)
            boolean r0 = r6.f26986e     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            return
        L1d:
            r7 = move-exception
            goto L84
        L1f:
            boolean r0 = r6.f26984c     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L33
            Rh.a<java.lang.Object> r0 = r6.f26985d     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L2e
            Rh.a r0 = new Rh.a     // Catch: java.lang.Throwable -> L1d
            r0.<init>()     // Catch: java.lang.Throwable -> L1d
            r6.f26985d = r0     // Catch: java.lang.Throwable -> L1d
        L2e:
            r0.a(r7)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            return
        L33:
            r0 = 1
            r6.f26984c = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            zh.f r0 = r6.f26982a
            r0.c(r7)
        L3c:
            monitor-enter(r6)
            Rh.a<java.lang.Object> r7 = r6.f26985d     // Catch: java.lang.Throwable -> L46
            r0 = 0
            if (r7 != 0) goto L48
            r6.f26984c = r0     // Catch: java.lang.Throwable -> L46
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r7 = move-exception
            goto L82
        L48:
            r1 = 0
            r6.f26985d = r1     // Catch: java.lang.Throwable -> L46
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L46
            zh.f r2 = r6.f26982a
            java.lang.Object[] r7 = r7.f18297a
        L50:
            if (r7 == 0) goto L3c
            r3 = r0
        L53:
            r4 = 4
            if (r3 >= r4) goto L7d
            r5 = r7[r3]
            if (r5 != 0) goto L5b
            goto L7d
        L5b:
            Rh.g r4 = Rh.g.COMPLETE
            if (r5 != r4) goto L63
            r2.b()
            return
        L63:
            boolean r4 = r5 instanceof Rh.g.b
            if (r4 == 0) goto L6f
            Rh.g$b r5 = (Rh.g.b) r5
            java.lang.Throwable r6 = r5.f18302a
            r2.onError(r6)
            return
        L6f:
            boolean r4 = r5 instanceof Rh.g.c
            if (r4 == 0) goto L77
            r2.d(r1)
            goto L7a
        L77:
            r2.c(r5)
        L7a:
            int r3 = r3 + 1
            goto L53
        L7d:
            r7 = r7[r4]
            java.lang.Object[] r7 = (java.lang.Object[]) r7
            goto L50
        L82:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L46
            throw r7
        L84:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            throw r7
    }

    @Override // zk.c
    public final void cancel() {
            r0 = this;
            zk.c r0 = r0.f26983b
            r0.cancel()
            return
    }

    @Override // zk.b
    public final void d(zk.c r2) {
            r1 = this;
            zk.c r0 = r1.f26983b
            boolean r0 = Qh.g.n(r0, r2)
            if (r0 == 0) goto Lf
            r1.f26983b = r2
            zh.f r2 = r1.f26982a
            r2.d(r1)
        Lf:
            return
    }

    @Override // zk.b
    public final void onError(java.lang.Throwable r4) {
            r3 = this;
            boolean r0 = r3.f26986e
            if (r0 == 0) goto L8
            Vh.a.a(r4)
            return
        L8:
            monitor-enter(r3)
            boolean r0 = r3.f26986e     // Catch: java.lang.Throwable -> L22
            r1 = 1
            if (r0 == 0) goto Lf
            goto L34
        Lf:
            boolean r0 = r3.f26984c     // Catch: java.lang.Throwable -> L22
            r2 = 0
            if (r0 == 0) goto L2f
            r3.f26986e = r1     // Catch: java.lang.Throwable -> L22
            Rh.a<java.lang.Object> r0 = r3.f26985d     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L24
            Rh.a r0 = new Rh.a     // Catch: java.lang.Throwable -> L22
            r0.<init>()     // Catch: java.lang.Throwable -> L22
            r3.f26985d = r0     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            r4 = move-exception
            goto L41
        L24:
            Rh.g$b r1 = new Rh.g$b     // Catch: java.lang.Throwable -> L22
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L22
            java.lang.Object[] r4 = r0.f18297a     // Catch: java.lang.Throwable -> L22
            r4[r2] = r1     // Catch: java.lang.Throwable -> L22
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            return
        L2f:
            r3.f26986e = r1     // Catch: java.lang.Throwable -> L22
            r3.f26984c = r1     // Catch: java.lang.Throwable -> L22
            r1 = r2
        L34:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L3b
            Vh.a.a(r4)
            return
        L3b:
            zh.f r3 = r3.f26982a
            r3.onError(r4)
            return
        L41:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r4
    }

    @Override // zk.c
    public final void s(long r1) {
            r0 = this;
            zk.c r0 = r0.f26983b
            r0.s(r1)
            return
    }
}
