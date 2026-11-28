package Ci;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ci.g f2190c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Ci.f> f2191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f2192b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Ci.f f2193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2194b;

        public a(Ci.f r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f2193a = r1
                r0.f2194b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof Ci.g.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                Ci.g$a r5 = (Ci.g.a) r5
                Ci.f r1 = r5.f2193a
                Ci.f r3 = r4.f2193a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r4 = r4.f2194b
                int r5 = r5.f2194b
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                Ci.f r0 = r1.f2193a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r1.f2194b
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "KindWithArity(kind="
                r0.<init>(r1)
                Ci.f r1 = r2.f2193a
                r0.append(r1)
                java.lang.String r1 = ", arity="
                r0.append(r1)
                int r2 = r2.f2194b
                r1 = 41
                java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
                return r2
        }
    }

    static {
            Ci.g r0 = new Ci.g
            r1 = 4
            Ci.f[] r1 = new Ci.f[r1]
            Ci.f$a r2 = Ci.f.a.f2186c
            r3 = 0
            r1[r3] = r2
            Ci.f$d r2 = Ci.f.d.f2189c
            r3 = 1
            r1[r3] = r2
            Ci.f$b r2 = Ci.f.b.f2187c
            r3 = 2
            r1[r3] = r2
            Ci.f$c r2 = Ci.f.c.f2188c
            r3 = 3
            r1[r3] = r2
            java.util.List r1 = p042bi.o.t(r1)
            r0.<init>(r1)
            Ci.g.f2190c = r0
            return
    }

    public g(java.util.List<? extends Ci.f> r5) {
            r4 = this;
            r4.<init>()
            r4.f2191a = r5
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Iterator r5 = r5.iterator()
        L10:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L33
            java.lang.Object r1 = r5.next()
            r2 = r1
            Ci.f r2 = (Ci.f) r2
            dj.c r2 = r2.f2184a
            java.lang.Object r3 = r0.get(r2)
            if (r3 != 0) goto L2d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0.put(r2, r3)
        L2d:
            java.util.List r3 = (java.util.List) r3
            r3.add(r1)
            goto L10
        L33:
            r4.f2192b = r0
            return
    }

    public final Ci.g.a a(p087dj.c r8, java.lang.String r9) {
            r7 = this;
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "className"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.LinkedHashMap r7 = r7.f2192b
            java.lang.Object r7 = r7.get(r8)
            java.util.List r7 = (java.util.List) r7
            r8 = 0
            if (r7 != 0) goto L16
            goto L6e
        L16:
            java.util.Iterator r7 = r7.iterator()
        L1a:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r7.next()
            Ci.f r0 = (Ci.f) r0
            java.lang.String r1 = r0.f2185b
            r2 = 0
            boolean r1 = Gj.w.E(r9, r1, r2)
            if (r1 == 0) goto L1a
            java.lang.String r1 = r0.f2185b
            int r1 = r1.length()
            java.lang.String r1 = r9.substring(r1)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            int r3 = r1.length()
            if (r3 != 0) goto L46
        L44:
            r1 = r8
            goto L63
        L46:
            int r3 = r1.length()
            r4 = r2
        L4b:
            if (r2 >= r3) goto L5f
            char r5 = r1.charAt(r2)
            int r5 = r5 + (-48)
            if (r5 < 0) goto L44
            r6 = 10
            if (r5 >= r6) goto L44
            int r4 = r4 * 10
            int r4 = r4 + r5
            int r2 = r2 + 1
            goto L4b
        L5f:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L63:
            if (r1 == 0) goto L1a
            int r7 = r1.intValue()
            Ci.g$a r8 = new Ci.g$a
            r8.<init>(r0, r7)
        L6e:
            return r8
    }
}
