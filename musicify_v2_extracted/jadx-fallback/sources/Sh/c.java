package Sh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> implements p522zh.k<T>, Ah.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.k<? super T> f20649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f20650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Rh.a<java.lang.Object> f20652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f20653e;

    public c(p522zh.k<? super T> r1) {
            r0 = this;
            r0.<init>()
            r0.f20649a = r1
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r2) {
            r1 = this;
            Ah.b r0 = r1.f20650b
            boolean r0 = Eh.b.p(r0, r2)
            if (r0 == 0) goto Lf
            r1.f20650b = r2
            zh.k<? super T> r2 = r1.f20649a
            r2.a(r1)
        Lf:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r2 = this;
            boolean r0 = r2.f20653e
            if (r0 == 0) goto L5
            return
        L5:
            monitor-enter(r2)
            boolean r0 = r2.f20653e     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto Le
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            return
        Lc:
            r0 = move-exception
            goto L30
        Le:
            boolean r0 = r2.f20651c     // Catch: java.lang.Throwable -> Lc
            if (r0 == 0) goto L24
            Rh.a<java.lang.Object> r0 = r2.f20652d     // Catch: java.lang.Throwable -> Lc
            if (r0 != 0) goto L1d
            Rh.a r0 = new Rh.a     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            r2.f20652d = r0     // Catch: java.lang.Throwable -> Lc
        L1d:
            Rh.g r1 = Rh.g.COMPLETE     // Catch: java.lang.Throwable -> Lc
            r0.a(r1)     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            return
        L24:
            r0 = 1
            r2.f20653e = r0     // Catch: java.lang.Throwable -> Lc
            r2.f20651c = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            zh.k<? super T> r2 = r2.f20649a
            r2.b()
            return
        L30:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // p522zh.k
    public final void c(T r7) {
            r6 = this;
            boolean r0 = r6.f20653e
            if (r0 == 0) goto L5
            return
        L5:
            if (r7 != 0) goto L16
            Ah.b r7 = r6.f20650b
            r7.dispose()
            java.lang.String r7 = "onNext called with a null value."
            java.lang.NullPointerException r7 = Rh.f.a(r7)
            r6.onError(r7)
            return
        L16:
            monitor-enter(r6)
            boolean r0 = r6.f20653e     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1f
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            return
        L1d:
            r7 = move-exception
            goto L84
        L1f:
            boolean r0 = r6.f20651c     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L33
            Rh.a<java.lang.Object> r0 = r6.f20652d     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L2e
            Rh.a r0 = new Rh.a     // Catch: java.lang.Throwable -> L1d
            r0.<init>()     // Catch: java.lang.Throwable -> L1d
            r6.f20652d = r0     // Catch: java.lang.Throwable -> L1d
        L2e:
            r0.a(r7)     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            return
        L33:
            r0 = 1
            r6.f20651c = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L1d
            zh.k<? super T> r0 = r6.f20649a
            r0.c(r7)
        L3c:
            monitor-enter(r6)
            Rh.a<java.lang.Object> r7 = r6.f20652d     // Catch: java.lang.Throwable -> L46
            r0 = 0
            if (r7 != 0) goto L48
            r6.f20651c = r0     // Catch: java.lang.Throwable -> L46
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L46
            return
        L46:
            r7 = move-exception
            goto L82
        L48:
            r1 = 0
            r6.f20652d = r1     // Catch: java.lang.Throwable -> L46
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L46
            zh.k<? super T> r2 = r6.f20649a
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
            boolean r4 = r5 instanceof Rh.g.a
            if (r4 == 0) goto L77
            r2.a(r1)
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

    @Override // Ah.b
    public final void dispose() {
            r1 = this;
            r0 = 1
            r1.f20653e = r0
            Ah.b r1 = r1.f20650b
            r1.dispose()
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            Ah.b r0 = r0.f20650b
            boolean r0 = r0.e()
            return r0
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r4) {
            r3 = this;
            boolean r0 = r3.f20653e
            if (r0 == 0) goto L8
            Vh.a.a(r4)
            return
        L8:
            monitor-enter(r3)
            boolean r0 = r3.f20653e     // Catch: java.lang.Throwable -> L22
            r1 = 1
            if (r0 == 0) goto Lf
            goto L34
        Lf:
            boolean r0 = r3.f20651c     // Catch: java.lang.Throwable -> L22
            r2 = 0
            if (r0 == 0) goto L2f
            r3.f20653e = r1     // Catch: java.lang.Throwable -> L22
            Rh.a<java.lang.Object> r0 = r3.f20652d     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L24
            Rh.a r0 = new Rh.a     // Catch: java.lang.Throwable -> L22
            r0.<init>()     // Catch: java.lang.Throwable -> L22
            r3.f20652d = r0     // Catch: java.lang.Throwable -> L22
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
            r3.f20653e = r1     // Catch: java.lang.Throwable -> L22
            r3.f20651c = r1     // Catch: java.lang.Throwable -> L22
            r1 = r2
        L34:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            if (r1 == 0) goto L3b
            Vh.a.a(r4)
            return
        L3b:
            zh.k<? super T> r3 = r3.f20649a
            r3.onError(r4)
            return
        L41:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L22
            throw r4
    }
}
