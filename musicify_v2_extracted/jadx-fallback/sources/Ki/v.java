package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends Ki.G implements Ui.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.reflect.Type f11262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ki.x f11263b;

    public v(java.lang.reflect.Type r3) {
            r2 = this;
            java.lang.String r0 = "reflectType"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            r2.f11262a = r3
            boolean r0 = r3 instanceof java.lang.Class
            if (r0 == 0) goto L16
            Ki.t r0 = new Ki.t
            java.lang.Class r3 = (java.lang.Class) r3
            r0.<init>(r3)
            goto L38
        L16:
            boolean r0 = r3 instanceof java.lang.reflect.TypeVariable
            if (r0 == 0) goto L22
            Ki.H r0 = new Ki.H
            java.lang.reflect.TypeVariable r3 = (java.lang.reflect.TypeVariable) r3
            r0.<init>(r3)
            goto L38
        L22:
            boolean r0 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r0 == 0) goto L3b
            Ki.t r0 = new Ki.t
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            java.lang.reflect.Type r3 = r3.getRawType()
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.l.e(r3, r1)
            java.lang.Class r3 = (java.lang.Class) r3
            r0.<init>(r3)
        L38:
            r2.f11263b = r0
            return
        L3b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Not a classifier type ("
            r0.<init>(r1)
            java.lang.Class r1 = r3.getClass()
            r0.append(r1)
            java.lang.String r1 = "): "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // Ui.j
    public final java.lang.String A() {
            r3 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Type not found: "
            r1.<init>(r2)
            java.lang.reflect.Type r3 = r3.f11262a
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    @Override // Ki.G
    public final java.lang.reflect.Type H() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f11262a
            return r0
    }

    @Override // Ui.j
    public final Ui.i a() {
            r0 = this;
            Ki.x r0 = r0.f11263b
            return r0
    }

    @Override // Ui.d
    public final java.util.Collection<Ui.InterfaceC2500a> getAnnotations() {
            r0 = this;
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    @Override // Ui.j
    public final boolean n() {
            r2 = this;
            java.lang.reflect.Type r2 = r2.f11262a
            boolean r0 = r2 instanceof java.lang.Class
            r1 = 0
            if (r0 == 0) goto L1c
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.reflect.TypeVariable[] r2 = r2.getTypeParameters()
            java.lang.String r0 = "getTypeParameters(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            int r2 = r2.length
            r0 = 1
            if (r2 != 0) goto L18
            r2 = r0
            goto L19
        L18:
            r2 = r1
        L19:
            if (r2 != 0) goto L1c
            return r0
        L1c:
            return r1
    }

    @Override // Ui.j
    public final java.util.ArrayList s() {
            r5 = this;
            java.lang.reflect.Type r5 = r5.f11262a
            java.util.List r5 = Ki.C1633f.c(r5)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r5, r1)
            r0.<init>(r1)
            java.util.Iterator r5 = r5.iterator()
        L17:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L68
            java.lang.Object r1 = r5.next()
            java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
            java.lang.String r2 = "type"
            kotlin.jvm.internal.l.g(r1, r2)
            boolean r2 = r1 instanceof java.lang.Class
            if (r2 == 0) goto L3b
            r3 = r1
            java.lang.Class r3 = (java.lang.Class) r3
            boolean r4 = r3.isPrimitive()
            if (r4 == 0) goto L3b
            Ki.E r1 = new Ki.E
            r1.<init>(r3)
            goto L64
        L3b:
            boolean r3 = r1 instanceof java.lang.reflect.GenericArrayType
            if (r3 != 0) goto L5e
            if (r2 == 0) goto L4b
            r2 = r1
            java.lang.Class r2 = (java.lang.Class) r2
            boolean r2 = r2.isArray()
            if (r2 == 0) goto L4b
            goto L5e
        L4b:
            boolean r2 = r1 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto L58
            Ki.J r2 = new Ki.J
            java.lang.reflect.WildcardType r1 = (java.lang.reflect.WildcardType) r1
            r2.<init>(r1)
        L56:
            r1 = r2
            goto L64
        L58:
            Ki.v r2 = new Ki.v
            r2.<init>(r1)
            goto L56
        L5e:
            Ki.k r2 = new Ki.k
            r2.<init>(r1)
            goto L56
        L64:
            r0.add(r1)
            goto L17
        L68:
            return r0
    }

    @Override // Ki.G, Ui.d
    public final Ui.InterfaceC2500a x(p087dj.c r1) {
            r0 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 0
            return r0
    }

    @Override // Ui.j
    public final java.lang.String z() {
            r0 = this;
            java.lang.reflect.Type r0 = r0.f11262a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
