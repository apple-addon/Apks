package p422ud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends p422ud.l {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient java.lang.reflect.Method f76772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.Class<?>[] f76773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ud.h.a f76774g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.io.Serializable {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.Class<?> f76775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f76776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.Class<?>[] f76777c;
    }

    public h(p422ud.D r1, java.lang.reflect.Method r2, L4.h r3, L4.h[] r4) {
            r0 = this;
            r0.<init>(r1, r3, r4)
            if (r2 == 0) goto L8
            r0.f76772e = r2
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Cannot construct AnnotatedMethod with null Method"
            r0.<init>(r1)
            throw r0
    }

    public h(ud.h.a r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0, r0, r0)
            r1.f76772e = r0
            r1.f76774g = r2
            return
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.Class<?> T0() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f76772e
            java.lang.Class r0 = r0.getReturnType()
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p303od.g V0() {
            r1 = this;
            java.lang.reflect.Method r0 = r1.f76772e
            java.lang.reflect.Type r0 = r0.getGenericReturnType()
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
            java.lang.Class<ud.h> r1 = p422ud.h.class
            boolean r1 = Bd.g.k(r1, r3)
            if (r1 == 0) goto L15
            ud.h r3 = (p422ud.h) r3
            java.lang.reflect.Method r3 = r3.f76772e
            java.lang.reflect.Method r2 = r2.f76772e
            if (r3 != r2) goto L15
            return r0
        L15:
            r2 = 0
            return r2
    }

    @Override // p082de.AbstractC4927f
    public final java.lang.String getName() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f76772e
            java.lang.String r0 = r0.getName()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Class<?> h1() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f76772e
            java.lang.Class r0 = r0.getDeclaringClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f76772e
            java.lang.String r0 = r0.getName()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p422ud.g
    public final java.lang.String i1() {
            r1 = this;
            java.lang.String r0 = super.i1()
            java.lang.Class[] r1 = r1.r1()
            int r1 = r1.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            java.lang.String r0 = "%s(%d params)"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }

    @Override // p422ud.g
    public final java.lang.reflect.Member j1() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f76772e
            return r0
    }

    @Override // p422ud.g
    public final java.lang.Object k1(java.lang.Object r4) throws java.lang.IllegalArgumentException {
            r3 = this;
            java.lang.reflect.Method r0 = r3.f76772e     // Catch: java.lang.Throwable -> L8
            r1 = 0
            java.lang.Object r3 = r0.invoke(r4, r1)     // Catch: java.lang.Throwable -> L8
            return r3
        L8:
            r4 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to getValue() with method "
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
    public final p082de.AbstractC4927f n1(L4.h r4) {
            r3 = this;
            ud.h r0 = new ud.h
            L4.h[] r1 = r3.f76786d
            ud.D r2 = r3.f76770b
            java.lang.reflect.Method r3 = r3.f76772e
            r0.<init>(r2, r3, r4, r1)
            return r0
    }

    @Override // p422ud.l
    public final p303od.g q1(int r3) {
            r2 = this;
            java.lang.reflect.Method r0 = r2.f76772e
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

    public final java.lang.Class<?>[] r1() {
            r1 = this;
            java.lang.Class<?>[] r0 = r1.f76773f
            if (r0 != 0) goto Lc
            java.lang.reflect.Method r0 = r1.f76772e
            java.lang.Class[] r0 = r0.getParameterTypes()
            r1.f76773f = r0
        Lc:
            java.lang.Class<?>[] r1 = r1.f76773f
            return r1
    }

    public java.lang.Object readResolve() {
            r4 = this;
            ud.h$a r4 = r4.f76774g
            java.lang.Class<?> r0 = r4.f76775a
            java.lang.String r1 = r4.f76776b     // Catch: java.lang.Exception -> L1d
            java.lang.Class<?>[] r2 = r4.f76777c     // Catch: java.lang.Exception -> L1d
            java.lang.reflect.Method r1 = r0.getDeclaredMethod(r1, r2)     // Catch: java.lang.Exception -> L1d
            boolean r2 = r1.isAccessible()     // Catch: java.lang.Exception -> L1d
            if (r2 != 0) goto L16
            r2 = 0
            Bd.g.c(r1, r2)     // Catch: java.lang.Exception -> L1d
        L16:
            ud.h r2 = new ud.h     // Catch: java.lang.Exception -> L1d
            r3 = 0
            r2.<init>(r3, r1, r3, r3)     // Catch: java.lang.Exception -> L1d
            return r2
        L1d:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not find method '"
            r2.<init>(r3)
            java.lang.String r4 = r4.f76776b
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
            java.lang.String r1 = "[method "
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
            ud.h r0 = new ud.h
            ud.h$a r1 = new ud.h$a
            r1.<init>()
            java.lang.reflect.Method r3 = r3.f76772e
            java.lang.Class r2 = r3.getDeclaringClass()
            r1.f76775a = r2
            java.lang.String r2 = r3.getName()
            r1.f76776b = r2
            java.lang.Class[] r3 = r3.getParameterTypes()
            r1.f76777c = r3
            r0.<init>(r1)
            return r0
    }
}
