package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5261e implements p445vi.d<java.lang.Object>, kotlin.jvm.internal.InterfaceC5260d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Map<java.lang.Class<? extends p020ai.InterfaceC2826f<?>>, java.lang.Integer> f62983b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.String> f62984c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.LinkedHashMap f62985d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f62986a;

    static {
            java.lang.Class<oi.k> r20 = p308oi.k.class
            java.lang.Class<oi.m> r21 = p308oi.m.class
            java.lang.Class<oi.a> r1 = p308oi.a.class
            java.lang.Class<oi.l> r2 = p308oi.l.class
            java.lang.Class<oi.p> r3 = p308oi.p.class
            java.lang.Class<oi.q> r4 = p308oi.q.class
            java.lang.Class<oi.r> r5 = p308oi.r.class
            java.lang.Class<oi.s> r6 = p308oi.s.class
            java.lang.Class<oi.t> r7 = p308oi.t.class
            java.lang.Class<oi.u> r8 = p308oi.u.class
            java.lang.Class<oi.v> r9 = p308oi.v.class
            java.lang.Class<oi.w> r10 = p308oi.w.class
            java.lang.Class<oi.b> r11 = p308oi.b.class
            java.lang.Class<oi.c> r12 = p308oi.c.class
            java.lang.Class<oi.d> r13 = p308oi.d.class
            java.lang.Class<oi.e> r14 = p308oi.e.class
            java.lang.Class<oi.f> r15 = p308oi.f.class
            java.lang.Class<oi.g> r16 = p308oi.g.class
            java.lang.Class<oi.h> r17 = p308oi.h.class
            java.lang.Class<oi.i> r18 = p308oi.i.class
            java.lang.Class<oi.j> r19 = p308oi.j.class
            java.lang.Class<oi.n> r22 = p308oi.n.class
            java.lang.Class<oi.o> r23 = p308oi.o.class
            java.lang.Class[] r0 = new java.lang.Class[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23}
            java.util.List r0 = p042bi.o.t(r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L48:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L6b
            java.lang.Object r3 = r0.next()
            int r4 = r2 + 1
            if (r2 < 0) goto L66
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r2)
            r1.add(r5)
            r2 = r4
            goto L48
        L66:
            p042bi.o.z()
            r0 = 0
            throw r0
        L6b:
            java.util.Map r0 = p042bi.H.y(r1)
            kotlin.jvm.internal.C5261e.f62983b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "boolean"
            java.lang.String r2 = "kotlin.Boolean"
            r0.put(r1, r2)
            java.lang.String r1 = "char"
            java.lang.String r3 = "kotlin.Char"
            r0.put(r1, r3)
            java.lang.String r1 = "byte"
            java.lang.String r4 = "kotlin.Byte"
            r0.put(r1, r4)
            java.lang.String r1 = "short"
            java.lang.String r5 = "kotlin.Short"
            r0.put(r1, r5)
            java.lang.String r1 = "int"
            java.lang.String r6 = "kotlin.Int"
            r0.put(r1, r6)
            java.lang.String r1 = "float"
            java.lang.String r7 = "kotlin.Float"
            r0.put(r1, r7)
            java.lang.String r1 = "long"
            java.lang.String r8 = "kotlin.Long"
            r0.put(r1, r8)
            java.lang.String r1 = "double"
            java.lang.String r9 = "kotlin.Double"
            r0.put(r1, r9)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r10 = "java.lang.Boolean"
            r1.put(r10, r2)
            java.lang.String r2 = "java.lang.Character"
            r1.put(r2, r3)
            java.lang.String r2 = "java.lang.Byte"
            r1.put(r2, r4)
            java.lang.String r2 = "java.lang.Short"
            r1.put(r2, r5)
            java.lang.String r2 = "java.lang.Integer"
            r1.put(r2, r6)
            java.lang.String r2 = "java.lang.Float"
            r1.put(r2, r7)
            java.lang.String r2 = "java.lang.Long"
            r1.put(r2, r8)
            java.lang.String r2 = "java.lang.Double"
            r1.put(r2, r9)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r3 = "java.lang.Object"
            java.lang.String r4 = "kotlin.Any"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.String"
            java.lang.String r4 = "kotlin.String"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.CharSequence"
            java.lang.String r4 = "kotlin.CharSequence"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Throwable"
            java.lang.String r4 = "kotlin.Throwable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Cloneable"
            java.lang.String r4 = "kotlin.Cloneable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Number"
            java.lang.String r4 = "kotlin.Number"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Comparable"
            java.lang.String r4 = "kotlin.Comparable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Enum"
            java.lang.String r4 = "kotlin.Enum"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.annotation.Annotation"
            java.lang.String r4 = "kotlin.Annotation"
            r2.put(r3, r4)
            java.lang.String r3 = "java.lang.Iterable"
            java.lang.String r4 = "kotlin.collections.Iterable"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Iterator"
            java.lang.String r4 = "kotlin.collections.Iterator"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Collection"
            java.lang.String r4 = "kotlin.collections.Collection"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.List"
            java.lang.String r4 = "kotlin.collections.List"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Set"
            java.lang.String r4 = "kotlin.collections.Set"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.ListIterator"
            java.lang.String r4 = "kotlin.collections.ListIterator"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Map"
            java.lang.String r4 = "kotlin.collections.Map"
            r2.put(r3, r4)
            java.lang.String r3 = "java.util.Map$Entry"
            java.lang.String r4 = "kotlin.collections.Map.Entry"
            r2.put(r3, r4)
            java.lang.String r3 = "kotlin.jvm.internal.StringCompanionObject"
            java.lang.String r4 = "kotlin.String.Companion"
            r2.put(r3, r4)
            java.lang.String r3 = "kotlin.jvm.internal.EnumCompanionObject"
            java.lang.String r4 = "kotlin.Enum.Companion"
            r2.put(r3, r4)
            r2.putAll(r0)
            r2.putAll(r1)
            java.util.Collection r0 = r0.values()
            java.lang.String r1 = "<get-values>(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L17a:
            boolean r1 = r0.hasNext()
            r3 = 46
            if (r1 == 0) goto L1b9
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "kotlin.jvm.internal."
            r4.<init>(r5)
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r3 = Gj.A.f0(r3, r1, r1)
            r4.append(r3)
            java.lang.String r3 = "CompanionObject"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = ".Companion"
            java.lang.String r1 = r1.concat(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r3, r1)
            java.lang.Object r1 = r4.getFirst()
            java.lang.Object r3 = r4.getSecond()
            r2.put(r1, r3)
            goto L17a
        L1b9:
            java.util.Map<java.lang.Class<? extends ai.f<?>>, java.lang.Integer> r0 = kotlin.jvm.internal.C5261e.f62983b
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L1c3:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f5
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            java.lang.Class r4 = (java.lang.Class) r4
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.String r4 = r4.getName()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "kotlin.Function"
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r2.put(r4, r1)
            goto L1c3
        L1f5:
            kotlin.jvm.internal.C5261e.f62984c = r2
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r2.size()
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            java.util.Set r1 = r2.entrySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L20e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L22f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            kotlin.jvm.internal.l.d(r2)
            java.lang.String r2 = Gj.A.f0(r3, r2, r2)
            r0.put(r4, r2)
            goto L20e
        L22f:
            kotlin.jvm.internal.C5261e.f62985d = r0
            return
    }

    public C5261e(java.lang.Class<?> r2) {
            r1 = this;
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f62986a = r2
            return
    }

    @Override // p445vi.d
    public final boolean c(java.lang.Object r3) {
            r2 = this;
            java.lang.Class<?> r2 = r2.f62986a
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<java.lang.Class<? extends ai.f<?>>, java.lang.Integer> r0 = kotlin.jvm.internal.C5261e.f62983b
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>"
            kotlin.jvm.internal.l.e(r0, r1)
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L1f
            int r2 = r0.intValue()
            boolean r2 = kotlin.jvm.internal.J.e(r2, r3)
            return r2
        L1f:
            boolean r0 = r2.isPrimitive()
            if (r0 == 0) goto L2d
            vi.d r2 = p287ni.a.k(r2)
            java.lang.Class r2 = p287ni.a.i(r2)
        L2d:
            boolean r2 = r2.isInstance(r3)
            return r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof kotlin.jvm.internal.C5261e
            if (r0 == 0) goto L16
            java.lang.Class r1 = p287ni.a.i(r1)
            vi.d r2 = (p445vi.d) r2
            java.lang.Class r2 = p287ni.a.i(r2)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // p445vi.d
    public final java.util.Collection<p445vi.g<java.lang.Object>> f() {
            r0 = this;
            ni.c r0 = new ni.c
            r0.<init>()
            throw r0
    }

    @Override // kotlin.jvm.internal.InterfaceC5260d
    public final java.lang.Class<?> g() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f62986a
            return r0
    }

    @Override // p445vi.d
    public final java.lang.String h() {
            r3 = this;
            java.lang.String r0 = "jClass"
            java.lang.Class<?> r3 = r3.f62986a
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r0 = r3.isAnonymousClass()
            r1 = 0
            if (r0 == 0) goto Lf
            goto L15
        Lf:
            boolean r0 = r3.isLocalClass()
            if (r0 == 0) goto L16
        L15:
            return r1
        L16:
            boolean r0 = r3.isArray()
            java.util.HashMap<java.lang.String, java.lang.String> r2 = kotlin.jvm.internal.C5261e.f62984c
            if (r0 == 0) goto L40
            java.lang.Class r3 = r3.getComponentType()
            boolean r0 = r3.isPrimitive()
            if (r0 == 0) goto L3a
            java.lang.String r3 = r3.getName()
            java.lang.Object r3 = r2.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L3a
            java.lang.String r0 = "Array"
            java.lang.String r1 = r3.concat(r0)
        L3a:
            if (r1 != 0) goto L3f
            java.lang.String r3 = "kotlin.Array"
            return r3
        L3f:
            return r1
        L40:
            java.lang.String r0 = r3.getName()
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L51
            java.lang.String r3 = r3.getCanonicalName()
            return r3
        L51:
            return r0
    }

    @Override // p445vi.d
    public final int hashCode() {
            r0 = this;
            java.lang.Class r0 = p287ni.a.i(r0)
            int r0 = r0.hashCode()
            return r0
    }

    @Override // p445vi.d
    public final java.lang.String i() {
            r4 = this;
            java.lang.Class<?> r4 = r4.f62986a
            java.lang.String r0 = "jClass"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4.isAnonymousClass()
            r1 = 0
            if (r0 == 0) goto Lf
            return r1
        Lf:
            boolean r0 = r4.isLocalClass()
            if (r0 == 0) goto L5c
            java.lang.String r0 = r4.getSimpleName()
            java.lang.reflect.Method r1 = r4.getEnclosingMethod()
            r2 = 36
            if (r1 == 0) goto L39
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r1 = r1.getName()
            r4.append(r1)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            java.lang.String r4 = Gj.A.e0(r0, r4)
            return r4
        L39:
            java.lang.reflect.Constructor r4 = r4.getEnclosingConstructor()
            if (r4 == 0) goto L57
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = r4.getName()
            r1.append(r4)
            r1.append(r2)
            java.lang.String r4 = r1.toString()
            java.lang.String r4 = Gj.A.e0(r0, r4)
            return r4
        L57:
            java.lang.String r4 = Gj.A.d0(r2, r0, r0)
            return r4
        L5c:
            boolean r0 = r4.isArray()
            java.util.LinkedHashMap r2 = kotlin.jvm.internal.C5261e.f62985d
            if (r0 == 0) goto L84
            java.lang.Class r4 = r4.getComponentType()
            boolean r0 = r4.isPrimitive()
            java.lang.String r3 = "Array"
            if (r0 == 0) goto L80
            java.lang.String r4 = r4.getName()
            java.lang.Object r4 = r2.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L80
            java.lang.String r1 = r4.concat(r3)
        L80:
            if (r1 != 0) goto L83
            return r3
        L83:
            return r1
        L84:
            java.lang.String r0 = r4.getName()
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L95
            java.lang.String r4 = r4.getSimpleName()
            return r4
        L95:
            return r0
    }

    @Override // p445vi.d
    public final boolean q() {
            r0 = this;
            ni.c r0 = new ni.c
            r0.<init>()
            throw r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<?> r1 = r1.f62986a
            r0.append(r1)
            java.lang.String r1 = " (Kotlin reflection is not available)"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }
}
