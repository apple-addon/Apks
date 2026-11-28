package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class L extends p288nj.m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f18336m = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qi.i f18337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ri.C2042v f18338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i<java.util.Collection<Ei.InterfaceC1078k>> f18339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i<Ri.InterfaceC2024c> f18340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.g<p087dj.f, java.util.Collection<Ei.a0>> f18341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.h<p087dj.f, Ei.U> f18342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p408tj.g<p087dj.f, java.util.Collection<Ei.a0>> f18343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p408tj.i f18344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p408tj.i f18345j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.i f18346k;
    public final p408tj.g<p087dj.f, java.util.List<Ei.U>> l;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p426uj.AbstractC6333z f18347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.List<Ei.n0> f18348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f18349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<java.lang.String> f18350d;

        public a(p426uj.AbstractC6333z r1, java.util.List r2, java.util.ArrayList r3, java.util.List r4) {
                r0 = this;
                r0.<init>()
                r0.f18347a = r1
                r0.f18348b = r2
                r0.f18349c = r3
                r0.f18350d = r4
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L37
            L3:
                boolean r0 = r3 instanceof Ri.L.a
                if (r0 != 0) goto L8
                goto L35
            L8:
                Ri.L$a r3 = (Ri.L.a) r3
                uj.z r0 = r3.f18347a
                uj.z r1 = r2.f18347a
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L15
                goto L35
            L15:
                java.util.List<Ei.n0> r0 = r2.f18348b
                java.util.List<Ei.n0> r1 = r3.f18348b
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L20
                goto L35
            L20:
                java.util.ArrayList r0 = r2.f18349c
                java.util.ArrayList r1 = r3.f18349c
                boolean r0 = r0.equals(r1)
                if (r0 != 0) goto L2b
                goto L35
            L2b:
                java.util.List<java.lang.String> r2 = r2.f18350d
                java.util.List<java.lang.String> r3 = r3.f18350d
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L37
            L35:
                r2 = 0
                return r2
            L37:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                uj.z r0 = r3.f18347a
                int r0 = r0.hashCode()
                int r0 = r0 * 961
                java.util.List<Ei.n0> r1 = r3.f18348b
                r2 = 31
                int r0 = F9.i.d(r0, r2, r1)
                java.util.ArrayList r1 = r3.f18349c
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * r2
                r0 = 0
                int r0 = F9.j.b(r1, r2, r0)
                java.util.List<java.lang.String> r3 = r3.f18350d
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MethodSignatureData(returnType="
                r0.<init>(r1)
                uj.z r1 = r2.f18347a
                r0.append(r1)
                java.lang.String r1 = ", receiverType=null, valueParameters="
                r0.append(r1)
                java.util.List<Ei.n0> r1 = r2.f18348b
                r0.append(r1)
                java.lang.String r1 = ", typeParameters="
                r0.append(r1)
                java.util.ArrayList r1 = r2.f18349c
                r0.append(r1)
                java.lang.String r1 = ", hasStableParameterNames=false, errors="
                r0.append(r1)
                java.util.List<java.lang.String> r2 = r2.f18350d
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<Ei.n0> f18351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f18352b;

        public b(java.util.List<? extends Ei.n0> r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f18351a = r1
                r0.f18352b = r2
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Ri.L> r1 = Ri.L.class
            java.lang.String r2 = "functionNamesLazy"
            java.lang.String r3 = "getFunctionNamesLazy()Ljava/util/Set;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "propertyNamesLazy"
            java.lang.String r5 = "getPropertyNamesLazy()Ljava/util/Set;"
            vi.n r3 = H4.a.c(r1, r3, r5, r4, r2)
            java.lang.String r5 = "classNamesLazy"
            java.lang.String r6 = "getClassNamesLazy()Ljava/util/Set;"
            vi.n r1 = H4.a.c(r1, r5, r6, r4, r2)
            r2 = 3
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r3
            r0 = 2
            r2[r0] = r1
            Ri.L.f18336m = r2
            return
    }

    public L(Qi.i r2, Ri.C2042v r3) {
            r1 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f18337b = r2
            r1.f18338c = r3
            Qi.c r2 = r2.f15907a
            tj.c r2 = r2.f15874a
            Hi.C r3 = new Hi.C
            r0 = 1
            r3.<init>(r1, r0)
            r2.getClass()
            tj.d r0 = new tj.d
            r0.<init>(r2, r3)
            r1.f18339d = r0
            Hi.G r3 = new Hi.G
            r0 = 2
            r3.<init>(r1, r0)
            r2.getClass()
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f18340e = r0
            Ri.F r3 = new Ri.F
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$k r3 = r2.e(r3)
            r1.f18341f = r3
            Hi.L r3 = new Hi.L
            r0 = 1
            r3.<init>(r1, r0)
            tj.c$j r3 = r2.f(r3)
            r1.f18342g = r3
            Ri.G r3 = new Ri.G
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$k r3 = r2.e(r3)
            r1.f18343h = r3
            Ri.H r3 = new Ri.H
            r3.<init>(r1)
            r2.getClass()
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f18344i = r0
            Ri.I r3 = new Ri.I
            r3.<init>(r1)
            r2.getClass()
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f18345j = r0
            Hi.d0 r3 = new Hi.d0
            r0 = 1
            r3.<init>(r1, r0)
            r2.getClass()
            tj.c$h r0 = new tj.c$h
            r0.<init>(r2, r3)
            r1.f18346k = r0
            Ri.J r3 = new Ri.J
            r0 = 0
            r3.<init>(r1, r0)
            tj.c$k r2 = r2.e(r3)
            r1.l = r2
            return
    }

    public static p426uj.AbstractC6333z l(Ui.q r4, Qi.i r5) {
            java.lang.String r0 = "method"
            kotlin.jvm.internal.l.g(r4, r0)
            Ki.t r0 = r4.i()
            java.lang.Class<?> r0 = r0.f11260a
            boolean r0 = r0.isAnnotation()
            uj.l0 r1 = p426uj.l0.COMMON
            r2 = 6
            r3 = 0
            Si.a r0 = com.apple.android.music.library3.X0.h(r1, r0, r3, r2)
            Ki.G r4 = r4.y()
            Si.d r5 = r5.f15910d
            uj.z r4 = r5.d(r4, r0)
            return r4
    }

    public static Ri.L.b u(Qi.i r19, Hi.D r20, java.util.List r21) {
            r0 = r19
            r1 = r21
            java.lang.String r2 = "jValueParameters"
            kotlin.jvm.internal.l.g(r1, r2)
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            bi.B r2 = p042bi.v.T0(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r2, r4)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
            r4 = 0
            r5 = r4
        L21:
            r6 = r2
            bi.C r6 = (p042bi.C) r6
            java.util.Iterator<T> r7 = r6.f36212a
            boolean r7 = r7.hasNext()
            if (r7 == 0) goto Lfc
            java.lang.Object r6 = r6.next()
            bi.A r6 = (p042bi.A) r6
            int r10 = r6.f36208a
            T r6 = r6.f36209b
            Ui.z r6 = (Ui.z) r6
            Qi.f r11 = D1.v.i(r0, r6)
            uj.l0 r7 = p426uj.l0.COMMON
            r8 = 7
            r9 = 0
            Si.a r7 = com.apple.android.music.library3.X0.h(r7, r4, r9, r8)
            boolean r8 = r6.d()
            Qi.c r12 = r0.f15907a
            r13 = 1
            Si.d r14 = r0.f15910d
            Hi.N r15 = r12.f15887o
            if (r8 == 0) goto L82
            Ui.w r8 = r6.getType()
            boolean r4 = r8 instanceof Ui.f
            if (r4 == 0) goto L5c
            r9 = r8
            Ui.f r9 = (Ui.f) r9
        L5c:
            if (r9 == 0) goto L6e
            uj.o0 r4 = r14.c(r9, r7, r13)
            Bi.m r7 = r15.f6405d
            uj.z r7 = r7.f(r4)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r4, r7)
            goto L8f
        L6e:
            java.lang.AssertionError r0 = new java.lang.AssertionError
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Vararg parameter should be an array: "
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L82:
            Ui.w r4 = r6.getType()
            uj.z r4 = r14.d(r4, r7)
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r4, r9)
        L8f:
            java.lang.Object r4 = r8.component1()
            uj.z r4 = (p426uj.AbstractC6333z) r4
            java.lang.Object r7 = r8.component2()
            r17 = r7
            uj.z r17 = (p426uj.AbstractC6333z) r17
            dj.f r7 = r20.getName()
            java.lang.String r7 = r7.e()
            java.lang.String r8 = "equals"
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 == 0) goto Lc6
            int r7 = r1.size()
            if (r7 != r13) goto Lc6
            Bi.m r7 = r15.f6405d
            uj.H r7 = r7.p()
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto Lc6
            java.lang.String r7 = "other"
            dj.f r7 = p087dj.f.o(r7)
            goto Le1
        Lc6:
            dj.f r7 = r6.getName()
            if (r7 != 0) goto Lcd
            r5 = r13
        Lcd:
            if (r7 != 0) goto Le1
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "p"
            r7.<init>(r8)
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            dj.f r7 = p087dj.f.o(r7)
        Le1:
            Hi.e0 r8 = new Hi.e0
            Ji.k r9 = r12.f15883j
            Ji.k$a r18 = r9.a(r6)
            r15 = 0
            r16 = 0
            r9 = 0
            r14 = 0
            r13 = r4
            r12 = r7
            r7 = r8
            r8 = r20
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r3.add(r7)
            r4 = 0
            goto L21
        Lfc:
            java.util.List r0 = p042bi.v.M0(r3)
            Ri.L$b r1 = new Ri.L$b
            r1.<init>(r0, r5)
            return r1
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> a() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.L.f18336m
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f18344i
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.Set r2 = (java.util.Set) r2
            return r2
    }

    @Override // p288nj.m, p288nj.l
    public java.util.Collection b(p087dj.f r2, Mi.c r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Set r3 = r1.c()
            boolean r3 = r3.contains(r2)
            if (r3 != 0) goto L17
            bi.x r1 = p042bi.x.f36258a
            return r1
        L17:
            tj.g<dj.f, java.util.List<Ei.U>> r1 = r1.l
            tj.c$k r1 = (tj.c.k) r1
            java.lang.Object r1 = r1.invoke(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> c() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.L.f18336m
            r1 = 1
            r0 = r0[r1]
            tj.i r2 = r2.f18345j
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.Set r2 = (java.util.Set) r2
            return r2
    }

    @Override // p288nj.m, p288nj.o
    public java.util.Collection<Ei.InterfaceC1078k> d(p288nj.d r1, p308oi.l<? super p087dj.f, java.lang.Boolean> r2) {
            r0 = this;
            java.lang.String r2 = "kindFilter"
            kotlin.jvm.internal.l.g(r1, r2)
            tj.i<java.util.Collection<Ei.k>> r0 = r0.f18339d
            java.lang.Object r0 = r0.invoke()
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // p288nj.m, p288nj.l
    public final java.util.Set<p087dj.f> e() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Ri.L.f18336m
            r1 = 2
            r0 = r0[r1]
            tj.i r2 = r2.f18346k
            java.lang.Object r2 = D1.v.f(r2, r0)
            java.util.Set r2 = (java.util.Set) r2
            return r2
    }

    @Override // p288nj.m, p288nj.l
    public java.util.Collection<Ei.a0> f(p087dj.f r2, Mi.a r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "location"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Set r3 = r1.a()
            boolean r3 = r3.contains(r2)
            if (r3 != 0) goto L17
            bi.x r1 = p042bi.x.f36258a
            return r1
        L17:
            tj.g<dj.f, java.util.Collection<Ei.a0>> r1 = r1.f18343h
            tj.c$k r1 = (tj.c.k) r1
            java.lang.Object r1 = r1.invoke(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    public abstract java.util.Set h(p288nj.d r1, p288nj.k r2);

    public abstract java.util.Set i(p288nj.d r1, p288nj.k r2);

    public void j(p087dj.f r1, java.util.ArrayList r2) {
            r0 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    public abstract Ri.InterfaceC2024c k();

    public abstract void m(java.util.LinkedHashSet r1, p087dj.f r2);

    public abstract void n(p087dj.f r1, java.util.ArrayList r2);

    public abstract java.util.Set o(p288nj.d r1);

    public abstract Ei.X p();

    public abstract Ei.InterfaceC1078k q();

    public boolean r(Pi.e r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    public abstract Ri.L.a s(Ui.q r1, java.util.ArrayList r2, p426uj.AbstractC6333z r3, java.util.List r4);

    public final Pi.e t(Ui.q r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            java.lang.String r2 = "method"
            kotlin.jvm.internal.l.g(r1, r2)
            Qi.i r2 = r0.f18337b
            Qi.f r3 = D1.v.i(r2, r1)
            Ei.k r4 = r0.q()
            dj.f r5 = r1.getName()
            Qi.c r6 = r2.f15907a
            Ji.k r6 = r6.f15883j
            Ji.k$a r6 = r6.a(r1)
            tj.i<Ri.c> r7 = r0.f18340e
            java.lang.Object r7 = r7.invoke()
            Ri.c r7 = (Ri.InterfaceC2024c) r7
            dj.f r8 = r1.getName()
            Ui.v r7 = r7.f(r8)
            r8 = 0
            if (r7 == 0) goto L40
            java.util.List r7 = r1.g()
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L40
            r7 = 1
            goto L41
        L40:
            r7 = r8
        L41:
            Pi.e r9 = Pi.e.b1(r4, r3, r5, r6, r7)
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            java.lang.Object r3 = r2.f15909c
            Qi.c r4 = r2.f15907a
            Qi.j r5 = new Qi.j
            r5.<init>(r2, r9, r1, r8)
            Qi.i r2 = new Qi.i
            r2.<init>(r4, r5, r3)
            java.util.ArrayList r3 = r1.getTypeParameters()
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = p042bi.p.A(r3, r5)
            r4.<init>(r5)
            java.util.Iterator r3 = r3.iterator()
        L6b:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L84
            java.lang.Object r5 = r3.next()
            Ui.x r5 = (Ui.x) r5
            Qi.k r6 = r2.f15908b
            Ei.g0 r5 = r6.a(r5)
            kotlin.jvm.internal.l.d(r5)
            r4.add(r5)
            goto L6b
        L84:
            java.util.List r3 = r1.g()
            Ri.L$b r3 = u(r2, r9, r3)
            uj.z r5 = l(r1, r2)
            java.util.List<Ei.n0> r6 = r3.f18351a
            Ri.L$a r4 = r0.s(r1, r4, r5, r6)
            Ei.X r11 = r0.p()
            bi.x r12 = p042bi.x.f36258a
            Ei.B$a r0 = Ei.B.Companion
            boolean r5 = r1.isAbstract()
            boolean r6 = r1.isFinal()
            r0.getClass()
            if (r5 == 0) goto Lb0
            Ei.B r0 = Ei.B.ABSTRACT
        Lad:
            r16 = r0
            goto Lb8
        Lb0:
            if (r6 != 0) goto Lb5
            Ei.B r0 = Ei.B.OPEN
            goto Lad
        Lb5:
            Ei.B r0 = Ei.B.FINAL
            goto Lad
        Lb8:
            Ei.q0 r0 = r1.getVisibility()
            Ei.r r17 = Ni.L.a(r0)
            bi.y r18 = p042bi.y.f36259a
            java.util.ArrayList r13 = r4.f18349c
            java.util.List<Ei.n0> r14 = r4.f18348b
            uj.z r15 = r4.f18347a
            r10 = 0
            r9.a1(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r0 = r3.f18352b
            r9.c1(r8, r0)
            java.util.List<java.lang.String> r0 = r4.f18350d
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ldc
            return r9
        Ldc:
            Qi.c r0 = r2.f15907a
            Oi.n$a r0 = r0.f15878e
            r0.getClass()
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Should not be called"
            r0.<init>(r1)
            throw r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Lazy scope for "
            r0.<init>(r1)
            Ei.k r2 = r2.q()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
