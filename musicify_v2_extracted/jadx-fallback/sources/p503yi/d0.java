package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.e0 f85721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f85723c;

    public d0(p503yi.e0 r1, int r2, p020ai.k r3) {
            r0 = this;
            r0.<init>()
            r0.f85721a = r1
            r0.f85722b = r2
            r0.f85723c = r3
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            yi.e0 r0 = r4.f85721a
            java.lang.reflect.Type r1 = r0.b()
            boolean r2 = r1 instanceof java.lang.Class
            if (r2 == 0) goto L1d
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r4 = r1.isArray()
            if (r4 == 0) goto L17
            java.lang.Class r4 = r1.getComponentType()
            goto L19
        L17:
            java.lang.Class<java.lang.Object> r4 = java.lang.Object.class
        L19:
            kotlin.jvm.internal.l.d(r4)
            return r4
        L1d:
            boolean r2 = r1 instanceof java.lang.reflect.GenericArrayType
            int r3 = r4.f85722b
            if (r2 == 0) goto L43
            if (r3 != 0) goto L2f
            java.lang.reflect.GenericArrayType r1 = (java.lang.reflect.GenericArrayType) r1
            java.lang.reflect.Type r4 = r1.getGenericComponentType()
            kotlin.jvm.internal.l.d(r4)
            return r4
        L2f:
            yi.h0 r4 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Array type has been queried for a non-0th argument: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.<init>(r0)
            throw r4
        L43:
            boolean r1 = r1 instanceof java.lang.reflect.ParameterizedType
            if (r1 == 0) goto L81
            java.lang.Object r4 = r4.f85723c
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r4 = r4.get(r3)
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            boolean r0 = r4 instanceof java.lang.reflect.WildcardType
            if (r0 != 0) goto L5a
            return r4
        L5a:
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            java.lang.reflect.Type[] r0 = r4.getLowerBounds()
            java.lang.String r1 = "getLowerBounds(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r0 = p042bi.n.S(r0)
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
            if (r0 != 0) goto L7d
            java.lang.reflect.Type[] r4 = r4.getUpperBounds()
            java.lang.String r0 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.Object r4 = p042bi.n.Q(r4)
            r0 = r4
            java.lang.reflect.Type r0 = (java.lang.reflect.Type) r0
        L7d:
            kotlin.jvm.internal.l.d(r0)
            return r0
        L81:
            yi.h0 r4 = new yi.h0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Non-generic type has been queried for arguments: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.<init>(r0)
            throw r4
    }
}
