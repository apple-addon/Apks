package p291o1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p291o1.E f66529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f66530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o1.E.d f66532d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f66537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f66538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66539k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f66540m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f66541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f66542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p291o1.T f66543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public p291o1.O f66544q;

    public J(p291o1.E r1) {
            r0 = this;
            r0.<init>()
            r0.f66529a = r1
            o1.E$d r1 = o1.E.d.Idle
            r0.f66532d = r1
            o1.T r1 = new o1.T
            r1.<init>(r0)
            r0.f66543p = r1
            return
    }

    public final p291o1.AbstractC5558d0 a() {
            r0 = this;
            o1.E r0 = r0.f66529a
            o1.b0 r0 = r0.f66494i0
            o1.d0 r0 = r0.f66678d
            return r0
    }

    public final void b() {
            r3 = this;
            o1.E r0 = r3.f66529a
            o1.J r0 = r0.f66496j0
            o1.E$d r0 = r0.f66532d
            o1.E$d r1 = o1.E.d.LayingOut
            r2 = 1
            if (r0 == r1) goto Lf
            o1.E$d r1 = o1.E.d.LookaheadLayingOut
            if (r0 != r1) goto L1c
        Lf:
            o1.T r1 = r3.f66543p
            boolean r1 = r1.f66635d0
            if (r1 == 0) goto L19
            r3.g(r2)
            goto L1c
        L19:
            r3.f(r2)
        L1c:
            o1.E$d r1 = o1.E.d.LookaheadLayingOut
            if (r0 != r1) goto L2f
            o1.O r0 = r3.f66544q
            if (r0 == 0) goto L2c
            boolean r0 = r0.f66585X
            if (r0 != r2) goto L2c
            r3.i(r2)
            return
        L2c:
            r3.h(r2)
        L2f:
            return
    }

    public final void c(long r3) {
            r2 = this;
            o1.O r2 = r2.f66544q
            if (r2 == 0) goto L3a
            o1.E$d r0 = o1.E.d.LookaheadMeasuring
            o1.J r1 = r2.f66593f
            r1.f66532d = r0
            r0 = 0
            r1.f66533e = r0
            r2.f66589b0 = r3
            o1.E r3 = r1.f66529a
            o1.q0 r4 = p291o1.I.a(r3)
            o1.A0 r4 = r4.getSnapshotObserver()
            o1.x0 r0 = r4.f66445b
            M0.t r4 = r4.f66444a
            o1.O$e r2 = r2.f66590c0
            r4.c(r3, r0, r2)
            r2 = 1
            r1.f66534f = r2
            r1.f66535g = r2
            boolean r3 = com.google.android.gms.internal.measurement.C4625j2.e(r3)
            o1.T r4 = r1.f66543p
            if (r3 == 0) goto L34
            r4.f66630Y = r2
            r4.f66631Z = r2
            goto L36
        L34:
            r4.f66629X = r2
        L36:
            o1.E$d r2 = o1.E.d.Idle
            r1.f66532d = r2
        L3a:
            return
    }

    public final void d(int r4) {
            r3 = this;
            int r0 = r3.l
            r3.l = r4
            r1 = 0
            r2 = 1
            if (r0 != 0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r4 != 0) goto Le
            r1 = r2
        Le:
            if (r0 == r1) goto L2e
            o1.E r3 = r3.f66529a
            o1.E r3 = r3.H()
            if (r3 == 0) goto L1b
            o1.J r3 = r3.f66496j0
            goto L1c
        L1b:
            r3 = 0
        L1c:
            if (r3 == 0) goto L2e
            if (r4 != 0) goto L28
            int r4 = r3.l
            int r4 = r4 + (-1)
            r3.d(r4)
            return
        L28:
            int r4 = r3.l
            int r4 = r4 + r2
            r3.d(r4)
        L2e:
            return
    }

    public final void e(int r4) {
            r3 = this;
            int r0 = r3.f66542o
            r3.f66542o = r4
            r1 = 0
            r2 = 1
            if (r0 != 0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r4 != 0) goto Le
            r1 = r2
        Le:
            if (r0 == r1) goto L2e
            o1.E r3 = r3.f66529a
            o1.E r3 = r3.H()
            if (r3 == 0) goto L1b
            o1.J r3 = r3.f66496j0
            goto L1c
        L1b:
            r3 = 0
        L1c:
            if (r3 == 0) goto L2e
            if (r4 != 0) goto L28
            int r4 = r3.f66542o
            int r4 = r4 + (-1)
            r3.e(r4)
            return
        L28:
            int r4 = r3.f66542o
            int r4 = r4 + r2
            r3.e(r4)
        L2e:
            return
    }

    public final void f(boolean r2) {
            r1 = this;
            boolean r0 = r1.f66539k
            if (r0 == r2) goto L21
            r1.f66539k = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.f66538j
            if (r0 != 0) goto L14
            int r2 = r1.l
            int r2 = r2 + 1
            r1.d(r2)
            return
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.f66538j
            if (r2 != 0) goto L21
            int r2 = r1.l
            int r2 = r2 + (-1)
            r1.d(r2)
        L21:
            return
    }

    public final void g(boolean r2) {
            r1 = this;
            boolean r0 = r1.f66538j
            if (r0 == r2) goto L21
            r1.f66538j = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.f66539k
            if (r0 != 0) goto L14
            int r2 = r1.l
            int r2 = r2 + 1
            r1.d(r2)
            return
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.f66539k
            if (r2 != 0) goto L21
            int r2 = r1.l
            int r2 = r2 + (-1)
            r1.d(r2)
        L21:
            return
    }

    public final void h(boolean r2) {
            r1 = this;
            boolean r0 = r1.f66541n
            if (r0 == r2) goto L21
            r1.f66541n = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.f66540m
            if (r0 != 0) goto L14
            int r2 = r1.f66542o
            int r2 = r2 + 1
            r1.e(r2)
            return
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.f66540m
            if (r2 != 0) goto L21
            int r2 = r1.f66542o
            int r2 = r2 + (-1)
            r1.e(r2)
        L21:
            return
    }

    public final void i(boolean r2) {
            r1 = this;
            boolean r0 = r1.f66540m
            if (r0 == r2) goto L21
            r1.f66540m = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.f66541n
            if (r0 != 0) goto L14
            int r2 = r1.f66542o
            int r2 = r2 + 1
            r1.e(r2)
            return
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.f66541n
            if (r2 != 0) goto L21
            int r2 = r1.f66542o
            int r2 = r2 + (-1)
            r1.e(r2)
        L21:
            return
    }

    public final void j() {
            r6 = this;
            o1.T r0 = r6.f66543p
            java.lang.Object r1 = r0.f66626U
            r2 = 7
            r3 = 0
            o1.E r4 = r6.f66529a
            o1.J r5 = r0.f66637f
            if (r1 != 0) goto L17
            o1.d0 r1 = r5.a()
            java.lang.Object r1 = r1.d()
            if (r1 != 0) goto L17
            goto L31
        L17:
            boolean r1 = r0.f66625T
            if (r1 != 0) goto L1c
            goto L31
        L1c:
            r0.f66625T = r3
            o1.d0 r1 = r5.a()
            java.lang.Object r1 = r1.d()
            r0.f66626U = r1
            o1.E r0 = r4.H()
            if (r0 == 0) goto L31
            p291o1.E.g0(r0, r3, r2)
        L31:
            o1.O r6 = r6.f66544q
            if (r6 == 0) goto L82
            java.lang.Object r0 = r6.f66588a0
            o1.J r1 = r6.f66593f
            if (r0 != 0) goto L4f
            o1.d0 r0 = r1.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            o1.d0 r0 = r0.f66571M
            java.lang.Object r0 = r0.d()
            if (r0 != 0) goto L4f
            goto L82
        L4f:
            boolean r0 = r6.f66587Z
            if (r0 != 0) goto L54
            goto L82
        L54:
            r6.f66587Z = r3
            o1.d0 r0 = r1.a()
            o1.N r0 = r0.l1()
            kotlin.jvm.internal.l.d(r0)
            o1.d0 r0 = r0.f66571M
            java.lang.Object r0 = r0.d()
            r6.f66588a0 = r0
            boolean r6 = com.google.android.gms.internal.measurement.C4625j2.e(r4)
            if (r6 == 0) goto L79
            o1.E r6 = r4.H()
            if (r6 == 0) goto L82
            p291o1.E.g0(r6, r3, r2)
            return
        L79:
            o1.E r6 = r4.H()
            if (r6 == 0) goto L82
            p291o1.E.e0(r6, r3, r2)
        L82:
            return
    }
}
