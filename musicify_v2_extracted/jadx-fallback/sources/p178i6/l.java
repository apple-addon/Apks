package p178i6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements java.lang.Iterable<kotlin.Pair<? extends java.lang.String, ? extends i6.l.b>>, p328pi.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p178i6.l f59650b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<java.lang.String, i6.l.b> f59651a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.LinkedHashMap f59652a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.f59652a = r0
                return
        }

        public a(p178i6.l r1) {
                r0 = this;
                r0.<init>()
                java.util.Map<java.lang.String, i6.l$b> r1 = r1.f59651a
                java.util.LinkedHashMap r1 = p042bi.H.B(r1)
                r0.f59652a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f59653a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f59654b;

        public b(java.lang.Object r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f59653a = r1
                r0.f59654b = r2
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof i6.l.b
                if (r1 == 0) goto L1f
                i6.l$b r4 = (i6.l.b) r4
                java.lang.Object r1 = r4.f59653a
                java.lang.Object r2 = r3.f59653a
                boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                if (r1 == 0) goto L1f
                java.lang.String r3 = r3.f59654b
                java.lang.String r4 = r4.f59654b
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 == 0) goto L1f
                return r0
            L1f:
                r3 = 0
                return r3
        }

        public final int hashCode() {
                r2 = this;
                r0 = 0
                java.lang.Object r1 = r2.f59653a
                if (r1 == 0) goto La
                int r1 = r1.hashCode()
                goto Lb
            La:
                r1 = r0
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r2.f59654b
                if (r2 == 0) goto L15
                int r0 = r2.hashCode()
            L15:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Entry(value="
                r0.<init>(r1)
                java.lang.Object r1 = r2.f59653a
                r0.append(r1)
                java.lang.String r1 = ", memoryCacheKey="
                r0.append(r1)
                java.lang.String r2 = r2.f59654b
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    static {
            i6.l r0 = new i6.l
            r0.<init>()
            p178i6.l.f59650b = r0
            return
    }

    public l() {
            r1 = this;
            bi.y r0 = p042bi.y.f36259a
            r1.<init>(r0)
            return
    }

    public l(java.util.Map<java.lang.String, i6.l.b> r1) {
            r0 = this;
            r0.<init>()
            r0.f59651a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r2 != r3) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof p178i6.l
            if (r1 == 0) goto L15
            i6.l r3 = (p178i6.l) r3
            java.util.Map<java.lang.String, i6.l$b> r3 = r3.f59651a
            java.util.Map<java.lang.String, i6.l$b> r2 = r2.f59651a
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, i6.l$b> r0 = r0.f59651a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<kotlin.Pair<? extends java.lang.String, ? extends i6.l.b>> iterator() {
            r4 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.Map<java.lang.String, i6.l$b> r4 = r4.f59651a
            int r1 = r4.size()
            r0.<init>(r1)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L13:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            i6.l$b r1 = (i6.l.b) r1
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r1)
            r0.add(r3)
            goto L13
        L34:
            java.util.Iterator r4 = r0.iterator()
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Parameters(entries="
            r0.<init>(r1)
            java.util.Map<java.lang.String, i6.l$b> r2 = r2.f59651a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
