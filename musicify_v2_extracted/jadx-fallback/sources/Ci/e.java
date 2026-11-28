package Ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Hi.X {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static Ci.e a(Ci.b r17, boolean r18) {
                r0 = r17
                java.lang.String r1 = "functionClass"
                kotlin.jvm.internal.l.g(r0, r1)
                Ci.e r2 = new Ci.e
                Ei.b$a r1 = Ei.InterfaceC1069b.a.DECLARATION
                r3 = 0
                r4 = r18
                r2.<init>(r0, r3, r1, r4)
                Ei.X r1 = r0.H0()
                bi.x r14 = p042bi.x.f36258a
                java.util.List<Ei.g0> r0 = r0.l
                r3 = r0
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.util.Iterator r3 = r3.iterator()
            L25:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto L3e
                java.lang.Object r5 = r3.next()
                r6 = r5
                Ei.g0 r6 = (Ei.g0) r6
                uj.p0 r6 = r6.B()
                uj.p0 r7 = p426uj.p0.IN_VARIANCE
                if (r6 != r7) goto L3e
                r4.add(r5)
                goto L25
            L3e:
                bi.B r3 = p042bi.v.T0(r4)
                java.util.ArrayList r15 = new java.util.ArrayList
                r4 = 10
                int r4 = p042bi.p.A(r3, r4)
                r15.<init>(r4)
                java.util.Iterator r16 = r3.iterator()
            L51:
                r3 = r16
                bi.C r3 = (p042bi.C) r3
                java.util.Iterator<T> r4 = r3.f36212a
                boolean r4 = r4.hasNext()
                if (r4 == 0) goto Lbc
                java.lang.Object r3 = r3.next()
                bi.A r3 = (p042bi.A) r3
                int r5 = r3.f36208a
                T r3 = r3.f36209b
                Ei.g0 r3 = (Ei.g0) r3
                dj.f r4 = r3.getName()
                java.lang.String r4 = r4.e()
                java.lang.String r6 = "asString(...)"
                kotlin.jvm.internal.l.f(r4, r6)
                java.lang.String r6 = "T"
                boolean r6 = r4.equals(r6)
                if (r6 == 0) goto L83
                java.lang.String r4 = "instance"
            L80:
                r6 = r3
                r3 = r2
                goto L9a
            L83:
                java.lang.String r6 = "E"
                boolean r6 = r4.equals(r6)
                if (r6 == 0) goto L8e
                java.lang.String r4 = "receiver"
                goto L80
            L8e:
                java.util.Locale r6 = java.util.Locale.ROOT
                java.lang.String r4 = r4.toLowerCase(r6)
                java.lang.String r6 = "toLowerCase(...)"
                kotlin.jvm.internal.l.f(r4, r6)
                goto L80
            L9a:
                Hi.e0 r2 = new Hi.e0
                r7 = r6
                Fi.g$a$a r6 = Fi.g.a.f4448a
                dj.f r4 = p087dj.f.o(r4)
                uj.H r8 = r7.m()
                java.lang.String r7 = "getDefaultType(...)"
                kotlin.jvm.internal.l.f(r8, r7)
                Ei.b0$a r13 = Ei.b0.f3431a
                r9 = 0
                r10 = 0
                r7 = r4
                r4 = 0
                r11 = 0
                r12 = 0
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                r15.add(r2)
                r2 = r3
                goto L51
            Lbc:
                r3 = r2
                java.lang.Object r0 = p042bi.v.l0(r0)
                Ei.g0 r0 = (Ei.g0) r0
                uj.H r8 = r0.m()
                Ei.B r9 = Ei.B.ABSTRACT
                Ei.q$h r10 = Ei.C1084q.f3456e
                r3 = 0
                r6 = r14
                r4 = r1
                r5 = r14
                r7 = r15
                r2.Z0(r3, r4, r5, r6, r7, r8, r9, r10)
                r3 = r2
                r0 = 1
                r3.f6345Z = r0
                return r3
        }
    }

    public e(Ei.InterfaceC1078k r8, Ci.e r9, Ei.InterfaceC1069b.a r10, boolean r11) {
            r7 = this;
            Fi.g$a$a r3 = Fi.g.a.f4448a
            dj.f r4 = Aj.w.f547g
            Ei.b0$a r6 = Ei.b0.f3431a
            r0 = r7
            r1 = r8
            r2 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7 = 1
            r0.f6359y = r7
            r0.f6343X = r11
            r7 = 0
            r0.f6344Y = r7
            return
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean D() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.X, Hi.D
    public final Hi.D N0(Ei.InterfaceC1069b.a r1, Ei.InterfaceC1078k r2, Ei.InterfaceC1088v r3, Ei.b0 r4, Fi.g r5, p087dj.f r6) {
            r0 = this;
            java.lang.String r4 = "newOwner"
            kotlin.jvm.internal.l.g(r2, r4)
            java.lang.String r4 = "kind"
            kotlin.jvm.internal.l.g(r1, r4)
            java.lang.String r4 = "annotations"
            kotlin.jvm.internal.l.g(r5, r4)
            Ci.e r4 = new Ci.e
            Ci.e r3 = (Ci.e) r3
            boolean r0 = r0.f6343X
            r4.<init>(r2, r3, r1, r0)
            return r4
    }

    @Override // Hi.D
    public final Hi.D O0(Hi.D.a r9) {
            r8 = this;
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.l.g(r9, r0)
            Hi.D r8 = super.O0(r9)
            Ci.e r8 = (Ci.e) r8
            if (r8 != 0) goto Lf
            r8 = 0
            return r8
        Lf:
            java.util.List r9 = r8.g()
            java.lang.String r0 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r9, r0)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            boolean r1 = r9 instanceof java.util.Collection
            if (r1 == 0) goto L29
            r1 = r9
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L29
            goto L140
        L29:
            java.util.Iterator r9 = r9.iterator()
        L2d:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L140
            java.lang.Object r1 = r9.next()
            Ei.n0 r1 = (Ei.n0) r1
            uj.z r1 = r1.getType()
            java.lang.String r2 = "getType(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            dj.f r1 = Bi.i.c(r1)
            if (r1 == 0) goto L2d
            java.util.List r9 = r8.g()
            kotlin.jvm.internal.l.f(r9, r0)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r4 = p042bi.p.A(r9, r3)
            r1.<init>(r4)
            java.util.Iterator r9 = r9.iterator()
        L60:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L7b
            java.lang.Object r4 = r9.next()
            Ei.n0 r4 = (Ei.n0) r4
            uj.z r4 = r4.getType()
            kotlin.jvm.internal.l.f(r4, r2)
            dj.f r4 = Bi.i.c(r4)
            r1.add(r4)
            goto L60
        L7b:
            java.util.List r9 = r8.g()
            int r9 = r9.size()
            int r2 = r1.size()
            int r9 = r9 - r2
            r2 = 1
            if (r9 != 0) goto Lc6
            java.util.List r4 = r8.g()
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r4 = p042bi.v.U0(r1, r4)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto La0
            goto L140
        La0:
            java.util.Iterator r4 = r4.iterator()
        La4:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L140
            java.lang.Object r5 = r4.next()
            kotlin.Pair r5 = (kotlin.Pair) r5
            java.lang.Object r6 = r5.component1()
            dj.f r6 = (p087dj.f) r6
            java.lang.Object r5 = r5.component2()
            Ei.n0 r5 = (Ei.n0) r5
            dj.f r5 = r5.getName()
            boolean r5 = kotlin.jvm.internal.l.c(r6, r5)
            if (r5 != 0) goto La4
        Lc6:
            java.util.List r4 = r8.g()
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = p042bi.p.A(r4, r3)
            r0.<init>(r3)
            java.util.Iterator r3 = r4.iterator()
        Ldc:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L10a
            java.lang.Object r4 = r3.next()
            Ei.n0 r4 = (Ei.n0) r4
            dj.f r5 = r4.getName()
            java.lang.String r6 = "getName(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            int r6 = r4.getIndex()
            int r7 = r6 - r9
            if (r7 < 0) goto L102
            java.lang.Object r7 = r1.get(r7)
            dj.f r7 = (p087dj.f) r7
            if (r7 == 0) goto L102
            r5 = r7
        L102:
            Ei.n0 r4 = r4.r0(r8, r5, r6)
            r0.add(r4)
            goto Ldc
        L10a:
            uj.k0 r9 = p426uj.k0.f77061b
            Hi.D$a r9 = r8.R0(r9)
            boolean r3 = r1.isEmpty()
            r4 = 0
            if (r3 == 0) goto L119
        L117:
            r2 = r4
            goto L12b
        L119:
            java.util.Iterator r1 = r1.iterator()
        L11d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L117
            java.lang.Object r3 = r1.next()
            dj.f r3 = (p087dj.f) r3
            if (r3 != 0) goto L11d
        L12b:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r9.f6380v = r1
            r9.f6366g = r0
            Ei.a0 r0 = r8.Y0()
            r9.f6364e = r0
            Hi.D r8 = super.O0(r9)
            kotlin.jvm.internal.l.d(r8)
        L140:
            return r8
    }

    @Override // Hi.D, Ei.A
    public final boolean isExternal() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.D, Ei.InterfaceC1088v
    public final boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }
}
