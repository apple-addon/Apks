package Di;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String f2901a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f2902b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f2903c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String f2904d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p087dj.b f2905e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p087dj.c f2906f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p087dj.b f2907g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.d, p087dj.b> f2908h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.d, p087dj.b> f2909i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.d, p087dj.c> f2910j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.d, p087dj.c> f2911k = null;
    public static final java.util.HashMap<p087dj.b, p087dj.b> l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.util.HashMap<p087dj.b, p087dj.b> f2912m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.util.List<Di.c.a> f2913n = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.b f2914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p087dj.b f2915b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p087dj.b f2916c;

        public a(p087dj.b r1, p087dj.b r2, p087dj.b r3) {
                r0 = this;
                r0.<init>()
                r0.f2914a = r1
                r0.f2915b = r2
                r0.f2916c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Di.c.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Di.c$a r5 = (Di.c.a) r5
                dj.b r1 = r5.f2914a
                dj.b r3 = r4.f2914a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                dj.b r1 = r4.f2915b
                dj.b r3 = r5.f2915b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                dj.b r4 = r4.f2916c
                dj.b r5 = r5.f2916c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                dj.b r0 = r2.f2914a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                dj.b r1 = r2.f2915b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                dj.b r2 = r2.f2916c
                int r2 = r2.hashCode()
                int r2 = r2 + r1
                return r2
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PlatformMutabilityMapping(javaClass="
                r0.<init>(r1)
                dj.b r1 = r2.f2914a
                r0.append(r1)
                java.lang.String r1 = ", kotlinReadOnly="
                r0.append(r1)
                dj.b r1 = r2.f2915b
                r0.append(r1)
                java.lang.String r1 = ", kotlinMutable="
                r0.append(r1)
                dj.b r2 = r2.f2916c
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    static {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Ci.f$a r1 = Ci.f.a.f2186c
            dj.c r2 = r1.f2184a
            r0.append(r2)
            r2 = 46
            r0.append(r2)
            java.lang.String r1 = r1.f2185b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Di.c.f2901a = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Ci.f$b r1 = Ci.f.b.f2187c
            dj.c r3 = r1.f2184a
            r0.append(r3)
            r0.append(r2)
            java.lang.String r1 = r1.f2185b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Di.c.f2902b = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Ci.f$d r1 = Ci.f.d.f2189c
            dj.c r3 = r1.f2184a
            r0.append(r3)
            r0.append(r2)
            java.lang.String r1 = r1.f2185b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Di.c.f2903c = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            Ci.f$c r1 = Ci.f.c.f2188c
            dj.c r3 = r1.f2184a
            r0.append(r3)
            r0.append(r2)
            java.lang.String r1 = r1.f2185b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            Di.c.f2904d = r0
            dj.c r0 = new dj.c
            java.lang.String r1 = "kotlin.jvm.functions.FunctionN"
            r0.<init>(r1)
            dj.b r0 = dj.b.a.b(r0)
            Di.c.f2905e = r0
            dj.c r0 = r0.a()
            Di.c.f2906f = r0
            dj.b r0 = p087dj.i.f56933s
            Di.c.f2907g = r0
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            d(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Di.c.f2908h = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Di.c.f2909i = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Di.c.f2910j = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Di.c.f2911k = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Di.c.l = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Di.c.f2912m = r0
            dj.c r0 = Bi.s.a.f1494B
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1502J
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r5 = 0
            r3.<init>(r4, r1, r5)
            Di.c$a r6 = new Di.c$a
            java.lang.Class<java.lang.Iterable> r1 = java.lang.Iterable.class
            dj.b r1 = d(r1)
            r6.<init>(r1, r0, r3)
            dj.c r0 = Bi.s.a.f1493A
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1501I
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r3.<init>(r4, r1, r5)
            Di.c$a r7 = new Di.c$a
            java.lang.Class<java.util.Iterator> r1 = java.util.Iterator.class
            dj.b r1 = d(r1)
            r7.<init>(r1, r0, r3)
            dj.c r0 = Bi.s.a.f1495C
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1503K
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r3.<init>(r4, r1, r5)
            Di.c$a r8 = new Di.c$a
            java.lang.Class<java.util.Collection> r1 = java.util.Collection.class
            dj.b r1 = d(r1)
            r8.<init>(r1, r0, r3)
            dj.c r0 = Bi.s.a.f1496D
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1504L
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r3.<init>(r4, r1, r5)
            Di.c$a r9 = new Di.c$a
            java.lang.Class<java.util.List> r1 = java.util.List.class
            dj.b r1 = d(r1)
            r9.<init>(r1, r0, r3)
            dj.c r0 = Bi.s.a.f1498F
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1506N
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r3.<init>(r4, r1, r5)
            Di.c$a r10 = new Di.c$a
            java.lang.Class<java.util.Set> r1 = java.util.Set.class
            dj.b r1 = d(r1)
            r10.<init>(r1, r0, r3)
            dj.c r0 = Bi.s.a.f1497E
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1505M
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r3.<init>(r4, r1, r5)
            Di.c$a r11 = new Di.c$a
            java.lang.Class<java.util.ListIterator> r1 = java.util.ListIterator.class
            dj.b r1 = d(r1)
            r11.<init>(r1, r0, r3)
            dj.c r0 = Bi.s.a.f1499G
            dj.b r1 = dj.b.a.b(r0)
            dj.c r3 = Bi.s.a.f1507O
            dj.b r4 = new dj.b
            dj.c r12 = r1.f56893a
            dj.c r3 = p087dj.e.a(r3, r12)
            r4.<init>(r12, r3, r5)
            Di.c$a r12 = new Di.c$a
            java.lang.Class<java.util.Map> r3 = java.util.Map.class
            dj.b r3 = d(r3)
            r12.<init>(r3, r1, r4)
            dj.b r0 = dj.b.a.b(r0)
            dj.c r1 = Bi.s.a.f1500H
            dj.d r1 = r1.f56897a
            dj.f r1 = r1.f()
            dj.b r0 = r0.d(r1)
            dj.c r1 = Bi.s.a.f1508P
            dj.b r3 = new dj.b
            dj.c r4 = r0.f56893a
            dj.c r1 = p087dj.e.a(r1, r4)
            r3.<init>(r4, r1, r5)
            Di.c$a r13 = new Di.c$a
            java.lang.Class<java.util.Map$Entry> r1 = java.util.Map.Entry.class
            dj.b r1 = d(r1)
            r13.<init>(r1, r0, r3)
            Di.c$a[] r0 = new Di.c.a[]{r6, r7, r8, r9, r10, r11, r12, r13}
            java.util.List r0 = p042bi.o.t(r0)
            Di.c.f2913n = r0
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            dj.d r3 = Bi.s.a.f1519a
            c(r1, r3)
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            dj.d r3 = Bi.s.a.f1528f
            c(r1, r3)
            java.lang.Class<java.lang.CharSequence> r1 = java.lang.CharSequence.class
            dj.d r3 = Bi.s.a.f1527e
            c(r1, r3)
            java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
            dj.c r3 = Bi.s.a.f1533k
            b(r1, r3)
            java.lang.Class<java.lang.Cloneable> r1 = java.lang.Cloneable.class
            dj.d r3 = Bi.s.a.f1523c
            c(r1, r3)
            java.lang.Class<java.lang.Number> r1 = java.lang.Number.class
            dj.d r3 = Bi.s.a.f1531i
            c(r1, r3)
            java.lang.Class<java.lang.Comparable> r1 = java.lang.Comparable.class
            dj.c r3 = Bi.s.a.l
            b(r1, r3)
            java.lang.Class<java.lang.Enum> r1 = java.lang.Enum.class
            dj.d r3 = Bi.s.a.f1532j
            c(r1, r3)
            java.lang.Class<java.lang.annotation.Annotation> r1 = java.lang.annotation.Annotation.class
            dj.c r3 = Bi.s.a.f1540s
            b(r1, r3)
            java.util.Iterator r0 = r0.iterator()
        L1f8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L23d
            java.lang.Object r1 = r0.next()
            Di.c$a r1 = (Di.c.a) r1
            dj.b r3 = r1.f2914a
            dj.b r4 = r1.f2915b
            a(r3, r4)
            dj.b r1 = r1.f2916c
            dj.c r6 = r1.a()
            dj.d r6 = r6.f56897a
            java.util.HashMap<dj.d, dj.b> r7 = Di.c.f2909i
            r7.put(r6, r3)
            java.util.HashMap<dj.b, dj.b> r3 = Di.c.l
            r3.put(r1, r4)
            java.util.HashMap<dj.b, dj.b> r3 = Di.c.f2912m
            r3.put(r4, r1)
            dj.c r3 = r4.a()
            dj.c r4 = r1.a()
            dj.c r1 = r1.a()
            dj.d r1 = r1.f56897a
            java.util.HashMap<dj.d, dj.c> r6 = Di.c.f2910j
            r6.put(r1, r3)
            dj.d r1 = r3.f56897a
            java.util.HashMap<dj.d, dj.c> r3 = Di.c.f2911k
            r3.put(r1, r4)
            goto L1f8
        L23d:
            lj.c[] r0 = p249lj.c.values()
            int r1 = r0.length
            r3 = r5
        L243:
            if (r3 >= r1) goto L287
            r4 = r0[r3]
            dj.c r6 = r4.q()
            java.lang.String r7 = "getWrapperFqName(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            dj.b r7 = new dj.b
            dj.c r8 = r6.b()
            dj.d r6 = r6.f56897a
            dj.f r6 = r6.f()
            r7.<init>(r8, r6)
            Bi.p r4 = r4.p()
            java.lang.String r6 = "getPrimitiveType(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            dj.c r6 = Bi.s.l
            dj.f r4 = r4.p()
            dj.c r4 = r6.a(r4)
            dj.b r6 = new dj.b
            dj.c r8 = r4.b()
            dj.d r4 = r4.f56897a
            dj.f r4 = r4.f()
            r6.<init>(r8, r4)
            a(r7, r6)
            int r3 = r3 + 1
            goto L243
        L287:
            java.util.LinkedHashSet r0 = Bi.d.f1451a
            java.util.Iterator r0 = r0.iterator()
        L28d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2d2
            java.lang.Object r1 = r0.next()
            dj.b r1 = (p087dj.b) r1
            dj.c r3 = new dj.c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "kotlin.jvm.internal."
            r4.<init>(r6)
            dj.f r6 = r1.f()
            java.lang.String r6 = r6.e()
            r4.append(r6)
            java.lang.String r6 = "CompanionObject"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            dj.b r4 = new dj.b
            dj.c r6 = r3.b()
            dj.d r3 = r3.f56897a
            dj.f r3 = r3.f()
            r4.<init>(r6, r3)
            dj.f r3 = p087dj.h.f56910b
            dj.b r1 = r1.d(r3)
            a(r4, r1)
            goto L28d
        L2d2:
            r0 = r5
        L2d3:
            r1 = 23
            if (r0 >= r1) goto L329
            dj.c r1 = new dj.c
            java.lang.String r3 = "kotlin.jvm.functions.Function"
            java.lang.String r3 = F9.c.a(r0, r3)
            r1.<init>(r3)
            dj.b r3 = new dj.b
            dj.c r4 = r1.b()
            dj.d r1 = r1.f56897a
            dj.f r1 = r1.f()
            r3.<init>(r4, r1)
            dj.b r1 = new dj.b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Function"
            r4.<init>(r6)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            dj.f r4 = p087dj.f.o(r4)
            dj.c r6 = Bi.s.l
            r1.<init>(r6, r4)
            a(r3, r1)
            dj.c r1 = new dj.c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = Di.c.f2902b
            java.lang.String r3 = C3.c0.a(r0, r4, r3)
            r1.<init>(r3)
            dj.b r3 = Di.c.f2907g
            java.util.HashMap<dj.d, dj.b> r4 = Di.c.f2909i
            dj.d r1 = r1.f56897a
            r4.put(r1, r3)
            int r0 = r0 + 1
            goto L2d3
        L329:
            r0 = 22
            if (r5 >= r0) goto L365
            Ci.f$c r0 = Ci.f.c.f2188c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            dj.c r3 = r0.f2184a
            r1.append(r3)
            r1.append(r2)
            java.lang.String r0 = r0.f2185b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            dj.c r1 = new dj.c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r0)
            r3.append(r5)
            java.lang.String r0 = r3.toString()
            r1.<init>(r0)
            dj.b r0 = Di.c.f2907g
            java.util.HashMap<dj.d, dj.b> r3 = Di.c.f2909i
            dj.d r1 = r1.f56897a
            r3.put(r1, r0)
            int r5 = r5 + 1
            goto L329
        L365:
            dj.d r0 = Bi.s.a.f1521b
            dj.c r0 = r0.g()
            java.lang.Class<java.lang.Void> r1 = java.lang.Void.class
            dj.b r1 = d(r1)
            java.util.HashMap<dj.d, dj.b> r2 = Di.c.f2909i
            dj.d r0 = r0.f56897a
            r2.put(r0, r1)
            return
    }

    public static void a(p087dj.b r2, p087dj.b r3) {
            dj.c r0 = r2.a()
            dj.d r0 = r0.f56897a
            java.util.HashMap<dj.d, dj.b> r1 = Di.c.f2908h
            r1.put(r0, r3)
            dj.c r3 = r3.a()
            dj.d r3 = r3.f56897a
            java.util.HashMap<dj.d, dj.b> r0 = Di.c.f2909i
            r0.put(r3, r2)
            return
    }

    public static void b(java.lang.Class r2, p087dj.c r3) {
            dj.b r2 = d(r2)
            java.lang.String r0 = "topLevelFqName"
            kotlin.jvm.internal.l.g(r3, r0)
            dj.b r0 = new dj.b
            dj.c r1 = r3.b()
            dj.d r3 = r3.f56897a
            dj.f r3 = r3.f()
            r0.<init>(r1, r3)
            a(r2, r0)
            return
    }

    public static void c(java.lang.Class r0, p087dj.d r1) {
            dj.c r1 = r1.g()
            b(r0, r1)
            return
    }

    public static p087dj.b d(java.lang.Class r2) {
            boolean r0 = r2.isPrimitive()
            if (r0 != 0) goto La
            boolean r0 = r2.isArray()
        La:
            java.lang.Class r0 = r2.getDeclaringClass()
            if (r0 != 0) goto L2e
            dj.c r0 = new dj.c
            java.lang.String r2 = r2.getCanonicalName()
            java.lang.String r1 = "getCanonicalName(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            dj.b r2 = new dj.b
            dj.c r1 = r0.b()
            dj.d r0 = r0.f56897a
            dj.f r0 = r0.f()
            r2.<init>(r1, r0)
            return r2
        L2e:
            dj.b r0 = d(r0)
            java.lang.String r2 = r2.getSimpleName()
            dj.f r2 = p087dj.f.o(r2)
            dj.b r2 = r0.d(r2)
            return r2
    }

    public static boolean e(p087dj.d r2, java.lang.String r3) {
            java.lang.String r2 = r2.f56900a
            r0 = 0
            boolean r1 = Gj.w.E(r2, r3, r0)
            if (r1 != 0) goto La
            goto L2f
        La:
            int r3 = r3.length()
            java.lang.String r2 = r2.substring(r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r3 = 48
            boolean r3 = Gj.A.c0(r2, r3)
            if (r3 != 0) goto L2f
            java.lang.Integer r2 = Gj.v.q(r2)
            if (r2 == 0) goto L2f
            int r2 = r2.intValue()
            r3 = 23
            if (r2 < r3) goto L2f
            r2 = 1
            return r2
        L2f:
            return r0
    }

    public static p087dj.b f(p087dj.d r1) {
            java.lang.String r0 = "kotlinFqName"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = Di.c.f2901a
            boolean r0 = e(r1, r0)
            if (r0 == 0) goto Le
            goto L16
        Le:
            java.lang.String r0 = Di.c.f2903c
            boolean r0 = e(r1, r0)
            if (r0 == 0) goto L19
        L16:
            dj.b r1 = Di.c.f2905e
            return r1
        L19:
            java.lang.String r0 = Di.c.f2902b
            boolean r0 = e(r1, r0)
            if (r0 == 0) goto L22
            goto L2a
        L22:
            java.lang.String r0 = Di.c.f2904d
            boolean r0 = e(r1, r0)
            if (r0 == 0) goto L2d
        L2a:
            dj.b r1 = Di.c.f2907g
            return r1
        L2d:
            java.util.HashMap<dj.d, dj.b> r0 = Di.c.f2909i
            java.lang.Object r1 = r0.get(r1)
            dj.b r1 = (p087dj.b) r1
            return r1
    }
}
