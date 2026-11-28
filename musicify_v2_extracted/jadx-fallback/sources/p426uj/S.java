package p426uj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S {
    public static p426uj.W b(p426uj.o0 r5, p426uj.W r6) {
            boolean r0 = p133g1.c.l(r5)
            if (r0 == 0) goto Lb
            uj.W r5 = r5.U()
            return r5
        Lb:
            uj.W r5 = r5.U()
            r6.getClass()
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L24
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L24
            return r6
        L24:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            uj.W$a r1 = p426uj.W.f77019b
            java.lang.Object r1 = r1.f499a
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.util.Collection r1 = r1.values()
            java.lang.String r2 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.util.Iterator r1 = r1.iterator()
        L3c:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L6f
            java.lang.Object r2 = r1.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            Aj.c<T> r3 = r6.f511a
            java.lang.Object r3 = r3.get(r2)
            uj.U r3 = (p426uj.U) r3
            Aj.c<T> r4 = r5.f511a
            java.lang.Object r2 = r4.get(r2)
            uj.U r2 = (p426uj.U) r2
            if (r3 != 0) goto L67
            if (r2 == 0) goto L65
            uj.h r2 = r2.a(r3)
            goto L6b
        L65:
            r2 = 0
            goto L6b
        L67:
            uj.h r2 = r3.a(r2)
        L6b:
            B3.h.e(r0, r2)
            goto L3c
        L6f:
            uj.W r5 = uj.W.a.j(r0)
            return r5
    }

    public final void a(Fi.g r2, Fi.g r3) {
            r1 = this;
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            java.util.Iterator r2 = r2.iterator()
        L9:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r2.next()
            Fi.b r0 = (Fi.b) r0
            dj.c r0 = r0.c()
            r1.add(r0)
            goto L9
        L1d:
            java.util.Iterator r2 = r3.iterator()
        L21:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L35
            java.lang.Object r3 = r2.next()
            Fi.b r3 = (Fi.b) r3
            dj.c r3 = r3.c()
            r1.contains(r3)
            goto L21
        L35:
            return
    }

    public final p426uj.H c(p426uj.T r5, p426uj.W r6, boolean r7, int r8, boolean r9) {
            r4 = this;
            uj.f0 r0 = new uj.f0
            uj.p0 r1 = p426uj.p0.INVARIANT
            Ei.f0 r2 = r5.f77016b
            uj.H r3 = r2.s0()
            r0.<init>(r3, r1)
            r1 = 0
            uj.d0 r8 = r4.d(r0, r5, r1, r8)
            uj.z r0 = r8.getType()
            java.lang.String r3 = "getType(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            uj.H r0 = p426uj.i0.a(r0)
            boolean r3 = p133g1.c.l(r0)
            if (r3 == 0) goto L26
            return r0
        L26:
            r8.c()
            Fi.g r8 = r0.getAnnotations()
            Fi.g r3 = p426uj.C6317i.a(r6)
            r4.a(r8, r3)
            boolean r4 = p133g1.c.l(r0)
            if (r4 == 0) goto L3b
            goto L44
        L3b:
            uj.W r4 = b(r0, r6)
            r8 = 1
            uj.H r0 = p426uj.i0.d(r0, r1, r4, r8)
        L44:
            uj.H r4 = p426uj.m0.i(r0, r7)
            java.lang.String r8 = "let(...)"
            kotlin.jvm.internal.l.f(r4, r8)
            if (r9 == 0) goto L64
            uj.Y r8 = r2.i()
            java.lang.String r9 = "getTypeConstructor(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            nj.l$b r9 = nj.l.b.f66134b
            java.util.List<uj.d0> r5 = r5.f77017c
            uj.H r5 = p426uj.C.d(r5, r9, r6, r8, r7)
            uj.H r4 = p426uj.L.c(r4, r5)
        L64:
            return r4
    }

    public final p426uj.d0 d(p426uj.d0 r14, p426uj.T r15, Ei.g0 r16, int r17) {
            r13 = this;
            r7 = r17
            r1 = 100
            Ei.f0 r2 = r15.f77016b
            if (r7 > r1) goto L213
            boolean r1 = r14.b()
            if (r1 == 0) goto L16
            kotlin.jvm.internal.l.d(r16)
            uj.O r0 = p426uj.m0.j(r16)
            return r0
        L16:
            uj.z r1 = r14.getType()
            java.lang.String r3 = "getType(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            uj.Y r4 = r1.n0()
            java.lang.String r5 = "constructor"
            kotlin.jvm.internal.l.g(r4, r5)
            Ei.h r4 = r4.d()
            boolean r5 = r4 instanceof Ei.g0
            r8 = 0
            if (r5 == 0) goto L3a
            java.util.Map<Ei.g0, uj.d0> r5 = r15.f77018d
            java.lang.Object r4 = r5.get(r4)
            uj.d0 r4 = (p426uj.d0) r4
            goto L3b
        L3a:
            r4 = r8
        L3b:
            if (r4 != 0) goto L16c
            uj.z r1 = r14.getType()
            uj.o0 r1 = r1.K0()
            boolean r2 = p426uj.C6326s.a(r1)
            if (r2 == 0) goto L4d
            goto L16b
        L4d:
            uj.H r9 = p426uj.i0.a(r1)
            boolean r1 = p133g1.c.l(r9)
            if (r1 != 0) goto L16b
            yj.b r1 = p504yj.b.f85815a
            boolean r1 = p426uj.m0.c(r9, r1, r8)
            if (r1 != 0) goto L61
            goto L16b
        L61:
            uj.Y r1 = r9.n0()
            Ei.h r2 = r1.d()
            java.util.List r4 = r1.getParameters()
            r4.size()
            java.util.List r4 = r9.y()
            r4.size()
            boolean r4 = r2 instanceof Ei.g0
            if (r4 == 0) goto L7d
            goto L16b
        L7d:
            boolean r4 = r2 instanceof Ei.f0
            r5 = 0
            if (r4 == 0) goto L10d
            Ei.f0 r2 = (Ei.f0) r2
            boolean r3 = r15.a(r2)
            if (r3 == 0) goto La2
            uj.f0 r0 = new uj.f0
            uj.p0 r1 = p426uj.p0.INVARIANT
            wj.k r3 = wj.k.RECURSIVE_TYPE_ALIAS
            dj.f r2 = r2.getName()
            java.lang.String r2 = r2.f56905a
            java.lang.String[] r2 = new java.lang.String[]{r2}
            wj.i r2 = wj.l.c(r3, r2)
            r0.<init>(r2, r1)
            return r0
        La2:
            java.util.List r3 = r9.y()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r10 = 10
            int r10 = p042bi.p.A(r3, r10)
            r4.<init>(r10)
            java.util.Iterator r3 = r3.iterator()
        Lb7:
            boolean r10 = r3.hasNext()
            if (r10 == 0) goto Le0
            java.lang.Object r10 = r3.next()
            int r11 = r5 + 1
            if (r5 < 0) goto Ldc
            uj.d0 r10 = (p426uj.d0) r10
            java.util.List r12 = r1.getParameters()
            java.lang.Object r5 = r12.get(r5)
            Ei.g0 r5 = (Ei.g0) r5
            int r12 = r7 + 1
            uj.d0 r5 = r13.d(r10, r15, r5, r12)
            r4.add(r5)
            r5 = r11
            goto Lb7
        Ldc:
            p042bi.o.z()
            throw r8
        Le0:
            uj.T r1 = uj.T.a.a(r15, r2, r4)
            uj.W r2 = r9.U()
            boolean r3 = r9.I0()
            int r4 = r7 + 1
            r5 = 0
            r0 = r13
            uj.H r1 = r0.c(r1, r2, r3, r4, r5)
            uj.H r0 = r13.e(r9, r15, r7)
            boolean r2 = p426uj.C6326s.a(r1)
            if (r2 == 0) goto Lff
            goto L103
        Lff:
            uj.H r1 = p426uj.L.c(r1, r0)
        L103:
            uj.f0 r0 = new uj.f0
            uj.p0 r2 = r14.c()
            r0.<init>(r1, r2)
            return r0
        L10d:
            uj.H r0 = r13.e(r9, r15, r7)
            p426uj.k0.d(r0)
            java.util.List r1 = r0.y()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L11e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L161
            java.lang.Object r2 = r1.next()
            int r4 = r5 + 1
            if (r5 < 0) goto L15d
            uj.d0 r2 = (p426uj.d0) r2
            boolean r6 = r2.b()
            if (r6 != 0) goto L15b
            uj.z r2 = r2.getType()
            kotlin.jvm.internal.l.f(r2, r3)
            yj.a r6 = p504yj.a.f85814a
            boolean r2 = p426uj.m0.c(r2, r6, r8)
            if (r2 != 0) goto L15b
            java.util.List r2 = r9.y()
            java.lang.Object r2 = r2.get(r5)
            uj.d0 r2 = (p426uj.d0) r2
            uj.Y r2 = r9.n0()
            java.util.List r2 = r2.getParameters()
            java.lang.Object r2 = r2.get(r5)
            Ei.g0 r2 = (Ei.g0) r2
        L15b:
            r5 = r4
            goto L11e
        L15d:
            p042bi.o.z()
            throw r8
        L161:
            uj.f0 r1 = new uj.f0
            uj.p0 r2 = r14.c()
            r1.<init>(r0, r2)
            return r1
        L16b:
            return r14
        L16c:
            boolean r3 = r4.b()
            if (r3 == 0) goto L17a
            kotlin.jvm.internal.l.d(r16)
            uj.O r0 = p426uj.m0.j(r16)
            return r0
        L17a:
            uj.z r3 = r4.getType()
            uj.o0 r3 = r3.K0()
            uj.p0 r4 = r4.c()
            java.lang.String r5 = "getProjectionKind(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            uj.p0 r6 = r14.c()
            kotlin.jvm.internal.l.f(r6, r5)
            java.lang.String r5 = "typeAlias"
            if (r6 != r4) goto L197
            goto L1a3
        L197:
            uj.p0 r7 = p426uj.p0.INVARIANT
            if (r6 != r7) goto L19c
            goto L1a3
        L19c:
            if (r4 != r7) goto L1a0
            r4 = r6
            goto L1a3
        L1a0:
            kotlin.jvm.internal.l.g(r2, r5)
        L1a3:
            if (r16 == 0) goto L1ab
            uj.p0 r6 = r16.B()
            if (r6 != 0) goto L1ad
        L1ab:
            uj.p0 r6 = p426uj.p0.INVARIANT
        L1ad:
            if (r6 != r4) goto L1b0
            goto L1bc
        L1b0:
            uj.p0 r7 = p426uj.p0.INVARIANT
            if (r6 != r7) goto L1b5
            goto L1bc
        L1b5:
            if (r4 != r7) goto L1b9
            r4 = r7
            goto L1bc
        L1b9:
            kotlin.jvm.internal.l.g(r2, r5)
        L1bc:
            Fi.g r2 = r1.getAnnotations()
            Fi.g r5 = r3.getAnnotations()
            r13.a(r2, r5)
            boolean r0 = r3 instanceof p426uj.r
            if (r0 == 0) goto L1e6
            uj.r r3 = (p426uj.r) r3
            uj.W r0 = r1.U()
            uj.W r0 = b(r3, r0)
            java.lang.String r1 = "newAttributes"
            kotlin.jvm.internal.l.g(r0, r1)
            uj.r r1 = new uj.r
            uj.H r2 = r3.f77078c
            Bi.m r2 = D1.c.m(r2)
            r1.<init>(r2, r0)
            goto L20d
        L1e6:
            uj.H r0 = p426uj.i0.a(r3)
            boolean r2 = r1.I0()
            uj.H r0 = p426uj.m0.i(r0, r2)
            java.lang.String r2 = "makeNullableIfNeeded(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            uj.W r1 = r1.U()
            boolean r2 = p133g1.c.l(r0)
            if (r2 == 0) goto L203
        L201:
            r1 = r0
            goto L20d
        L203:
            uj.W r1 = b(r0, r1)
            r2 = 1
            uj.H r0 = p426uj.i0.d(r0, r8, r1, r2)
            goto L201
        L20d:
            uj.f0 r0 = new uj.f0
            r0.<init>(r1, r4)
            return r0
        L213:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Too deep recursion while expanding type alias "
            r1.<init>(r3)
            dj.f r2 = r2.getName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final p426uj.H e(p426uj.H r9, p426uj.T r10, int r11) {
            r8 = this;
            uj.Y r0 = r9.n0()
            java.util.List r1 = r9.y()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
            r3 = 0
        L1a:
            boolean r4 = r1.hasNext()
            r5 = 0
            if (r4 == 0) goto L65
            java.lang.Object r4 = r1.next()
            int r6 = r3 + 1
            if (r3 < 0) goto L61
            uj.d0 r4 = (p426uj.d0) r4
            java.util.List r5 = r0.getParameters()
            java.lang.Object r3 = r5.get(r3)
            Ei.g0 r3 = (Ei.g0) r3
            int r5 = r11 + 1
            uj.d0 r3 = r8.d(r4, r10, r3, r5)
            boolean r5 = r3.b()
            if (r5 == 0) goto L42
            goto L5c
        L42:
            uj.f0 r5 = new uj.f0
            uj.p0 r7 = r3.c()
            uj.z r3 = r3.getType()
            uj.z r4 = r4.getType()
            boolean r4 = r4.I0()
            uj.z r3 = p426uj.m0.h(r3, r4)
            r5.<init>(r3, r7)
            r3 = r5
        L5c:
            r2.add(r3)
            r3 = r6
            goto L1a
        L61:
            p042bi.o.z()
            throw r5
        L65:
            r8 = 2
            uj.H r8 = p426uj.i0.d(r9, r2, r5, r8)
            return r8
    }
}
