package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lo0/n;", "Lo1/Y;", "Lo0/o;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class n extends p291o1.Y<p290o0.o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f66388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f66389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D1.f.a f66390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<p507z1.Q, kotlin.Unit> f66391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f66392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f66393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f66394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f66395h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.A>> f66396j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p308oi.l<java.util.List<U0.d>, kotlin.Unit> f66397k;
    public final V0.C l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p308oi.l<o0.o.a, kotlin.Unit> f66398x;

    public n() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public n(p507z1.C7015c r1, p507z1.X r2, D1.f.a r3, p308oi.l r4, int r5, boolean r6, int r7, int r8, java.util.List r9, p308oi.l r10, V0.C r11, p308oi.l r12) {
            r0 = this;
            r0.<init>()
            r0.f66388a = r1
            r0.f66389b = r2
            r0.f66390c = r3
            r0.f66391d = r4
            r0.f66392e = r5
            r0.f66393f = r6
            r0.f66394g = r7
            r0.f66395h = r8
            r0.f66396j = r9
            r0.f66397k = r10
            r0.l = r11
            r0.f66398x = r12
            return
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
            r14 = this;
            o0.o r0 = new o0.o
            r11 = 0
            oi.l<o0.o$a, kotlin.Unit> r13 = r14.f66398x
            z1.c r1 = r14.f66388a
            z1.X r2 = r14.f66389b
            D1.f$a r3 = r14.f66390c
            oi.l<z1.Q, kotlin.Unit> r4 = r14.f66391d
            int r5 = r14.f66392e
            boolean r6 = r14.f66393f
            int r7 = r14.f66394g
            int r8 = r14.f66395h
            java.util.List<z1.c$d<z1.A>> r9 = r14.f66396j
            oi.l<java.util.List<U0.d>, kotlin.Unit> r10 = r14.f66397k
            V0.C r12 = r14.l
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r0
    }

    @Override // p291o1.Y
    public final void c(O0.i.c r10) {
            r9 = this;
            r0 = r10
            o0.o r0 = (p290o0.o) r0
            V0.C r10 = r0.f66410b0
            V0.C r1 = r9.l
            boolean r10 = kotlin.jvm.internal.l.c(r1, r10)
            r0.f66410b0 = r1
            if (r10 == 0) goto L25
            z1.X r10 = r0.f66400M
            z1.X r1 = r9.f66389b
            if (r1 == r10) goto L20
            z1.L r1 = r1.f86331a
            z1.L r10 = r10.f86331a
            boolean r10 = r1.b(r10)
            if (r10 == 0) goto L25
            goto L23
        L20:
            r1.getClass()
        L23:
            r10 = 0
            goto L26
        L25:
            r10 = 1
        L26:
            z1.c r1 = r9.f66388a
            boolean r8 = r0.w2(r1)
            int r4 = r9.f66394g
            int r7 = r9.f66392e
            z1.X r1 = r9.f66389b
            java.util.List<z1.c$d<z1.A>> r2 = r9.f66396j
            int r3 = r9.f66395h
            boolean r5 = r9.f66393f
            D1.f$a r6 = r9.f66390c
            boolean r1 = r0.v2(r1, r2, r3, r4, r5, r6, r7)
            r2 = 0
            oi.l<o0.o$a, kotlin.Unit> r3 = r9.f66398x
            oi.l<z1.Q, kotlin.Unit> r4 = r9.f66391d
            oi.l<java.util.List<U0.d>, kotlin.Unit> r9 = r9.f66397k
            boolean r9 = r0.u2(r4, r9, r2, r3)
            r0.r2(r10, r8, r1, r9)
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L74
        L4:
            boolean r0 = r3 instanceof p290o0.n
            if (r0 != 0) goto La
            goto L76
        La:
            o0.n r3 = (p290o0.n) r3
            V0.C r0 = r3.l
            V0.C r1 = r2.l
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L18
            goto L76
        L18:
            z1.c r0 = r2.f66388a
            z1.c r1 = r3.f66388a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L23
            goto L76
        L23:
            z1.X r0 = r2.f66389b
            z1.X r1 = r3.f66389b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2e
            goto L76
        L2e:
            java.util.List<z1.c$d<z1.A>> r0 = r2.f66396j
            java.util.List<z1.c$d<z1.A>> r1 = r3.f66396j
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L39
            goto L76
        L39:
            D1.f$a r0 = r2.f66390c
            D1.f$a r1 = r3.f66390c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L44
            goto L76
        L44:
            oi.l<z1.Q, kotlin.Unit> r0 = r2.f66391d
            oi.l<z1.Q, kotlin.Unit> r1 = r3.f66391d
            if (r0 == r1) goto L4b
            goto L76
        L4b:
            oi.l<o0.o$a, kotlin.Unit> r0 = r2.f66398x
            oi.l<o0.o$a, kotlin.Unit> r1 = r3.f66398x
            if (r0 == r1) goto L52
            goto L76
        L52:
            int r0 = r2.f66392e
            int r1 = r3.f66392e
            if (r0 != r1) goto L76
            boolean r0 = r2.f66393f
            boolean r1 = r3.f66393f
            if (r0 == r1) goto L5f
            goto L76
        L5f:
            int r0 = r2.f66394g
            int r1 = r3.f66394g
            if (r0 == r1) goto L66
            goto L76
        L66:
            int r0 = r2.f66395h
            int r1 = r3.f66395h
            if (r0 == r1) goto L6d
            goto L76
        L6d:
            oi.l<java.util.List<U0.d>, kotlin.Unit> r2 = r2.f66397k
            oi.l<java.util.List<U0.d>, kotlin.Unit> r3 = r3.f66397k
            if (r2 == r3) goto L74
            goto L76
        L74:
            r2 = 1
            return r2
        L76:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            z1.c r0 = r4.f66388a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.X r2 = r4.f66389b
            int r0 = J3.C.c(r0, r1, r2)
            D1.f$a r2 = r4.f66390c
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            oi.l<z1.Q, kotlin.Unit> r3 = r4.f66391d
            if (r3 == 0) goto L21
            int r3 = r3.hashCode()
            goto L22
        L21:
            r3 = r0
        L22:
            int r2 = r2 + r3
            int r2 = r2 * r1
            int r3 = r4.f66392e
            int r2 = I.W.a(r3, r2, r1)
            boolean r3 = r4.f66393f
            int r2 = F9.j.b(r2, r1, r3)
            int r3 = r4.f66394g
            int r2 = r2 + r3
            int r2 = r2 * r1
            int r3 = r4.f66395h
            int r2 = r2 + r3
            int r2 = r2 * r1
            java.util.List<z1.c$d<z1.A>> r3 = r4.f66396j
            if (r3 == 0) goto L41
            int r3 = r3.hashCode()
            goto L42
        L41:
            r3 = r0
        L42:
            int r2 = r2 + r3
            int r2 = r2 * r1
            oi.l<java.util.List<U0.d>, kotlin.Unit> r3 = r4.f66397k
            if (r3 == 0) goto L4d
            int r3 = r3.hashCode()
            goto L4e
        L4d:
            r3 = r0
        L4e:
            int r2 = r2 + r3
            int r2 = r2 * 961
            V0.C r3 = r4.l
            if (r3 == 0) goto L5a
            int r3 = r3.hashCode()
            goto L5b
        L5a:
            r3 = r0
        L5b:
            int r2 = r2 + r3
            int r2 = r2 * r1
            oi.l<o0.o$a, kotlin.Unit> r4 = r4.f66398x
            if (r4 == 0) goto L65
            int r0 = r4.hashCode()
        L65:
            int r2 = r2 + r0
            return r2
    }
}
