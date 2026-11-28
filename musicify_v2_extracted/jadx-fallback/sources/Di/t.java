package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Gi.a, Gi.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<java.lang.Object>[] f2953h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Hi.N f2954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.i f2955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p426uj.H f2956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p408tj.i f2957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.a<p087dj.c, Ei.InterfaceC1072e> f2958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.i f2959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p408tj.g<kotlin.Pair<java.lang.String, java.lang.String>, Fi.g> f2960g;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<Di.t.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Di.t.a[] $VALUES = null;
        public static final Di.t.a DEPRECATED_LIST_METHODS = null;
        public static final Di.t.a DROP = null;
        public static final Di.t.a HIDDEN = null;
        public static final Di.t.a NOT_CONSIDERED = null;
        public static final Di.t.a VISIBLE = null;

        static {
                Di.t$a r0 = new Di.t$a
                java.lang.String r1 = "HIDDEN"
                r2 = 0
                r0.<init>(r1, r2)
                Di.t.a.HIDDEN = r0
                Di.t$a r1 = new Di.t$a
                java.lang.String r2 = "VISIBLE"
                r3 = 1
                r1.<init>(r2, r3)
                Di.t.a.VISIBLE = r1
                Di.t$a r2 = new Di.t$a
                java.lang.String r3 = "DEPRECATED_LIST_METHODS"
                r4 = 2
                r2.<init>(r3, r4)
                Di.t.a.DEPRECATED_LIST_METHODS = r2
                Di.t$a r3 = new Di.t$a
                java.lang.String r4 = "NOT_CONSIDERED"
                r5 = 3
                r3.<init>(r4, r5)
                Di.t.a.NOT_CONSIDERED = r3
                Di.t$a r4 = new Di.t$a
                java.lang.String r5 = "DROP"
                r6 = 4
                r4.<init>(r5, r6)
                Di.t.a.DROP = r4
                Di.t$a[] r0 = new Di.t.a[]{r0, r1, r2, r3, r4}
                Di.t.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Di.t.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Di.t.a valueOf(java.lang.String r1) {
                java.lang.Class<Di.t$a> r0 = Di.t.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Di.t$a r1 = (Di.t.a) r1
                return r1
        }

        public static Di.t.a[] values() {
                Di.t$a[] r0 = Di.t.a.$VALUES
                java.lang.Object r0 = r0.clone()
                Di.t$a[] r0 = (Di.t.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2961a = null;

        static {
                Di.t$a[] r0 = Di.t.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Di.t$a r1 = Di.t.a.HIDDEN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Di.t$a r1 = Di.t.a.DEPRECATED_LIST_METHODS     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Di.t$a r1 = Di.t.a.NOT_CONSIDERED     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Di.t$a r1 = Di.t.a.DROP     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                Di.t$a r1 = Di.t.a.VISIBLE     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                Di.t.b.f2961a = r0
                return
        }
    }

    static {
            kotlin.jvm.internal.x r0 = new kotlin.jvm.internal.x
            java.lang.Class<Di.t> r1 = Di.t.class
            java.lang.String r2 = "settings"
            java.lang.String r3 = "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;"
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.n r0 = r2.g(r0)
            java.lang.String r3 = "cloneableType"
            java.lang.String r5 = "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;"
            vi.n r3 = H4.a.c(r1, r3, r5, r4, r2)
            java.lang.String r5 = "notConsideredDeprecation"
            java.lang.String r6 = "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;"
            vi.n r1 = H4.a.c(r1, r5, r6, r4, r2)
            r2 = 3
            vi.l[] r2 = new p445vi.l[r2]
            r2[r4] = r0
            r0 = 1
            r2[r0] = r3
            r0 = 2
            r2[r0] = r1
            Di.t.f2953h = r2
            return
    }

    public t(Hi.N r9, p408tj.c r10, Di.j r11) {
            r8 = this;
            r8.<init>()
            r8.f2954a = r9
            tj.c$h r0 = new tj.c$h
            r0.<init>(r10, r11)
            r8.f2955b = r0
            dj.c r11 = new dj.c
            java.lang.String r0 = "java.io"
            r11.<init>(r0)
            Di.u r2 = new Di.u
            r2.<init>(r9, r11)
            uj.E r9 = new uj.E
            Di.o r11 = new Di.o
            r0 = 0
            r11.<init>(r8, r0)
            r9.<init>(r10, r11)
            java.util.List r9 = Bd.c.l(r9)
            Hi.q r1 = new Hi.q
            java.lang.String r11 = "Serializable"
            dj.f r3 = p087dj.f.o(r11)
            Ei.B r4 = Ei.B.ABSTRACT
            Ei.f r5 = Ei.EnumC1073f.INTERFACE
            r6 = r9
            java.util.Collection r6 = (java.util.Collection) r6
            r7 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7)
            nj.l$b r9 = nj.l.b.f66134b
            bi.z r10 = p042bi.z.f36260a
            r11 = 0
            r1.U(r9, r10, r11)
            uj.H r9 = r1.m()
            java.lang.String r10 = "getDefaultType(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            r8.f2956c = r9
            Di.l r9 = new Di.l
            r9.<init>(r8, r7)
            tj.c$h r10 = new tj.c$h
            r10.<init>(r7, r9)
            r8.f2957d = r10
            tj.c$b r9 = r7.d()
            r8.f2958e = r9
            Di.m r9 = new Di.m
            r10 = 0
            r9.<init>(r8, r10)
            tj.c$h r10 = new tj.c$h
            r10.<init>(r7, r9)
            r8.f2959f = r10
            Di.n r9 = new Di.n
            r9.<init>(r8)
            tj.c$k r9 = r7.e(r9)
            r8.f2960g = r9
            return
    }

    @Override // Gi.c
    public final boolean a(Ei.InterfaceC1072e r3, p388sj.v r4) {
            r2 = this;
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            Ri.n r3 = r2.f(r3)
            if (r3 != 0) goto Lc
            goto L62
        Lc:
            Fi.g r0 = r4.getAnnotations()
            dj.c r1 = Gi.d.f5510a
            boolean r0 = r0.c0(r1)
            if (r0 != 0) goto L19
            goto L62
        L19:
            Di.k$b r2 = r2.g()
            r2.getClass()
            r2 = 3
            java.lang.String r0 = Wi.y.a(r4, r2)
            Ri.v r3 = r3.U()
            dj.f r4 = r4.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            Mi.c r1 = Mi.c.FROM_BUILTINS
            java.util.Collection r3 = r3.f(r4, r1)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r4 = r3 instanceof java.util.Collection
            if (r4 == 0) goto L48
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L48
            goto L64
        L48:
            java.util.Iterator r3 = r3.iterator()
        L4c:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L64
            java.lang.Object r4 = r3.next()
            Ei.a0 r4 = (Ei.a0) r4
            java.lang.String r4 = Wi.y.a(r4, r2)
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 == 0) goto L4c
        L62:
            r2 = 1
            return r2
        L64:
            r2 = 0
            return r2
    }

    @Override // Gi.a
    public final java.util.Collection<p426uj.AbstractC6333z> b(Ei.InterfaceC1072e r6) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.String r2 = "classDescriptor"
            kotlin.jvm.internal.l.g(r6, r2)
            dj.d r6 = p232kj.d.h(r6)
            java.util.LinkedHashSet r2 = Di.y.f2966a
            dj.d r2 = Bi.s.a.f1529g
            boolean r3 = r6.equals(r2)
            if (r3 != 0) goto L20
            java.util.HashMap r3 = Bi.s.a.f1526d0
            java.lang.Object r3 = r3.get(r6)
            if (r3 == 0) goto L1e
            goto L20
        L1e:
            r3 = r1
            goto L21
        L20:
            r3 = r0
        L21:
            uj.H r4 = r5.f2956c
            if (r3 == 0) goto L3f
            vi.l<java.lang.Object>[] r6 = Di.t.f2953h
            r6 = r6[r0]
            tj.i r5 = r5.f2957d
            java.lang.Object r5 = D1.v.f(r5, r6)
            uj.H r5 = (p426uj.H) r5
            r6 = 2
            uj.z[] r6 = new p426uj.AbstractC6333z[r6]
            r6[r1] = r5
            r6[r0] = r4
            java.util.List r5 = p042bi.o.t(r6)
            java.util.Collection r5 = (java.util.Collection) r5
            return r5
        L3f:
            boolean r5 = r6.equals(r2)
            if (r5 != 0) goto L6a
            java.util.HashMap r5 = Bi.s.a.f1526d0
            java.lang.Object r5 = r5.get(r6)
            if (r5 == 0) goto L4e
            goto L6a
        L4e:
            java.lang.String r5 = Di.c.f2901a
            dj.b r5 = Di.c.f(r6)
            if (r5 != 0) goto L58
        L56:
            r0 = r1
            goto L6a
        L58:
            dj.c r5 = r5.a()     // Catch: java.lang.ClassNotFoundException -> L56
            dj.d r5 = r5.f56897a     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.String r5 = r5.f56900a     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.ClassNotFoundException -> L56
            java.lang.Class<java.io.Serializable> r6 = java.io.Serializable.class
            boolean r0 = r6.isAssignableFrom(r5)
        L6a:
            if (r0 == 0) goto L73
            java.util.List r5 = Bd.c.l(r4)
            java.util.Collection r5 = (java.util.Collection) r5
            goto L75
        L73:
            bi.x r5 = p042bi.x.f36258a
        L75:
            return r5
    }

    @Override // Gi.a
    public final java.util.Collection c(Ei.InterfaceC1072e r2) {
            r1 = this;
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            Di.k$b r0 = r1.g()
            r0.getClass()
            bi.z r0 = p042bi.z.f36260a
            Ri.n r1 = r1.f(r2)
            if (r1 == 0) goto L20
            Ri.v r1 = r1.U()
            java.util.Set r1 = r1.a()
            if (r1 != 0) goto L1f
            goto L20
        L1f:
            r0 = r1
        L20:
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // Gi.a
    public final java.util.Collection<Ei.a0> d(p087dj.f r19, Ei.InterfaceC1072e r20) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = 2
            r4 = 1
            r5 = 0
            java.lang.String r6 = "name"
            kotlin.jvm.internal.l.g(r1, r6)
            java.lang.String r6 = "classDescriptor"
            kotlin.jvm.internal.l.g(r2, r6)
            dj.f r6 = Di.a.f2899e
            boolean r6 = r1.equals(r6)
            bi.x r7 = p042bi.x.f36258a
            vi.l<java.lang.Object>[] r8 = Di.t.f2953h
            if (r6 == 0) goto Lb7
            boolean r6 = r2 instanceof p388sj.j
            if (r6 == 0) goto Lb7
            dj.f r6 = Bi.m.f1460e
            dj.d r6 = Bi.s.a.f1529g
            boolean r6 = Bi.m.b(r2, r6)
            if (r6 != 0) goto L33
            Bi.p r6 = Bi.m.s(r2)
            if (r6 == 0) goto Lb7
        L33:
            sj.j r2 = (p388sj.j) r2
            Yi.b r3 = r2.f75733e
            java.util.List<Yi.h> r3 = r3.f27041Q
            java.lang.String r5 = "getFunctionList(...)"
            kotlin.jvm.internal.l.f(r3, r5)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r5 = r3 instanceof java.util.Collection
            if (r5 == 0) goto L4e
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L4e
            goto L71
        L4e:
            java.util.Iterator r3 = r3.iterator()
        L52:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L71
            java.lang.Object r5 = r3.next()
            Yi.h r5 = (Yi.h) r5
            qj.n r6 = r2.f75739x
            aj.c r6 = r6.f74462b
            int r5 = r5.f27173f
            dj.f r5 = p348qj.F.b(r6, r5)
            dj.f r6 = Di.a.f2899e
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L52
            return r7
        L71:
            r3 = r8[r4]
            tj.i r0 = r0.f2957d
            java.lang.Object r0 = D1.v.f(r0, r3)
            uj.H r0 = (p426uj.H) r0
            nj.l r0 = r0.l()
            Mi.c r3 = Mi.c.FROM_BUILTINS
            java.util.Collection r0 = r0.f(r1, r3)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.lang.Object r0 = p042bi.v.y0(r0)
            Ei.a0 r0 = (Ei.a0) r0
            Ei.v$a r0 = r0.F0()
            r0.k(r2)
            Ei.q$h r1 = Ei.C1084q.f3456e
            r0.p(r1)
            uj.H r1 = r2.m()
            r0.n(r1)
            Ei.X r1 = r2.H0()
            r0.g(r1)
            Ei.v r0 = r0.build()
            kotlin.jvm.internal.l.d(r0)
            Ei.a0 r0 = (Ei.a0) r0
            java.util.List r0 = Bd.c.l(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
        Lb7:
            Di.k$b r6 = r0.g()
            r6.getClass()
            Ri.n r6 = r0.f(r2)
            r10 = 3
            java.lang.String r11 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            if (r6 != 0) goto Lcb
        Lc7:
            r16 = 0
            goto L25d
        Lcb:
            dj.c r12 = p232kj.d.g(r6)
            Di.b r13 = Di.b.f2900f
            java.lang.String r14 = "builtIns"
            kotlin.jvm.internal.l.g(r13, r14)
            Ei.e r12 = Di.d.b(r12, r13)
            if (r12 != 0) goto Ldf
            bi.z r12 = p042bi.z.f36260a
            goto L106
        Ldf:
            java.lang.String r14 = Di.c.f2901a
            dj.d r14 = p232kj.d.h(r12)
            java.util.HashMap<dj.d, dj.c> r15 = Di.c.f2911k
            java.lang.Object r14 = r15.get(r14)
            dj.c r14 = (p087dj.c) r14
            if (r14 != 0) goto Lf6
            java.util.Set r12 = G.b.m(r12)
            java.util.Collection r12 = (java.util.Collection) r12
            goto L106
        Lf6:
            Ei.e r13 = r13.j(r14)
            Ei.e[] r14 = new Ei.InterfaceC1072e[r3]
            r14[r5] = r12
            r14[r4] = r13
            java.util.List r12 = p042bi.o.t(r14)
            java.util.Collection r12 = (java.util.Collection) r12
        L106:
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            boolean r13 = r12 instanceof java.util.List
            if (r13 == 0) goto L11c
            r13 = r12
            java.util.List r13 = (java.util.List) r13
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L117
        L115:
            r13 = 0
            goto L137
        L117:
            java.lang.Object r13 = J3.C1366x.b(r4, r13)
            goto L137
        L11c:
            java.util.Iterator r13 = r12.iterator()
            boolean r14 = r13.hasNext()
            if (r14 != 0) goto L127
            goto L115
        L127:
            java.lang.Object r14 = r13.next()
        L12b:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L136
            java.lang.Object r14 = r13.next()
            goto L12b
        L136:
            r13 = r14
        L137:
            Ei.e r13 = (Ei.InterfaceC1072e) r13
            if (r13 != 0) goto L13c
            goto Lc7
        L13c:
            int r7 = Dj.e.f2984c
            java.util.ArrayList r7 = new java.util.ArrayList
            r14 = 10
            int r14 = p042bi.p.A(r12, r14)
            r7.<init>(r14)
            java.util.Iterator r12 = r12.iterator()
        L14d:
            boolean r14 = r12.hasNext()
            if (r14 == 0) goto L161
            java.lang.Object r14 = r12.next()
            Ei.e r14 = (Ei.InterfaceC1072e) r14
            dj.c r14 = p232kj.d.g(r14)
            r7.add(r14)
            goto L14d
        L161:
            Dj.e r12 = new Dj.e
            r12.<init>()
            r12.addAll(r7)
            java.lang.String r7 = Di.c.f2901a
            dj.d r7 = p151gj.h.g(r2)
            java.util.HashMap<dj.d, dj.c> r14 = Di.c.f2910j
            boolean r7 = r14.containsKey(r7)
            dj.c r14 = p232kj.d.g(r6)
            Di.p r15 = new Di.p
            r15.<init>(r6, r13)
            tj.a<dj.c, Ei.e> r6 = r0.f2958e
            tj.c$b r6 = (tj.c.b) r6
            r6.getClass()
            tj.c$e r13 = new tj.c$e
            r13.<init>(r14, r15)
            java.lang.Object r6 = r6.invoke(r13)
            if (r6 == 0) goto L39b
            Ei.e r6 = (Ei.InterfaceC1072e) r6
            nj.l r6 = r6.W()
            java.lang.String r13 = "getUnsubstitutedMemberScope(...)"
            kotlin.jvm.internal.l.f(r6, r13)
            Mi.c r13 = Mi.c.FROM_BUILTINS
            java.util.Collection r1 = r6.f(r1, r13)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r1 = r1.iterator()
        L1ac:
            boolean r13 = r1.hasNext()
            if (r13 == 0) goto L25a
            java.lang.Object r13 = r1.next()
            r14 = r13
            Ei.a0 r14 = (Ei.a0) r14
            Ei.b$a r15 = r14.getKind()
            r16 = 0
            Ei.b$a r9 = Ei.InterfaceC1069b.a.DECLARATION
            if (r15 == r9) goto L1c6
        L1c3:
            r3 = r5
            goto L252
        L1c6:
            Ei.r r9 = r14.getVisibility()
            Ei.q0 r9 = r9.a()
            boolean r9 = r9.f3469b
            if (r9 != 0) goto L1d3
            goto L1c3
        L1d3:
            boolean r9 = Bi.m.D(r14)
            if (r9 == 0) goto L1da
            goto L1c3
        L1da:
            java.util.Collection r9 = r14.k()
            java.lang.String r15 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r9, r15)
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            boolean r15 = r9 instanceof java.util.Collection
            if (r15 == 0) goto L1f3
            r15 = r9
            java.util.Collection r15 = (java.util.Collection) r15
            boolean r15 = r15.isEmpty()
            if (r15 == 0) goto L1f3
            goto L219
        L1f3:
            java.util.Iterator r9 = r9.iterator()
        L1f7:
            boolean r15 = r9.hasNext()
            if (r15 == 0) goto L219
            java.lang.Object r15 = r9.next()
            Ei.v r15 = (Ei.InterfaceC1088v) r15
            Ei.k r15 = r15.d()
            java.lang.String r3 = "getContainingDeclaration(...)"
            kotlin.jvm.internal.l.f(r15, r3)
            dj.c r3 = p232kj.d.g(r15)
            boolean r3 = r12.contains(r3)
            if (r3 == 0) goto L217
            goto L1c3
        L217:
            r3 = 2
            goto L1f7
        L219:
            Ei.k r3 = r14.d()
            kotlin.jvm.internal.l.e(r3, r11)
            Ei.e r3 = (Ei.InterfaceC1072e) r3
            java.lang.String r9 = Wi.y.a(r14, r10)
            java.util.LinkedHashSet r15 = Di.y.f2970e
            java.lang.String r3 = com.apple.android.music.library3.librarypin.p.p(r3, r9)
            boolean r3 = r15.contains(r3)
            r3 = r3 ^ r7
            if (r3 == 0) goto L235
            r3 = r4
            goto L24f
        L235:
            java.util.List r3 = Bd.c.l(r14)
            java.util.Collection r3 = (java.util.Collection) r3
            Di.q r9 = Di.q.f2948a
            Di.r r14 = new Di.r
            r14.<init>(r0, r5)
            java.lang.Boolean r3 = Dj.a.d(r3, r9, r14)
            java.lang.String r9 = "ifAny(...)"
            kotlin.jvm.internal.l.f(r3, r9)
            boolean r3 = r3.booleanValue()
        L24f:
            if (r3 != 0) goto L1c3
            r3 = r4
        L252:
            if (r3 == 0) goto L257
            r6.add(r13)
        L257:
            r3 = 2
            goto L1ac
        L25a:
            r16 = 0
            r7 = r6
        L25d:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r3 = r7.iterator()
        L268:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L39a
            java.lang.Object r6 = r3.next()
            Ei.a0 r6 = (Ei.a0) r6
            Ei.k r7 = r6.d()
            kotlin.jvm.internal.l.e(r7, r11)
            Ei.e r7 = (Ei.InterfaceC1072e) r7
            uj.Z r7 = Di.z.a(r7, r2)
            uj.k0 r7 = p426uj.k0.e(r7)
            Ei.v r7 = r6.b(r7)
            java.lang.String r9 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor"
            kotlin.jvm.internal.l.e(r7, r9)
            Ei.a0 r7 = (Ei.a0) r7
            Ei.v$a r7 = r7.F0()
            r7.k(r2)
            Ei.X r9 = r2.H0()
            r7.g(r9)
            r7.j()
            Ei.k r9 = r6.d()
            kotlin.jvm.internal.l.e(r9, r11)
            Ei.e r9 = (Ei.InterfaceC1072e) r9
            java.lang.String r12 = Wi.y.a(r6, r10)
            kotlin.jvm.internal.F r13 = new kotlin.jvm.internal.F
            r13.<init>()
            java.util.List r9 = Bd.c.l(r9)
            java.util.Collection r9 = (java.util.Collection) r9
            Di.s r14 = new Di.s
            r14.<init>(r0, r5)
            Di.v r15 = new Di.v
            r15.<init>(r12, r13)
            java.lang.Object r9 = Dj.a.b(r9, r14, r15)
            java.lang.String r12 = "dfs(...)"
            kotlin.jvm.internal.l.f(r9, r12)
            Di.t$a r9 = (Di.t.a) r9
            int[] r12 = Di.t.b.f2961a
            int r9 = r9.ordinal()
            r9 = r12[r9]
            if (r9 == r4) goto L36d
            r12 = 2
            if (r9 == r12) goto L306
            if (r9 == r10) goto L2f5
            r6 = 4
            if (r9 == r6) goto L2ef
            r6 = 5
            if (r9 != r6) goto L2e9
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r17 = 2
            goto L38a
        L2e9:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L2ef:
            r6 = r16
            r17 = 2
            goto L393
        L2f5:
            r17 = 2
            r6 = r8[r17]
            tj.i r9 = r0.f2959f
            java.lang.Object r6 = D1.v.f(r9, r6)
            Fi.g r6 = (Fi.g) r6
            r7.e(r6)
            goto L38a
        L306:
            r17 = r12
            dj.f r9 = r6.getName()
            dj.f r12 = Di.w.f2964a
            boolean r12 = kotlin.jvm.internal.l.c(r9, r12)
            tj.g<kotlin.Pair<java.lang.String, java.lang.String>, Fi.g> r13 = r0.f2960g
            if (r12 == 0) goto L32e
            dj.f r6 = r6.getName()
            java.lang.String r6 = r6.e()
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r12 = "first"
            r9.<init>(r6, r12)
            tj.c$k r13 = (tj.c.k) r13
            java.lang.Object r6 = r13.invoke(r9)
            Fi.g r6 = (Fi.g) r6
            goto L34d
        L32e:
            dj.f r12 = Di.w.f2965b
            boolean r9 = kotlin.jvm.internal.l.c(r9, r12)
            if (r9 == 0) goto L351
            dj.f r6 = r6.getName()
            java.lang.String r6 = r6.e()
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r12 = "last"
            r9.<init>(r6, r12)
            tj.c$k r13 = (tj.c.k) r13
            java.lang.Object r6 = r13.invoke(r9)
            Fi.g r6 = (Fi.g) r6
        L34d:
            r7.e(r6)
            goto L38a
        L351:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unexpected name: "
            r1.<init>(r2)
            dj.f r2 = r6.getName()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L36d:
            r17 = 2
            Ei.B r6 = r2.p()
            Ei.B r9 = Ei.B.FINAL
            if (r6 != r9) goto L381
            Ei.f r6 = r2.getKind()
            Ei.f r9 = Ei.EnumC1073f.ENUM_CLASS
            if (r6 == r9) goto L381
            r6 = r4
            goto L382
        L381:
            r6 = r5
        L382:
            if (r6 == 0) goto L387
            r6 = r16
            goto L393
        L387:
            r7.b()
        L38a:
            Ei.v r6 = r7.build()
            kotlin.jvm.internal.l.d(r6)
            Ei.a0 r6 = (Ei.a0) r6
        L393:
            if (r6 == 0) goto L268
            r1.add(r6)
            goto L268
        L39a:
            return r1
        L39b:
            r16 = 0
            tj.c.b.a(r10)
            throw r16
    }

    @Override // Gi.a
    public final java.util.Collection<Ei.InterfaceC1071d> e(Ei.InterfaceC1072e r12) {
            r11 = this;
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.l.g(r12, r0)
            Ei.f r0 = r12.getKind()
            Ei.f r1 = Ei.EnumC1073f.CLASS
            bi.x r2 = p042bi.x.f36258a
            if (r0 != r1) goto L154
            Di.k$b r0 = r11.g()
            r0.getClass()
            Ri.n r0 = r11.f(r12)
            if (r0 != 0) goto L1e
            goto L154
        L1e:
            dj.c r1 = p232kj.d.g(r0)
            Di.b r3 = Di.b.f2900f
            Ei.e r1 = Di.d.b(r1, r3)
            if (r1 != 0) goto L2c
            goto L154
        L2c:
            uj.Z r2 = Di.z.a(r1, r0)
            uj.k0 r2 = p426uj.k0.e(r2)
            Ri.v r3 = r0.f18408Q
            tj.i<java.util.List<Ei.d>> r3 = r3.f18436q
            java.lang.Object r3 = r3.invoke()
            java.util.List r3 = (java.util.List) r3
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L49:
            boolean r5 = r3.hasNext()
            r6 = 3
            if (r5 == 0) goto Lf1
            java.lang.Object r5 = r3.next()
            r7 = r5
            Ei.d r7 = (Ei.InterfaceC1071d) r7
            Ei.r r8 = r7.getVisibility()
            Ei.q0 r8 = r8.a()
            boolean r8 = r8.f3469b
            if (r8 == 0) goto L49
            java.util.Collection r8 = r1.f()
            java.lang.String r9 = "getConstructors(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r9 = r8 instanceof java.util.Collection
            if (r9 == 0) goto L7c
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L7c
            goto L9c
        L7c:
            java.util.Iterator r8 = r8.iterator()
        L80:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L9c
            java.lang.Object r9 = r8.next()
            Ei.d r9 = (Ei.InterfaceC1071d) r9
            kotlin.jvm.internal.l.d(r9)
            Ei.j r10 = r7.b(r2)
            gj.l$c$a r9 = p151gj.l.j(r9, r10)
            gj.l$c$a r10 = gj.l.c.a.OVERRIDABLE
            if (r9 != r10) goto L80
            goto L49
        L9c:
            java.util.List r8 = r7.g()
            int r8 = r8.size()
            r9 = 1
            if (r8 != r9) goto Ld6
            java.util.List r8 = r7.g()
            java.lang.String r9 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r8, r9)
            java.lang.Object r8 = p042bi.v.z0(r8)
            Ei.n0 r8 = (Ei.n0) r8
            uj.z r8 = r8.getType()
            uj.Y r8 = r8.n0()
            Ei.h r8 = r8.d()
            if (r8 == 0) goto Lc9
            dj.d r8 = p232kj.d.h(r8)
            goto Lca
        Lc9:
            r8 = 0
        Lca:
            dj.d r9 = p232kj.d.h(r12)
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 == 0) goto Ld6
            goto L49
        Ld6:
            boolean r8 = Bi.m.D(r7)
            if (r8 != 0) goto L49
            java.util.LinkedHashSet r8 = Di.y.f2971f
            java.lang.String r6 = Wi.y.a(r7, r6)
            java.lang.String r6 = com.apple.android.music.library3.librarypin.p.p(r0, r6)
            boolean r6 = r8.contains(r6)
            if (r6 != 0) goto L49
            r4.add(r5)
            goto L49
        Lf1:
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r4, r3)
            r1.<init>(r3)
            java.util.Iterator r3 = r4.iterator()
        L100:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L153
            java.lang.Object r4 = r3.next()
            Ei.d r4 = (Ei.InterfaceC1071d) r4
            Ei.v$a r5 = r4.F0()
            r5.k(r12)
            uj.H r7 = r12.m()
            r5.n(r7)
            r5.j()
            uj.g0 r7 = r2.g()
            r5.m(r7)
            java.util.LinkedHashSet r7 = Di.y.f2972g
            java.lang.String r4 = Wi.y.a(r4, r6)
            java.lang.String r4 = com.apple.android.music.library3.librarypin.p.p(r0, r4)
            boolean r4 = r7.contains(r4)
            if (r4 != 0) goto L144
            vi.l<java.lang.Object>[] r4 = Di.t.f2953h
            r7 = 2
            r4 = r4[r7]
            tj.i r7 = r11.f2959f
            java.lang.Object r4 = D1.v.f(r7, r4)
            Fi.g r4 = (Fi.g) r4
            r5.e(r4)
        L144:
            Ei.v r4 = r5.build()
            java.lang.String r5 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor"
            kotlin.jvm.internal.l.e(r4, r5)
            Ei.d r4 = (Ei.InterfaceC1071d) r4
            r1.add(r4)
            goto L100
        L153:
            return r1
        L154:
            return r2
    }

    public final Ri.C2035n f(Ei.InterfaceC1072e r3) {
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L43
            dj.f r1 = Bi.m.f1460e
            dj.d r1 = Bi.s.a.f1519a
            boolean r1 = Bi.m.b(r3, r1)
            if (r1 == 0) goto Le
            goto L42
        Le:
            boolean r1 = Bi.m.K(r3)
            if (r1 != 0) goto L15
            goto L42
        L15:
            dj.d r3 = p232kj.d.h(r3)
            boolean r1 = r3.d()
            if (r1 != 0) goto L20
            goto L42
        L20:
            java.lang.String r1 = Di.c.f2901a
            dj.b r3 = Di.c.f(r3)
            if (r3 == 0) goto L42
            dj.c r3 = r3.a()
            if (r3 != 0) goto L2f
            goto L42
        L2f:
            Di.k$b r2 = r2.g()
            Hi.N r2 = r2.f2937a
            Mi.c r1 = Mi.c.FROM_BUILTINS
            Ei.e r2 = Bj.a.n(r2, r3, r1)
            boolean r3 = r2 instanceof Ri.C2035n
            if (r3 == 0) goto L42
            Ri.n r2 = (Ri.C2035n) r2
            return r2
        L42:
            return r0
        L43:
            r2 = 108(0x6c, float:1.51E-43)
            Bi.m.a(r2)
            throw r0
    }

    public final Di.k.b g() {
            r2 = this;
            vi.l<java.lang.Object>[] r0 = Di.t.f2953h
            r1 = 0
            r0 = r0[r1]
            tj.i r2 = r2.f2955b
            java.lang.Object r2 = D1.v.f(r2, r0)
            Di.k$b r2 = (Di.k.b) r2
            return r2
    }
}
