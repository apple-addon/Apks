package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends Ki.B implements Ui.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Method f11214a;

    public C(java.lang.reflect.Method r2) {
            r1 = this;
            java.lang.String r0 = "member"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11214a = r2
            return
    }

    @Override // Ui.q
    public final boolean F() {
            r3 = this;
            java.lang.reflect.Method r3 = r3.f11214a
            java.lang.Object r3 = r3.getDefaultValue()
            r0 = 0
            if (r3 == 0) goto L4a
            java.lang.Class r1 = r3.getClass()
            java.util.List<vi.d<? extends java.lang.Object>> r2 = Ki.C1633f.f11240a
            java.lang.Class<java.lang.Enum> r2 = java.lang.Enum.class
            boolean r1 = r2.isAssignableFrom(r1)
            if (r1 == 0) goto L20
            Ki.y r1 = new Ki.y
            java.lang.Enum r3 = (java.lang.Enum) r3
            r1.<init>(r0, r3)
        L1e:
            r0 = r1
            goto L4a
        L20:
            boolean r1 = r3 instanceof java.lang.annotation.Annotation
            if (r1 == 0) goto L2c
            Ki.i r1 = new Ki.i
            java.lang.annotation.Annotation r3 = (java.lang.annotation.Annotation) r3
            r1.<init>(r0, r3)
            goto L1e
        L2c:
            boolean r1 = r3 instanceof java.lang.Object[]
            if (r1 == 0) goto L38
            Ki.j r1 = new Ki.j
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            r1.<init>(r0, r3)
            goto L1e
        L38:
            boolean r1 = r3 instanceof java.lang.Class
            if (r1 == 0) goto L44
            Ki.u r1 = new Ki.u
            java.lang.Class r3 = (java.lang.Class) r3
            r1.<init>(r0, r3)
            goto L1e
        L44:
            Ki.A r1 = new Ki.A
            r1.<init>(r0, r3)
            goto L1e
        L4a:
            if (r0 == 0) goto L4e
            r3 = 1
            return r3
        L4e:
            r3 = 0
            return r3
    }

    @Override // Ki.B
    public final java.lang.reflect.Member H() {
            r0 = this;
            java.lang.reflect.Method r0 = r0.f11214a
            return r0
    }

    @Override // Ui.q
    public final java.util.List<Ui.z> g() {
            r4 = this;
            java.lang.reflect.Method r0 = r4.f11214a
            java.lang.reflect.Type[] r1 = r0.getGenericParameterTypes()
            java.lang.String r2 = "getGenericParameterTypes(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.annotation.Annotation[][] r2 = r0.getParameterAnnotations()
            java.lang.String r3 = "getParameterAnnotations(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.annotation.Annotation[][] r2 = (java.lang.annotation.Annotation[][]) r2
            boolean r0 = r0.isVarArgs()
            java.util.ArrayList r4 = r4.I(r1, r2, r0)
            return r4
    }

    @Override // Ui.y
    public final java.util.ArrayList getTypeParameters() {
            r5 = this;
            java.lang.reflect.Method r5 = r5.f11214a
            java.lang.reflect.TypeVariable[] r5 = r5.getTypeParameters()
            java.lang.String r0 = "getTypeParameters(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r5.length
            r0.<init>(r1)
            int r1 = r5.length
            r2 = 0
        L13:
            if (r2 >= r1) goto L22
            r3 = r5[r2]
            Ki.H r4 = new Ki.H
            r4.<init>(r3)
            r0.add(r4)
            int r2 = r2 + 1
            goto L13
        L22:
            return r0
    }

    @Override // Ui.q
    public final Ki.G y() {
            r3 = this;
            java.lang.reflect.Method r3 = r3.f11214a
            java.lang.reflect.Type r3 = r3.getGenericReturnType()
            java.lang.String r0 = "getGenericReturnType(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L1e
            r1 = r3
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isPrimitive()
            if (r2 == 0) goto L1e
            Ki.E r3 = new Ki.E
            r3.<init>(r1)
            return r3
        L1e:
            boolean r1 = r3 instanceof java.lang.reflect.GenericArrayType
            if (r1 != 0) goto L40
            if (r0 == 0) goto L2e
            r0 = r3
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L2e
            goto L40
        L2e:
            boolean r0 = r3 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L3a
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r3 = (java.lang.reflect.WildcardType) r3
            r0.<init>(r3)
            return r0
        L3a:
            Ki.v r0 = new Ki.v
            r0.<init>(r3)
            return r0
        L40:
            Ki.k r0 = new Ki.k
            r0.<init>(r3)
            return r0
    }
}
