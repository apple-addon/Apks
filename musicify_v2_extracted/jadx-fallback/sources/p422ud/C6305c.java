package p422ud;

/* JADX INFO: renamed from: ud.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6305c extends p422ud.l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.reflect.Constructor<?> f76755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p422ud.C6305c.a f76756f;

    /* JADX INFO: renamed from: ud.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Class<?> f76757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.Class<?>[] f76758b;
    }

    public C6305c(p422ud.D r1, java.lang.reflect.Constructor<?> r2, L4.h r3, L4.h[] r4) {
            r0 = this;
            r0.<init>(r1, r3, r4)
            if (r2 == 0) goto L8
            r0.f76755e = r2
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Null constructor not allowed"
            r0.<init>(r1)
            throw r0
    }

    public C6305c(p422ud.C6305c.a r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r0, r0)
            r1.f76755e = r0
            r1.f76756f = r2
            return
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Class<?> T0() {
            r0 = this;
            java.lang.reflect.Constructor<?> r0 = r0.f76755e
            java.lang.Class r0 = r0.getDeclaringClass()
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p303od.g V0() {
            r1 = this;
            java.lang.reflect.Constructor<?> r0 = r1.f76755e
            java.lang.Class r0 = r0.getDeclaringClass()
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
            java.lang.Class<ud.c> r1 = p422ud.C6305c.class
            boolean r1 = Bd.g.k(r1, r3)
            if (r1 == 0) goto L15
            ud.c r3 = (p422ud.C6305c) r3
            java.lang.reflect.Constructor<?> r3 = r3.f76755e
            java.lang.reflect.Constructor<?> r2 = r2.f76755e
            if (r3 != r2) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String getName() {
            r0 = this;
            java.lang.reflect.Constructor<?> r0 = r0.f76755e
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Class<?> h1() {
            r0 = this;
            java.lang.reflect.Constructor<?> r0 = r0.f76755e
            java.lang.Class r0 = r0.getDeclaringClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Constructor<?> r0 = r0.f76755e
            java.lang.String r0 = r0.getName()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.reflect.Member j1() {
            r0 = this;
            java.lang.reflect.Constructor<?> r0 = r0.f76755e
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Object k1(java.lang.Object r2) throws java.lang.UnsupportedOperationException {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.reflect.Constructor<?> r1 = r1.f76755e
            java.lang.Class r1 = r1.getDeclaringClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "Cannot call getValue() on constructor of "
            java.lang.String r1 = r0.concat(r1)
            r2.<init>(r1)
            throw r2
    }

    @Override // p422ud.g
    public final p082de.AbstractC4927f n1(L4.h r4) {
            r3 = this;
            ud.c r0 = new ud.c
            L4.h[] r1 = r3.f76786d
            ud.D r2 = r3.f76770b
            java.lang.reflect.Constructor<?> r3 = r3.f76755e
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    @Override // p422ud.l
    public final p303od.g q1(int r3) {
            r2 = this;
            java.lang.reflect.Constructor<?> r0 = r2.f76755e
            java.lang.reflect.Type[] r0 = r0.getGenericParameterTypes()
            int r1 = r0.length
            if (r3 < r1) goto Lb
            r2 = 0
            return r2
        Lb:
            ud.D r2 = r2.f76770b
            r3 = r0[r3]
            od.g r2 = r2.J(r3)
            return r2
    }

    public java.lang.Object readResolve() {
            r4 = this;
            ud.c$a r4 = r4.f76756f
            java.lang.Class<?> r0 = r4.f76757a
            java.lang.Class<?>[] r1 = r4.f76758b     // Catch: java.lang.Exception -> L1b
            java.lang.reflect.Constructor r1 = r0.getDeclaredConstructor(r1)     // Catch: java.lang.Exception -> L1b
            boolean r2 = r1.isAccessible()     // Catch: java.lang.Exception -> L1b
            if (r2 != 0) goto L14
            r2 = 0
            Bd.g.c(r1, r2)     // Catch: java.lang.Exception -> L1b
        L14:
            ud.c r2 = new ud.c     // Catch: java.lang.Exception -> L1b
            r3 = 0
            r2.<init>(r3, r1, r3, r3)     // Catch: java.lang.Exception -> L1b
            return r2
        L1b:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not find constructor with "
            r2.<init>(r3)
            java.lang.Class<?>[] r4 = r4.f76758b
            int r4 = r4.length
            r2.append(r4)
            java.lang.String r4 = " args from Class '"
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
            java.lang.String r1 = "[constructor for "
            r0.<init>(r1)
            java.lang.reflect.Constructor<?> r1 = r2.f76755e
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ", annotations: "
            r0.append(r1)
            L4.h r2 = r2.f76771c
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public java.lang.Object writeReplace() {
            r3 = this;
            ud.c r0 = new ud.c
            ud.c$a r1 = new ud.c$a
            r1.<init>()
            java.lang.reflect.Constructor<?> r3 = r3.f76755e
            java.lang.Class r2 = r3.getDeclaringClass()
            r1.f76757a = r2
            java.lang.Class[] r3 = r3.getParameterTypes()
            r1.f76758b = r3
            r0.<init>(r1)
            return r0
    }
}
