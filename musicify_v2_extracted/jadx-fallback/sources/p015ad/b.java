package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p015ad.e, p015ad.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f29007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f29008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile p015ad.d f29009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile p015ad.d f29010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ad.e.a f29011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ad.e.a f29012f;

    public b(java.lang.Object r2, p015ad.e r3) {
            r1 = this;
            r1.<init>()
            ad.e$a r0 = ad.e.a.CLEARED
            r1.f29011e = r0
            r1.f29012f = r0
            r1.f29007a = r2
            r1.f29008b = r3
            return
    }

    @Override // p015ad.d
    public final boolean a() {
            r3 = this;
            java.lang.Object r0 = r3.f29007a
            monitor-enter(r0)
            ad.e$a r1 = r3.f29011e     // Catch: java.lang.Throwable -> L10
            ad.e$a r2 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L10
            if (r1 == r2) goto L12
            ad.e$a r3 = r3.f29012f     // Catch: java.lang.Throwable -> L10
            if (r3 != r2) goto Le
            goto L12
        Le:
            r3 = 0
            goto L13
        L10:
            r3 = move-exception
            goto L15
        L12:
            r3 = 1
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r3
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
    }

    @Override // p015ad.e, p015ad.d
    public final boolean b() {
            r2 = this;
            java.lang.Object r0 = r2.f29007a
            monitor-enter(r0)
            ad.d r1 = r2.f29009c     // Catch: java.lang.Throwable -> L16
            boolean r1 = r1.b()     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            ad.d r2 = r2.f29010d     // Catch: java.lang.Throwable -> L16
            boolean r2 = r2.b()     // Catch: java.lang.Throwable -> L16
            if (r2 == 0) goto L14
            goto L18
        L14:
            r2 = 0
            goto L19
        L16:
            r2 = move-exception
            goto L1b
        L18:
            r2 = 1
        L19:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return r2
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r2
    }

    @Override // p015ad.e
    public final boolean c(p015ad.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f29007a
            monitor-enter(r0)
            java.lang.Object r1 = r2.f29008b     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto Ld
            boolean r1 = r1.c(r2)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L17
        Ld:
            ad.d r2 = r2.f29009c     // Catch: java.lang.Throwable -> L1a
            boolean r2 = r3.equals(r2)     // Catch: java.lang.Throwable -> L1a
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return r2
        L1a:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r2
    }

    @Override // p015ad.d
    public final void clear() {
            r3 = this;
            java.lang.Object r0 = r3.f29007a
            monitor-enter(r0)
            ad.e$a r1 = ad.e.a.CLEARED     // Catch: java.lang.Throwable -> L18
            r3.f29011e = r1     // Catch: java.lang.Throwable -> L18
            ad.d r2 = r3.f29009c     // Catch: java.lang.Throwable -> L18
            r2.clear()     // Catch: java.lang.Throwable -> L18
            ad.e$a r2 = r3.f29012f     // Catch: java.lang.Throwable -> L18
            if (r2 == r1) goto L1a
            r3.f29012f = r1     // Catch: java.lang.Throwable -> L18
            ad.d r3 = r3.f29010d     // Catch: java.lang.Throwable -> L18
            r3.clear()     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r3 = move-exception
            goto L1c
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r3
    }

    @Override // p015ad.e
    public final boolean d(p015ad.d r2) {
            r1 = this;
            java.lang.Object r2 = r1.f29007a
            monitor-enter(r2)
            java.lang.Object r0 = r1.f29008b     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L10
            boolean r1 = r0.d(r1)     // Catch: java.lang.Throwable -> L13
            if (r1 == 0) goto Le
            goto L10
        Le:
            r1 = 0
            goto L11
        L10:
            r1 = 1
        L11:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            return r1
        L13:
            r1 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r1
    }

    @Override // p015ad.e
    public final void e(p015ad.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f29007a
            monitor-enter(r0)
            ad.d r1 = r2.f29010d     // Catch: java.lang.Throwable -> L1d
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L1d
            if (r3 != 0) goto L21
            ad.e$a r3 = ad.e.a.FAILED     // Catch: java.lang.Throwable -> L1d
            r2.f29011e = r3     // Catch: java.lang.Throwable -> L1d
            ad.e$a r3 = r2.f29012f     // Catch: java.lang.Throwable -> L1d
            ad.e$a r1 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> L1d
            if (r3 == r1) goto L1f
            r2.f29012f = r1     // Catch: java.lang.Throwable -> L1d
            ad.d r2 = r2.f29010d     // Catch: java.lang.Throwable -> L1d
            r2.j()     // Catch: java.lang.Throwable -> L1d
            goto L1f
        L1d:
            r2 = move-exception
            goto L2e
        L1f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return
        L21:
            ad.e$a r3 = ad.e.a.FAILED     // Catch: java.lang.Throwable -> L1d
            r2.f29012f = r3     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r3 = r2.f29008b     // Catch: java.lang.Throwable -> L1d
            if (r3 == 0) goto L2c
            r3.e(r2)     // Catch: java.lang.Throwable -> L1d
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return
        L2e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r2
    }

    @Override // p015ad.d
    public final boolean f() {
            r3 = this;
            java.lang.Object r0 = r3.f29007a
            monitor-enter(r0)
            ad.e$a r1 = r3.f29011e     // Catch: java.lang.Throwable -> Lf
            ad.e$a r2 = ad.e.a.CLEARED     // Catch: java.lang.Throwable -> Lf
            if (r1 != r2) goto L11
            ad.e$a r3 = r3.f29012f     // Catch: java.lang.Throwable -> Lf
            if (r3 != r2) goto L11
            r3 = 1
            goto L12
        Lf:
            r3 = move-exception
            goto L14
        L11:
            r3 = 0
        L12:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            return r3
        L14:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    @Override // p015ad.d
    public final boolean g(p015ad.d r4) {
            r3 = this;
            boolean r0 = r4 instanceof p015ad.b
            r1 = 0
            if (r0 == 0) goto L1d
            ad.b r4 = (p015ad.b) r4
            ad.d r0 = r3.f29009c
            ad.d r2 = r4.f29009c
            boolean r0 = r0.g(r2)
            if (r0 == 0) goto L1d
            ad.d r3 = r3.f29010d
            ad.d r4 = r4.f29010d
            boolean r3 = r3.g(r4)
            if (r3 == 0) goto L1d
            r3 = 1
            return r3
        L1d:
            return r1
    }

    @Override // p015ad.e
    public final p015ad.e getRoot() {
            r2 = this;
            java.lang.Object r0 = r2.f29007a
            monitor-enter(r0)
            java.lang.Object r1 = r2.f29008b     // Catch: java.lang.Throwable -> Lc
            if (r1 == 0) goto Le
            ad.e r2 = r1.getRoot()     // Catch: java.lang.Throwable -> Lc
            goto Le
        Lc:
            r2 = move-exception
            goto L10
        Le:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            return r2
        L10:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc
            throw r2
    }

    @Override // p015ad.e
    public final void h(p015ad.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f29007a
            monitor-enter(r0)
            ad.d r1 = r2.f29009c     // Catch: java.lang.Throwable -> L10
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L10
            if (r1 == 0) goto L12
            ad.e$a r3 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L10
            r2.f29011e = r3     // Catch: java.lang.Throwable -> L10
            goto L1e
        L10:
            r2 = move-exception
            goto L27
        L12:
            ad.d r1 = r2.f29010d     // Catch: java.lang.Throwable -> L10
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L1e
            ad.e$a r3 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L10
            r2.f29012f = r3     // Catch: java.lang.Throwable -> L10
        L1e:
            java.lang.Object r3 = r2.f29008b     // Catch: java.lang.Throwable -> L10
            if (r3 == 0) goto L25
            r3.h(r2)     // Catch: java.lang.Throwable -> L10
        L25:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L27:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r2
    }

    @Override // p015ad.e
    public final boolean i(p015ad.d r6) {
            r5 = this;
            java.lang.Object r0 = r5.f29007a
            monitor-enter(r0)
            java.lang.Object r1 = r5.f29008b     // Catch: java.lang.Throwable -> L34
            r2 = 0
            if (r1 == 0) goto Le
            boolean r1 = r1.i(r5)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L32
        Le:
            ad.e$a r1 = r5.f29011e     // Catch: java.lang.Throwable -> L34
            ad.e$a r3 = ad.e.a.FAILED     // Catch: java.lang.Throwable -> L34
            r4 = 1
            if (r1 == r3) goto L1c
            ad.d r5 = r5.f29009c     // Catch: java.lang.Throwable -> L34
            boolean r5 = r6.equals(r5)     // Catch: java.lang.Throwable -> L34
            goto L2f
        L1c:
            ad.d r1 = r5.f29010d     // Catch: java.lang.Throwable -> L34
            boolean r6 = r6.equals(r1)     // Catch: java.lang.Throwable -> L34
            if (r6 == 0) goto L2e
            ad.e$a r5 = r5.f29012f     // Catch: java.lang.Throwable -> L34
            ad.e$a r6 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L34
            if (r5 == r6) goto L2c
            if (r5 != r3) goto L2e
        L2c:
            r5 = r4
            goto L2f
        L2e:
            r5 = r2
        L2f:
            if (r5 == 0) goto L32
            r2 = r4
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            return r2
        L34:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L34
            throw r5
    }

    @Override // p015ad.d
    public final boolean isRunning() {
            r3 = this;
            java.lang.Object r0 = r3.f29007a
            monitor-enter(r0)
            ad.e$a r1 = r3.f29011e     // Catch: java.lang.Throwable -> L10
            ad.e$a r2 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> L10
            if (r1 == r2) goto L12
            ad.e$a r3 = r3.f29012f     // Catch: java.lang.Throwable -> L10
            if (r3 != r2) goto Le
            goto L12
        Le:
            r3 = 0
            goto L13
        L10:
            r3 = move-exception
            goto L15
        L12:
            r3 = 1
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return r3
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r3
    }

    @Override // p015ad.d
    public final void j() {
            r3 = this;
            java.lang.Object r0 = r3.f29007a
            monitor-enter(r0)
            ad.e$a r1 = r3.f29011e     // Catch: java.lang.Throwable -> L11
            ad.e$a r2 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> L11
            if (r1 == r2) goto L13
            r3.f29011e = r2     // Catch: java.lang.Throwable -> L11
            ad.d r3 = r3.f29009c     // Catch: java.lang.Throwable -> L11
            r3.j()     // Catch: java.lang.Throwable -> L11
            goto L13
        L11:
            r3 = move-exception
            goto L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L15:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r3
    }

    @Override // p015ad.d
    public final void pause() {
            r3 = this;
            java.lang.Object r0 = r3.f29007a
            monitor-enter(r0)
            ad.e$a r1 = r3.f29011e     // Catch: java.lang.Throwable -> L13
            ad.e$a r2 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> L13
            if (r1 != r2) goto L15
            ad.e$a r1 = ad.e.a.PAUSED     // Catch: java.lang.Throwable -> L13
            r3.f29011e = r1     // Catch: java.lang.Throwable -> L13
            ad.d r1 = r3.f29009c     // Catch: java.lang.Throwable -> L13
            r1.pause()     // Catch: java.lang.Throwable -> L13
            goto L15
        L13:
            r3 = move-exception
            goto L24
        L15:
            ad.e$a r1 = r3.f29012f     // Catch: java.lang.Throwable -> L13
            if (r1 != r2) goto L22
            ad.e$a r1 = ad.e.a.PAUSED     // Catch: java.lang.Throwable -> L13
            r3.f29012f = r1     // Catch: java.lang.Throwable -> L13
            ad.d r3 = r3.f29010d     // Catch: java.lang.Throwable -> L13
            r3.pause()     // Catch: java.lang.Throwable -> L13
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r3
    }
}
