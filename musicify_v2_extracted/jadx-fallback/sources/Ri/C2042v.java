package Ri;

/* JADX INFO: renamed from: Ri.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2042v extends Ri.L {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f18432v = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ei.InterfaceC1072e f18433n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ui.g f18434o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f18435p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final p408tj.i<java.util.List<Ei.InterfaceC1071d>> f18436q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final p408tj.i<java.util.Set<p087dj.f>> f18437r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final p408tj.i<java.util.Set<p087dj.f>> f18438s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final p408tj.i<java.util.Map<p087dj.f, Ui.n>> f18439t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final p408tj.h<p087dj.f, Ei.InterfaceC1072e> f18440u;

    public C2042v(Qi.i r2, Ei.InterfaceC1072e r3, Ui.g r4, boolean r5, Ri.C2042v r6) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "ownerDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r2, r6)
            r1.f18433n = r3
            r1.f18434o = r4
            r1.f18435p = r5
            Qi.c r3 = r2.f15907a
            tj.c r3 = r3.f15874a
            Qi.b r4 = new Qi.b
            r4.<init>(r2, r1)
            r3.getClass()
            tj.c$h r5 = new tj.c$h
            r5.<init>(r3, r4)
            r1.f18436q = r5
            Bi.j r4 = new Bi.j
            r5 = 1
            r4.<init>(r1, r5)
            r3.getClass()
            tj.c$h r5 = new tj.c$h
            r5.<init>(r3, r4)
            r1.f18437r = r5
            Ri.o r4 = new Ri.o
            r5 = 0
            r4.<init>(r2, r1, r5)
            r3.getClass()
            tj.c$h r5 = new tj.c$h
            r5.<init>(r3, r4)
            r1.f18438s = r5
            Bi.n r4 = new Bi.n
            r5 = 1
            r4.<init>(r1, r5)
            r3.getClass()
            tj.c$h r5 = new tj.c$h
            r5.<init>(r3, r4)
            r1.f18439t = r5
            Ri.p r4 = new Ri.p
            r4.<init>(r2, r1)
            tj.c$j r2 = r3.f(r4)
            r1.f18440u = r2
            return
    }

    public static Ei.a0 A(Ei.a0 r2, Ei.InterfaceC1088v r3, java.util.AbstractCollection r4) {
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L7
            goto L3a
        L7:
            java.util.Iterator r4 = r4.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r4.next()
            Ei.a0 r0 = (Ei.a0) r0
            boolean r1 = r2.equals(r0)
            if (r1 != 0) goto Lb
            Ei.v r1 = r0.q0()
            if (r1 != 0) goto Lb
            boolean r0 = D(r0, r3)
            if (r0 == 0) goto Lb
            Ei.v$a r2 = r2.F0()
            Ei.v$a r2 = r2.f()
            Ei.v r2 = r2.build()
            kotlin.jvm.internal.l.d(r2)
            Ei.a0 r2 = (Ei.a0) r2
        L3a:
            return r2
    }

    public static Ei.a0 B(Ei.a0 r5) {
            java.util.List r0 = r5.g()
            java.lang.String r1 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.v.m0(r0)
            Ei.n0 r0 = (Ei.n0) r0
            r2 = 0
            if (r0 == 0) goto L7a
            uj.z r3 = r0.getType()
            uj.Y r3 = r3.n0()
            Ei.h r3 = r3.d()
            if (r3 == 0) goto L33
            dj.d r3 = p232kj.d.h(r3)
            boolean r4 = r3.d()
            if (r4 == 0) goto L2b
            goto L2c
        L2b:
            r3 = r2
        L2c:
            if (r3 == 0) goto L33
            dj.c r3 = r3.g()
            goto L34
        L33:
            r3 = r2
        L34:
            dj.c r4 = Bi.s.f1483g
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L3d
            goto L3e
        L3d:
            r0 = r2
        L3e:
            if (r0 != 0) goto L41
            goto L7a
        L41:
            Ei.v$a r2 = r5.F0()
            java.util.List r5 = r5.g()
            kotlin.jvm.internal.l.f(r5, r1)
            java.util.List r5 = p042bi.v.W(r5)
            Ei.v$a r5 = r2.a(r5)
            uj.z r0 = r0.getType()
            java.util.List r0 = r0.y()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            uj.d0 r0 = (p426uj.d0) r0
            uj.z r0 = r0.getType()
            Ei.v$a r5 = r5.n(r0)
            Ei.v r5 = r5.build()
            Ei.a0 r5 = (Ei.a0) r5
            r0 = r5
            Hi.X r0 = (Hi.X) r0
            if (r0 == 0) goto L79
            r1 = 1
            r0.f6343X = r1
        L79:
            return r5
        L7a:
            return r2
    }

    public static boolean D(Ei.InterfaceC1088v r3, Ei.InterfaceC1088v r4) {
            gj.l r0 = p151gj.l.f58877e
            r1 = 1
            gj.l$c r0 = r0.n(r4, r3, r1)
            gj.l$c$a r0 = r0.b()
            java.lang.String r2 = "getResult(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            gj.l$c$a r2 = gj.l.c.a.OVERRIDABLE
            if (r0 != r2) goto L1b
            boolean r3 = Ni.t.a.a(r4, r3)
            if (r3 != 0) goto L1b
            return r1
        L1b:
            r3 = 0
            return r3
    }

    public static boolean E(Ei.a0 r2, Ei.a0 r3) {
            int r0 = Ni.C1678d.l
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            dj.f r0 = r2.getName()
            java.lang.String r0 = r0.e()
            java.lang.String r1 = "removeAt"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L29
            java.lang.String r0 = Wi.y.b(r2)
            Ni.K$a$a r1 = Ni.K.f13499g
            java.lang.String r1 = r1.f13508e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L29
            Ei.v r3 = r3.a()
        L29:
            kotlin.jvm.internal.l.d(r3)
            boolean r2 = D(r3, r2)
            return r2
    }

    public static Ei.a0 F(Ei.U r4, java.lang.String r5, p308oi.l r6) {
            dj.f r5 = p087dj.f.o(r5)
            java.lang.Object r5 = r6.invoke(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Le:
            boolean r6 = r5.hasNext()
            r0 = 0
            if (r6 == 0) goto L3d
            java.lang.Object r6 = r5.next()
            Ei.a0 r6 = (Ei.a0) r6
            java.util.List r1 = r6.g()
            int r1 = r1.size()
            if (r1 == 0) goto L26
            goto L3b
        L26:
            vj.o r1 = vj.d.f77903a
            uj.z r2 = r6.getReturnType()
            if (r2 != 0) goto L30
            r1 = 0
            goto L38
        L30:
            uj.z r3 = r4.getType()
            boolean r1 = r1.d(r2, r3)
        L38:
            if (r1 == 0) goto L3b
            r0 = r6
        L3b:
            if (r0 == 0) goto Le
        L3d:
            return r0
    }

    public static Ei.a0 H(Ei.U r5, p308oi.l r6) {
            dj.f r0 = r5.getName()
            java.lang.String r0 = r0.e()
            java.lang.String r1 = "asString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r0 = Ni.A.b(r0)
            dj.f r0 = p087dj.f.o(r0)
            java.lang.Object r6 = r6.invoke(r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L1f:
            boolean r0 = r6.hasNext()
            r1 = 0
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r6.next()
            Ei.a0 r0 = (Ei.a0) r0
            java.util.List r2 = r0.g()
            int r2 = r2.size()
            r3 = 1
            if (r2 == r3) goto L38
            goto L6a
        L38:
            uj.z r2 = r0.getReturnType()
            if (r2 != 0) goto L3f
            goto L6a
        L3f:
            dj.f r3 = Bi.m.f1460e
            dj.d r3 = Bi.s.a.f1525d
            boolean r2 = Bi.m.E(r2, r3)
            if (r2 != 0) goto L4a
            goto L6a
        L4a:
            vj.o r2 = vj.d.f77903a
            java.util.List r3 = r0.g()
            java.lang.String r4 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            java.lang.Object r3 = p042bi.v.z0(r3)
            Ei.n0 r3 = (Ei.n0) r3
            uj.z r3 = r3.getType()
            uj.z r4 = r5.getType()
            boolean r2 = r2.c(r3, r4)
            if (r2 == 0) goto L6a
            r1 = r0
        L6a:
            if (r1 == 0) goto L1f
        L6c:
            return r1
    }

    public static boolean K(Ei.a0 r4, Ei.InterfaceC1088v r5) {
            r0 = 2
            java.lang.String r1 = Wi.y.a(r4, r0)
            Ei.v r2 = r5.a()
            java.lang.String r3 = "getOriginal(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.String r0 = Wi.y.a(r2, r0)
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L20
            boolean r4 = D(r4, r5)
            if (r4 != 0) goto L20
            r4 = 1
            return r4
        L20:
            r4 = 0
            return r4
    }

    public final boolean C(Ei.U r2, p308oi.l<? super p087dj.f, ? extends java.util.Collection<? extends Ei.a0>> r3) {
            r1 = this;
            boolean r0 = N5.b0.g(r2)
            if (r0 == 0) goto L7
            goto L27
        L7:
            Ei.a0 r1 = r1.G(r2, r3)
            Ei.a0 r3 = H(r2, r3)
            if (r1 != 0) goto L12
            goto L27
        L12:
            boolean r2 = r2.N()
            if (r2 != 0) goto L19
            goto L25
        L19:
            if (r3 == 0) goto L27
            Ei.B r2 = r3.p()
            Ei.B r1 = r1.p()
            if (r2 != r1) goto L27
        L25:
            r1 = 1
            return r1
        L27:
            r1 = 0
            return r1
    }

    public final Ei.a0 G(Ei.U r5, p308oi.l<? super p087dj.f, ? extends java.util.Collection<? extends Ei.a0>> r6) {
            r4 = this;
            Hi.U r0 = r5.getGetter()
            r1 = 0
            if (r0 == 0) goto Le
            Ei.b r0 = Ni.J.b(r0)
            Ei.V r0 = (Ei.V) r0
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L33
            Bi.m.A(r0)
            Ei.b r2 = p232kj.d.k(r0)
            Ni.i r3 = Ni.C1683i.f13518a
            Ei.b r2 = p232kj.d.b(r2, r3)
            if (r2 != 0) goto L21
            goto L33
        L21:
            java.lang.Object r3 = Ni.C1682h.f13514a
            dj.c r2 = p232kj.d.g(r2)
            java.lang.Object r2 = r3.get(r2)
            dj.f r2 = (p087dj.f) r2
            if (r2 == 0) goto L33
            java.lang.String r1 = r2.e()
        L33:
            if (r1 == 0) goto L42
            Ei.e r4 = r4.f18433n
            boolean r4 = Ni.J.d(r4, r0)
            if (r4 != 0) goto L42
            Ei.a0 r4 = F(r5, r1, r6)
            return r4
        L42:
            dj.f r4 = r5.getName()
            java.lang.String r4 = r4.e()
            java.lang.String r0 = "asString(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.String r4 = Ni.A.a(r4)
            Ei.a0 r4 = F(r5, r4, r6)
            return r4
    }

    public final java.util.LinkedHashSet I(p087dj.f r4) {
            r3 = this;
            java.util.Collection r3 = r3.z()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r3.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            nj.l r1 = r1.l()
            Mi.c r2 = Mi.c.WHEN_GET_SUPER_MEMBERS
            java.util.Collection r1 = r1.f(r4, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            p042bi.s.D(r1, r0)
            goto Lf
        L2b:
            return r0
    }

    public final java.util.Set<Ei.U> J(p087dj.f r5) {
            r4 = this;
            java.util.Collection r4 = r4.z()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r4.next()
            uj.z r1 = (p426uj.AbstractC6333z) r1
            nj.l r1 = r1.l()
            Mi.c r2 = Mi.c.WHEN_GET_SUPER_MEMBERS
            java.util.Collection r1 = r1.b(r5, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L36:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L46
            java.lang.Object r3 = r1.next()
            Ei.U r3 = (Ei.U) r3
            r2.add(r3)
            goto L36
        L46:
            p042bi.s.D(r2, r0)
            goto Lf
        L4a:
            java.util.Set r4 = p042bi.v.R0(r0)
            return r4
    }

    public final boolean L(Ei.a0 r11) {
            r10 = this;
            dj.f r0 = r11.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r2 = r0.e()
            java.lang.String r3 = "asString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            dj.c r4 = Ni.A.f13451a
            java.lang.String r4 = "get"
            r5 = 0
            boolean r6 = Gj.w.E(r2, r4, r5)
            r7 = 0
            java.lang.String r8 = "is"
            java.lang.String r9 = "set"
            if (r6 != 0) goto L4e
            boolean r6 = Gj.w.E(r2, r8, r5)
            if (r6 == 0) goto L29
            goto L4e
        L29:
            boolean r2 = Gj.w.E(r2, r9, r5)
            if (r2 == 0) goto L41
            r2 = 4
            dj.f r4 = B3.h.q(r0, r9, r7, r2)
            dj.f r0 = B3.h.q(r0, r9, r8, r2)
            dj.f[] r0 = new p087dj.f[]{r4, r0}
            java.util.List r0 = p042bi.n.P(r0)
            goto L60
        L41:
            java.util.LinkedHashMap r2 = Ni.C1682h.f13515b
            java.lang.Object r0 = r2.get(r0)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L60
            bi.x r0 = p042bi.x.f36258a
            goto L60
        L4e:
            r2 = 12
            dj.f r2 = B3.h.q(r0, r4, r7, r2)
            if (r2 != 0) goto L5c
            r2 = 8
            dj.f r2 = B3.h.q(r0, r8, r7, r2)
        L5c:
            java.util.List r0 = p042bi.o.u(r2)
        L60:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            boolean r2 = r0 instanceof java.util.Collection
            if (r2 == 0) goto L70
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L70
            goto Lc8
        L70:
            java.util.Iterator r0 = r0.iterator()
        L74:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lc8
            java.lang.Object r2 = r0.next()
            dj.f r2 = (p087dj.f) r2
            java.util.Set r2 = r10.J(r2)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r4 = r2 instanceof java.util.Collection
            if (r4 == 0) goto L94
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L94
            goto L74
        L94:
            java.util.Iterator r2 = r2.iterator()
        L98:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L74
            java.lang.Object r4 = r2.next()
            Ei.U r4 = (Ei.U) r4
            Ri.r r6 = new Ri.r
            r6.<init>(r11, r10)
            boolean r6 = r10.C(r4, r6)
            if (r6 == 0) goto L98
            boolean r4 = r4.N()
            if (r4 != 0) goto L1ce
            dj.f r4 = r11.getName()
            java.lang.String r4 = r4.e()
            kotlin.jvm.internal.l.f(r4, r3)
            boolean r4 = Gj.w.E(r4, r9, r5)
            if (r4 != 0) goto L98
            goto L1ce
        Lc8:
            java.util.ArrayList r0 = Ni.K.f13493a
            dj.f r0 = r11.getName()
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.LinkedHashMap r2 = Ni.K.f13503k
            java.lang.Object r0 = r2.get(r0)
            dj.f r0 = (p087dj.f) r0
            if (r0 != 0) goto Ldc
            goto L141
        Ldc:
            java.util.LinkedHashSet r2 = r10.I(r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        Le9:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L105
            java.lang.Object r4 = r2.next()
            r6 = r4
            Ei.a0 r6 = (Ei.a0) r6
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r6, r7)
            Ei.b r6 = Ni.J.b(r6)
            if (r6 == 0) goto Le9
            r3.add(r4)
            goto Le9
        L105:
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L10c
            goto L141
        L10c:
            Ei.v$a r2 = r11.F0()
            r2.o(r0)
            r2.r()
            r2.j()
            Ei.v r0 = r2.build()
            kotlin.jvm.internal.l.d(r0)
            Ei.a0 r0 = (Ei.a0) r0
            boolean r2 = r3.isEmpty()
            if (r2 == 0) goto L129
            goto L141
        L129:
            java.util.Iterator r2 = r3.iterator()
        L12d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L141
            java.lang.Object r3 = r2.next()
            Ei.a0 r3 = (Ei.a0) r3
            boolean r3 = E(r3, r0)
            if (r3 == 0) goto L12d
            goto L1ce
        L141:
            int r0 = Ni.C1681g.l
            dj.f r0 = r11.getName()
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r0 = Ni.C1681g.b(r0)
            if (r0 != 0) goto L151
            goto L199
        L151:
            dj.f r0 = r11.getName()
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.LinkedHashSet r0 = r10.I(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r0 = r0.iterator()
        L165:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L17b
            java.lang.Object r3 = r0.next()
            Ei.a0 r3 = (Ei.a0) r3
            Ei.v r3 = Ni.C1681g.a(r3)
            if (r3 == 0) goto L165
            r2.add(r3)
            goto L165
        L17b:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L182
            goto L199
        L182:
            java.util.Iterator r0 = r2.iterator()
        L186:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L199
            java.lang.Object r2 = r0.next()
            Ei.v r2 = (Ei.InterfaceC1088v) r2
            boolean r2 = K(r11, r2)
            if (r2 == 0) goto L186
            goto L1ce
        L199:
            Ei.a0 r0 = B(r11)
            if (r0 != 0) goto L1a0
            goto L1cf
        L1a0:
            dj.f r11 = r11.getName()
            kotlin.jvm.internal.l.f(r11, r1)
            java.util.LinkedHashSet r10 = r10.I(r11)
            boolean r11 = r10.isEmpty()
            if (r11 == 0) goto L1b2
            goto L1cf
        L1b2:
            java.util.Iterator r10 = r10.iterator()
        L1b6:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L1cf
            java.lang.Object r11 = r10.next()
            Ei.a0 r11 = (Ei.a0) r11
            boolean r1 = r11.isSuspend()
            if (r1 == 0) goto L1b6
            boolean r11 = D(r0, r11)
            if (r11 == 0) goto L1b6
        L1ce:
            return r5
        L1cf:
            r10 = 1
            return r10
    }

    public final void M(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            Qi.i r0 = r1.f18337b
            Qi.c r0 = r0.f15907a
            Ei.e r1 = r1.f18433n
            Mi.b r0 = r0.f15886n
            E1.C1059s.e(r0, r3, r1, r2)
            return
    }

    public final java.util.ArrayList N(p087dj.f r3) {
            r2 = this;
            tj.i<Ri.c> r0 = r2.f18340e
            java.lang.Object r0 = r0.invoke()
            Ri.c r0 = (Ri.InterfaceC2024c) r0
            java.util.Collection r3 = r0.e(r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L1d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r3.next()
            Ui.q r1 = (Ui.q) r1
            Pi.e r1 = r2.t(r1)
            r0.add(r1)
            goto L1d
        L31:
            return r0
    }

    public final java.util.ArrayList O(p087dj.f r4) {
            r3 = this;
            java.util.LinkedHashSet r3 = r3.I(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        Ld:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r3.next()
            r1 = r0
            Ei.a0 r1 = (Ei.a0) r1
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r1, r2)
            Ei.b r2 = Ni.J.b(r1)
            if (r2 == 0) goto L26
            goto Ld
        L26:
            Ei.v r1 = Ni.C1681g.a(r1)
            if (r1 == 0) goto L2d
            goto Ld
        L2d:
            r4.add(r0)
            goto Ld
        L31:
            return r4
    }

    @Override // Ri.L, p288nj.m, p288nj.l
    public final java.util.Collection b(p087dj.f r2, Mi.c r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.M(r2, r3)
            java.util.Collection r1 = super.b(r2, r3)
            return r1
    }

    @Override // Ri.L, p288nj.m, p288nj.l
    public final java.util.Collection<Ei.a0> f(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.M(r2, r3)
            java.util.Collection r1 = super.f(r2, r3)
            return r1
    }

    @Override // p288nj.m, p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.M(r2, r3)
            Ri.v r3 = r1.f18338c
            if (r3 == 0) goto L1e
            tj.h<dj.f, Ei.e> r3 = r3.f18440u
            if (r3 == 0) goto L1e
            java.lang.Object r3 = r3.invoke(r2)
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            if (r3 == 0) goto L1e
            return r3
        L1e:
            tj.h<dj.f, Ei.e> r1 = r1.f18440u
            java.lang.Object r1 = r1.invoke(r2)
            Ei.h r1 = (Ei.InterfaceC1075h) r1
            return r1
    }

    @Override // Ri.L
    public final java.util.Set h(p288nj.d r1, p288nj.k r2) {
            r0 = this;
            java.lang.String r2 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r2)
            tj.i<java.util.Set<dj.f>> r1 = r0.f18437r
            java.lang.Object r1 = r1.invoke()
            java.util.Set r1 = (java.util.Set) r1
            tj.i<java.util.Map<dj.f, Ui.n>> r0 = r0.f18439t
            java.lang.Object r0 = r0.invoke()
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.keySet()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.LinkedHashSet r0 = p042bi.L.u(r1, r0)
            return r0
    }

    @Override // Ri.L
    public final java.util.Set i(p288nj.d r5, p288nj.k r6) {
            r4 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r5, r0)
            Ei.e r0 = r4.f18433n
            uj.Y r1 = r0.i()
            java.util.Collection r1 = r1.b()
            java.lang.String r2 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L1f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L39
            java.lang.Object r3 = r1.next()
            uj.z r3 = (p426uj.AbstractC6333z) r3
            nj.l r3 = r3.l()
            java.util.Set r3 = r3.a()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            p042bi.s.D(r3, r2)
            goto L1f
        L39:
            tj.i<Ri.c> r1 = r4.f18340e
            java.lang.Object r3 = r1.invoke()
            Ri.c r3 = (Ri.InterfaceC2024c) r3
            java.util.Set r3 = r3.a()
            java.util.Collection r3 = (java.util.Collection) r3
            r2.addAll(r3)
            java.lang.Object r1 = r1.invoke()
            Ri.c r1 = (Ri.InterfaceC2024c) r1
            java.util.Set r1 = r1.b()
            java.util.Collection r1 = (java.util.Collection) r1
            r2.addAll(r1)
            java.util.Set r5 = r4.h(r5, r6)
            r2.addAll(r5)
            Qi.i r4 = r4.f18337b
            Qi.c r5 = r4.f15907a
            lj.d r5 = r5.f15895x
            java.util.ArrayList r4 = r5.h(r0, r4)
            r2.addAll(r4)
            return r2
    }

    @Override // Ri.L
    public final void j(p087dj.f r22, java.util.ArrayList r23) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            java.lang.String r3 = "name"
            kotlin.jvm.internal.l.g(r1, r3)
            Ui.g r3 = r0.f18434o
            boolean r3 = r3.l()
            Ei.e r4 = r0.f18433n
            Qi.i r5 = r0.f18337b
            if (r3 == 0) goto L9f
            tj.i<Ri.c> r3 = r0.f18340e
            java.lang.Object r6 = r3.invoke()
            Ri.c r6 = (Ri.InterfaceC2024c) r6
            Ui.v r6 = r6.f(r1)
            if (r6 == 0) goto L9f
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L2c
            goto L47
        L2c:
            java.util.Iterator r6 = r2.iterator()
        L30:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L47
            java.lang.Object r7 = r6.next()
            Ei.a0 r7 = (Ei.a0) r7
            java.util.List r7 = r7.g()
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L30
            goto L9f
        L47:
            java.lang.Object r3 = r3.invoke()
            Ri.c r3 = (Ri.InterfaceC2024c) r3
            Ui.v r3 = r3.f(r1)
            kotlin.jvm.internal.l.d(r3)
            Qi.f r6 = D1.v.i(r5, r3)
            dj.f r7 = r3.getName()
            Qi.c r8 = r5.f15907a
            Ji.k r9 = r8.f15883j
            Ji.k$a r9 = r9.a(r3)
            r10 = 1
            Pi.e r11 = Pi.e.b1(r4, r6, r7, r9, r10)
            uj.l0 r6 = p426uj.l0.COMMON
            r7 = 0
            r9 = 6
            r10 = 0
            Si.a r6 = com.apple.android.music.library3.X0.h(r6, r10, r7, r9)
            Ui.w r3 = r3.getType()
            Si.d r7 = r5.f15910d
            uj.z r17 = r7.d(r3, r6)
            Ei.X r13 = r0.p()
            bi.x r14 = p042bi.x.f36258a
            Ei.B$a r0 = Ei.B.Companion
            r0.getClass()
            Ei.B r18 = Ei.B.OPEN
            Ei.q$h r19 = Ei.C1084q.f3456e
            r20 = 0
            r12 = 0
            r15 = r14
            r16 = r14
            r11.a1(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r11.c1(r10, r10)
            Oi.j$a r0 = r8.f15880g
            r0.getClass()
            r2.add(r11)
        L9f:
            Qi.c r0 = r5.f15907a
            lj.d r0 = r0.f15895x
            r0.e(r4, r1, r2, r5)
            return
    }

    @Override // Ri.L
    public final Ri.InterfaceC2024c k() {
            r2 = this;
            Ri.b r0 = new Ri.b
            Ri.q r1 = Ri.C2038q.f18427a
            Ui.g r2 = r2.f18434o
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Ri.L
    public final void m(java.util.LinkedHashSet r12, p087dj.f r13) {
            r11 = this;
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r13, r2)
            java.util.LinkedHashSet r2 = r11.I(r13)
            java.util.ArrayList r3 = Ni.K.f13493a
            java.util.HashSet r3 = Ni.K.f13502j
            boolean r3 = r3.contains(r13)
            if (r3 != 0) goto L5c
            boolean r3 = Ni.C1681g.b(r13)
            if (r3 != 0) goto L5c
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L20
            goto L37
        L20:
            java.util.Iterator r3 = r2.iterator()
        L24:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L37
            java.lang.Object r4 = r3.next()
            Ei.v r4 = (Ei.InterfaceC1088v) r4
            boolean r4 = r4.isSuspend()
            if (r4 == 0) goto L24
            goto L5c
        L37:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L40:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L57
            java.lang.Object r4 = r2.next()
            r5 = r4
            Ei.a0 r5 = (Ei.a0) r5
            boolean r5 = r11.L(r5)
            if (r5 == 0) goto L40
            r3.add(r4)
            goto L40
        L57:
            r2 = 0
            r11.w(r12, r13, r3, r2)
            return
        L5c:
            Dj.e r8 = new Dj.e
            r8.<init>()
            bi.x r3 = p042bi.x.f36258a
            qj.r$a r5 = p348qj.r.f74475a
            Qi.i r4 = r11.f18337b
            Qi.c r4 = r4.f15907a
            vj.o r4 = r4.f15893u
            gj.l r6 = r4.f77927e
            Ei.e r4 = r11.f18433n
            r1 = r13
            java.util.LinkedHashSet r9 = L0.a.t(r1, r2, r3, r4, r5, r6)
            r10 = r2
            Ri.t r5 = new Ri.t
            r0 = r5
            java.lang.String r5 = "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;"
            r6 = 0
            r1 = 1
            java.lang.Class<Ri.v> r3 = Ri.C2042v.class
            java.lang.String r4 = "searchMethodsByNameWithoutBuiltinMagic"
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r4 = r12
            r2 = r12
            r1 = r13
            r5 = r0
            r3 = r9
            r0 = r11
            r0.x(r1, r2, r3, r4, r5)
            r7 = r3
            Ri.u r0 = new Ri.u
            java.lang.String r5 = "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;"
            r6 = 0
            r1 = 1
            java.lang.Class<Ri.v> r3 = Ri.C2042v.class
            java.lang.String r4 = "searchMethodsInSupertypesWithoutBuiltinMagic"
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r2 = r12
            r1 = r13
            r5 = r0
            r3 = r7
            r4 = r8
            r0 = r11
            r0.x(r1, r2, r3, r4, r5)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r5 = r10.iterator()
        Lae:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Lc5
            java.lang.Object r6 = r5.next()
            r7 = r6
            Ei.a0 r7 = (Ei.a0) r7
            boolean r7 = r11.L(r7)
            if (r7 == 0) goto Lae
            r3.add(r6)
            goto Lae
        Lc5:
            java.util.ArrayList r3 = p042bi.v.u0(r4, r3)
            r4 = 1
            r11.w(r12, r13, r3, r4)
            return
    }

    @Override // Ri.L
    public final void n(p087dj.f r22, java.util.ArrayList r23) {
            r21 = this;
            r0 = r21
            r1 = r22
            r2 = r23
            java.lang.String r3 = "name"
            kotlin.jvm.internal.l.g(r1, r3)
            Ui.g r3 = r0.f18434o
            boolean r3 = r3.j()
            r4 = 0
            Qi.i r5 = r0.f18337b
            if (r3 == 0) goto L82
            tj.i<Ri.c> r3 = r0.f18340e
            java.lang.Object r3 = r3.invoke()
            Ri.c r3 = (Ri.InterfaceC2024c) r3
            java.util.Collection r3 = r3.e(r1)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.lang.Object r3 = p042bi.v.A0(r3)
            Ui.q r3 = (Ui.q) r3
            if (r3 != 0) goto L2d
            goto L82
        L2d:
            Ei.B r8 = Ei.B.FINAL
            Qi.f r7 = D1.v.i(r5, r3)
            Ei.q0 r6 = r3.getVisibility()
            Ei.r r9 = Ni.L.a(r6)
            dj.f r11 = r3.getName()
            Qi.c r6 = r5.f15907a
            Ji.k r6 = r6.f15883j
            Ji.k$a r12 = r6.a(r3)
            Ei.e r6 = r0.f18433n
            r10 = 0
            r13 = 0
            Pi.f r14 = Pi.f.T0(r6, r7, r8, r9, r10, r11, r12, r13)
            Fi.g$a$a r6 = Fi.g.a.f4448a
            Hi.U r6 = p151gj.g.c(r14, r6)
            r14.Q0(r6, r4, r4, r4)
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r5, r7)
            java.lang.Object r7 = r5.f15909c
            Qi.c r8 = r5.f15907a
            Qi.j r9 = new Qi.j
            r10 = 0
            r9.<init>(r5, r14, r3, r10)
            Qi.i r10 = new Qi.i
            r10.<init>(r8, r9, r7)
            uj.z r15 = Ri.L.l(r3, r10)
            bi.x r16 = p042bi.x.f36258a
            Ei.X r17 = r0.p()
            r18 = 0
            r19 = r16
            r14.S0(r15, r16, r17, r18, r19)
            r6.f6460y = r15
            r2.add(r14)
        L82:
            java.util.Set r3 = r21.J(r22)
            boolean r6 = r3.isEmpty()
            if (r6 == 0) goto L8d
            return
        L8d:
            Dj.e r6 = new Dj.e
            r6.<init>()
            Dj.e r7 = new Dj.e
            r7.<init>()
            Hi.a r8 = new Hi.a
            r9 = 2
            r8.<init>(r0, r9)
            r0.y(r3, r2, r6, r8)
            java.util.Set r6 = p042bi.L.s(r3, r6)
            Ri.s r8 = new Ri.s
            r9 = 0
            r8.<init>(r0, r9)
            r0.y(r6, r7, r4, r8)
            java.util.LinkedHashSet r3 = p042bi.L.u(r3, r7)
            Qi.c r4 = r5.f15907a
            vj.o r5 = r4.f15893u
            gj.l r5 = r5.f77927e
            Ei.e r0 = r0.f18433n
            Ji.i r4 = r4.f15879f
            r20 = r3
            r3 = r0
            r0 = r1
            r1 = r20
            java.util.LinkedHashSet r0 = L0.a.t(r0, r1, r2, r3, r4, r5)
            r2.addAll(r0)
            return
    }

    @Override // Ri.L
    public final java.util.Set o(p288nj.d r2) {
            r1 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r2, r0)
            Ui.g r2 = r1.f18434o
            boolean r2 = r2.j()
            if (r2 == 0) goto L12
            java.util.Set r1 = r1.a()
            return r1
        L12:
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            tj.i<Ri.c> r0 = r1.f18340e
            java.lang.Object r0 = r0.invoke()
            Ri.c r0 = (Ri.InterfaceC2024c) r0
            java.util.Set r0 = r0.c()
            java.util.Collection r0 = (java.util.Collection) r0
            r2.<init>(r0)
            Ei.e r1 = r1.f18433n
            uj.Y r1 = r1.i()
            java.util.Collection r1 = r1.b()
            java.lang.String r0 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L3a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L54
            java.lang.Object r0 = r1.next()
            uj.z r0 = (p426uj.AbstractC6333z) r0
            nj.l r0 = r0.l()
            java.util.Set r0 = r0.c()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            p042bi.s.D(r0, r2)
            goto L3a
        L54:
            return r2
    }

    @Override // Ri.L
    public final Ei.X p() {
            r1 = this;
            Ei.e r1 = r1.f18433n
            if (r1 == 0) goto Lb
            int r0 = p151gj.h.f58874a
            Ei.X r1 = r1.H0()
            return r1
        Lb:
            r1 = 0
            p151gj.h.a(r1)
            r1 = 0
            throw r1
    }

    @Override // Ri.L
    public final Ei.InterfaceC1078k q() {
            r0 = this;
            Ei.e r0 = r0.f18433n
            return r0
    }

    @Override // Ri.L
    public final boolean r(Pi.e r2) {
            r1 = this;
            Ui.g r0 = r1.f18434o
            boolean r0 = r0.j()
            if (r0 == 0) goto La
            r1 = 0
            return r1
        La:
            boolean r1 = r1.L(r2)
            return r1
    }

    @Override // Ri.L
    public final Ri.L.a s(Ui.q r2, java.util.ArrayList r3, p426uj.AbstractC6333z r4, java.util.List r5) {
            r1 = this;
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r2, r0)
            Qi.i r2 = r1.f18337b
            Qi.c r2 = r2.f15907a
            Oi.n$a r2 = r2.f15878e
            r2.getClass()
            Ei.e r1 = r1.f18433n
            r2 = 1
            if (r1 == 0) goto L3a
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            if (r1 == 0) goto L1d
            Ri.L$a r2 = new Ri.L$a
            r2.<init>(r4, r5, r3, r1)
            return r2
        L1d:
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r3 = "signatureErrors"
            r4 = 0
            r1[r4] = r3
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature"
            r1[r2] = r3
            java.lang.String r2 = "<init>"
            r3 = 2
            r1[r3] = r2
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r1)
            throw r2
        L3a:
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3 = 0
            switch(r2) {
                case 1: goto L5f;
                case 2: goto L5a;
                case 3: goto L55;
                case 4: goto L50;
                case 5: goto L4b;
                case 6: goto L46;
                default: goto L41;
            }
        L41:
            java.lang.String r2 = "method"
            r1[r3] = r2
            goto L63
        L46:
            java.lang.String r2 = "signatureErrors"
            r1[r3] = r2
            goto L63
        L4b:
            java.lang.String r2 = "descriptor"
            r1[r3] = r2
            goto L63
        L50:
            java.lang.String r2 = "typeParameters"
            r1[r3] = r2
            goto L63
        L55:
            java.lang.String r2 = "valueParameters"
            r1[r3] = r2
            goto L63
        L5a:
            java.lang.String r2 = "returnType"
            r1[r3] = r2
            goto L63
        L5f:
            java.lang.String r2 = "owner"
            r1[r3] = r2
        L63:
            r2 = 1
            java.lang.String r3 = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1"
            r1[r2] = r3
            r2 = 2
            java.lang.String r3 = "resolvePropagatedSignature"
            r1[r2] = r3
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>(r1)
            throw r2
    }

    @Override // Ri.L
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Lazy Java member scope for "
            r0.<init>(r1)
            Ui.g r2 = r2.f18434o
            dj.c r2 = r2.c()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final void v(java.util.ArrayList r13, Pi.b r14, int r15, Ui.q r16, p426uj.AbstractC6333z r17, p426uj.AbstractC6333z r18) {
            r12 = this;
            r0 = r17
            r1 = r18
            Fi.g$a$a r4 = Fi.g.a.f4448a
            dj.f r5 = r16.getName()
            r2 = 0
            if (r0 == 0) goto L37
            r3 = 0
            uj.o0 r6 = p426uj.m0.g(r0, r3)
            boolean r7 = r16.F()
            if (r1 == 0) goto L1c
            uj.o0 r2 = p426uj.m0.g(r1, r3)
        L1c:
            r10 = r2
            Qi.i r12 = r12.f18337b
            Qi.c r12 = r12.f15907a
            Ji.k r12 = r12.f15883j
            r0 = r16
            Ji.k$a r11 = r12.a(r0)
            Hi.e0 r0 = new Hi.e0
            r8 = 0
            r9 = 0
            r2 = 0
            r1 = r14
            r3 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13.add(r0)
            return
        L37:
            r12 = 2
            p426uj.m0.a(r12)
            throw r2
    }

    public final void w(java.util.LinkedHashSet r9, p087dj.f r10, java.util.ArrayList r11, boolean r12) {
            r8 = this;
            Qi.i r0 = r8.f18337b
            Qi.c r0 = r0.f15907a
            vj.o r1 = r0.f15893u
            gj.l r7 = r1.f77927e
            Ei.e r5 = r8.f18433n
            Ji.i r6 = r0.f15879f
            r4 = r9
            r2 = r10
            r3 = r11
            java.util.LinkedHashSet r8 = L0.a.t(r2, r3, r4, r5, r6, r7)
            if (r12 != 0) goto L19
            r4.addAll(r8)
            return
        L19:
            java.util.ArrayList r9 = p042bi.v.u0(r8, r4)
            java.util.ArrayList r10 = new java.util.ArrayList
            r11 = 10
            int r11 = p042bi.p.A(r8, r11)
            r10.<init>(r11)
            java.util.Iterator r8 = r8.iterator()
        L2c:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto L49
            java.lang.Object r11 = r8.next()
            Ei.a0 r11 = (Ei.a0) r11
            Ei.b r12 = Ni.J.c(r11)
            Ei.a0 r12 = (Ei.a0) r12
            if (r12 != 0) goto L41
            goto L45
        L41:
            Ei.a0 r11 = A(r11, r12, r9)
        L45:
            r10.add(r11)
            goto L2c
        L49:
            r4.addAll(r10)
            return
    }

    public final void x(p087dj.f r11, java.util.LinkedHashSet r12, java.util.LinkedHashSet r13, java.util.AbstractSet r14, p308oi.l r15) {
            r10 = this;
            java.util.Iterator r13 = r13.iterator()
        L4:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L134
            java.lang.Object r0 = r13.next()
            Ei.a0 r0 = (Ei.a0) r0
            Ei.b r1 = Ni.J.b(r0)
            Ei.a0 r1 = (Ei.a0) r1
            r2 = 0
            if (r1 != 0) goto L1b
        L19:
            r1 = r2
            goto L5c
        L1b:
            java.lang.String r3 = Ni.J.a(r1)
            kotlin.jvm.internal.l.d(r3)
            dj.f r3 = p087dj.f.o(r3)
            java.lang.Object r3 = r15.invoke(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r3 = r3.iterator()
        L30:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L19
            java.lang.Object r4 = r3.next()
            Ei.a0 r4 = (Ei.a0) r4
            Ei.v$a r4 = r4.F0()
            r4.o(r11)
            r4.r()
            r4.j()
            Ei.v r4 = r4.build()
            kotlin.jvm.internal.l.d(r4)
            Ei.a0 r4 = (Ei.a0) r4
            boolean r5 = E(r1, r4)
            if (r5 == 0) goto L30
            Ei.a0 r1 = A(r4, r1, r12)
        L5c:
            B3.h.e(r14, r1)
            Ei.v r1 = Ni.C1681g.a(r0)
            java.lang.String r3 = "getName(...)"
            if (r1 != 0) goto L6a
        L67:
            r1 = r2
            goto Lf7
        L6a:
            dj.f r4 = r1.getName()
            kotlin.jvm.internal.l.f(r4, r3)
            java.lang.Object r4 = r15.invoke(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L7b:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L8f
            java.lang.Object r5 = r4.next()
            r6 = r5
            Ei.a0 r6 = (Ei.a0) r6
            boolean r6 = K(r6, r1)
            if (r6 == 0) goto L7b
            goto L90
        L8f:
            r5 = r2
        L90:
            Ei.a0 r5 = (Ei.a0) r5
            if (r5 == 0) goto Le6
            Ei.v$a r4 = r5.F0()
            java.util.List r6 = r1.g()
            java.lang.String r7 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r8 = new java.util.ArrayList
            r9 = 10
            int r9 = p042bi.p.A(r6, r9)
            r8.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
        Lb2:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto Lc6
            java.lang.Object r9 = r6.next()
            Ei.n0 r9 = (Ei.n0) r9
            uj.z r9 = r9.getType()
            r8.add(r9)
            goto Lb2
        Lc6:
            java.util.List r5 = r5.g()
            kotlin.jvm.internal.l.f(r5, r7)
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.ArrayList r5 = com.google.android.gms.internal.measurement.C4609h0.d(r8, r5, r1)
            r4.a(r5)
            r4.r()
            r4.j()
            r4.l()
            Ei.v r4 = r4.build()
            Ei.a0 r4 = (Ei.a0) r4
            goto Le7
        Le6:
            r4 = r2
        Le7:
            if (r4 == 0) goto L67
            boolean r5 = r10.L(r4)
            if (r5 == 0) goto Lf0
            goto Lf1
        Lf0:
            r4 = r2
        Lf1:
            if (r4 == 0) goto L67
            Ei.a0 r1 = A(r4, r1, r12)
        Lf7:
            B3.h.e(r14, r1)
            boolean r1 = r0.isSuspend()
            if (r1 != 0) goto L101
            goto L12f
        L101:
            dj.f r1 = r0.getName()
            kotlin.jvm.internal.l.f(r1, r3)
            java.lang.Object r1 = r15.invoke(r1)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L112:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L12f
            java.lang.Object r3 = r1.next()
            Ei.a0 r3 = (Ei.a0) r3
            Ei.a0 r3 = B(r3)
            if (r3 == 0) goto L12b
            boolean r4 = D(r3, r0)
            if (r4 == 0) goto L12b
            goto L12c
        L12b:
            r3 = r2
        L12c:
            if (r3 == 0) goto L112
            r2 = r3
        L12f:
            B3.h.e(r14, r2)
            goto L4
        L134:
            return
    }

    public final void y(java.util.Set r12, java.util.AbstractCollection r13, Dj.e r14, p308oi.l r15) {
            r11 = this;
            java.util.Iterator r12 = r12.iterator()
        L4:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r12.next()
            Ei.U r0 = (Ei.U) r0
            boolean r1 = r11.C(r0, r15)
            r2 = 0
            if (r1 != 0) goto L19
            goto Laa
        L19:
            Ei.a0 r1 = r11.G(r0, r15)
            kotlin.jvm.internal.l.d(r1)
            boolean r3 = r0.N()
            if (r3 == 0) goto L2e
            Ei.a0 r3 = H(r0, r15)
            kotlin.jvm.internal.l.d(r3)
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 == 0) goto L37
            r3.p()
            r1.p()
        L37:
            Pi.d r4 = new Pi.d
            Ei.e r5 = r11.f18433n
            r4.<init>(r5, r1, r3, r0)
            uj.z r5 = r1.getReturnType()
            kotlin.jvm.internal.l.d(r5)
            bi.x r6 = p042bi.x.f36258a
            Ei.X r7 = r11.p()
            r8 = 0
            r9 = r6
            r4.S0(r5, r6, r7, r8, r9)
            Fi.g r5 = r1.getAnnotations()
            Ei.b0 r6 = r1.h()
            r7 = 0
            Hi.U r10 = p151gj.g.i(r4, r5, r7, r6)
            r10.f6430x = r1
            uj.z r1 = r4.getType()
            r10.P0(r1)
            if (r3 == 0) goto La5
            java.util.List r1 = r3.g()
            java.lang.String r5 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r1, r5)
            java.lang.Object r1 = p042bi.v.d0(r1)
            Ei.n0 r1 = (Ei.n0) r1
            if (r1 == 0) goto L91
            Fi.g r5 = r3.getAnnotations()
            Fi.g r6 = r1.getAnnotations()
            Ei.r r8 = r3.getVisibility()
            Ei.b0 r9 = r3.h()
            r7 = 0
            Hi.V r1 = p151gj.g.j(r4, r5, r6, r7, r8, r9)
            r1.f6430x = r3
            goto La6
        L91:
            java.lang.AssertionError r11 = new java.lang.AssertionError
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "No parameter found for "
            r12.<init>(r13)
            r12.append(r3)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        La5:
            r1 = r2
        La6:
            r4.Q0(r10, r1, r2, r2)
            r2 = r4
        Laa:
            if (r2 == 0) goto L4
            r13.add(r2)
            if (r14 == 0) goto Lb4
            r14.add(r0)
        Lb4:
            return
    }

    public final java.util.Collection<p426uj.AbstractC6333z> z() {
            r2 = this;
            boolean r0 = r2.f18435p
            Ei.e r1 = r2.f18433n
            if (r0 == 0) goto L14
            uj.Y r2 = r1.i()
            java.util.Collection r2 = r2.b()
            java.lang.String r0 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L14:
            Qi.i r2 = r2.f18337b
            Qi.c r2 = r2.f15907a
            vj.o r2 = r2.f15893u
            vj.g$a r2 = r2.f77925c
            java.util.Collection r2 = r2.g(r1)
            return r2
    }
}
