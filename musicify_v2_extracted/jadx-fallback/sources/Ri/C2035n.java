package Ri;

/* JADX INFO: renamed from: Ri.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2035n extends Hi.AbstractC1217p implements Pi.c {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f18404Y = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Ei.q0 f18405H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final boolean f18406L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final Ri.C2035n.a f18407M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final Ri.C2042v f18408Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final Ei.Z<Ri.C2042v> f18409T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final p288nj.h f18410U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final Ri.T f18411V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Qi.f f18412W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p408tj.i<java.util.List<Ei.g0>> f18413X;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Qi.i f18414g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ui.g f18415h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Ei.InterfaceC1072e f18416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Qi.i f18417k;
    public final p020ai.t l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ei.EnumC1073f f18418x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Ei.B f18419y;

    /* JADX INFO: renamed from: Ri.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends p426uj.AbstractC6310b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p408tj.i<java.util.List<Ei.g0>> f18420c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ri.C2035n f18421d;

        public a(Ri.C2035n r4) {
                r3 = this;
                r3.f18421d = r4
                Qi.i r0 = r4.f18417k
                Qi.c r0 = r0.f15907a
                tj.c r0 = r0.f15874a
                r3.<init>(r0)
                Qi.i r0 = r4.f18417k
                Qi.c r0 = r0.f15907a
                tj.c r0 = r0.f15874a
                Ri.m r1 = new Ri.m
                r2 = 0
                r1.<init>(r4, r2)
                r0.getClass()
                tj.c$h r4 = new tj.c$h
                r4.<init>(r0, r1)
                r3.f18420c = r4
                return
        }

        @Override // p426uj.AbstractC6310b, p426uj.Y
        public final Ei.InterfaceC1075h d() {
                r0 = this;
                Ri.n r0 = r0.f18421d
                return r0
        }

        @Override // p426uj.Y
        public final boolean e() {
                r0 = this;
                r0 = 1
                return r0
        }

        @Override // p426uj.AbstractC6314f
        public final java.util.Collection<p426uj.AbstractC6333z> g() {
                r19 = this;
                r0 = 1
                r1 = r19
                Ri.n r1 = r1.f18421d
                Ui.g r2 = r1.f18415h
                java.util.Collection r2 = r2.b()
                java.util.ArrayList r3 = new java.util.ArrayList
                int r4 = r2.size()
                r3.<init>(r4)
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 0
                r4.<init>(r5)
                dj.c r6 = Ni.B.f13465n
                java.lang.String r7 = "PURELY_IMPLEMENTS_ANNOTATION"
                kotlin.jvm.internal.l.f(r6, r7)
                Qi.f r7 = r1.f18412W
                Fi.b r6 = r7.x(r6)
                r7 = 0
                if (r6 != 0) goto L2d
            L2a:
                r8 = r7
                goto L91
            L2d:
                java.util.Map r6 = r6.a()
                java.util.Collection r6 = r6.values()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.lang.Object r6 = p042bi.v.A0(r6)
                boolean r8 = r6 instanceof p190ij.x
                if (r8 == 0) goto L42
                ij.x r6 = (p190ij.x) r6
                goto L43
            L42:
                r6 = r7
            L43:
                if (r6 == 0) goto L2a
                T r6 = r6.f59905a
                java.lang.String r6 = (java.lang.String) r6
                if (r6 != 0) goto L4c
                goto L2a
            L4c:
                dj.k r8 = p087dj.k.BEGINNING
                r9 = r5
            L4f:
                int r10 = r6.length()
                if (r9 >= r10) goto L88
                char r10 = r6.charAt(r9)
                int[] r11 = dj.e.a.f56904a
                int r12 = r8.ordinal()
                r11 = r11[r12]
                if (r11 == r0) goto L7d
                r12 = 2
                if (r11 == r12) goto L7d
                r12 = 3
                if (r11 != r12) goto L77
                r11 = 46
                if (r10 != r11) goto L70
                dj.k r8 = p087dj.k.AFTER_DOT
                goto L86
            L70:
                boolean r10 = java.lang.Character.isJavaIdentifierPart(r10)
                if (r10 != 0) goto L86
                goto L2a
            L77:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
            L7d:
                boolean r8 = java.lang.Character.isJavaIdentifierStart(r10)
                if (r8 != 0) goto L84
                goto L2a
            L84:
                dj.k r8 = p087dj.k.MIDDLE
            L86:
                int r9 = r9 + r0
                goto L4f
            L88:
                dj.k r9 = p087dj.k.AFTER_DOT
                if (r8 == r9) goto L2a
                dj.c r8 = new dj.c
                r8.<init>(r6)
            L91:
                if (r8 == 0) goto La4
                dj.d r6 = r8.f56897a
                boolean r6 = r6.c()
                if (r6 != 0) goto La4
                dj.f r6 = Bi.s.f1487k
                boolean r6 = r8.c(r6)
                if (r6 == 0) goto La4
                goto La5
            La4:
                r8 = r7
            La5:
                Qi.i r12 = r1.f18417k
                r6 = 10
                if (r8 != 0) goto Lbe
                java.util.LinkedHashMap r9 = Ni.n.f13522a
                dj.c r9 = p232kj.d.g(r1)
                java.util.Map<dj.c, dj.c> r10 = Ni.n.f13523b
                java.lang.Object r9 = r10.get(r9)
                dj.c r9 = (p087dj.c) r9
                if (r9 != 0) goto Lbf
            Lbb:
                r0 = r7
                goto L183
            Lbe:
                r9 = r8
            Lbf:
                Qi.c r10 = r12.f15907a
                Mi.c r11 = Mi.c.FROM_JAVA_LOADER
                int r13 = p232kj.d.f62951a
                java.lang.String r13 = "<this>"
                Hi.N r10 = r10.f15887o
                kotlin.jvm.internal.l.g(r10, r13)
                java.lang.String r13 = "location"
                kotlin.jvm.internal.l.g(r11, r13)
                dj.d r13 = r9.f56897a
                r13.c()
                dj.c r9 = r9.b()
                Ei.P r9 = r10.o0(r9)
                nj.l r9 = r9.l()
                dj.f r10 = r13.f()
                nj.a r9 = (p288nj.a) r9
                Ei.h r9 = r9.g(r10, r11)
                boolean r10 = r9 instanceof Ei.InterfaceC1072e
                if (r10 == 0) goto Lf3
                Ei.e r9 = (Ei.InterfaceC1072e) r9
                goto Lf4
            Lf3:
                r9 = r7
            Lf4:
                if (r9 != 0) goto Lf7
                goto Lbb
            Lf7:
                uj.Y r10 = r9.i()
                java.util.List r10 = r10.getParameters()
                int r10 = r10.size()
                Ri.n$a r11 = r1.f18407M
                java.util.List r11 = r11.getParameters()
                java.lang.String r13 = "getParameters(...)"
                kotlin.jvm.internal.l.f(r11, r13)
                int r13 = r11.size()
                if (r13 != r10) goto L13e
                java.lang.Iterable r11 = (java.lang.Iterable) r11
                java.util.ArrayList r0 = new java.util.ArrayList
                int r8 = p042bi.p.A(r11, r6)
                r0.<init>(r8)
                java.util.Iterator r8 = r11.iterator()
            L123:
                boolean r10 = r8.hasNext()
                if (r10 == 0) goto L178
                java.lang.Object r10 = r8.next()
                Ei.g0 r10 = (Ei.g0) r10
                uj.f0 r11 = new uj.f0
                uj.p0 r13 = p426uj.p0.INVARIANT
                uj.H r10 = r10.m()
                r11.<init>(r10, r13)
                r0.add(r11)
                goto L123
            L13e:
                if (r13 != r0) goto Lbb
                if (r10 <= r0) goto Lbb
                if (r8 != 0) goto Lbb
                uj.f0 r8 = new uj.f0
                uj.p0 r13 = p426uj.p0.INVARIANT
                java.lang.Object r11 = p042bi.v.z0(r11)
                Ei.g0 r11 = (Ei.g0) r11
                uj.H r11 = r11.m()
                r8.<init>(r11, r13)
                ui.f r11 = new ui.f
                r11.<init>(r0, r10, r0)
                java.util.ArrayList r0 = new java.util.ArrayList
                int r10 = p042bi.p.A(r11, r6)
                r0.<init>(r10)
                java.util.Iterator r10 = r11.iterator()
            L167:
                r11 = r10
                ui.e r11 = (p425ui.e) r11
                boolean r11 = r11.f76981c
                if (r11 == 0) goto L178
                r11 = r10
                bi.D r11 = (p042bi.D) r11
                r11.a()
                r0.add(r8)
                goto L167
            L178:
                uj.W$a r8 = p426uj.W.f77019b
                r8.getClass()
                uj.W r8 = p426uj.W.f77020c
                uj.H r0 = p426uj.C.b(r8, r9, r0)
            L183:
                java.util.Iterator r2 = r2.iterator()
            L187:
                boolean r8 = r2.hasNext()
                if (r8 == 0) goto L1f3
                java.lang.Object r8 = r2.next()
                Ui.j r8 = (Ui.j) r8
                Si.d r9 = r12.f15910d
                uj.l0 r10 = p426uj.l0.SUPERTYPE
                r11 = 7
                Si.a r10 = com.apple.android.music.library3.X0.h(r10, r5, r7, r11)
                uj.z r15 = r9.d(r8, r10)
                Qi.c r9 = r12.f15907a
                Vi.Y r9 = r9.f15890r
                r9.getClass()
                Vi.a0 r14 = new Vi.a0
                Ni.b r13 = Ni.EnumC1676b.TYPE_USE
                r11 = 0
                r10 = r9
                r9 = r14
                r14 = 1
                r16 = r10
                r10 = 0
                r9.<init>(r10, r11, r12, r13, r14)
                r10 = r16
                bi.x r16 = p042bi.x.f36258a
                r18 = 0
                r17 = 0
                r14 = r9
                r13 = r10
                uj.z r9 = r13.b(r14, r15, r16, r17, r18)
                if (r9 != 0) goto L1c6
                goto L1c7
            L1c6:
                r15 = r9
            L1c7:
                uj.Y r9 = r15.n0()
                Ei.h r9 = r9.d()
                boolean r9 = r9 instanceof Ei.H.b
                if (r9 == 0) goto L1d6
                r4.add(r8)
            L1d6:
                uj.Y r8 = r15.n0()
                if (r0 == 0) goto L1e1
                uj.Y r9 = r0.n0()
                goto L1e2
            L1e1:
                r9 = r7
            L1e2:
                boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
                if (r8 == 0) goto L1e9
                goto L187
            L1e9:
                boolean r8 = Bi.m.y(r15)
                if (r8 != 0) goto L187
                r3.add(r15)
                goto L187
            L1f3:
                Ei.e r2 = r1.f18416j
                if (r2 == 0) goto L20a
                uj.Z r5 = Di.z.a(r2, r1)
                uj.k0 r5 = p426uj.k0.e(r5)
                uj.H r2 = r2.m()
                uj.p0 r8 = p426uj.p0.INVARIANT
                uj.z r2 = r5.j(r2, r8)
                goto L20b
            L20a:
                r2 = r7
            L20b:
                B3.h.e(r3, r2)
                B3.h.e(r3, r0)
                boolean r0 = r4.isEmpty()
                if (r0 != 0) goto L247
                Qi.c r0 = r12.f15907a
                java.util.ArrayList r2 = new java.util.ArrayList
                int r3 = p042bi.p.A(r4, r6)
                r2.<init>(r3)
                java.util.Iterator r3 = r4.iterator()
            L226:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L241
                java.lang.Object r4 = r3.next()
                Ui.w r4 = (Ui.w) r4
                java.lang.String r5 = "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType"
                kotlin.jvm.internal.l.e(r4, r5)
                Ui.j r4 = (Ui.j) r4
                java.lang.String r4 = r4.z()
                r2.add(r4)
                goto L226
            L241:
                Ji.i r0 = r0.f15879f
                r0.b(r1, r2)
                throw r7
            L247:
                boolean r0 = r3.isEmpty()
                if (r0 != 0) goto L254
                java.util.List r0 = p042bi.v.M0(r3)
            L251:
                java.util.Collection r0 = (java.util.Collection) r0
                return r0
            L254:
                Qi.c r0 = r12.f15907a
                Hi.N r0 = r0.f15887o
                Bi.m r0 = r0.f6405d
                uj.H r0 = r0.e()
                java.util.List r0 = Bd.c.l(r0)
                goto L251
        }

        @Override // p426uj.Y
        public final java.util.List<Ei.g0> getParameters() {
                r0 = this;
                tj.i<java.util.List<Ei.g0>> r0 = r0.f18420c
                java.lang.Object r0 = r0.invoke()
                java.util.List r0 = (java.util.List) r0
                return r0
        }

        @Override // p426uj.AbstractC6314f
        public final Ei.e0 k() {
                r0 = this;
                Ri.n r0 = r0.f18421d
                Qi.i r0 = r0.f18417k
                Qi.c r0 = r0.f15907a
                Ei.e0$a r0 = r0.f15885m
                return r0
        }

        @Override // p426uj.AbstractC6310b
        public final Ei.InterfaceC1072e p() {
                r0 = this;
                Ri.n r0 = r0.f18421d
                return r0
        }

        public final java.lang.String toString() {
                r1 = this;
                Ri.n r1 = r1.f18421d
                dj.f r1 = r1.getName()
                java.lang.String r1 = r1.e()
                java.lang.String r0 = "asString(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }
    }

    /* JADX INFO: renamed from: Ri.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements java.util.Comparator {
        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                Ei.e r1 = (Ei.InterfaceC1072e) r1
                dj.c r0 = p232kj.d.g(r1)
                dj.d r0 = r0.f56897a
                java.lang.String r0 = r0.f56900a
                Ei.e r2 = (Ei.InterfaceC1072e) r2
                dj.c r1 = p232kj.d.g(r2)
                dj.d r1 = r1.f56897a
                java.lang.String r1 = r1.f56900a
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    static {
            java.lang.String r5 = "notifyAll"
            java.lang.String r6 = "toString"
            java.lang.String r0 = "equals"
            java.lang.String r1 = "hashCode"
            java.lang.String r2 = "getClass"
            java.lang.String r3 = "wait"
            java.lang.String r4 = "notify"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6}
            java.util.Set r0 = p042bi.n.q0(r0)
            Ri.C2035n.f18404Y = r0
            return
    }

    public C2035n(Qi.i r7, Ei.InterfaceC1078k r8, Ui.g r9, Ei.InterfaceC1072e r10) {
            r6 = this;
            java.lang.String r0 = "outerContext"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "containingDeclaration"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r9, r0)
            Qi.c r0 = r7.f15907a
            tj.c r1 = r0.f15874a
            dj.f r2 = r9.getName()
            Ji.k r0 = r0.f15883j
            Ji.k$a r0 = r0.a(r9)
            r6.<init>(r1, r8, r2, r0)
            r6.f18414g = r7
            r6.f18415h = r9
            r6.f18416j = r10
            r8 = 4
            Qi.i r1 = D1.c.e(r7, r6, r9, r8)
            r6.f18417k = r1
            Qi.c r7 = r1.f15907a
            Oi.j$a r8 = r7.f15880g
            r8.getClass()
            Ri.j r8 = new Ri.j
            r0 = 0
            r8.<init>(r6, r0)
            ai.t r8 = p020ai.l.b(r8)
            r6.l = r8
            boolean r8 = r9.j()
            if (r8 == 0) goto L49
            Ei.f r8 = Ei.EnumC1073f.ANNOTATION_CLASS
            goto L5d
        L49:
            boolean r8 = r9.D()
            if (r8 == 0) goto L52
            Ei.f r8 = Ei.EnumC1073f.INTERFACE
            goto L5d
        L52:
            boolean r8 = r9.o()
            if (r8 == 0) goto L5b
            Ei.f r8 = Ei.EnumC1073f.ENUM_CLASS
            goto L5d
        L5b:
            Ei.f r8 = Ei.EnumC1073f.CLASS
        L5d:
            r6.f18418x = r8
            boolean r8 = r9.j()
            r0 = 0
            r2 = 1
            if (r8 != 0) goto La3
            boolean r8 = r9.o()
            if (r8 == 0) goto L6e
            goto La3
        L6e:
            Ei.B$a r8 = Ei.B.Companion
            boolean r3 = r9.r()
            boolean r4 = r9.r()
            if (r4 != 0) goto L89
            boolean r4 = r9.isAbstract()
            if (r4 != 0) goto L89
            boolean r4 = r9.D()
            if (r4 == 0) goto L87
            goto L89
        L87:
            r4 = r0
            goto L8a
        L89:
            r4 = r2
        L8a:
            boolean r5 = r9.isFinal()
            r8.getClass()
            if (r3 == 0) goto L96
            Ei.B r8 = Ei.B.SEALED
            goto La5
        L96:
            if (r4 == 0) goto L9b
            Ei.B r8 = Ei.B.ABSTRACT
            goto La5
        L9b:
            if (r5 != 0) goto La0
            Ei.B r8 = Ei.B.OPEN
            goto La5
        La0:
            Ei.B r8 = Ei.B.FINAL
            goto La5
        La3:
            Ei.B r8 = Ei.B.FINAL
        La5:
            r6.f18419y = r8
            Ei.q0 r8 = r9.getVisibility()
            r6.f18405H = r8
            Ki.t r8 = r9.k()
            if (r8 == 0) goto Lbb
            boolean r8 = r9.G()
            if (r8 != 0) goto Lbb
            r8 = r2
            goto Lbc
        Lbb:
            r8 = r0
        Lbc:
            r6.f18406L = r8
            Ri.n$a r8 = new Ri.n$a
            r8.<init>(r6)
            r6.f18407M = r8
            r8 = r0
            Ri.v r0 = new Ri.v
            if (r10 == 0) goto Lcc
            r4 = r2
            goto Lcd
        Lcc:
            r4 = r8
        Lcd:
            r5 = 0
            r2 = r6
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r2.f18408Q = r0
            Ei.Z$a r6 = Ei.Z.f3425e
            tj.c r8 = r7.f15874a
            vj.o r7 = r7.f15893u
            vj.g$a r7 = r7.f77925c
            Ri.k r9 = new Ri.k
            r10 = 0
            r9.<init>(r2, r10)
            r6.getClass()
            java.lang.String r6 = "storageManager"
            kotlin.jvm.internal.l.g(r8, r6)
            java.lang.String r6 = "kotlinTypeRefinerForOwnerModule"
            kotlin.jvm.internal.l.g(r7, r6)
            Ei.Z r6 = new Ei.Z
            r6.<init>(r2, r8, r9, r7)
            r2.f18409T = r6
            nj.h r6 = new nj.h
            r6.<init>(r0)
            r2.f18410U = r6
            Ri.T r6 = new Ri.T
            r6.<init>(r1, r3, r2)
            r2.f18411V = r6
            Qi.f r6 = D1.v.i(r1, r3)
            r2.f18412W = r6
            Ri.l r6 = new Ri.l
            r7 = 0
            r6.<init>(r2, r7)
            r8.getClass()
            tj.c$h r7 = new tj.c$h
            r7.<init>(r8, r6)
            r2.f18413X = r7
            return
    }

    @Override // Ei.InterfaceC1076i
    public final boolean A() {
            r0 = this;
            boolean r0 = r0.f18406L
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1071d F() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean G0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.AbstractC1205d, Ei.InterfaceC1072e
    public final p288nj.l S() {
            r0 = this;
            nj.h r0 = r0.f18410U
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.l0<p426uj.H> T() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final Ri.C2042v U() {
            r0 = this;
            nj.l r0 = super.W()
            Ri.v r0 = (Ri.C2042v) r0
            return r0
    }

    @Override // Hi.AbstractC1205d, Ei.InterfaceC1072e
    public final p288nj.l W() {
            r0 = this;
            nj.l r0 = super.W()
            Ri.v r0 = (Ri.C2042v) r0
            return r0
    }

    @Override // Ei.A
    public final boolean X() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean Z() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean c0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection f() {
            r0 = this;
            Ri.v r0 = r0.f18408Q
            tj.i<java.util.List<Ei.d>> r0 = r0.f18436q
            java.lang.Object r0 = r0.invoke()
            java.util.List r0 = (java.util.List) r0
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            Qi.f r0 = r0.f18412W
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.EnumC1073f getKind() {
            r0 = this;
            Ei.f r0 = r0.f18418x
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A, Ei.InterfaceC1082o
    public final Ei.r getVisibility() {
            r2 = this;
            Ei.q$d r0 = Ei.C1084q.f3452a
            Ei.q0 r1 = r2.f18405H
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L18
            Ui.g r2 = r2.f18415h
            Ki.t r2 = r2.k()
            if (r2 != 0) goto L18
            Ni.s$a r2 = Ni.s.f13533a
            kotlin.jvm.internal.l.d(r2)
            return r2
        L18:
            Ei.r r2 = Ni.L.a(r1)
            return r2
    }

    @Override // Ei.A
    public final boolean h0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1075h
    public final p426uj.Y i() {
            r0 = this;
            Ri.n$a r0 = r0.f18407M
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean isInline() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final p288nj.l j0() {
            r0 = this;
            Ri.T r0 = r0.f18411V
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final Ei.InterfaceC1072e k0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.InterfaceC1076i
    public final java.util.List<Ei.g0> n() {
            r0 = this;
            tj.i<java.util.List<Ei.g0>> r0 = r0.f18413X
            java.lang.Object r0 = r0.invoke()
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    @Override // Ei.InterfaceC1072e, Ei.A
    public final Ei.B p() {
            r0 = this;
            Ei.B r0 = r0.f18419y
            return r0
    }

    @Override // Ei.InterfaceC1072e
    public final boolean q() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Hi.J
    public final p288nj.l t(vj.g r2) {
            r1 = this;
            java.lang.String r0 = "kotlinTypeRefiner"
            kotlin.jvm.internal.l.g(r2, r0)
            Ei.Z<Ri.v> r1 = r1.f18409T
            nj.l r1 = r1.a(r2)
            Ri.v r1 = (Ri.C2042v) r1
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Lazy Java class "
            r0.<init>(r1)
            dj.d r2 = p232kj.d.h(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ei.InterfaceC1072e
    public final java.util.Collection<Ei.InterfaceC1072e> z() {
            r6 = this;
            Ei.B r0 = r6.f18419y
            Ei.B r1 = Ei.B.SEALED
            if (r0 != r1) goto L54
            uj.l0 r0 = p426uj.l0.COMMON
            r1 = 7
            r2 = 0
            r3 = 0
            Si.a r0 = com.apple.android.music.library3.X0.h(r0, r2, r3, r1)
            Ui.g r1 = r6.f18415h
            Fj.i r1 = r1.w()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L48
            java.lang.Object r4 = r1.next()
            Ui.j r4 = (Ui.j) r4
            Qi.i r5 = r6.f18417k
            Si.d r5 = r5.f15910d
            uj.z r4 = r5.d(r4, r0)
            uj.Y r4 = r4.n0()
            Ei.h r4 = r4.d()
            boolean r5 = r4 instanceof Ei.InterfaceC1072e
            if (r5 == 0) goto L41
            Ei.e r4 = (Ei.InterfaceC1072e) r4
            goto L42
        L41:
            r4 = r3
        L42:
            if (r4 == 0) goto L1e
            r2.add(r4)
            goto L1e
        L48:
            Ri.n$b r6 = new Ri.n$b
            r6.<init>()
            java.util.List r6 = p042bi.v.E0(r2, r6)
            java.util.Collection r6 = (java.util.Collection) r6
            return r6
        L54:
            bi.x r6 = p042bi.x.f36258a
            return r6
    }
}
