package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.Set<p506z0.InterfaceC6961c1> f5953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N0.h f5954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B0.c<p506z0.C6964d1> f5955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F.L<p506z0.C6964d1> f5956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public B0.c<p506z0.C6964d1> f5957e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final B0.c<java.lang.Object> f5958f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B0.c<p308oi.a<kotlin.Unit>> f5959g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F.L<p506z0.InterfaceC6980j> f5960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public F.K<p506z0.S0, H0.k> f5961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.ArrayList<B0.c<p506z0.C6964d1>> f5962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F.L f5963k;

    public o() {
            r4 = this;
            r4.<init>()
            B0.c r0 = new B0.c
            r1 = 16
            z0.d1[] r2 = new p506z0.C6964d1[r1]
            r3 = 0
            r0.<init>(r3, r2)
            r4.f5955c = r0
            F.L r2 = F.Y.a()
            r4.f5956d = r2
            r4.f5957e = r0
            B0.c r0 = new B0.c
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r0.<init>(r3, r2)
            r4.f5958f = r0
            B0.c r0 = new B0.c
            oi.a[] r1 = new p308oi.a[r1]
            r0.<init>(r3, r1)
            r4.f5959g = r0
            return
    }

    public static final boolean f(p506z0.C6964d1 r5, B0.c<p506z0.C6964d1> r6) {
            T[] r0 = r6.f755a
            int r6 = r6.f757c
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r6) goto L28
            r3 = r0[r2]
            z0.d1 r3 = (p506z0.C6964d1) r3
            z0.c1 r3 = r3.f86007a
            boolean r4 = r3 instanceof H0.k
            if (r4 == 0) goto L25
            H0.k r3 = (H0.k) r3
            B0.c<z0.d1> r3 = r3.f5948b
            boolean r4 = r3.s(r5)
            if (r4 == 0) goto L1d
            goto L23
        L1d:
            boolean r3 = f(r5, r3)
            if (r3 == 0) goto L25
        L23:
            r5 = 1
            return r5
        L25:
            int r2 = r2 + 1
            goto L6
        L28:
            return r1
    }

    public final void a() {
            r3 = this;
            r0 = 0
            r3.f5953a = r0
            r3.f5954b = r0
            B0.c<z0.d1> r1 = r3.f5955c
            r1.o()
            F.L<z0.d1> r2 = r3.f5956d
            r2.e()
            r3.f5957e = r1
            B0.c<java.lang.Object> r1 = r3.f5958f
            r1.o()
            B0.c<oi.a<kotlin.Unit>> r1 = r3.f5959g
            r1.o()
            r3.f5960h = r0
            r3.f5961i = r0
            r3.f5962j = r0
            return
    }

    public final void b() {
            r1 = this;
            java.util.Set<z0.c1> r1 = r1.f5953a
            if (r1 != 0) goto L5
            goto L35
        L5:
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L35
            java.lang.String r0 = "Compose:abandons"
            android.os.Trace.beginSection(r0)
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L30
        L17:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L30
            z0.c1 r0 = (p506z0.InterfaceC6961c1) r0     // Catch: java.lang.Throwable -> L30
            r1.remove()     // Catch: java.lang.Throwable -> L30
            r0.e()     // Catch: java.lang.Throwable -> L30
            goto L17
        L2a:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L30
            android.os.Trace.endSection()
            return
        L30:
            r1 = move-exception
            android.os.Trace.endSection()
            throw r1
        L35:
            return
    }

    public final void c() {
            r7 = this;
            r0 = -1
            java.util.Set<z0.c1> r1 = r7.f5953a
            if (r1 != 0) goto L7
            goto L9f
        L7:
            r2 = 0
            r7.f5963k = r2
            B0.c<java.lang.Object> r2 = r7.f5958f
            int r3 = r2.f757c
            if (r3 == 0) goto L63
            java.lang.String r3 = "Compose:onForgotten"
            android.os.Trace.beginSection(r3)
            F.L<z0.j> r3 = r7.f5960h     // Catch: java.lang.Throwable -> L5e
            int r4 = r2.f757c     // Catch: java.lang.Throwable -> L5e
            int r4 = r4 + (-1)
        L1b:
            if (r0 >= r4) goto L58
            T[] r5 = r2.f755a     // Catch: java.lang.Throwable -> L5e
            r5 = r5[r4]     // Catch: java.lang.Throwable -> L5e
            boolean r6 = r5 instanceof p506z0.C6964d1     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L33
            r6 = r5
            z0.d1 r6 = (p506z0.C6964d1) r6     // Catch: java.lang.Throwable -> L31
            z0.c1 r6 = r6.f86007a     // Catch: java.lang.Throwable -> L31
            r1.remove(r6)     // Catch: java.lang.Throwable -> L31
            r6.f()     // Catch: java.lang.Throwable -> L31
            goto L33
        L31:
            r0 = move-exception
            goto L50
        L33:
            boolean r6 = r5 instanceof p506z0.InterfaceC6980j     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L4c
            if (r3 == 0) goto L46
            boolean r6 = r3.a(r5)     // Catch: java.lang.Throwable -> L31
            if (r6 == 0) goto L46
            r6 = r5
            z0.j r6 = (p506z0.InterfaceC6980j) r6     // Catch: java.lang.Throwable -> L31
            r6.a()     // Catch: java.lang.Throwable -> L31
            goto L4c
        L46:
            r6 = r5
            z0.j r6 = (p506z0.InterfaceC6980j) r6     // Catch: java.lang.Throwable -> L31
            r6.e()     // Catch: java.lang.Throwable -> L31
        L4c:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L31
            int r4 = r4 + r0
            goto L1b
        L50:
            N0.h r7 = r7.f5954b     // Catch: java.lang.Throwable -> L5e
            if (r7 == 0) goto L57
            r7.e(r5, r0)     // Catch: java.lang.Throwable -> L5e
        L57:
            throw r0     // Catch: java.lang.Throwable -> L5e
        L58:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5e
            android.os.Trace.endSection()
            goto L63
        L5e:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        L63:
            B0.c<z0.d1> r0 = r7.f5955c
            int r1 = r0.f757c
            if (r1 == 0) goto L9f
            java.lang.String r1 = "Compose:onRemembered"
            android.os.Trace.beginSection(r1)
            java.util.Set<z0.c1> r1 = r7.f5953a     // Catch: java.lang.Throwable -> L9a
            if (r1 != 0) goto L73
            goto L94
        L73:
            T[] r2 = r0.f755a     // Catch: java.lang.Throwable -> L9a
            int r0 = r0.f757c     // Catch: java.lang.Throwable -> L9a
            r3 = 0
        L78:
            if (r3 >= r0) goto L94
            r4 = r2[r3]     // Catch: java.lang.Throwable -> L9a
            z0.d1 r4 = (p506z0.C6964d1) r4     // Catch: java.lang.Throwable -> L9a
            z0.c1 r5 = r4.f86007a     // Catch: java.lang.Throwable -> L9a
            r1.remove(r5)     // Catch: java.lang.Throwable -> L9a
            r5.d()     // Catch: java.lang.Throwable -> L8b
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8b
            int r3 = r3 + 1
            goto L78
        L8b:
            r0 = move-exception
            N0.h r7 = r7.f5954b     // Catch: java.lang.Throwable -> L9a
            if (r7 == 0) goto L93
            r7.e(r4, r0)     // Catch: java.lang.Throwable -> L9a
        L93:
            throw r0     // Catch: java.lang.Throwable -> L9a
        L94:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L9a
            android.os.Trace.endSection()
            return
        L9a:
            r7 = move-exception
            android.os.Trace.endSection()
            throw r7
        L9f:
            return
    }

    public final void d() {
            r4 = this;
            B0.c<oi.a<kotlin.Unit>> r4 = r4.f5959g
            int r0 = r4.f757c
            if (r0 == 0) goto L2a
            java.lang.String r0 = "Compose:sideeffects"
            android.os.Trace.beginSection(r0)
            T[] r0 = r4.f755a     // Catch: java.lang.Throwable -> L25
            int r1 = r4.f757c     // Catch: java.lang.Throwable -> L25
            r2 = 0
        L10:
            if (r2 >= r1) goto L1c
            r3 = r0[r2]     // Catch: java.lang.Throwable -> L25
            oi.a r3 = (p308oi.a) r3     // Catch: java.lang.Throwable -> L25
            r3.invoke()     // Catch: java.lang.Throwable -> L25
            int r2 = r2 + 1
            goto L10
        L1c:
            r4.o()     // Catch: java.lang.Throwable -> L25
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L25
            android.os.Trace.endSection()
            return
        L25:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        L2a:
            return
    }

    public final void e(p506z0.C6964d1 r3) {
            r2 = this;
            F.L<z0.d1> r0 = r2.f5956d
            boolean r0 = r0.a(r3)
            if (r0 == 0) goto L2c
            F.L<z0.d1> r0 = r2.f5956d
            r0.l(r3)
            B0.c<z0.d1> r0 = r2.f5957e
            boolean r0 = r0.s(r3)
            if (r0 != 0) goto L21
            B0.c<z0.d1> r0 = r2.f5955c
            boolean r1 = r0.s(r3)
            if (r1 == 0) goto L1e
            goto L21
        L1e:
            f(r3, r0)
        L21:
            java.util.Set<z0.c1> r2 = r2.f5953a
            if (r2 != 0) goto L26
            goto L37
        L26:
            z0.c1 r3 = r3.f86007a
            r2.add(r3)
            return
        L2c:
            F.L r0 = r2.f5963k
            if (r0 == 0) goto L38
            boolean r0 = r0.a(r3)
            if (r0 != 0) goto L37
            goto L38
        L37:
            return
        L38:
            B0.c<java.lang.Object> r2 = r2.f5958f
            r2.e(r3)
            return
    }

    public final void g(java.util.Set r1, N0.h r2) {
            r0 = this;
            r0.a()
            r0.f5953a = r1
            r0.f5954b = r2
            return
    }

    public final void h(p506z0.C6964d1 r2) {
            r1 = this;
            B0.c<z0.d1> r0 = r1.f5957e
            r0.e(r2)
            F.L<z0.d1> r1 = r1.f5956d
            r1.d(r2)
            return
    }
}
