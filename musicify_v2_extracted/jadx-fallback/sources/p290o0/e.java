package p290o0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p507z1.C7015c f66323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D1.f.a f66324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f66325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f66327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f66328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.List<p507z1.C7015c.d<p507z1.A>> f66329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p290o0.c f66330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f66331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public O1.c f66332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p507z1.X f66333k;
    public p507z1.C7031t l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public O1.n f66334m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p507z1.Q f66335n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f66336o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f66337p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f66338q;

    public e(p507z1.C7015c r1, p507z1.X r2, D1.f.a r3, int r4, boolean r5, int r6, int r7, java.util.List r8) {
            r0 = this;
            r0.<init>()
            r0.f66323a = r1
            r0.f66324b = r3
            r0.f66325c = r4
            r0.f66326d = r5
            r0.f66327e = r6
            r0.f66328f = r7
            r0.f66329g = r8
            long r3 = p290o0.a.f66311a
            r0.f66331i = r3
            r0.f66333k = r2
            r1 = -1
            r0.f66336o = r1
            r0.f66337p = r1
            return
    }

    public final int a(int r7, O1.n r8) {
            r6 = this;
            int r0 = r6.f66336o
            int r1 = r6.f66337p
            if (r7 != r0) goto La
            r2 = -1
            if (r0 == r2) goto La
            return r1
        La:
            r0 = 2147483647(0x7fffffff, float:NaN)
            r1 = 0
            long r0 = O1.b.a(r1, r7, r1, r0)
            int r2 = r6.f66328f
            r3 = 1
            if (r2 <= r3) goto L2e
            o0.c r2 = r6.f66330h
            z1.X r3 = r6.f66333k
            O1.c r4 = r6.f66332j
            kotlin.jvm.internal.l.d(r4)
            D1.f$a r5 = r6.f66324b
            o0.c r2 = o0.c.a.a(r2, r8, r3, r4, r5)
            r6.f66330h = r2
            int r3 = r6.f66328f
            long r0 = r2.a(r3, r0)
        L2e:
            z1.s r8 = r6.b(r0, r8)
            float r8 = r8.f86401e
            int r8 = p024b0.C3021l1.a(r8)
            int r0 = O1.a.i(r0)
            if (r8 >= r0) goto L3f
            r8 = r0
        L3f:
            r6.f66336o = r7
            r6.f66337p = r8
            return r8
    }

    public final p507z1.C7030s b(long r7, O1.n r9) {
            r6 = this;
            z1.t r1 = r6.e(r9)
            z1.s r0 = new z1.s
            boolean r9 = r6.f66326d
            int r2 = r6.f66325c
            float r3 = r1.b()
            long r2 = p290o0.b.a(r3, r2, r7, r9)
            boolean r7 = r6.f66326d
            int r5 = r6.f66325c
            int r6 = r6.f66327e
            r8 = 1
            if (r7 != 0) goto L28
            r7 = 2
            if (r5 != r7) goto L1f
            goto L26
        L1f:
            r7 = 4
            if (r5 != r7) goto L23
            goto L26
        L23:
            r7 = 5
            if (r5 != r7) goto L28
        L26:
            r4 = r8
            goto L2c
        L28:
            if (r6 >= r8) goto L2b
            goto L26
        L2b:
            r4 = r6
        L2c:
            r0.<init>(r1, r2, r4, r5)
            return r0
    }

    public final boolean c(long r7, O1.n r9) {
            r6 = this;
            long r0 = r6.f66338q
            r2 = 2
            long r0 = r0 << r2
            r2 = 3
            long r0 = r0 | r2
            r6.f66338q = r0
            int r0 = r6.f66328f
            r1 = 1
            if (r0 <= r1) goto L25
            o0.c r0 = r6.f66330h
            z1.X r2 = r6.f66333k
            O1.c r3 = r6.f66332j
            kotlin.jvm.internal.l.d(r3)
            D1.f$a r4 = r6.f66324b
            o0.c r0 = o0.c.a.a(r0, r9, r2, r3, r4)
            r6.f66330h = r0
            int r2 = r6.f66328f
            long r7 = r0.a(r2, r7)
        L25:
            z1.Q r0 = r6.f66335n
            if (r0 != 0) goto L2a
            goto L8a
        L2a:
            z1.s r2 = r0.f86314b
            z1.t r3 = r2.f86397a
            boolean r3 = r3.a()
            if (r3 == 0) goto L35
            goto L8a
        L35:
            z1.P r0 = r0.f86313a
            O1.n r3 = r0.f86310h
            if (r9 == r3) goto L3c
            goto L8a
        L3c:
            long r3 = r0.f86312j
            boolean r0 = O1.a.b(r7, r3)
            if (r0 == 0) goto L45
            goto L6b
        L45:
            int r0 = O1.a.h(r7)
            int r5 = O1.a.h(r3)
            if (r0 == r5) goto L50
            goto L8a
        L50:
            int r0 = O1.a.j(r7)
            int r3 = O1.a.j(r3)
            if (r0 == r3) goto L5b
            goto L8a
        L5b:
            int r0 = O1.a.g(r7)
            float r0 = (float) r0
            float r3 = r2.f86401e
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 < 0) goto L8a
            boolean r0 = r2.f86399c
            if (r0 == 0) goto L6b
            goto L8a
        L6b:
            z1.Q r0 = r6.f66335n
            kotlin.jvm.internal.l.d(r0)
            z1.P r0 = r0.f86313a
            long r2 = r0.f86312j
            boolean r0 = O1.a.b(r7, r2)
            if (r0 == 0) goto L7c
            r6 = 0
            return r6
        L7c:
            z1.Q r0 = r6.f66335n
            kotlin.jvm.internal.l.d(r0)
            z1.s r0 = r0.f86314b
            z1.Q r7 = r6.f(r9, r7, r0)
            r6.f66335n = r7
            return r1
        L8a:
            z1.s r0 = r6.b(r7, r9)
            z1.Q r7 = r6.f(r9, r7, r0)
            r6.f66335n = r7
            return r1
    }

    public final void d(O1.c r6) {
            r5 = this;
            O1.c r0 = r5.f66332j
            if (r6 == 0) goto L13
            int r1 = p290o0.a.f66312b
            float r1 = r6.getDensity()
            float r2 = r6.y1()
            long r1 = p290o0.a.a(r1, r2)
            goto L15
        L13:
            long r1 = p290o0.a.f66311a
        L15:
            if (r0 != 0) goto L1c
            r5.f66332j = r6
            r5.f66331i = r1
            return
        L1c:
            if (r6 == 0) goto L25
            long r3 = r5.f66331i
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L25
            return
        L25:
            r5.f66332j = r6
            r5.f66331i = r1
            long r0 = r5.f66338q
            r6 = 2
            long r0 = r0 << r6
            r2 = 1
            long r0 = r0 | r2
            r5.f66338q = r0
            r6 = 0
            r5.l = r6
            r5.f66335n = r6
            r6 = -1
            r5.f66337p = r6
            r5.f66336o = r6
            return
    }

    public final p507z1.C7031t e(O1.n r9) {
            r8 = this;
            z1.t r0 = r8.l
            if (r0 == 0) goto Le
            O1.n r1 = r8.f66334m
            if (r9 != r1) goto Le
            boolean r1 = r0.a()
            if (r1 == 0) goto L2c
        Le:
            r8.f66334m = r9
            z1.c r3 = r8.f66323a
            z1.X r0 = r8.f66333k
            z1.X r4 = p507z1.Y.a(r0, r9)
            O1.c r6 = r8.f66332j
            kotlin.jvm.internal.l.d(r6)
            D1.f$a r7 = r8.f66324b
            java.util.List<z1.c$d<z1.A>> r9 = r8.f66329g
            if (r9 != 0) goto L25
            bi.x r9 = p042bi.x.f36258a
        L25:
            r5 = r9
            z1.t r2 = new z1.t
            r2.<init>(r3, r4, r5, r6, r7)
            r0 = r2
        L2c:
            r8.l = r0
            return r0
    }

    public final p507z1.Q f(O1.n r17, long r18, p507z1.C7030s r20) {
            r16 = this;
            r0 = r16
            r1 = r20
            z1.t r2 = r1.f86397a
            float r2 = r2.b()
            float r3 = r1.f86400d
            float r2 = java.lang.Math.min(r2, r3)
            z1.Q r3 = new z1.Q
            z1.P r4 = new z1.P
            z1.c r5 = r0.f66323a
            z1.X r6 = r0.f66333k
            java.util.List<z1.c$d<z1.A>> r7 = r0.f66329g
            if (r7 != 0) goto L1e
            bi.x r7 = p042bi.x.f36258a
        L1e:
            int r8 = r0.f66327e
            boolean r9 = r0.f66326d
            int r10 = r0.f66325c
            O1.c r11 = r0.f66332j
            kotlin.jvm.internal.l.d(r11)
            D1.f$a r13 = r0.f66324b
            r12 = r17
            r14 = r18
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            int r0 = p024b0.C3021l1.a(r2)
            float r2 = r1.f86401e
            int r2 = p024b0.C3021l1.a(r2)
            long r5 = (long) r0
            r0 = 32
            long r5 = r5 << r0
            long r7 = (long) r2
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            long r5 = r5 | r7
            r14 = r18
            long r5 = O1.b.d(r14, r5)
            r3.<init>(r4, r1, r5)
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiParagraphLayoutCache(textLayoutResult="
            r0.<init>(r1)
            z1.Q r1 = r5.f66335n
            java.lang.String r2 = "null"
            if (r1 == 0) goto L10
            java.lang.String r1 = "<TextLayoutResult>"
            goto L11
        L10:
            r1 = r2
        L11:
            r0.append(r1)
            java.lang.String r1 = ", lastDensity="
            r0.append(r1)
            long r3 = r5.f66331i
            java.lang.String r1 = p290o0.a.b(r3)
            r0.append(r1)
            java.lang.String r1 = ", history="
            r0.append(r1)
            long r3 = r5.f66338q
            r0.append(r3)
            java.lang.String r1 = ", constraints="
            r0.append(r1)
            z1.Q r5 = r5.f66335n
            if (r5 == 0) goto L3e
            z1.P r5 = r5.f86313a
            O1.a r2 = new O1.a
            long r3 = r5.f86312j
            r2.<init>(r3)
        L3e:
            r0.append(r2)
            r5 = 41
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
