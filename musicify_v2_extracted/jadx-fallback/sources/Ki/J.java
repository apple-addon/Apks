package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class J extends Ki.G implements Ui.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.WildcardType f11224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p042bi.x f11225b;

    public J(java.lang.reflect.WildcardType r1) {
            r0 = this;
            r0.<init>()
            r0.f11224a = r1
            bi.x r1 = p042bi.x.f36258a
            r0.f11225b = r1
            return
    }

    @Override // Ui.A
    public final boolean E() {
            r1 = this;
            java.lang.reflect.WildcardType r1 = r1.f11224a
            java.lang.reflect.Type[] r1 = r1.getUpperBounds()
            java.lang.String r0 = "getUpperBounds(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            java.lang.Object r1 = p042bi.n.S(r1)
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            r1 = r1 ^ 1
            return r1
    }

    @Override // Ki.G
    public final java.lang.reflect.Type H() {
            r0 = this;
            java.lang.reflect.WildcardType r0 = r0.f11224a
            return r0
    }

    @Override // Ui.d
    public final java.util.Collection<Ui.InterfaceC2500a> getAnnotations() {
            r0 = this;
            bi.x r0 = r0.f11225b
            return r0
    }

    @Override // Ui.A
    public final Ki.G m() {
            r4 = this;
            java.lang.reflect.WildcardType r4 = r4.f11224a
            java.lang.reflect.Type[] r0 = r4.getUpperBounds()
            java.lang.reflect.Type[] r1 = r4.getLowerBounds()
            int r2 = r0.length
            r3 = 1
            if (r2 > r3) goto Lab
            int r2 = r1.length
            if (r2 > r3) goto Lab
            int r4 = r1.length
            if (r4 != r3) goto L5a
            java.lang.Object r4 = p042bi.n.f0(r1)
            java.lang.String r0 = "single(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            boolean r0 = r4 instanceof java.lang.Class
            if (r0 == 0) goto L32
            r1 = r4
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isPrimitive()
            if (r2 == 0) goto L32
            Ki.E r4 = new Ki.E
            r4.<init>(r1)
            return r4
        L32:
            boolean r1 = r4 instanceof java.lang.reflect.GenericArrayType
            if (r1 != 0) goto L54
            if (r0 == 0) goto L42
            r0 = r4
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L42
            goto L54
        L42:
            boolean r0 = r4 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L4e
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            r0.<init>(r4)
            return r0
        L4e:
            Ki.v r0 = new Ki.v
            r0.<init>(r4)
            return r0
        L54:
            Ki.k r0 = new Ki.k
            r0.<init>(r4)
            return r0
        L5a:
            int r4 = r0.length
            if (r4 != r3) goto La9
            java.lang.Object r4 = p042bi.n.f0(r0)
            java.lang.reflect.Type r4 = (java.lang.reflect.Type) r4
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
            if (r0 != 0) goto La9
            kotlin.jvm.internal.l.d(r4)
            boolean r0 = r4 instanceof java.lang.Class
            if (r0 == 0) goto L81
            r1 = r4
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r2 = r1.isPrimitive()
            if (r2 == 0) goto L81
            Ki.E r4 = new Ki.E
            r4.<init>(r1)
            return r4
        L81:
            boolean r1 = r4 instanceof java.lang.reflect.GenericArrayType
            if (r1 != 0) goto La3
            if (r0 == 0) goto L91
            r0 = r4
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isArray()
            if (r0 == 0) goto L91
            goto La3
        L91:
            boolean r0 = r4 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L9d
            Ki.J r0 = new Ki.J
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            r0.<init>(r4)
            return r0
        L9d:
            Ki.v r0 = new Ki.v
            r0.<init>(r4)
            return r0
        La3:
            Ki.k r0 = new Ki.k
            r0.<init>(r4)
            return r0
        La9:
            r4 = 0
            return r4
        Lab:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Wildcard types with many bounds are not yet supported: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
    }
}
