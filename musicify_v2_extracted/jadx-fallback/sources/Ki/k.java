package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Ki.G implements Ui.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Type f11248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ki.G f11249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p042bi.x f11250c;

    public k(java.lang.reflect.Type r4) {
            r3 = this;
            r3.<init>()
            r3.f11248a = r4
            boolean r0 = r4 instanceof java.lang.reflect.GenericArrayType
            if (r0 == 0) goto L51
            java.lang.reflect.GenericArrayType r4 = (java.lang.reflect.GenericArrayType) r4
            java.lang.reflect.Type r4 = r4.getGenericComponentType()
            java.lang.String r0 = "getGenericComponentType(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r0 = r4 instanceof java.lang.Class
            if (r0 == 0) goto L28
            r1 = r4
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isPrimitive()
            if (r2 == 0) goto L28
            Ki.E r4 = new Ki.E
            r4.<init>(r1)
            goto L96
        L28:
            boolean r1 = r4 instanceof java.lang.reflect.GenericArrayType
            if (r1 != 0) goto L4b
            if (r0 == 0) goto L38
            r0 = r4
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L38
            goto L4b
        L38:
            boolean r0 = r4 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L45
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            r0.<init>(r4)
        L43:
            r4 = r0
            goto L96
        L45:
            Ki.v r0 = new Ki.v
            r0.<init>(r4)
            goto L43
        L4b:
            Ki.k r0 = new Ki.k
            r0.<init>(r4)
            goto L43
        L51:
            boolean r0 = r4 instanceof java.lang.Class
            if (r0 == 0) goto L9d
            r0 = r4
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r1 = r0.isArray()
            if (r1 == 0) goto L9d
            java.lang.Class r4 = r0.getComponentType()
            java.lang.String r0 = "getComponentType(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r0 = r4.isPrimitive()
            if (r0 == 0) goto L73
            Ki.E r0 = new Ki.E
            r0.<init>(r4)
            goto L43
        L73:
            boolean r0 = r4 instanceof java.lang.reflect.GenericArrayType
            if (r0 != 0) goto L90
            boolean r0 = r4.isArray()
            if (r0 == 0) goto L7e
            goto L90
        L7e:
            boolean r0 = r4 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L8a
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            r0.<init>(r4)
            goto L43
        L8a:
            Ki.v r0 = new Ki.v
            r0.<init>(r4)
            goto L43
        L90:
            Ki.k r0 = new Ki.k
            r0.<init>(r4)
            goto L43
        L96:
            r3.f11249b = r4
            bi.x r4 = p042bi.x.f36258a
            r3.f11250c = r4
            return
        L9d:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Not an array type ("
            r0.<init>(r1)
            java.lang.Class r1 = r4.getClass()
            r0.append(r1)
            java.lang.String r1 = "): "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.<init>(r4)
            throw r3
    }

    @Override // Ki.G
    public final java.lang.reflect.Type H() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f11248a
            return r0
    }

    @Override // Ui.d
    public final java.util.Collection<Ui.InterfaceC2500a> getAnnotations() {
            r0 = this;
            bi.x r0 = r0.f11250c
            return r0
    }

    @Override // Ui.f
    public final Ki.G u() {
            r0 = this;
            Ki.G r0 = r0.f11249b
            return r0
    }
}
