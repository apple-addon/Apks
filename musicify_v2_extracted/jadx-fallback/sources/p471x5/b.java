package p471x5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.C1093a<java.lang.String, java.lang.reflect.Method> f82989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1093a<java.lang.String, java.lang.reflect.Method> f82990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.C1093a<java.lang.String, java.lang.Class> f82991c;

    public b(F.C1093a<java.lang.String, java.lang.reflect.Method> r1, F.C1093a<java.lang.String, java.lang.reflect.Method> r2, F.C1093a<java.lang.String, java.lang.Class> r3) {
            r0 = this;
            r0.<init>()
            r0.f82989a = r1
            r0.f82990b = r2
            r0.f82991c = r3
            return
    }

    public abstract p471x5.c a();

    public final java.lang.Class b(java.lang.Class<? extends p471x5.d> r5) throws java.lang.ClassNotFoundException {
            r4 = this;
            java.lang.String r0 = r5.getName()
            F.a<java.lang.String, java.lang.Class> r4 = r4.f82991c
            java.lang.Object r0 = r4.get(r0)
            java.lang.Class r0 = (java.lang.Class) r0
            if (r0 != 0) goto L32
            java.lang.Package r0 = r5.getPackage()
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = r5.getSimpleName()
            java.lang.String r2 = "."
            java.lang.String r3 = "Parcelizer"
            java.lang.String r0 = I3.C1283d.d(r0, r2, r1, r3)
            r1 = 0
            java.lang.ClassLoader r2 = r5.getClassLoader()
            java.lang.Class r0 = java.lang.Class.forName(r0, r1, r2)
            java.lang.String r5 = r5.getName()
            r4.put(r5, r0)
        L32:
            return r0
    }

    public final java.lang.reflect.Method c(java.lang.String r4) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
            r3 = this;
            F.a<java.lang.String, java.lang.reflect.Method> r3 = r3.f82989a
            java.lang.Object r0 = r3.get(r4)
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            if (r0 != 0) goto L25
            java.lang.System.currentTimeMillis()
            java.lang.Class<x5.b> r0 = p471x5.b.class
            java.lang.ClassLoader r1 = r0.getClassLoader()
            r2 = 1
            java.lang.Class r1 = java.lang.Class.forName(r4, r2, r1)
            java.lang.String r2 = "read"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.reflect.Method r0 = r1.getDeclaredMethod(r2, r0)
            r3.put(r4, r0)
        L25:
            return r0
    }

    public final java.lang.reflect.Method d(java.lang.Class r4) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.ClassNotFoundException {
            r3 = this;
            java.lang.String r0 = r4.getName()
            F.a<java.lang.String, java.lang.reflect.Method> r1 = r3.f82990b
            java.lang.Object r0 = r1.get(r0)
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            if (r0 != 0) goto L29
            java.lang.Class r3 = r3.b(r4)
            java.lang.System.currentTimeMillis()
            java.lang.Class<x5.b> r0 = p471x5.b.class
            java.lang.Class[] r0 = new java.lang.Class[]{r4, r0}
            java.lang.String r2 = "write"
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r2, r0)
            java.lang.String r4 = r4.getName()
            r1.put(r4, r3)
            return r3
        L29:
            return r0
    }

    public abstract boolean e();

    public abstract byte[] f();

    public abstract java.lang.CharSequence g();

    public abstract boolean h(int r1);

    public abstract int i();

    public final int j(int r1, int r2) {
            r0 = this;
            boolean r2 = r0.h(r2)
            if (r2 != 0) goto L7
            return r1
        L7:
            int r0 = r0.i()
            return r0
    }

    public abstract <T extends android.os.Parcelable> T k();

    public abstract java.lang.String l();

    public final <T extends p471x5.d> T m() {
            r3 = this;
            java.lang.String r0 = r3.l()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            x5.c r2 = r3.a()
            java.lang.reflect.Method r3 = r3.c(r0)     // Catch: java.lang.ClassNotFoundException -> L1b java.lang.NoSuchMethodException -> L24 java.lang.reflect.InvocationTargetException -> L2d java.lang.IllegalAccessException -> L45
            java.lang.Object[] r0 = new java.lang.Object[]{r2}     // Catch: java.lang.ClassNotFoundException -> L1b java.lang.NoSuchMethodException -> L24 java.lang.reflect.InvocationTargetException -> L2d java.lang.IllegalAccessException -> L45
            java.lang.Object r3 = r3.invoke(r1, r0)     // Catch: java.lang.ClassNotFoundException -> L1b java.lang.NoSuchMethodException -> L24 java.lang.reflect.InvocationTargetException -> L2d java.lang.IllegalAccessException -> L45
            x5.d r3 = (p471x5.d) r3     // Catch: java.lang.ClassNotFoundException -> L1b java.lang.NoSuchMethodException -> L24 java.lang.reflect.InvocationTargetException -> L2d java.lang.IllegalAccessException -> L45
            return r3
        L1b:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "VersionedParcel encountered ClassNotFoundException"
            r0.<init>(r1, r3)
            throw r0
        L24:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "VersionedParcel encountered NoSuchMethodException"
            r0.<init>(r1, r3)
            throw r0
        L2d:
            r3 = move-exception
            java.lang.Throwable r0 = r3.getCause()
            boolean r0 = r0 instanceof java.lang.RuntimeException
            if (r0 == 0) goto L3d
            java.lang.Throwable r3 = r3.getCause()
            java.lang.RuntimeException r3 = (java.lang.RuntimeException) r3
            throw r3
        L3d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "VersionedParcel encountered InvocationTargetException"
            r0.<init>(r1, r3)
            throw r0
        L45:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "VersionedParcel encountered IllegalAccessException"
            r0.<init>(r1, r3)
            throw r0
    }

    public abstract void n(int r1);

    public abstract void o(boolean r1);

    public abstract void p(byte[] r1);

    public abstract void q(java.lang.CharSequence r1);

    public abstract void r(int r1);

    public final void s(int r1, int r2) {
            r0 = this;
            r0.n(r2)
            r0.r(r1)
            return
    }

    public abstract void t(android.os.Parcelable r1);

    public abstract void u(java.lang.String r1);

    public final void v(p471x5.d r4) {
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L7
            r3.u(r0)
            return
        L7:
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.ClassNotFoundException -> L60
            java.lang.Class r1 = r3.b(r1)     // Catch: java.lang.ClassNotFoundException -> L60
            java.lang.String r1 = r1.getName()
            r3.u(r1)
            x5.c r1 = r3.a()
            java.lang.Class r2 = r4.getClass()     // Catch: java.lang.ClassNotFoundException -> L2d java.lang.NoSuchMethodException -> L36 java.lang.reflect.InvocationTargetException -> L3f java.lang.IllegalAccessException -> L57
            java.lang.reflect.Method r3 = r3.d(r2)     // Catch: java.lang.ClassNotFoundException -> L2d java.lang.NoSuchMethodException -> L36 java.lang.reflect.InvocationTargetException -> L3f java.lang.IllegalAccessException -> L57
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r1}     // Catch: java.lang.ClassNotFoundException -> L2d java.lang.NoSuchMethodException -> L36 java.lang.reflect.InvocationTargetException -> L3f java.lang.IllegalAccessException -> L57
            r3.invoke(r0, r4)     // Catch: java.lang.ClassNotFoundException -> L2d java.lang.NoSuchMethodException -> L36 java.lang.reflect.InvocationTargetException -> L3f java.lang.IllegalAccessException -> L57
            r1.w()
            return
        L2d:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "VersionedParcel encountered ClassNotFoundException"
            r4.<init>(r0, r3)
            throw r4
        L36:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "VersionedParcel encountered NoSuchMethodException"
            r4.<init>(r0, r3)
            throw r4
        L3f:
            r3 = move-exception
            java.lang.Throwable r4 = r3.getCause()
            boolean r4 = r4 instanceof java.lang.RuntimeException
            if (r4 == 0) goto L4f
            java.lang.Throwable r3 = r3.getCause()
            java.lang.RuntimeException r3 = (java.lang.RuntimeException) r3
            throw r3
        L4f:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "VersionedParcel encountered InvocationTargetException"
            r4.<init>(r0, r3)
            throw r4
        L57:
            r3 = move-exception
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r0 = "VersionedParcel encountered IllegalAccessException"
            r4.<init>(r0, r3)
            throw r4
        L60:
            r3 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getSimpleName()
            java.lang.String r1 = " does not have a Parcelizer"
            java.lang.String r4 = r4.concat(r1)
            r0.<init>(r4, r3)
            throw r0
    }
}
