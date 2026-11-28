package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static final int a(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            Fi.g r1 = r1.getAnnotations()
            dj.c r0 = Bi.s.a.f1538q
            Fi.b r1 = r1.x(r0)
            if (r1 != 0) goto L13
            r1 = 0
            return r1
        L13:
            java.util.Map r1 = r1.a()
            dj.f r0 = Bi.s.f1481e
            java.lang.Object r1 = p042bi.H.q(r0, r1)
            ij.g r1 = (p190ij.g) r1
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue"
            kotlin.jvm.internal.l.e(r1, r0)
            ij.m r1 = (p190ij.m) r1
            T r1 = r1.f59905a
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            return r1
    }

    public static final p426uj.H b(Bi.m r8, Fi.g r9, p426uj.AbstractC6333z r10, java.util.List r11, java.util.ArrayList r12, p426uj.AbstractC6333z r13, boolean r14) {
            r0 = 1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r12.size()
            int r3 = r11.size()
            int r3 = r3 + r2
            r2 = 0
            if (r10 == 0) goto L11
            r4 = r0
            goto L12
        L11:
            r4 = r2
        L12:
            int r3 = r3 + r4
            int r3 = r3 + r0
            r1.<init>(r3)
            r3 = r11
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r3, r5)
            r4.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L29:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L3d
            java.lang.Object r5 = r3.next()
            uj.z r5 = (p426uj.AbstractC6333z) r5
            uj.f0 r5 = D1.c.d(r5)
            r4.add(r5)
            goto L29
        L3d:
            r1.addAll(r4)
            r3 = 0
            if (r10 == 0) goto L48
            uj.f0 r4 = D1.c.d(r10)
            goto L49
        L48:
            r4 = r3
        L49:
            B3.h.e(r1, r4)
            java.util.Iterator r4 = r12.iterator()
            r5 = r2
        L51:
            boolean r6 = r4.hasNext()
            Fi.g$a$a r7 = Fi.g.a.f4448a
            if (r6 == 0) goto L70
            java.lang.Object r6 = r4.next()
            int r7 = r5 + 1
            if (r5 < 0) goto L6c
            uj.z r6 = (p426uj.AbstractC6333z) r6
            uj.f0 r5 = D1.c.d(r6)
            r1.add(r5)
            r5 = r7
            goto L51
        L6c:
            p042bi.o.z()
            throw r3
        L70:
            uj.f0 r13 = D1.c.d(r13)
            r1.add(r13)
            int r12 = r12.size()
            int r13 = r11.size()
            int r13 = r13 + r12
            if (r10 != 0) goto L83
            r0 = r2
        L83:
            int r13 = r13 + r0
            if (r14 == 0) goto L8b
            Ei.e r12 = r8.w(r13)
            goto L9f
        L8b:
            dj.f r12 = Bi.s.f1477a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "Function"
            r12.<init>(r14)
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            Ei.e r12 = r8.k(r12)
        L9f:
            if (r10 == 0) goto Lc3
            dj.c r10 = Bi.s.a.f1537p
            boolean r13 = r9.c0(r10)
            if (r13 == 0) goto Laa
            goto Lc3
        Laa:
            Fi.k r13 = new Fi.k
            bi.y r14 = p042bi.y.f36259a
            r13.<init>(r8, r10, r14)
            java.util.ArrayList r9 = p042bi.v.t0(r9, r13)
            boolean r10 = r9.isEmpty()
            if (r10 == 0) goto Lbd
            r9 = r7
            goto Lc3
        Lbd:
            Fi.h r10 = new Fi.h
            r10.<init>(r9)
            r9 = r10
        Lc3:
            r10 = r11
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r10 = r10.isEmpty()
            if (r10 != 0) goto Lff
            int r10 = r11.size()
            dj.c r11 = Bi.s.a.f1538q
            boolean r13 = r9.c0(r11)
            if (r13 == 0) goto Ld9
            goto Lff
        Ld9:
            Fi.k r13 = new Fi.k
            dj.f r14 = Bi.s.f1481e
            ij.m r0 = new ij.m
            r0.<init>(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r14, r0)
            java.util.Map r10 = p042bi.G.o(r10)
            r13.<init>(r8, r11, r10)
            java.util.ArrayList r8 = p042bi.v.t0(r9, r13)
            boolean r9 = r8.isEmpty()
            if (r9 == 0) goto Lf9
            goto Lfe
        Lf9:
            Fi.h r7 = new Fi.h
            r7.<init>(r8)
        Lfe:
            r9 = r7
        Lff:
            uj.W r8 = Gj.p.i(r9)
            uj.H r8 = p426uj.C.b(r8, r12, r1)
            return r8
    }

    public static final p087dj.f c(p426uj.AbstractC6333z r2) {
            Fi.g r2 = r2.getAnnotations()
            dj.c r0 = Bi.s.a.f1539r
            Fi.b r2 = r2.x(r0)
            r0 = 0
            if (r2 != 0) goto Le
            goto L3b
        Le:
            java.util.Map r2 = r2.a()
            java.util.Collection r2 = r2.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.lang.Object r2 = p042bi.v.A0(r2)
            boolean r1 = r2 instanceof p190ij.x
            if (r1 == 0) goto L23
            ij.x r2 = (p190ij.x) r2
            goto L24
        L23:
            r2 = r0
        L24:
            if (r2 == 0) goto L3b
            T r2 = r2.f59905a
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L3b
            boolean r1 = p087dj.f.p(r2)
            if (r1 == 0) goto L33
            goto L34
        L33:
            r2 = r0
        L34:
            if (r2 == 0) goto L3b
            dj.f r2 = p087dj.f.o(r2)
            return r2
        L3b:
            return r0
    }

    public static final java.util.List<p426uj.AbstractC6333z> d(p426uj.AbstractC6333z r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            h(r2)
            int r0 = a(r2)
            if (r0 != 0) goto L11
            bi.x r2 = p042bi.x.f36258a
            return r2
        L11:
            java.util.List r2 = r2.y()
            r1 = 0
            java.util.List r2 = r2.subList(r1, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L2b:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r2.next()
            uj.d0 r1 = (p426uj.d0) r1
            uj.z r1 = r1.getType()
            r0.add(r1)
            goto L2b
        L3f:
            return r0
    }

    public static final Ci.f e(Ei.InterfaceC1075h r3) {
            boolean r0 = r3 instanceof Ei.InterfaceC1072e
            if (r0 != 0) goto L5
            goto L40
        L5:
            boolean r0 = Bi.m.K(r3)
            if (r0 != 0) goto Lc
            goto L40
        Lc:
            dj.d r3 = p232kj.d.h(r3)
            boolean r0 = r3.d()
            if (r0 == 0) goto L40
            boolean r0 = r3.c()
            if (r0 == 0) goto L1d
            goto L40
        L1d:
            Ci.g r0 = Ci.g.f2190c
            dj.c r1 = r3.g()
            dj.c r1 = r1.b()
            dj.f r3 = r3.f()
            java.lang.String r3 = r3.e()
            java.lang.String r2 = "asString(...)"
            kotlin.jvm.internal.l.f(r3, r2)
            r0.getClass()
            Ci.g$a r3 = r0.a(r1, r3)
            if (r3 == 0) goto L40
            Ci.f r3 = r3.f2193a
            return r3
        L40:
            r3 = 0
            return r3
    }

    public static final p426uj.AbstractC6333z f(p426uj.AbstractC6333z r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            h(r2)
            Fi.g r0 = r2.getAnnotations()
            dj.c r1 = Bi.s.a.f1537p
            Fi.b r0 = r0.x(r1)
            if (r0 == 0) goto L27
            int r0 = a(r2)
            java.util.List r2 = r2.y()
            java.lang.Object r2 = r2.get(r0)
            uj.d0 r2 = (p426uj.d0) r2
            uj.z r2 = r2.getType()
            return r2
        L27:
            r2 = 0
            return r2
    }

    public static final java.util.List<p426uj.d0> g(p426uj.AbstractC6333z r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            h(r4)
            java.util.List r0 = r4.y()
            int r1 = a(r4)
            boolean r2 = h(r4)
            r3 = 1
            if (r2 == 0) goto L25
            Fi.g r4 = r4.getAnnotations()
            dj.c r2 = Bi.s.a.f1537p
            Fi.b r4 = r4.x(r2)
            if (r4 == 0) goto L25
            r4 = r3
            goto L26
        L25:
            r4 = 0
        L26:
            int r4 = r4 + r1
            int r1 = r0.size()
            int r1 = r1 - r3
            java.util.List r4 = r0.subList(r4, r1)
            return r4
    }

    public static final boolean h(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            if (r1 == 0) goto L25
            Ci.f r1 = e(r1)
            Ci.f$a r0 = Ci.f.a.f2186c
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L23
            Ci.f$d r0 = Ci.f.d.f2189c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 == 0) goto L25
        L23:
            r1 = 1
            return r1
        L25:
            r1 = 0
            return r1
    }

    public static final boolean i(p426uj.AbstractC6333z r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            uj.Y r1 = r1.n0()
            Ei.h r1 = r1.d()
            if (r1 == 0) goto L14
            Ci.f r1 = e(r1)
            goto L15
        L14:
            r1 = 0
        L15:
            Ci.f$d r0 = Ci.f.d.f2189c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            return r1
    }
}
