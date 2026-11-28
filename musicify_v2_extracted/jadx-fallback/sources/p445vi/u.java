package p445vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements java.lang.reflect.ParameterizedType, java.lang.reflect.Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f77891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.reflect.Type f77892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.reflect.Type[] f77893c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.reflect.Type, java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final vi.u.a f77894a = null;

        static {
                vi.u$a r0 = new vi.u$a
                java.lang.String r4 = "typeToString(Ljava/lang/reflect/Type;)Ljava/lang/String;"
                r5 = 1
                r1 = 1
                java.lang.Class<vi.w> r2 = p445vi.w.class
                java.lang.String r3 = "typeToString"
                r0.<init>(r1, r2, r3, r4, r5)
                vi.u.a.f77894a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.String invoke(java.lang.reflect.Type r1) {
                r0 = this;
                java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = p445vi.w.a(r1)
                return r0
        }
    }

    public u(java.lang.Class r1, java.lang.reflect.Type r2, java.util.ArrayList r3) {
            r0 = this;
            r0.<init>()
            r0.f77891a = r1
            r0.f77892b = r2
            r1 = 0
            java.lang.reflect.Type[] r1 = new java.lang.reflect.Type[r1]
            java.lang.Object[] r1 = r3.toArray(r1)
            java.lang.reflect.Type[] r1 = (java.lang.reflect.Type[]) r1
            r0.f77893c = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L2c
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type r0 = r3.getRawType()
            java.lang.Class<?> r1 = r2.f77891a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.reflect.Type r0 = r2.f77892b
            java.lang.reflect.Type r1 = r3.getOwnerType()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L2c
            java.lang.reflect.Type[] r3 = r3.getActualTypeArguments()
            java.lang.reflect.Type[] r2 = r2.f77893c
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L2c
            r2 = 1
            return r2
        L2c:
            r2 = 0
            return r2
    }

    @Override // java.lang.reflect.ParameterizedType
    public final java.lang.reflect.Type[] getActualTypeArguments() {
            r0 = this;
            java.lang.reflect.Type[] r0 = r0.f77893c
            return r0
    }

    @Override // java.lang.reflect.ParameterizedType
    public final java.lang.reflect.Type getOwnerType() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f77892b
            return r0
    }

    @Override // java.lang.reflect.ParameterizedType
    public final java.lang.reflect.Type getRawType() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f77891a
            return r0
    }

    @Override // java.lang.reflect.Type
    public final java.lang.String getTypeName() {
            r7 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class<?> r0 = r7.f77891a
            java.lang.reflect.Type r2 = r7.f77892b
            if (r2 == 0) goto L1f
            java.lang.String r2 = p445vi.w.a(r2)
            r1.append(r2)
            java.lang.String r2 = "$"
            r1.append(r2)
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            goto L26
        L1f:
            java.lang.String r0 = p445vi.w.a(r0)
            r1.append(r0)
        L26:
            java.lang.reflect.Type[] r0 = r7.f77893c
            int r7 = r0.length
            if (r7 != 0) goto L2c
            goto L39
        L2c:
            vi.u$a r6 = vi.u.a.f77894a
            java.lang.String r4 = ">"
            java.lang.String r5 = "..."
            java.lang.String r2 = ", "
            java.lang.String r3 = "<"
            p042bi.n.Z(r0, r1, r2, r3, r4, r5, r6)
        L39:
            java.lang.String r7 = r1.toString()
            return r7
    }

    public final int hashCode() {
            r2 = this;
            java.lang.Class<?> r0 = r2.f77891a
            int r0 = r0.hashCode()
            java.lang.reflect.Type r1 = r2.f77892b
            if (r1 == 0) goto Lf
            int r1 = r1.hashCode()
            goto L10
        Lf:
            r1 = 0
        L10:
            r0 = r0 ^ r1
            java.lang.reflect.Type[] r2 = r2.f77893c
            int r2 = java.util.Arrays.hashCode(r2)
            r2 = r2 ^ r0
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.getTypeName()
            return r0
    }
}
