package Ni;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements p151gj.i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(Ei.InterfaceC1068a r4, Ei.InterfaceC1068a r5) {
                java.lang.String r0 = "superDescriptor"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "subDescriptor"
                kotlin.jvm.internal.l.g(r5, r0)
                boolean r0 = r5 instanceof Pi.e
                if (r0 == 0) goto L7b
                boolean r0 = r4 instanceof Ei.InterfaceC1088v
                if (r0 != 0) goto L13
                goto L7b
            L13:
                r0 = r5
                Pi.e r0 = (Pi.e) r0
                java.util.List r1 = r0.g()
                r1.size()
                Ei.v r4 = (Ei.InterfaceC1088v) r4
                java.util.List r1 = r4.g()
                r1.size()
                Ei.a0 r0 = r0.Y0()
                java.util.List r0 = r0.g()
                java.lang.String r1 = "getValueParameters(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                java.lang.Iterable r0 = (java.lang.Iterable) r0
                Ei.v r2 = r4.a()
                java.util.List r2 = r2.g()
                kotlin.jvm.internal.l.f(r2, r1)
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r0 = p042bi.v.U0(r0, r2)
                java.util.Iterator r0 = r0.iterator()
            L4a:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L7b
                java.lang.Object r1 = r0.next()
                kotlin.Pair r1 = (kotlin.Pair) r1
                java.lang.Object r2 = r1.component1()
                Ei.n0 r2 = (Ei.n0) r2
                java.lang.Object r1 = r1.component2()
                Ei.n0 r1 = (Ei.n0) r1
                r3 = r5
                Ei.v r3 = (Ei.InterfaceC1088v) r3
                kotlin.jvm.internal.l.d(r2)
                Wi.q r2 = b(r3, r2)
                boolean r2 = r2 instanceof Wi.q.c
                kotlin.jvm.internal.l.d(r1)
                Wi.q r1 = b(r4, r1)
                boolean r1 = r1 instanceof Wi.q.c
                if (r2 == r1) goto L4a
                r4 = 1
                return r4
            L7b:
                r4 = 0
                return r4
        }

        public static Wi.q b(Ei.InterfaceC1088v r8, Ei.n0 r9) {
                java.lang.String r0 = "f"
                kotlin.jvm.internal.l.g(r8, r0)
                dj.f r0 = r8.getName()
                java.lang.String r0 = r0.e()
                java.lang.String r1 = "remove"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                Dj.c r1 = Dj.c.f2977a
                r2 = 0
                java.lang.String r3 = "getValueParameters(...)"
                r4 = 1
                java.lang.String r5 = "getType(...)"
                if (r0 == 0) goto Lbb
                java.util.List r0 = r8.g()
                int r0 = r0.size()
                if (r0 != r4) goto Lbb
                Ei.b r0 = p232kj.d.k(r8)
                Ei.k r0 = r0.d()
                boolean r0 = r0 instanceof Pi.c
                if (r0 != 0) goto Lbb
                boolean r0 = Bi.m.A(r8)
                if (r0 == 0) goto L3b
                goto Lbb
            L3b:
                Ei.v r0 = r8.a()
                java.util.List r0 = r0.g()
                kotlin.jvm.internal.l.f(r0, r3)
                java.lang.Object r0 = p042bi.v.z0(r0)
                Ei.n0 r0 = (Ei.n0) r0
                uj.z r0 = r0.getType()
                kotlin.jvm.internal.l.f(r0, r5)
                Wi.D r6 = Wi.D.f25070k
                java.lang.Object r0 = Bd.c.m(r0, r6, r1)
                Wi.q r0 = (Wi.q) r0
                boolean r7 = r0 instanceof Wi.q.c
                if (r7 == 0) goto L62
                Wi.q$c r0 = (Wi.q.c) r0
                goto L63
            L62:
                r0 = r2
            L63:
                if (r0 == 0) goto L68
                lj.c r0 = r0.f25146i
                goto L69
            L68:
                r0 = r2
            L69:
                lj.c r7 = p249lj.c.INT
                if (r0 == r7) goto L6e
                goto Lbb
            L6e:
                Ei.v r0 = Ni.C1681g.a(r8)
                if (r0 != 0) goto L75
                goto Lbb
            L75:
                Ei.v r7 = r0.a()
                java.util.List r7 = r7.g()
                kotlin.jvm.internal.l.f(r7, r3)
                java.lang.Object r7 = p042bi.v.z0(r7)
                Ei.n0 r7 = (Ei.n0) r7
                uj.z r7 = r7.getType()
                kotlin.jvm.internal.l.f(r7, r5)
                java.lang.Object r6 = Bd.c.m(r7, r6, r1)
                Wi.q r6 = (Wi.q) r6
                Ei.k r0 = r0.d()
                java.lang.String r7 = "getContainingDeclaration(...)"
                kotlin.jvm.internal.l.f(r0, r7)
                dj.d r0 = p232kj.d.h(r0)
                dj.c r7 = Bi.s.a.f1503K
                dj.d r7 = r7.f56897a
                boolean r0 = r0.equals(r7)
                if (r0 == 0) goto Lbb
                boolean r0 = r6 instanceof Wi.q.b
                if (r0 == 0) goto Lbb
                Wi.q$b r6 = (Wi.q.b) r6
                java.lang.String r0 = r6.f25145i
                java.lang.String r6 = "java/lang/Object"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r6)
                if (r0 == 0) goto Lbb
                goto L10c
            Lbb:
                java.util.List r0 = r8.g()
                int r0 = r0.size()
                if (r0 == r4) goto Lc6
                goto L120
            Lc6:
                Ei.k r0 = r8.d()
                boolean r4 = r0 instanceof Ei.InterfaceC1072e
                if (r4 == 0) goto Ld1
                Ei.e r0 = (Ei.InterfaceC1072e) r0
                goto Ld2
            Ld1:
                r0 = r2
            Ld2:
                if (r0 != 0) goto Ld5
                goto L120
            Ld5:
                java.util.List r8 = r8.g()
                kotlin.jvm.internal.l.f(r8, r3)
                java.lang.Object r8 = p042bi.v.z0(r8)
                Ei.n0 r8 = (Ei.n0) r8
                uj.z r8 = r8.getType()
                uj.Y r8 = r8.n0()
                Ei.h r8 = r8.d()
                boolean r3 = r8 instanceof Ei.InterfaceC1072e
                if (r3 == 0) goto Lf5
                r2 = r8
                Ei.e r2 = (Ei.InterfaceC1072e) r2
            Lf5:
                if (r2 != 0) goto Lf8
                goto L120
            Lf8:
                Bi.p r8 = Bi.m.u(r0)
                if (r8 == 0) goto L120
                dj.c r8 = p232kj.d.g(r0)
                dj.c r0 = p232kj.d.g(r2)
                boolean r8 = r8.equals(r0)
                if (r8 == 0) goto L120
            L10c:
                uj.z r8 = r9.getType()
                kotlin.jvm.internal.l.f(r8, r5)
                uj.o0 r8 = D1.c.t(r8)
                Wi.D r9 = Wi.D.f25070k
                java.lang.Object r8 = Bd.c.m(r8, r9, r1)
                Wi.q r8 = (Wi.q) r8
                return r8
            L120:
                uj.z r8 = r9.getType()
                kotlin.jvm.internal.l.f(r8, r5)
                Wi.D r9 = Wi.D.f25070k
                java.lang.Object r8 = Bd.c.m(r8, r9, r1)
                Wi.q r8 = (Wi.q) r8
                return r8
        }
    }

    public t() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p151gj.i
    public final gj.i.a a() {
            r0 = this;
            gj.i$a r0 = gj.i.a.CONFLICTS_ONLY
            return r0
    }

    @Override // p151gj.i
    public final gj.i.b b(Ei.InterfaceC1068a r5, Ei.InterfaceC1068a r6, Ei.InterfaceC1072e r7) {
            r4 = this;
            java.lang.String r4 = "superDescriptor"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "subDescriptor"
            kotlin.jvm.internal.l.g(r6, r4)
            boolean r4 = r5 instanceof Ei.InterfaceC1069b
            if (r4 == 0) goto La8
            boolean r4 = r6 instanceof Ei.InterfaceC1088v
            if (r4 == 0) goto La8
            boolean r4 = Bi.m.A(r6)
            if (r4 == 0) goto L1a
            goto La8
        L1a:
            int r4 = Ni.C1681g.l
            r4 = r6
            Ei.v r4 = (Ei.InterfaceC1088v) r4
            dj.f r0 = r4.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = Ni.C1681g.b(r0)
            if (r0 != 0) goto L41
            java.util.ArrayList r0 = Ni.K.f13493a
            dj.f r0 = r4.getName()
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.HashSet r1 = Ni.K.f13502j
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L41
            goto La8
        L41:
            r0 = r5
            Ei.b r0 = (Ei.InterfaceC1069b) r0
            Ei.b r0 = Ni.J.c(r0)
            boolean r1 = r5 instanceof Ei.InterfaceC1088v
            if (r1 == 0) goto L50
            r2 = r5
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            goto L51
        L50:
            r2 = 0
        L51:
            if (r2 == 0) goto L5e
            boolean r3 = r4.B0()
            boolean r2 = r2.B0()
            if (r3 != r2) goto L5e
            goto L67
        L5e:
            if (r0 == 0) goto La5
            boolean r2 = r4.B0()
            if (r2 != 0) goto L67
            goto La5
        L67:
            boolean r2 = r7 instanceof Pi.c
            if (r2 == 0) goto La8
            Ei.v r2 = r4.q0()
            if (r2 == 0) goto L72
            goto La8
        L72:
            if (r0 == 0) goto La8
            boolean r7 = Ni.J.d(r7, r0)
            if (r7 == 0) goto L7b
            goto La8
        L7b:
            boolean r7 = r0 instanceof Ei.InterfaceC1088v
            if (r7 == 0) goto La5
            if (r1 == 0) goto La5
            Ei.v r0 = (Ei.InterfaceC1088v) r0
            Ei.v r7 = Ni.C1681g.a(r0)
            if (r7 == 0) goto La5
            r7 = 2
            java.lang.String r4 = Wi.y.a(r4, r7)
            r0 = r5
            Ei.v r0 = (Ei.InterfaceC1088v) r0
            Ei.v r0 = r0.a()
            java.lang.String r1 = "getOriginal(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r7 = Wi.y.a(r0, r7)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r7)
            if (r4 == 0) goto La5
            goto La8
        La5:
            gj.i$b r4 = gj.i.b.INCOMPATIBLE
            return r4
        La8:
            boolean r4 = Ni.t.a.a(r5, r6)
            if (r4 == 0) goto Lb1
            gj.i$b r4 = gj.i.b.INCOMPATIBLE
            return r4
        Lb1:
            gj.i$b r4 = gj.i.b.UNKNOWN
            return r4
    }
}
