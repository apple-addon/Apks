package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class T extends Ri.U {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f18362p = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ui.g f18363n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Ri.C2035n f18364o;

    public T(Qi.i r2, Ui.g r3, Ri.C2035n r4) {
            r1 = this;
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1.<init>(r2, r0)
            r1.f18363n = r3
            r1.f18364o = r4
            return
    }

    public static Ei.U v(Ei.U r2) {
            Ei.b$a r0 = r2.getKind()
            r0.getClass()
            Ei.b$a r1 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            if (r0 == r1) goto Lc
            return r2
        Lc:
            java.util.Collection r2 = r2.k()
            java.lang.String r0 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L26:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L3d
            java.lang.Object r1 = r2.next()
            Ei.U r1 = (Ei.U) r1
            kotlin.jvm.internal.l.d(r1)
            Ei.U r1 = v(r1)
            r0.add(r1)
            goto L26
        L3d:
            java.util.List r2 = p042bi.v.U(r0)
            java.lang.Object r2 = p042bi.v.z0(r2)
            Ei.U r2 = (Ei.U) r2
            return r2
    }

    @Override // p288nj.m, p288nj.o
    public final Ei.InterfaceC1075h g(p087dj.f r1, Mi.a r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            return r0
    }

    @Override // Ri.L
    public final java.util.Set h(p288nj.d r1, p288nj.k r2) {
            r0 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    @Override // Ri.L
    public final java.util.Set i(p288nj.d r3, p288nj.k r4) {
            r2 = this;
            java.lang.String r4 = "kindFilter"
            kotlin.jvm.internal.l.g(r3, r4)
            tj.i<Ri.c> r3 = r2.f18340e
            java.lang.Object r3 = r3.invoke()
            Ri.c r3 = (Ri.InterfaceC2024c) r3
            java.util.Set r3 = r3.a()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Set r3 = p042bi.v.Q0(r3)
            Ri.n r4 = r2.f18364o
            Ri.T r0 = com.google.android.gms.internal.measurement.C4609h0.g(r4)
            if (r0 == 0) goto L24
            java.util.Set r0 = r0.a()
            goto L25
        L24:
            r0 = 0
        L25:
            if (r0 != 0) goto L29
            bi.z r0 = p042bi.z.f36260a
        L29:
            java.util.Collection r0 = (java.util.Collection) r0
            r3.addAll(r0)
            Ui.g r0 = r2.f18363n
            boolean r0 = r0.o()
            if (r0 == 0) goto L47
            dj.f r0 = Bi.s.f1479c
            dj.f r1 = Bi.s.f1477a
            dj.f[] r0 = new p087dj.f[]{r0, r1}
            java.util.List r0 = p042bi.o.t(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            r3.addAll(r0)
        L47:
            Qi.i r2 = r2.f18337b
            Qi.c r0 = r2.f15907a
            lj.d r0 = r0.f15895x
            java.util.ArrayList r2 = r0.a(r4, r2)
            r3.addAll(r2)
            return r3
    }

    @Override // Ri.L
    public final void j(p087dj.f r3, java.util.ArrayList r4) {
            r2 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r3, r0)
            Qi.i r0 = r2.f18337b
            Qi.c r1 = r0.f15907a
            Ri.n r2 = r2.f18364o
            lj.d r1 = r1.f15895x
            r1.f(r2, r3, r4, r0)
            return
    }

    @Override // Ri.L
    public final Ri.InterfaceC2024c k() {
            r2 = this;
            Ri.b r0 = new Ri.b
            Ri.M r1 = Ri.M.f18353a
            Ui.g r2 = r2.f18363n
            r0.<init>(r2, r1)
            return r0
    }

    @Override // Ri.L
    public final void m(java.util.LinkedHashSet r9, p087dj.f r10) {
            r8 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r10, r0)
            Ri.n r0 = r8.f18364o
            Ri.T r1 = com.google.android.gms.internal.measurement.C4609h0.g(r0)
            if (r1 != 0) goto L10
            bi.z r1 = p042bi.z.f36260a
            goto L1c
        L10:
            Mi.c r2 = Mi.c.WHEN_GET_SUPER_MEMBERS
            java.util.Collection r1 = r1.f(r10, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = p042bi.v.R0(r1)
        L1c:
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            Qi.i r1 = r8.f18337b
            Qi.c r1 = r1.f15907a
            vj.o r2 = r1.f15893u
            gj.l r7 = r2.f77927e
            Ri.n r5 = r8.f18364o
            Ji.i r6 = r1.f15879f
            r4 = r9
            r2 = r10
            java.util.LinkedHashSet r9 = L0.a.u(r2, r3, r4, r5, r6, r7)
            r4.addAll(r9)
            Ui.g r8 = r8.f18363n
            boolean r8 = r8.o()
            if (r8 == 0) goto L5b
            dj.f r8 = Bi.s.f1479c
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L4c
            Hi.X r8 = p151gj.g.f(r0)
            r4.add(r8)
            return
        L4c:
            dj.f r8 = Bi.s.f1477a
            boolean r8 = r2.equals(r8)
            if (r8 == 0) goto L5b
            Hi.X r8 = p151gj.g.g(r0)
            r4.add(r8)
        L5b:
            return
    }

    @Override // Ri.U, Ri.L
    public final void n(p087dj.f r12, java.util.ArrayList r13) {
            r11 = this;
            java.lang.String r2 = "name"
            kotlin.jvm.internal.l.g(r12, r2)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            Ri.O r3 = new Ri.O
            r4 = 0
            r3.<init>(r12, r4)
            Ri.n r7 = r11.f18364o
            java.util.List r4 = Bd.c.l(r7)
            java.util.Collection r4 = (java.util.Collection) r4
            Ri.P r5 = Ri.P.f18357a
            Ri.S r6 = new Ri.S
            r6.<init>(r7, r2, r3)
            Dj.a.b(r4, r5, r6)
            boolean r3 = r13.isEmpty()
            Qi.i r8 = r11.f18337b
            if (r3 != 0) goto L3e
            Qi.c r3 = r8.f15907a
            vj.o r4 = r3.f15893u
            gj.l r6 = r4.f77927e
            Ri.n r4 = r11.f18364o
            Ji.i r5 = r3.f15879f
            r1 = r12
            r3 = r13
            java.util.LinkedHashSet r2 = L0.a.u(r1, r2, r3, r4, r5, r6)
            r13.addAll(r2)
            goto La3
        L3e:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Iterator r2 = r2.iterator()
        L47:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L6c
            java.lang.Object r4 = r2.next()
            r5 = r4
            Ei.U r5 = (Ei.U) r5
            Ei.U r5 = v(r5)
            java.lang.Object r6 = r1.get(r5)
            if (r6 != 0) goto L66
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r1.put(r5, r6)
        L66:
            java.util.List r6 = (java.util.List) r6
            r6.add(r4)
            goto L47
        L6c:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r10 = r1.iterator()
        L79:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto La0
            java.lang.Object r1 = r10.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r1 = r1.getValue()
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            Qi.c r1 = r8.f15907a
            vj.o r4 = r1.f15893u
            gj.l r6 = r4.f77927e
            Ri.n r4 = r11.f18364o
            Ji.i r5 = r1.f15879f
            r1 = r12
            r3 = r13
            java.util.LinkedHashSet r2 = L0.a.u(r1, r2, r3, r4, r5, r6)
            p042bi.s.D(r2, r9)
            goto L79
        La0:
            r13.addAll(r9)
        La3:
            Ui.g r0 = r11.f18363n
            boolean r0 = r0.o()
            if (r0 == 0) goto Lba
            dj.f r0 = Bi.s.f1478b
            boolean r0 = r12.equals(r0)
            if (r0 == 0) goto Lba
            Hi.T r0 = p151gj.g.e(r7)
            B3.h.e(r13, r0)
        Lba:
            return
    }

    @Override // Ri.L
    public final java.util.Set o(p288nj.d r6) {
            r5 = this;
            java.lang.String r0 = "kindFilter"
            kotlin.jvm.internal.l.g(r6, r0)
            tj.i<Ri.c> r6 = r5.f18340e
            java.lang.Object r6 = r6.invoke()
            Ri.c r6 = (Ri.InterfaceC2024c) r6
            java.util.Set r6 = r6.c()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Set r6 = p042bi.v.Q0(r6)
            Ri.N r0 = Ri.N.f18354a
            Ri.n r1 = r5.f18364o
            java.util.List r2 = Bd.c.l(r1)
            java.util.Collection r2 = (java.util.Collection) r2
            Ri.P r3 = Ri.P.f18357a
            Ri.S r4 = new Ri.S
            r4.<init>(r1, r6, r0)
            Dj.a.b(r2, r3, r4)
            Ui.g r5 = r5.f18363n
            boolean r5 = r5.o()
            if (r5 == 0) goto L38
            dj.f r5 = Bi.s.f1478b
            r6.add(r5)
        L38:
            return r6
    }

    @Override // Ri.L
    public final Ei.InterfaceC1078k q() {
            r0 = this;
            Ri.n r0 = r0.f18364o
            return r0
    }
}
