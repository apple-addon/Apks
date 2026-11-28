package p422ud;

/* JADX INFO: renamed from: ud.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6307e extends p422ud.g {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient java.lang.reflect.Field f76761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p422ud.C6307e.a f76762e;

    /* JADX INFO: renamed from: ud.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Class<?> f76763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f76764b;
    }

    public C6307e(p422ud.D r1, java.lang.reflect.Field r2, L4.h r3) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f76761d = r2
            return
    }

    public C6307e(p422ud.C6307e.a r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r0)
            r1.f76761d = r0
            r1.f76762e = r2
            return
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Class<?> T0() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f76761d
            java.lang.Class r0 = r0.getType()
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p303od.g V0() {
            r1 = this;
            java.lang.reflect.Field r0 = r1.f76761d
            java.lang.reflect.Type r0 = r0.getGenericType()
            ud.D r1 = r1.f76770b
            od.g r1 = r1.J(r0)
            return r1
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 1
            if (r3 != r2) goto L4
            return r0
        L4:
            java.lang.Class<ud.e> r1 = p422ud.C6307e.class
            boolean r1 = Bd.g.k(r1, r3)
            if (r1 == 0) goto L15
            ud.e r3 = (p422ud.C6307e) r3
            java.lang.reflect.Field r3 = r3.f76761d
            java.lang.reflect.Field r2 = r2.f76761d
            if (r3 != r2) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String getName() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f76761d
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Class<?> h1() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f76761d
            java.lang.Class r0 = r0.getDeclaringClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f76761d
            java.lang.String r0 = r0.getName()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.reflect.Member j1() {
            r0 = this;
            java.lang.reflect.Field r0 = r0.f76761d
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Object k1(java.lang.Object r4) throws java.lang.IllegalArgumentException {
            r3 = this;
            java.lang.reflect.Field r0 = r3.f76761d     // Catch: java.lang.IllegalAccessException -> L7
            java.lang.Object r3 = r0.get(r4)     // Catch: java.lang.IllegalAccessException -> L7
            return r3
        L7:
            r4 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to getValue() for field "
            r1.<init>(r2)
            java.lang.String r3 = r3.i1()
            r1.append(r3)
            java.lang.String r3 = ": "
            r1.append(r3)
            java.lang.String r3 = r4.getMessage()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3, r4)
            throw r0
    }

    @Override // p422ud.g
    public final p082de.AbstractC4927f n1(L4.h r3) {
            r2 = this;
            ud.e r0 = new ud.e
            ud.D r1 = r2.f76770b
            java.lang.reflect.Field r2 = r2.f76761d
            r0.<init>(r1, r2, r3)
            return r0
    }

    public java.lang.Object readResolve() {
            r4 = this;
            ud.e$a r4 = r4.f76762e
            java.lang.Class<?> r0 = r4.f76763a
            java.lang.String r1 = r4.f76764b     // Catch: java.lang.Exception -> L1b
            java.lang.reflect.Field r1 = r0.getDeclaredField(r1)     // Catch: java.lang.Exception -> L1b
            boolean r2 = r1.isAccessible()     // Catch: java.lang.Exception -> L1b
            if (r2 != 0) goto L14
            r2 = 0
            Bd.g.c(r1, r2)     // Catch: java.lang.Exception -> L1b
        L14:
            ud.e r2 = new ud.e     // Catch: java.lang.Exception -> L1b
            r3 = 0
            r2.<init>(r3, r1, r3)     // Catch: java.lang.Exception -> L1b
            return r2
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not find method '"
            r2.<init>(r3)
            java.lang.String r4 = r4.f76764b
            r2.append(r4)
            java.lang.String r4 = "' from Class '"
            r2.append(r4)
            java.lang.String r4 = r0.getName()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[field "
            r0.<init>(r1)
            java.lang.String r2 = r2.i1()
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public java.lang.Object writeReplace() {
            r3 = this;
            ud.e r0 = new ud.e
            ud.e$a r1 = new ud.e$a
            r1.<init>()
            java.lang.reflect.Field r3 = r3.f76761d
            java.lang.Class r2 = r3.getDeclaringClass()
            r1.f76763a = r2
            java.lang.String r3 = r3.getName()
            r1.f76764b = r3
            r0.<init>(r1)
            return r0
    }
}
