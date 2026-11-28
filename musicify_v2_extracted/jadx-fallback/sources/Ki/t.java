package Ki;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends Ki.x implements Ui.d, Ui.r, Ui.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Class<?> f11260a;

    public t(java.lang.Class<?> r2) {
            r1 = this;
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f11260a = r2
            return
    }

    @Override // Ui.g
    public final boolean D() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            boolean r0 = r0.isInterface()
            return r0
    }

    @Override // Ui.r
    public final boolean G() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isStatic(r0)
            return r0
    }

    @Override // Ui.g
    public final java.util.Collection<Ui.j> b() {
            r3 = this;
            java.lang.Class<?> r3 = r3.f11260a
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            boolean r1 = kotlin.jvm.internal.l.c(r3, r0)
            if (r1 == 0) goto Ld
            bi.x r3 = p042bi.x.f36258a
            return r3
        Ld:
            i6.q r1 = new i6.q
            r2 = 2
            r1.<init>(r2)
            java.lang.reflect.Type r2 = r3.getGenericSuperclass()
            if (r2 != 0) goto L1a
            goto L1b
        L1a:
            r0 = r2
        L1b:
            r1.a(r0)
            java.lang.reflect.Type[] r3 = r3.getGenericInterfaces()
            r1.b(r3)
            java.lang.Object r3 = r1.f59666a
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r0 = r3.size()
            java.lang.reflect.Type[] r0 = new java.lang.reflect.Type[r0]
            java.lang.Object[] r3 = r3.toArray(r0)
            java.util.List r3 = p042bi.o.t(r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L48:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L5d
            java.lang.Object r1 = r3.next()
            java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
            Ki.v r2 = new Ki.v
            r2.<init>(r1)
            r0.add(r2)
            goto L48
        L5d:
            return r0
    }

    @Override // Ui.g
    public final p087dj.c c() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            dj.b r0 = Ki.C1633f.a(r0)
            dj.c r0 = r0.a()
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof Ki.t
            if (r0 == 0) goto L12
            Ki.t r2 = (Ki.t) r2
            java.lang.Class<?> r2 = r2.f11260a
            java.lang.Class<?> r1 = r1.f11260a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // Ui.g
    public final java.util.Collection f() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11260a
            java.lang.reflect.Constructor[] r1 = r1.getDeclaredConstructors()
            java.lang.String r0 = "getDeclaredConstructors(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            Fj.i r1 = p042bi.n.L(r1)
            Ki.o r0 = Ki.o.f11255a
            Fj.e r1 = Fj.t.C(r1, r0)
            Ki.p r0 = Ki.p.f11256a
            Fj.x r1 = Fj.t.H(r1, r0)
            java.util.List r1 = Fj.t.M(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    @Override // Ui.d
    public final java.util.Collection getAnnotations() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            if (r0 == 0) goto Lf
            java.lang.annotation.Annotation[] r0 = r0.getDeclaredAnnotations()
            if (r0 == 0) goto Lf
            java.util.ArrayList r0 = B3.h.k(r0)
            goto L11
        Lf:
            bi.x r0 = p042bi.x.f36258a
        L11:
            java.util.Collection r0 = (java.util.Collection) r0
            return r0
    }

    @Override // Ui.s
    public final p087dj.f getName() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11260a
            boolean r0 = r1.isAnonymousClass()
            if (r0 == 0) goto L17
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "."
            java.lang.String r1 = Gj.A.g0(r1, r0)
            dj.f r1 = p087dj.f.o(r1)
            return r1
        L17:
            java.lang.String r1 = r1.getSimpleName()
            dj.f r1 = p087dj.f.o(r1)
            return r1
    }

    @Override // Ui.y
    public final java.util.ArrayList getTypeParameters() {
            r5 = this;
            java.lang.Class<?> r5 = r5.f11260a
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

    @Override // Ui.r
    public final Ei.q0 getVisibility() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11260a
            int r1 = r1.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r1)
            if (r0 == 0) goto Lf
            Ei.p0$h r1 = Ei.p0.h.f3450d
            return r1
        Lf:
            boolean r0 = java.lang.reflect.Modifier.isPrivate(r1)
            if (r0 == 0) goto L18
            Ei.p0$e r1 = Ei.p0.e.f3447d
            return r1
        L18:
            boolean r0 = java.lang.reflect.Modifier.isProtected(r1)
            if (r0 == 0) goto L2a
            boolean r1 = java.lang.reflect.Modifier.isStatic(r1)
            if (r1 == 0) goto L27
            Ii.c r1 = Ii.c.f7828d
            return r1
        L27:
            Ii.b r1 = Ii.b.f7827d
            return r1
        L2a:
            Ii.a r1 = Ii.a.f7826d
            return r1
    }

    @Override // Ui.g
    public final java.util.ArrayList h() {
            r5 = this;
            java.lang.Class<?> r5 = r5.f11260a
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r5, r0)
            Ki.b$a r0 = Ki.C1629b.a()
            r1 = 0
            java.lang.reflect.Method r0 = r0.f11233d
            if (r0 != 0) goto L12
            r5 = 0
            goto L1a
        L12:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Object r5 = r0.invoke(r5, r2)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
        L1a:
            if (r5 != 0) goto L1e
            java.lang.Object[] r5 = new java.lang.Object[r1]
        L1e:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r5.length
            r0.<init>(r2)
            int r2 = r5.length
        L25:
            if (r1 >= r2) goto L34
            r3 = r5[r1]
            Ki.F r4 = new Ki.F
            r4.<init>(r3)
            r0.add(r4)
            int r1 = r1 + 1
            goto L25
        L34:
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // Ui.r
    public final boolean isAbstract() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isAbstract(r0)
            return r0
    }

    @Override // Ui.r
    public final boolean isFinal() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isFinal(r0)
            return r0
    }

    @Override // Ui.g
    public final boolean j() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            boolean r0 = r0.isAnnotation()
            return r0
    }

    @Override // Ui.g
    public final Ki.t k() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11260a
            java.lang.Class r1 = r1.getDeclaringClass()
            if (r1 == 0) goto Le
            Ki.t r0 = new Ki.t
            r0.<init>(r1)
            return r0
        Le:
            r1 = 0
            return r1
    }

    @Override // Ui.g
    public final boolean l() {
            r3 = this;
            java.lang.Class<?> r3 = r3.f11260a
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r3, r0)
            Ki.b$a r0 = Ki.C1629b.a()
            r1 = 0
            java.lang.reflect.Method r0 = r0.f11232c
            if (r0 != 0) goto L12
            r3 = 0
            goto L1f
        L12:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Object r3 = r0.invoke(r3, r2)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.l.e(r3, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
        L1f:
            if (r3 == 0) goto L26
            boolean r3 = r3.booleanValue()
            return r3
        L26:
            return r1
    }

    @Override // Ui.g
    public final boolean o() {
            r0 = this;
            java.lang.Class<?> r0 = r0.f11260a
            boolean r0 = r0.isEnum()
            return r0
    }

    @Override // Ui.g
    public final java.util.Collection q() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11260a
            java.lang.reflect.Field[] r1 = r1.getDeclaredFields()
            java.lang.String r0 = "getDeclaredFields(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            Fj.i r1 = p042bi.n.L(r1)
            Ki.q r0 = Ki.q.f11257a
            Fj.e r1 = Fj.t.C(r1, r0)
            Ki.r r0 = Ki.r.f11258a
            Fj.x r1 = Fj.t.H(r1, r0)
            java.util.List r1 = Fj.t.M(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    @Override // Ui.g
    public final boolean r() {
            r3 = this;
            java.lang.Class<?> r3 = r3.f11260a
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r3, r0)
            Ki.b$a r0 = Ki.C1629b.a()
            r1 = 0
            java.lang.reflect.Method r0 = r0.f11230a
            if (r0 != 0) goto L12
            r3 = 0
            goto L1f
        L12:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Object r3 = r0.invoke(r3, r2)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.l.e(r3, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
        L1f:
            if (r3 == 0) goto L26
            boolean r3 = r3.booleanValue()
            return r3
        L26:
            return r1
    }

    @Override // Ui.g
    public final java.util.Collection t() {
            r1 = this;
            java.lang.Class<?> r1 = r1.f11260a
            java.lang.Class[] r1 = r1.getDeclaredClasses()
            java.lang.String r0 = "getDeclaredClasses(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            Fj.i r1 = p042bi.n.L(r1)
            Ki.l r0 = Ki.l.f11251a
            Fj.e r1 = Fj.t.C(r1, r0)
            Ki.m r0 = Ki.m.f11252a
            Fj.e r1 = Fj.t.I(r1, r0)
            java.util.List r1 = Fj.t.M(r1)
            java.util.Collection r1 = (java.util.Collection) r1
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<Ki.t> r1 = Ki.t.class
            java.lang.String r2 = ": "
            J3.I.b(r1, r0, r2)
            java.lang.Class<?> r3 = r3.f11260a
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // Ui.g
    public final java.util.Collection v() {
            r3 = this;
            java.lang.Class<?> r0 = r3.f11260a
            java.lang.reflect.Method[] r0 = r0.getDeclaredMethods()
            java.lang.String r1 = "getDeclaredMethods(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            Fj.i r0 = p042bi.n.L(r0)
            Ki.n r1 = new Ki.n
            r2 = 0
            r1.<init>(r3, r2)
            Fj.e r3 = new Fj.e
            r2 = 1
            r3.<init>(r0, r2, r1)
            Ki.s r0 = Ki.s.f11259a
            Fj.x r3 = Fj.t.H(r3, r0)
            java.util.List r3 = Fj.t.M(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            return r3
    }

    @Override // Ui.g
    public final Fj.i<Ui.j> w() {
            r5 = this;
            java.lang.Class<?> r5 = r5.f11260a
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.l.g(r5, r0)
            Ki.b$a r0 = Ki.C1629b.a()
            r1 = 0
            java.lang.reflect.Method r0 = r0.f11231b
            if (r0 != 0) goto L12
            r5 = 0
            goto L1f
        L12:
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.Object r5 = r0.invoke(r5, r2)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>"
            kotlin.jvm.internal.l.e(r5, r0)
            java.lang.Class[] r5 = (java.lang.Class[]) r5
        L1f:
            if (r5 == 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            int r2 = r5.length
            r0.<init>(r2)
            int r2 = r5.length
        L28:
            if (r1 >= r2) goto L37
            r3 = r5[r1]
            Ki.v r4 = new Ki.v
            r4.<init>(r3)
            r0.add(r4)
            int r1 = r1 + 1
            goto L28
        L37:
            bi.u r5 = p042bi.v.Q(r0)
            return r5
        L3c:
            Fj.d r5 = Fj.d.f4468a
            return r5
    }

    @Override // Ui.d
    public final Ui.InterfaceC2500a x(p087dj.c r2) {
            r1 = this;
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Class<?> r1 = r1.f11260a
            if (r1 == 0) goto L14
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            if (r1 == 0) goto L14
            Ki.g r1 = B3.h.j(r1, r2)
            return r1
        L14:
            r1 = 0
            return r1
    }
}
