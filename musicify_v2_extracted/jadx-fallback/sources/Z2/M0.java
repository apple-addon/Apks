package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p135g3.r, X2.s.b, p135g3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.M0.a f27663a = null;

        static {
                Z2.M0$a r0 = new Z2.M0$a
                r0.<init>()
                Z2.M0.a.f27663a = r0
                return
        }

        @Override // p308oi.p
        public final p135g3.r invoke(p135g3.r r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof p135g3.r
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p135g3.E, X2.s.b, p135g3.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.M0.b f27664a = null;

        static {
                Z2.M0$b r0 = new Z2.M0$b
                r0.<init>()
                Z2.M0.b.f27664a = r0
                return
        }

        @Override // p308oi.p
        public final p135g3.E invoke(p135g3.E r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof p135g3.E
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p135g3.r, X2.s.b, p135g3.r> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.M0.c f27665a = null;

        static {
                Z2.M0$c r0 = new Z2.M0$c
                r0.<init>()
                Z2.M0.c.f27665a = r0
                return
        }

        @Override // p308oi.p
        public final p135g3.r invoke(p135g3.r r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof p135g3.r
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.p<p135g3.E, X2.s.b, p135g3.E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Z2.M0.d f27666a = null;

        static {
                Z2.M0$d r0 = new Z2.M0$d
                r0.<init>()
                Z2.M0.d.f27666a = r0
                return
        }

        @Override // p308oi.p
        public final p135g3.E invoke(p135g3.E r1, X2.s.b r2) {
                r0 = this;
                X2.s$b r2 = (X2.s.b) r2
                boolean r0 = r2 instanceof p135g3.E
                if (r0 == 0) goto L7
                return r2
            L7:
                return r1
        }
    }

    public static final X2.s a(java.util.ArrayList r2) {
            X2.s$a r0 = X2.s.a.f25535a
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L1d
            java.lang.Object r1 = r2.next()
            X2.s r1 = (X2.s) r1
            if (r1 == 0) goto L6
            X2.s r1 = r0.d(r1)
            if (r1 != 0) goto L1b
            goto L6
        L1b:
            r0 = r1
            goto L6
        L1d:
            return r0
    }

    public static final boolean b(X2.k r1) {
            boolean r0 = r1 instanceof Z2.T
            if (r0 != 0) goto L19
            boolean r0 = r1 instanceof Z2.Q
            if (r0 != 0) goto L19
            boolean r0 = r1 instanceof Z2.M
            if (r0 != 0) goto L19
            boolean r1 = r1 instanceof X2.l
            if (r1 == 0) goto L17
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r1 < r0) goto L17
            goto L19
        L17:
            r1 = 0
            return r1
        L19:
            r1 = 1
            return r1
    }

    public static void c(Z2.a1 r5) {
            java.util.ArrayList r0 = r5.f25531c
            boolean r0 = r0.isEmpty()
            java.util.ArrayList r1 = r5.f25531c
            r2 = 1
            if (r0 != 0) goto L59
            if (r1 == 0) goto L14
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L14
            goto L29
        L14:
            java.util.Iterator r0 = r1.iterator()
        L18:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r0.next()
            X2.k r3 = (X2.k) r3
            boolean r3 = r3 instanceof Z2.S
            if (r3 != 0) goto L18
            goto L59
        L29:
            java.util.Iterator r0 = r1.iterator()
        L2d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L70
            java.lang.Object r1 = r0.next()
            X2.k r1 = (X2.k) r1
            java.lang.String r3 = "null cannot be cast to non-null type androidx.glance.appwidget.EmittableSizeBox"
            kotlin.jvm.internal.l.e(r1, r3)
            Z2.S r1 = (Z2.S) r1
            java.util.ArrayList r1 = r1.f25531c
            int r3 = r1.size()
            if (r3 == r2) goto L2d
            g3.n r3 = new g3.n
            r3.<init>()
            java.util.ArrayList r4 = r3.f25531c
            p042bi.s.D(r1, r4)
            r1.clear()
            r1.add(r3)
            goto L2d
        L59:
            int r0 = r1.size()
            if (r0 != r2) goto L60
            goto L70
        L60:
            g3.n r0 = new g3.n
            r0.<init>()
            java.util.ArrayList r2 = r0.f25531c
            p042bi.s.D(r1, r2)
            r1.clear()
            r1.add(r0)
        L70:
            d(r5)
            Sa.T r0 = new Sa.T
            r1 = 3
            r0.<init>(r1)
            e(r5, r0)
            return
    }

    public static final void d(X2.p r5) {
            java.util.ArrayList r0 = r5.f25531c
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1c
            java.lang.Object r1 = r0.next()
            X2.k r1 = (X2.k) r1
            boolean r2 = r1 instanceof X2.p
            if (r2 == 0) goto L6
            X2.p r1 = (X2.p) r1
            d(r1)
            goto L6
        L1c:
            X2.s r0 = r5.a()
            Z2.M0$a r1 = Z2.M0.a.f27663a
            r2 = 0
            java.lang.Object r0 = r0.b(r2, r1)
            g3.r r0 = (p135g3.r) r0
            if (r0 == 0) goto L2f
            m3.b r0 = r0.f58581a
            if (r0 != 0) goto L31
        L2f:
            m3.b$e r0 = m3.b.e.f65081a
        L31:
            boolean r0 = r0 instanceof m3.b.e
            java.util.ArrayList r1 = r5.f25531c
            if (r0 == 0) goto L71
            if (r1 == 0) goto L40
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L40
            goto L71
        L40:
            java.util.Iterator r0 = r1.iterator()
        L44:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L71
            java.lang.Object r3 = r0.next()
            X2.k r3 = (X2.k) r3
            X2.s r3 = r3.a()
            Z2.M0$c r4 = Z2.M0.c.f27665a
            java.lang.Object r3 = r3.b(r2, r4)
            g3.r r3 = (p135g3.r) r3
            if (r3 == 0) goto L61
            m3.b r3 = r3.f58581a
            goto L62
        L61:
            r3 = r2
        L62:
            boolean r3 = r3 instanceof m3.b.c
            if (r3 == 0) goto L44
            X2.s r0 = r5.a()
            X2.s r0 = p135g3.B.a(r0)
            r5.c(r0)
        L71:
            X2.s r0 = r5.a()
            Z2.M0$b r3 = Z2.M0.b.f27664a
            java.lang.Object r0 = r0.b(r2, r3)
            g3.E r0 = (p135g3.E) r0
            if (r0 == 0) goto L83
            m3.b r0 = r0.f58545a
            if (r0 != 0) goto L85
        L83:
            m3.b$e r0 = m3.b.e.f65081a
        L85:
            boolean r0 = r0 instanceof m3.b.e
            if (r0 == 0) goto Lc3
            if (r1 == 0) goto L92
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L92
            goto Lc3
        L92:
            java.util.Iterator r0 = r1.iterator()
        L96:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r0.next()
            X2.k r1 = (X2.k) r1
            X2.s r1 = r1.a()
            Z2.M0$d r3 = Z2.M0.d.f27666a
            java.lang.Object r1 = r1.b(r2, r3)
            g3.E r1 = (p135g3.E) r1
            if (r1 == 0) goto Lb3
            m3.b r1 = r1.f58545a
            goto Lb4
        Lb3:
            r1 = r2
        Lb4:
            boolean r1 = r1 instanceof m3.b.c
            if (r1 == 0) goto L96
            X2.s r0 = r5.a()
            X2.s r0 = p135g3.B.c(r0)
            r5.c(r0)
        Lc3:
            return
    }

    public static final void e(X2.p r5, Sa.T r6) {
            java.util.ArrayList r0 = r5.f25531c
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()
            int r3 = r1 + 1
            if (r1 < 0) goto L2d
            X2.k r2 = (X2.k) r2
            java.lang.Object r2 = r6.invoke(r2)
            X2.k r2 = (X2.k) r2
            java.util.ArrayList r4 = r5.f25531c
            r4.set(r1, r2)
            boolean r1 = r2 instanceof X2.p
            if (r1 == 0) goto L2b
            X2.p r2 = (X2.p) r2
            e(r2, r6)
        L2b:
            r1 = r3
            goto L7
        L2d:
            p042bi.o.z()
            r5 = 0
            throw r5
        L32:
            return
    }

    public static final java.util.LinkedHashMap f(X2.p r8) {
            java.util.ArrayList r8 = r8.f25531c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r8 = r8.iterator()
            r1 = 0
        Lc:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L103
            java.lang.Object r2 = r8.next()
            int r3 = r1 + 1
            r4 = 0
            if (r1 < 0) goto Lff
            X2.k r2 = (X2.k) r2
            X2.s r5 = r2.a()
            Z2.K0 r6 = Z2.K0.f27657a
            boolean r6 = r5.a(r6)
            if (r6 == 0) goto L39
            X2.s$a r6 = X2.s.a.f25535a
            kotlin.Pair r7 = new kotlin.Pair
            r7.<init>(r4, r6)
            Z2.L0 r6 = Z2.L0.f27661a
            java.lang.Object r5 = r5.b(r7, r6)
            kotlin.Pair r5 = (kotlin.Pair) r5
            goto L3f
        L39:
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r4, r5)
            r5 = r6
        L3f:
            java.lang.Object r6 = r5.component1()
            Y2.b r6 = (Y2.b) r6
            java.lang.Object r5 = r5.component2()
            X2.s r5 = (X2.s) r5
            if (r6 == 0) goto L50
            Y2.a r6 = r6.f26602a
            goto L51
        L50:
            r6 = r4
        L51:
            boolean r7 = r6 instanceof Y2.e
            if (r7 == 0) goto L5b
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r6, r5)
            goto L6a
        L5b:
            boolean r7 = r6 instanceof p005a3.f
            if (r7 == 0) goto L64
            a3.f r6 = (p005a3.f) r6
            r6.getClass()
        L64:
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r4, r5)
            r4 = r6
        L6a:
            java.lang.Object r5 = r4.component1()
            Y2.e r5 = (Y2.e) r5
            java.lang.Object r4 = r4.component2()
            X2.s r4 = (X2.s) r4
            if (r5 == 0) goto Lbc
            boolean r6 = r2 instanceof Z2.S
            if (r6 != 0) goto Lbc
            boolean r6 = r2 instanceof X2.o
            if (r6 != 0) goto Lbc
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r5.f26604a
            r6.append(r7)
            r7 = 43
            r6.append(r7)
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            Y2.e r6 = new Y2.e
            oi.a<kotlin.Unit> r5 = r5.f26605b
            r6.<init>(r1, r5)
            java.lang.Object r5 = r0.get(r1)
            if (r5 != 0) goto Lab
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0.put(r1, r5)
        Lab:
            java.util.List r5 = (java.util.List) r5
            r5.add(r6)
            Y2.b r1 = new Y2.b
            r1.<init>(r6)
            X2.s r1 = r4.d(r1)
            r2.c(r1)
        Lbc:
            boolean r1 = r2 instanceof X2.p
            if (r1 == 0) goto Lfc
            X2.p r2 = (X2.p) r2
            java.util.LinkedHashMap r1 = f(r2)
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Lce:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lfc
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r5 = r0.get(r4)
            if (r5 != 0) goto Lf4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0.put(r4, r5)
        Lf4:
            java.util.List r5 = (java.util.List) r5
            java.util.Collection r2 = (java.util.Collection) r2
            r5.addAll(r2)
            goto Lce
        Lfc:
            r1 = r3
            goto Lc
        Lff:
            p042bi.o.z()
            throw r4
        L103:
            return r0
    }
}
