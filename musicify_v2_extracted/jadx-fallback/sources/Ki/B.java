package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class B extends Ki.x implements Ui.d, Ui.r, Ui.p {
    public B() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Ui.r
    public final boolean G() {
            r0 = this;
            java.lang.reflect.Member r0 = r0.H()
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            return r0
    }

    public abstract java.lang.reflect.Member H();

    public final java.util.ArrayList I(java.lang.reflect.Type[] r13, java.lang.annotation.Annotation[][] r14, boolean r15) {
            r12 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r13.length
            r0.<init>(r1)
            Ki.c r1 = Ki.C1630c.f11234a
            java.lang.reflect.Member r2 = r12.H()
            java.lang.String r3 = "member"
            kotlin.jvm.internal.l.g(r2, r3)
            Ki.c$a r3 = Ki.C1630c.f11235b
            r4 = 0
            r5 = 0
            if (r3 != 0) goto L4f
            monitor-enter(r1)
            Ki.c$a r3 = Ki.C1630c.f11235b     // Catch: java.lang.Throwable -> L49
            if (r3 != 0) goto L4b
            java.lang.Class r3 = r2.getClass()     // Catch: java.lang.Throwable -> L49
            java.lang.String r6 = "getParameters"
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch: java.lang.NoSuchMethodException -> L40 java.lang.Throwable -> L49
            java.lang.reflect.Method r6 = r3.getMethod(r6, r7)     // Catch: java.lang.NoSuchMethodException -> L40 java.lang.Throwable -> L49
            java.lang.ClassLoader r3 = Ki.C1633f.d(r3)     // Catch: java.lang.Throwable -> L49
            java.lang.String r7 = "java.lang.reflect.Parameter"
            java.lang.Class r3 = r3.loadClass(r7)     // Catch: java.lang.Throwable -> L49
            Ki.c$a r7 = new Ki.c$a     // Catch: java.lang.Throwable -> L49
            java.lang.String r8 = "getName"
            java.lang.Class[] r9 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L49
            java.lang.reflect.Method r3 = r3.getMethod(r8, r9)     // Catch: java.lang.Throwable -> L49
            r7.<init>(r6, r3)     // Catch: java.lang.Throwable -> L49
            goto L45
        L40:
            Ki.c$a r7 = new Ki.c$a     // Catch: java.lang.Throwable -> L49
            r7.<init>(r4, r4)     // Catch: java.lang.Throwable -> L49
        L45:
            Ki.C1630c.f11235b = r7     // Catch: java.lang.Throwable -> L49
            r3 = r7
            goto L4b
        L49:
            r12 = move-exception
            goto L4d
        L4b:
            monitor-exit(r1)
            goto L4f
        L4d:
            monitor-exit(r1)
            throw r12
        L4f:
            java.lang.reflect.Method r1 = r3.f11236a
            if (r1 != 0) goto L55
        L53:
            r2 = r4
            goto L86
        L55:
            java.lang.reflect.Method r3 = r3.f11237b
            if (r3 != 0) goto L5a
            goto L53
        L5a:
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.Object r1 = r1.invoke(r2, r6)
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Array<*>"
            kotlin.jvm.internal.l.e(r1, r2)
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r6 = r1.length
            r2.<init>(r6)
            int r6 = r1.length
            r7 = r5
        L6f:
            if (r7 >= r6) goto L86
            r8 = r1[r7]
            java.lang.Object[] r9 = new java.lang.Object[r5]
            java.lang.Object r8 = r3.invoke(r8, r9)
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r8, r9)
            java.lang.String r8 = (java.lang.String) r8
            r2.add(r8)
            int r7 = r7 + 1
            goto L6f
        L86:
            if (r2 == 0) goto L8f
            int r1 = r2.size()
            int r3 = r13.length
            int r1 = r1 - r3
            goto L90
        L8f:
            r1 = r5
        L90:
            int r3 = r13.length
            r6 = r5
        L92:
            if (r6 >= r3) goto L138
            r7 = r13[r6]
            java.lang.String r8 = "type"
            kotlin.jvm.internal.l.g(r7, r8)
            boolean r8 = r7 instanceof java.lang.Class
            if (r8 == 0) goto Lae
            r9 = r7
            java.lang.Class r9 = (java.lang.Class) r9
            boolean r10 = r9.isPrimitive()
            if (r10 == 0) goto Lae
            Ki.E r7 = new Ki.E
            r7.<init>(r9)
            goto Ld7
        Lae:
            boolean r9 = r7 instanceof java.lang.reflect.GenericArrayType
            if (r9 != 0) goto Ld1
            if (r8 == 0) goto Lbe
            r8 = r7
            java.lang.Class r8 = (java.lang.Class) r8
            boolean r8 = r8.isArray()
            if (r8 == 0) goto Lbe
            goto Ld1
        Lbe:
            boolean r8 = r7 instanceof java.lang.reflect.WildcardType
            if (r8 == 0) goto Lcb
            Ki.J r8 = new Ki.J
            java.lang.reflect.WildcardType r7 = (java.lang.reflect.WildcardType) r7
            r8.<init>(r7)
        Lc9:
            r7 = r8
            goto Ld7
        Lcb:
            Ki.v r8 = new Ki.v
            r8.<init>(r7)
            goto Lc9
        Ld1:
            Ki.k r8 = new Ki.k
            r8.<init>(r7)
            goto Lc9
        Ld7:
            if (r2 == 0) goto L120
            int r8 = r6 + r1
            java.lang.Object r8 = p042bi.v.e0(r8, r2)
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto Le4
            goto L121
        Le4:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "No parameter with index "
            r14.<init>(r15)
            r14.append(r6)
            r15 = 43
            r14.append(r15)
            r14.append(r1)
            java.lang.String r15 = " (name="
            r14.append(r15)
            dj.f r15 = r12.getName()
            r14.append(r15)
            java.lang.String r15 = " type="
            r14.append(r15)
            r14.append(r7)
            java.lang.String r15 = ") in "
            r14.append(r15)
            r14.append(r12)
            java.lang.String r12 = r14.toString()
            java.lang.String r12 = r12.toString()
            r13.<init>(r12)
            throw r13
        L120:
            r8 = r4
        L121:
            if (r15 == 0) goto L129
            int r9 = r13.length
            r10 = 1
            int r9 = r9 - r10
            if (r6 != r9) goto L129
            goto L12a
        L129:
            r10 = r5
        L12a:
            Ki.I r9 = new Ki.I
            r11 = r14[r6]
            r9.<init>(r7, r11, r8, r10)
            r0.add(r9)
            int r6 = r6 + 1
            goto L92
        L138:
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ki.B
            if (r0 == 0) goto L16
            java.lang.reflect.Member r1 = r1.H()
            Ki.B r2 = (Ki.B) r2
            java.lang.reflect.Member r2 = r2.H()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    @Override // Ui.d
    public final java.util.Collection getAnnotations() {
            r1 = this;
            java.lang.reflect.Member r1 = r1.H()
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement"
            kotlin.jvm.internal.l.e(r1, r0)
            java.lang.reflect.AnnotatedElement r1 = (java.lang.reflect.AnnotatedElement) r1
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            if (r1 == 0) goto L16
            java.util.ArrayList r1 = B3.h.k(r1)
            goto L18
        L16:
            bi.x r1 = p042bi.x.f36258a
        L18:
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    @Override // Ui.s
    public final p087dj.f getName() {
            r0 = this;
            java.lang.reflect.Member r0 = r0.H()
            java.lang.String r0 = r0.getName()
            if (r0 == 0) goto Lf
            dj.f r0 = p087dj.f.o(r0)
            return r0
        Lf:
            dj.f r0 = p087dj.h.f56909a
            return r0
    }

    @Override // Ui.r
    public final Ei.q0 getVisibility() {
            r1 = this;
            java.lang.reflect.Member r1 = r1.H()
            int r1 = r1.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r1)
            if (r0 == 0) goto L11
            Ei.p0$h r1 = Ei.p0.h.f3450d
            return r1
        L11:
            boolean r0 = java.lang.reflect.Modifier.isPrivate(r1)
            if (r0 == 0) goto L1a
            Ei.p0$e r1 = Ei.p0.e.f3447d
            return r1
        L1a:
            boolean r0 = java.lang.reflect.Modifier.isProtected(r1)
            if (r0 == 0) goto L2c
            boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
            if (r1 == 0) goto L29
            Ii.c r1 = Ii.c.f7828d
            return r1
        L29:
            Ii.b r1 = Ii.b.f7827d
            return r1
        L2c:
            Ii.a r1 = Ii.a.f7826d
            return r1
    }

    public final int hashCode() {
            r0 = this;
            java.lang.reflect.Member r0 = r0.H()
            int r0 = r0.hashCode()
            return r0
    }

    @Override // Ui.p
    public final Ki.t i() {
            r2 = this;
            Ki.t r0 = new Ki.t
            java.lang.reflect.Member r2 = r2.H()
            java.lang.Class r2 = r2.getDeclaringClass()
            java.lang.String r1 = "getDeclaringClass(...)"
            kotlin.jvm.internal.l.f(r2, r1)
            r0.<init>(r2)
            return r0
    }

    @Override // Ui.r
    public final boolean isAbstract() {
            r0 = this;
            java.lang.reflect.Member r0 = r0.H()
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isAbstract(r0)
            return r0
    }

    @Override // Ui.r
    public final boolean isFinal() {
            r0 = this;
            java.lang.reflect.Member r0 = r0.H()
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isFinal(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            java.lang.reflect.Member r2 = r2.H()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // Ui.d
    public final Ui.InterfaceC2500a x(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.reflect.Member r1 = r1.H()
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement"
            kotlin.jvm.internal.l.e(r1, r0)
            java.lang.reflect.AnnotatedElement r1 = (java.lang.reflect.AnnotatedElement) r1
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            if (r1 == 0) goto L1b
            Ki.g r1 = B3.h.j(r1, r2)
            return r1
        L1b:
            r1 = 0
            return r1
    }
}
