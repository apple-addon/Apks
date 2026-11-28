package Ki;

/* JADX INFO: renamed from: Ki.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1634g extends Ki.x implements Ui.InterfaceC2500a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.annotation.Annotation f11244a;

    public C1634g(java.lang.annotation.Annotation r2) {
            r1 = this;
            java.lang.String r0 = "annotation"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11244a = r2
            return
    }

    @Override // Ui.InterfaceC2500a
    public final p087dj.b e() {
            r0 = this;
            java.lang.annotation.Annotation r0 = r0.f11244a
            vi.d r0 = p287ni.a.f(r0)
            java.lang.Class r0 = p287ni.a.h(r0)
            dj.b r0 = Ki.C1633f.a(r0)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ki.C1634g
            if (r0 == 0) goto Le
            Ki.g r2 = (Ki.C1634g) r2
            java.lang.annotation.Annotation r2 = r2.f11244a
            java.lang.annotation.Annotation r1 = r1.f11244a
            if (r1 != r2) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    @Override // Ui.InterfaceC2500a
    public final java.util.ArrayList getArguments() {
            r9 = this;
            java.lang.annotation.Annotation r9 = r9.f11244a
            vi.d r0 = p287ni.a.f(r9)
            java.lang.Class r0 = p287ni.a.h(r0)
            java.lang.reflect.Method[] r0 = r0.getDeclaredMethods()
            java.lang.String r1 = "getDeclaredMethods(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r0.length
            r1.<init>(r2)
            int r2 = r0.length
            r3 = 0
            r4 = r3
        L1c:
            if (r4 >= r2) goto L78
            r5 = r0[r4]
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.Object r6 = r5.invoke(r9, r6)
            java.lang.String r7 = "invoke(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            java.lang.String r5 = r5.getName()
            dj.f r5 = p087dj.f.o(r5)
            java.lang.Class r7 = r6.getClass()
            java.util.List<vi.d<? extends java.lang.Object>> r8 = Ki.C1633f.f11240a
            java.lang.Class<java.lang.Enum> r8 = java.lang.Enum.class
            boolean r7 = r8.isAssignableFrom(r7)
            if (r7 == 0) goto L49
            Ki.y r7 = new Ki.y
            java.lang.Enum r6 = (java.lang.Enum) r6
            r7.<init>(r5, r6)
            goto L72
        L49:
            boolean r7 = r6 instanceof java.lang.annotation.Annotation
            if (r7 == 0) goto L55
            Ki.i r7 = new Ki.i
            java.lang.annotation.Annotation r6 = (java.lang.annotation.Annotation) r6
            r7.<init>(r5, r6)
            goto L72
        L55:
            boolean r7 = r6 instanceof java.lang.Object[]
            if (r7 == 0) goto L61
            Ki.j r7 = new Ki.j
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            r7.<init>(r5, r6)
            goto L72
        L61:
            boolean r7 = r6 instanceof java.lang.Class
            if (r7 == 0) goto L6d
            Ki.u r7 = new Ki.u
            java.lang.Class r6 = (java.lang.Class) r6
            r7.<init>(r5, r6)
            goto L72
        L6d:
            Ki.A r7 = new Ki.A
            r7.<init>(r5, r6)
        L72:
            r1.add(r7)
            int r4 = r4 + 1
            goto L1c
        L78:
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.annotation.Annotation r0 = r0.f11244a
            int r0 = java.lang.System.identityHashCode(r0)
            return r0
    }

    @Override // Ui.InterfaceC2500a
    public final Ki.t p() {
            r1 = this;
            Ki.t r0 = new Ki.t
            java.lang.annotation.Annotation r1 = r1.f11244a
            vi.d r1 = p287ni.a.f(r1)
            java.lang.Class r1 = p287ni.a.h(r1)
            r0.<init>(r1)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Ki.g> r1 = Ki.C1634g.class
            java.lang.String r2 = ": "
            J3.I.b(r1, r0, r2)
            java.lang.annotation.Annotation r3 = r3.f11244a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
