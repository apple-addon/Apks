package p015ad;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p015ad.e, p015ad.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f29046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f29047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile p015ad.i f29048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile p015ad.d f29049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ad.e.a f29050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ad.e.a f29051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f29052g;

    public j(java.lang.Object r2, p015ad.e r3) {
            r1 = this;
            r1.<init>()
            ad.e$a r0 = ad.e.a.CLEARED
            r1.f29050e = r0
            r1.f29051f = r0
            r1.f29047b = r2
            r1.f29046a = r3
            return
    }

    @Override // p015ad.d
    public final boolean a() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.e$a r2 = r2.f29050e     // Catch: java.lang.Throwable -> Le
            ad.e$a r1 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> Le
            if (r2 != r1) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // p015ad.e, p015ad.d
    public final boolean b() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.d r1 = r2.f29049d     // Catch: java.lang.Throwable -> L16
            boolean r1 = r1.b()     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            ad.i r2 = r2.f29048c     // Catch: java.lang.Throwable -> L16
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
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            java.lang.Object r1 = r2.f29046a     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto Ld
            boolean r1 = r1.c(r2)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
        Ld:
            ad.i r1 = r2.f29048c     // Catch: java.lang.Throwable -> L1d
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L1d
            if (r3 == 0) goto L1f
            ad.e$a r2 = r2.f29050e     // Catch: java.lang.Throwable -> L1d
            ad.e$a r3 = ad.e.a.PAUSED     // Catch: java.lang.Throwable -> L1d
            if (r2 == r3) goto L1f
            r2 = 1
            goto L20
        L1d:
            r2 = move-exception
            goto L22
        L1f:
            r2 = 0
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r2
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r2
    }

    @Override // p015ad.d
    public final void clear() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            r1 = 0
            r2.f29052g = r1     // Catch: java.lang.Throwable -> L18
            ad.e$a r1 = ad.e.a.CLEARED     // Catch: java.lang.Throwable -> L18
            r2.f29050e = r1     // Catch: java.lang.Throwable -> L18
            r2.f29051f = r1     // Catch: java.lang.Throwable -> L18
            ad.d r1 = r2.f29049d     // Catch: java.lang.Throwable -> L18
            r1.clear()     // Catch: java.lang.Throwable -> L18
            ad.i r2 = r2.f29048c     // Catch: java.lang.Throwable -> L18
            r2.clear()     // Catch: java.lang.Throwable -> L18
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L18:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
    }

    @Override // p015ad.e
    public final boolean d(p015ad.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            java.lang.Object r1 = r2.f29046a     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto Ld
            boolean r1 = r1.d(r2)     // Catch: java.lang.Throwable -> L1e
            if (r1 == 0) goto L1c
        Ld:
            ad.i r1 = r2.f29048c     // Catch: java.lang.Throwable -> L1e
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L1e
            if (r3 != 0) goto L20
            ad.e$a r2 = r2.f29050e     // Catch: java.lang.Throwable -> L1e
            ad.e$a r3 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L1e
            if (r2 == r3) goto L1c
            goto L20
        L1c:
            r2 = 0
            goto L21
        L1e:
            r2 = move-exception
            goto L23
        L20:
            r2 = 1
        L21:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            return r2
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1e
            throw r2
    }

    @Override // p015ad.e
    public final void e(p015ad.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.i r1 = r2.f29048c     // Catch: java.lang.Throwable -> L11
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L13
            ad.e$a r3 = ad.e.a.FAILED     // Catch: java.lang.Throwable -> L11
            r2.f29051f = r3     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r2 = move-exception
            goto L20
        L13:
            ad.e$a r3 = ad.e.a.FAILED     // Catch: java.lang.Throwable -> L11
            r2.f29050e = r3     // Catch: java.lang.Throwable -> L11
            java.lang.Object r3 = r2.f29046a     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L1e
            r3.e(r2)     // Catch: java.lang.Throwable -> L11
        L1e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    @Override // p015ad.d
    public final boolean f() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.e$a r2 = r2.f29050e     // Catch: java.lang.Throwable -> Le
            ad.e$a r1 = ad.e.a.CLEARED     // Catch: java.lang.Throwable -> Le
            if (r2 != r1) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // p015ad.d
    public final boolean g(p015ad.d r3) {
            r2 = this;
            boolean r0 = r3 instanceof p015ad.j
            if (r0 == 0) goto L2e
            ad.j r3 = (p015ad.j) r3
            ad.i r0 = r2.f29048c
            if (r0 != 0) goto Lf
            ad.i r0 = r3.f29048c
            if (r0 != 0) goto L2e
            goto L19
        Lf:
            ad.i r0 = r2.f29048c
            ad.i r1 = r3.f29048c
            boolean r0 = r0.g(r1)
            if (r0 == 0) goto L2e
        L19:
            ad.d r0 = r2.f29049d
            if (r0 != 0) goto L22
            ad.d r2 = r3.f29049d
            if (r2 != 0) goto L2e
            goto L2c
        L22:
            ad.d r2 = r2.f29049d
            ad.d r3 = r3.f29049d
            boolean r2 = r2.g(r3)
            if (r2 == 0) goto L2e
        L2c:
            r2 = 1
            return r2
        L2e:
            r2 = 0
            return r2
    }

    @Override // p015ad.e
    public final p015ad.e getRoot() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            java.lang.Object r1 = r2.f29046a     // Catch: java.lang.Throwable -> Lc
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
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.d r1 = r2.f29049d     // Catch: java.lang.Throwable -> L11
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L13
            ad.e$a r3 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L11
            r2.f29051f = r3     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L11:
            r2 = move-exception
            goto L2d
        L13:
            ad.e$a r3 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L11
            r2.f29050e = r3     // Catch: java.lang.Throwable -> L11
            java.lang.Object r3 = r2.f29046a     // Catch: java.lang.Throwable -> L11
            if (r3 == 0) goto L1e
            r3.h(r2)     // Catch: java.lang.Throwable -> L11
        L1e:
            ad.e$a r3 = r2.f29051f     // Catch: java.lang.Throwable -> L11
            boolean r3 = r3.a()     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L2b
            ad.d r2 = r2.f29049d     // Catch: java.lang.Throwable -> L11
            r2.clear()     // Catch: java.lang.Throwable -> L11
        L2b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            return
        L2d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r2
    }

    @Override // p015ad.e
    public final boolean i(p015ad.d r3) {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            java.lang.Object r1 = r2.f29046a     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto Ld
            boolean r1 = r1.i(r2)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
        Ld:
            ad.i r1 = r2.f29048c     // Catch: java.lang.Throwable -> L1d
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L1d
            if (r3 == 0) goto L1f
            boolean r2 = r2.b()     // Catch: java.lang.Throwable -> L1d
            if (r2 != 0) goto L1f
            r2 = 1
            goto L20
        L1d:
            r2 = move-exception
            goto L22
        L1f:
            r2 = 0
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            return r2
        L22:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
            throw r2
    }

    @Override // p015ad.d
    public final boolean isRunning() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.e$a r2 = r2.f29050e     // Catch: java.lang.Throwable -> Le
            ad.e$a r1 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> Le
            if (r2 != r1) goto Lb
            r2 = 1
            goto Lc
        Lb:
            r2 = 0
        Lc:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            return r2
        Le:
            r2 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r2
    }

    @Override // p015ad.d
    public final void j() {
            r4 = this;
            java.lang.Object r0 = r4.f29047b
            monitor-enter(r0)
            r1 = 1
            r4.f29052g = r1     // Catch: java.lang.Throwable -> L32
            r1 = 0
            ad.e$a r2 = r4.f29050e     // Catch: java.lang.Throwable -> L1b
            ad.e$a r3 = ad.e.a.SUCCESS     // Catch: java.lang.Throwable -> L1b
            if (r2 == r3) goto L1d
            ad.e$a r2 = r4.f29051f     // Catch: java.lang.Throwable -> L1b
            ad.e$a r3 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> L1b
            if (r2 == r3) goto L1d
            r4.f29051f = r3     // Catch: java.lang.Throwable -> L1b
            ad.d r2 = r4.f29049d     // Catch: java.lang.Throwable -> L1b
            r2.j()     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r2 = move-exception
            goto L34
        L1d:
            boolean r2 = r4.f29052g     // Catch: java.lang.Throwable -> L1b
            if (r2 == 0) goto L2e
            ad.e$a r2 = r4.f29050e     // Catch: java.lang.Throwable -> L1b
            ad.e$a r3 = ad.e.a.RUNNING     // Catch: java.lang.Throwable -> L1b
            if (r2 == r3) goto L2e
            r4.f29050e = r3     // Catch: java.lang.Throwable -> L1b
            ad.i r2 = r4.f29048c     // Catch: java.lang.Throwable -> L1b
            r2.j()     // Catch: java.lang.Throwable -> L1b
        L2e:
            r4.f29052g = r1     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return
        L32:
            r4 = move-exception
            goto L37
        L34:
            r4.f29052g = r1     // Catch: java.lang.Throwable -> L32
            throw r2     // Catch: java.lang.Throwable -> L32
        L37:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r4
    }

    @Override // p015ad.d
    public final void pause() {
            r2 = this;
            java.lang.Object r0 = r2.f29047b
            monitor-enter(r0)
            ad.e$a r1 = r2.f29051f     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.a()     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L17
            ad.e$a r1 = ad.e.a.PAUSED     // Catch: java.lang.Throwable -> L15
            r2.f29051f = r1     // Catch: java.lang.Throwable -> L15
            ad.d r1 = r2.f29049d     // Catch: java.lang.Throwable -> L15
            r1.pause()     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r2 = move-exception
            goto L2a
        L17:
            ad.e$a r1 = r2.f29050e     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.a()     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L28
            ad.e$a r1 = ad.e.a.PAUSED     // Catch: java.lang.Throwable -> L15
            r2.f29050e = r1     // Catch: java.lang.Throwable -> L15
            ad.i r2 = r2.f29048c     // Catch: java.lang.Throwable -> L15
            r2.pause()     // Catch: java.lang.Throwable -> L15
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            return
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L15
            throw r2
    }
}
