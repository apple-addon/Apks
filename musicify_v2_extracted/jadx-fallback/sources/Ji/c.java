package Ji;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public static p190ij.f a(java.lang.Class r4) {
            r0 = 0
        L1:
            boolean r1 = r4.isArray()
            if (r1 == 0) goto Le
            int r0 = r0 + 1
            java.lang.Class r4 = r4.getComponentType()
            goto L1
        Le:
            boolean r1 = r4.isPrimitive()
            if (r1 == 0) goto L86
            java.lang.Class r1 = java.lang.Void.TYPE
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L37
            ij.f r4 = new ij.f
            dj.d r1 = Bi.s.a.f1525d
            dj.c r1 = r1.g()
            dj.b r2 = new dj.b
            dj.c r3 = r1.b()
            dj.d r1 = r1.f56897a
            dj.f r1 = r1.f()
            r2.<init>(r3, r1)
            r4.<init>(r2, r0)
            return r4
        L37:
            java.lang.String r4 = r4.getName()
            lj.c r4 = p249lj.c.g(r4)
            Bi.p r4 = r4.p()
            java.lang.String r1 = "getPrimitiveType(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            java.lang.String r1 = "topLevelFqName"
            if (r0 <= 0) goto L6a
            ij.f r2 = new ij.f
            dj.c r4 = r4.g()
            kotlin.jvm.internal.l.g(r4, r1)
            dj.b r1 = new dj.b
            dj.c r3 = r4.b()
            dj.d r4 = r4.f56897a
            dj.f r4 = r4.f()
            r1.<init>(r3, r4)
            int r0 = r0 + (-1)
            r2.<init>(r1, r0)
            return r2
        L6a:
            ij.f r2 = new ij.f
            dj.c r4 = r4.o()
            kotlin.jvm.internal.l.g(r4, r1)
            dj.b r1 = new dj.b
            dj.c r3 = r4.b()
            dj.d r4 = r4.f56897a
            dj.f r4 = r4.f()
            r1.<init>(r3, r4)
            r2.<init>(r1, r0)
            return r2
        L86:
            dj.b r4 = Ki.C1633f.a(r4)
            java.lang.String r1 = Di.c.f2901a
            dj.c r1 = r4.a()
            java.lang.String r2 = "fqName"
            kotlin.jvm.internal.l.g(r1, r2)
            java.util.HashMap<dj.d, dj.b> r2 = Di.c.f2908h
            dj.d r1 = r1.f56897a
            java.lang.Object r1 = r2.get(r1)
            dj.b r1 = (p087dj.b) r1
            if (r1 != 0) goto La2
            goto La3
        La2:
            r4 = r1
        La3:
            ij.f r1 = new ij.f
            r1.<init>(r4, r0)
            return r1
    }

    public static void b(Wi.u.c r3, java.lang.annotation.Annotation r4) {
            vi.d r0 = p287ni.a.f(r4)
            java.lang.Class r0 = p287ni.a.h(r0)
            dj.b r1 = Ki.C1633f.a(r0)
            Ji.b r2 = new Ji.b
            r2.<init>(r4)
            Wi.u$a r3 = r3.b(r1, r2)
            if (r3 == 0) goto L1a
            c(r3, r4, r0)
        L1a:
            return
    }

    public static void c(Wi.u.a r8, java.lang.annotation.Annotation r9, java.lang.Class r10) {
            java.lang.reflect.Method[] r10 = r10.getDeclaredMethods()
            kotlin.jvm.internal.b r10 = D1.c.s(r10)
        L8:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L148
            java.lang.Object r0 = r10.next()
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.IllegalAccessException -> L8
            java.lang.Object r2 = r0.invoke(r9, r2)     // Catch: java.lang.IllegalAccessException -> L8
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.IllegalAccessException -> L8
            java.lang.String r0 = r0.getName()
            dj.f r0 = p087dj.f.o(r0)
            java.lang.Class r3 = r2.getClass()
            java.lang.Class<java.lang.Class> r4 = java.lang.Class.class
            boolean r5 = r3.equals(r4)
            if (r5 == 0) goto L3c
            java.lang.Class r2 = (java.lang.Class) r2
            ij.f r1 = a(r2)
            r8.b(r0, r1)
            goto L8
        L3c:
            java.util.Set<java.lang.Class<?>> r5 = Ji.h.f9416a
            boolean r5 = r5.contains(r3)
            if (r5 == 0) goto L48
            r8.c(r0, r2)
            goto L8
        L48:
            java.util.List<vi.d<? extends java.lang.Object>> r5 = Ki.C1633f.f11240a
            java.lang.Class<java.lang.Enum> r5 = java.lang.Enum.class
            boolean r5 = r5.isAssignableFrom(r3)
            if (r5 == 0) goto L72
            boolean r1 = r3.isEnum()
            if (r1 == 0) goto L59
            goto L5d
        L59:
            java.lang.Class r3 = r3.getEnclosingClass()
        L5d:
            kotlin.jvm.internal.l.d(r3)
            dj.b r1 = Ki.C1633f.a(r3)
            java.lang.Enum r2 = (java.lang.Enum) r2
            java.lang.String r2 = r2.name()
            dj.f r2 = p087dj.f.o(r2)
            r8.d(r0, r1, r2)
            goto L8
        L72:
            java.lang.Class<java.lang.annotation.Annotation> r5 = java.lang.annotation.Annotation.class
            boolean r6 = r5.isAssignableFrom(r3)
            if (r6 == 0) goto L9f
            java.lang.Class[] r1 = r3.getInterfaces()
            java.lang.String r3 = "getInterfaces(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            java.lang.Object r1 = p042bi.n.f0(r1)
            java.lang.Class r1 = (java.lang.Class) r1
            kotlin.jvm.internal.l.d(r1)
            dj.b r3 = Ki.C1633f.a(r1)
            Wi.u$a r0 = r8.e(r3, r0)
            if (r0 != 0) goto L98
            goto L8
        L98:
            java.lang.annotation.Annotation r2 = (java.lang.annotation.Annotation) r2
            c(r0, r2, r1)
            goto L8
        L9f:
            boolean r6 = r3.isArray()
            if (r6 == 0) goto L12c
            Wi.u$b r0 = r8.f(r0)
            if (r0 != 0) goto Lad
            goto L8
        Lad:
            java.lang.Class r3 = r3.getComponentType()
            boolean r6 = r3.isEnum()
            if (r6 == 0) goto Ld7
            dj.b r3 = Ki.C1633f.a(r3)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r4 = r2.length
        Lbe:
            if (r1 >= r4) goto L127
            r5 = r2[r1]
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Enum<*>"
            kotlin.jvm.internal.l.e(r5, r6)
            java.lang.Enum r5 = (java.lang.Enum) r5
            java.lang.String r5 = r5.name()
            dj.f r5 = p087dj.f.o(r5)
            r0.e(r3, r5)
            int r1 = r1 + 1
            goto Lbe
        Ld7:
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto Lf5
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r3 = r2.length
        Le0:
            if (r1 >= r3) goto L127
            r4 = r2[r1]
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<*>"
            kotlin.jvm.internal.l.e(r4, r5)
            java.lang.Class r4 = (java.lang.Class) r4
            ij.f r4 = a(r4)
            r0.b(r4)
            int r1 = r1 + 1
            goto Le0
        Lf5:
            boolean r4 = r5.isAssignableFrom(r3)
            if (r4 == 0) goto L11a
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r4 = r2.length
        Lfe:
            if (r1 >= r4) goto L127
            r5 = r2[r1]
            dj.b r6 = Ki.C1633f.a(r3)
            Wi.u$a r6 = r0.c(r6)
            if (r6 != 0) goto L10d
            goto L117
        L10d:
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Annotation"
            kotlin.jvm.internal.l.e(r5, r7)
            java.lang.annotation.Annotation r5 = (java.lang.annotation.Annotation) r5
            c(r6, r5, r3)
        L117:
            int r1 = r1 + 1
            goto Lfe
        L11a:
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r3 = r2.length
        L11d:
            if (r1 >= r3) goto L127
            r4 = r2[r1]
            r0.d(r4)
            int r1 = r1 + 1
            goto L11d
        L127:
            r0.a()
            goto L8
        L12c:
            java.lang.UnsupportedOperationException r8 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Unsupported annotation argument value ("
            r9.<init>(r10)
            r9.append(r3)
            java.lang.String r10 = "): "
            r9.append(r10)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L148:
            r8.a()
            return
    }
}
