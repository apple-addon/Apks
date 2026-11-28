package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lo0/p;", "Lo1/Y;", "Lo0/q;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class p extends p291o1.Y<p290o0.q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f66420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f66421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D1.f.a f66422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f66423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f66424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f66425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V0.C f66427h;

    public p(java.lang.String r1, p507z1.X r2, D1.f.a r3, int r4, boolean r5, int r6, int r7, V0.C r8) {
            r0 = this;
            r0.<init>()
            r0.f66420a = r1
            r0.f66421b = r2
            r0.f66422c = r3
            r0.f66423d = r4
            r0.f66424e = r5
            r0.f66425f = r6
            r0.f66426g = r7
            r0.f66427h = r8
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r2 = this;
            o0.q r0 = new o0.q
            r0.<init>()
            java.lang.String r1 = r2.f66420a
            r0.f66428L = r1
            z1.X r1 = r2.f66421b
            r0.f66429M = r1
            D1.f$a r1 = r2.f66422c
            r0.f66430Q = r1
            int r1 = r2.f66423d
            r0.f66431T = r1
            boolean r1 = r2.f66424e
            r0.f66432U = r1
            int r1 = r2.f66425f
            r0.f66433V = r1
            int r1 = r2.f66426g
            r0.f66434W = r1
            V0.C r2 = r2.f66427h
            r0.f66435X = r2
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r11) {
            r10 = this;
            o0.q r11 = (p290o0.q) r11
            V0.C r0 = r11.f66435X
            V0.C r1 = r10.f66427h
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            r11.f66435X = r1
            r1 = 0
            r2 = 1
            z1.X r3 = r10.f66421b
            if (r0 == 0) goto L26
            z1.X r0 = r11.f66429M
            if (r3 == r0) goto L21
            z1.L r4 = r3.f86331a
            z1.L r0 = r0.f86331a
            boolean r0 = r4.b(r0)
            if (r0 == 0) goto L26
            goto L24
        L21:
            r3.getClass()
        L24:
            r0 = r1
            goto L27
        L26:
            r0 = r2
        L27:
            java.lang.String r4 = r11.f66428L
            java.lang.String r5 = r10.f66420a
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 == 0) goto L32
            goto L38
        L32:
            r11.f66428L = r5
            r1 = 0
            r11.f66439b0 = r1
            r1 = r2
        L38:
            z1.X r4 = r11.f66429M
            boolean r4 = r4.c(r3)
            r4 = r4 ^ r2
            r11.f66429M = r3
            int r3 = r11.f66434W
            int r5 = r10.f66426g
            if (r3 == r5) goto L4a
            r11.f66434W = r5
            r4 = r2
        L4a:
            int r3 = r11.f66433V
            int r5 = r10.f66425f
            if (r3 == r5) goto L53
            r11.f66433V = r5
            r4 = r2
        L53:
            boolean r3 = r11.f66432U
            boolean r5 = r10.f66424e
            if (r3 == r5) goto L5c
            r11.f66432U = r5
            r4 = r2
        L5c:
            D1.f$a r3 = r11.f66430Q
            D1.f$a r5 = r10.f66422c
            boolean r3 = kotlin.jvm.internal.l.c(r3, r5)
            if (r3 != 0) goto L69
            r11.f66430Q = r5
            r4 = r2
        L69:
            int r3 = r11.f66431T
            int r10 = r10.f66423d
            if (r3 != r10) goto L71
            r2 = r4
            goto L73
        L71:
            r11.f66431T = r10
        L73:
            if (r1 != 0) goto L77
            if (r2 == 0) goto La3
        L77:
            o0.f r10 = r11.r2()
            java.lang.String r3 = r11.f66428L
            z1.X r4 = r11.f66429M
            D1.f$a r5 = r11.f66430Q
            int r6 = r11.f66431T
            boolean r7 = r11.f66432U
            int r8 = r11.f66433V
            int r9 = r11.f66434W
            r10.f66339a = r3
            r10.f66340b = r4
            r10.f66341c = r5
            r10.f66342d = r6
            r10.f66343e = r7
            r10.f66344f = r8
            r10.f66345g = r9
            long r3 = r10.f66356s
            r5 = 2
            long r3 = r3 << r5
            r5 = 2
            long r3 = r3 | r5
            r10.f66356s = r3
            r10.c()
        La3:
            boolean r10 = r11.f14366H
            if (r10 != 0) goto La8
            goto Lca
        La8:
            if (r1 != 0) goto Lb0
            if (r0 == 0) goto Lb7
            D1.g r10 = r11.f66438a0
            if (r10 == 0) goto Lb7
        Lb0:
            o1.E r10 = p291o1.C5571k.g(r11)
            r10.Q()
        Lb7:
            if (r1 != 0) goto Lbb
            if (r2 == 0) goto Lc5
        Lbb:
            o1.E r10 = p291o1.C5571k.g(r11)
            r10.P()
            p291o1.C5583s.a(r11)
        Lc5:
            if (r0 == 0) goto Lca
            p291o1.C5583s.a(r11)
        Lca:
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p290o0.p
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            o0.p r5 = (p290o0.p) r5
            V0.C r1 = r5.f66427h
            V0.C r3 = r4.f66427h
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f66420a
            java.lang.String r3 = r5.f66420a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z1.X r1 = r4.f66421b
            z1.X r3 = r5.f66421b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            D1.f$a r1 = r4.f66422c
            D1.f$a r3 = r5.f66422c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            int r1 = r5.f66423d
            int r3 = r4.f66423d
            if (r3 != r1) goto L54
            boolean r1 = r4.f66424e
            boolean r3 = r5.f66424e
            if (r1 == r3) goto L45
            return r2
        L45:
            int r1 = r4.f66425f
            int r3 = r5.f66425f
            if (r1 == r3) goto L4c
            return r2
        L4c:
            int r4 = r4.f66426g
            int r5 = r5.f66426g
            if (r4 == r5) goto L53
            return r2
        L53:
            return r0
        L54:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f66420a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.X r2 = r3.f66421b
            int r0 = J3.C.c(r0, r1, r2)
            D1.f$a r2 = r3.f66422c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r3.f66423d
            int r0 = I.W.a(r0, r2, r1)
            boolean r2 = r3.f66424e
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f66425f
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f66426g
            int r0 = r0 + r2
            int r0 = r0 * r1
            V0.C r3 = r3.f66427h
            if (r3 == 0) goto L34
            int r3 = r3.hashCode()
            goto L35
        L34:
            r3 = 0
        L35:
            int r0 = r0 + r3
            return r0
    }
}
