package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.annotation.Annotation[] f1245a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Bd.g.a[] f1246b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.Iterator<?> f1247c = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Constructor<?> f1248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.annotation.Annotation[][] f1249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1250c;

        public a(java.lang.reflect.Constructor<?> r2) {
                r1 = this;
                r1.<init>()
                r0 = -1
                r1.f1250c = r0
                r1.f1248a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Bd.g.b f1251c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.reflect.Field f1252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.reflect.Field f1253b;

        static {
                Bd.g$b r0 = new Bd.g$b
                r0.<init>()
                Bd.g.b.f1251c = r0
                return
        }

        public b() {
                r1 = this;
                r1.<init>()
                java.lang.Class<java.util.EnumSet> r0 = java.util.EnumSet.class
                java.lang.reflect.Field r0 = a(r0)
                r1.f1252a = r0
                java.lang.Class<java.util.EnumMap> r0 = java.util.EnumMap.class
                java.lang.reflect.Field r0 = a(r0)
                r1.f1253b = r0
                return
        }

        public static java.lang.reflect.Field a(java.lang.Class r9) {
                r0 = 1
                java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
                java.lang.reflect.Field[] r9 = r9.getDeclaredFields()
                int r1 = r9.length
                r2 = 0
                r3 = r2
            La:
                java.lang.Class<java.lang.Class> r4 = java.lang.Class.class
                r5 = 0
                if (r3 >= r1) goto L26
                r6 = r9[r3]
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "elementType"
                boolean r7 = r8.equals(r7)
                if (r7 == 0) goto L24
                java.lang.Class r7 = r6.getType()
                if (r7 != r4) goto L24
                goto L27
            L24:
                int r3 = r3 + r0
                goto La
            L26:
                r6 = r5
            L27:
                if (r6 != 0) goto L3a
                int r1 = r9.length
            L2a:
                if (r2 >= r1) goto L3a
                r3 = r9[r2]
                java.lang.Class r7 = r3.getType()
                if (r7 != r4) goto L38
                if (r6 == 0) goto L37
                return r5
            L37:
                r6 = r3
            L38:
                int r2 = r2 + r0
                goto L2a
            L3a:
                if (r6 == 0) goto L3f
                r6.setAccessible(r0)     // Catch: java.lang.Throwable -> L3f
            L3f:
                return r6
        }
    }

    static {
            r0 = 0
            java.lang.annotation.Annotation[] r1 = new java.lang.annotation.Annotation[r0]
            Bd.g.f1245a = r1
            Bd.g$a[] r0 = new Bd.g.a[r0]
            Bd.g.f1246b = r0
            java.util.Iterator r0 = java.util.Collections.emptyIterator()
            Bd.g.f1247c = r0
            return
    }

    public static void a(java.lang.Class r4, java.lang.Class r5, java.util.ArrayList r6) {
            if (r4 == r5) goto L2a
            if (r4 == 0) goto L2a
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            if (r4 != r0) goto L9
            goto L2a
        L9:
            boolean r0 = r6.contains(r4)
            if (r0 == 0) goto L10
            goto L2a
        L10:
            r6.add(r4)
            java.lang.Class[] r0 = r4.getInterfaces()
            int r1 = r0.length
            r2 = 0
        L19:
            if (r2 >= r1) goto L23
            r3 = r0[r2]
            a(r3, r5, r6)
            int r2 = r2 + 1
            goto L19
        L23:
            java.lang.Class r4 = r4.getSuperclass()
            a(r4, r5, r6)
        L2a:
            return
    }

    public static void b(p303od.g r2, java.util.ArrayList r3, boolean r4) {
            if (r2 != 0) goto L3
            goto L38
        L3:
            java.lang.Class<?> r0 = r2.f67370b
            if (r0 == 0) goto L38
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r0 != r1) goto Lc
            goto L38
        Lc:
            if (r4 == 0) goto L18
            boolean r4 = r3.contains(r2)
            if (r4 == 0) goto L15
            goto L38
        L15:
            r3.add(r2)
        L18:
            java.util.List r4 = r2.n1()
            java.util.Iterator r4 = r4.iterator()
        L20:
            boolean r0 = r4.hasNext()
            r1 = 1
            if (r0 == 0) goto L31
            java.lang.Object r0 = r4.next()
            od.g r0 = (p303od.g) r0
            b(r0, r3, r1)
            goto L20
        L31:
            od.g r2 = r2.r1()
            b(r2, r3, r1)
        L38:
            return
    }

    public static void c(java.lang.reflect.Member r4, boolean r5) {
            r0 = r4
            java.lang.reflect.AccessibleObject r0 = (java.lang.reflect.AccessibleObject) r0
            if (r5 != 0) goto L20
            int r5 = r4.getModifiers()     // Catch: java.lang.SecurityException -> L1e
            boolean r5 = java.lang.reflect.Modifier.isPublic(r5)     // Catch: java.lang.SecurityException -> L1e
            if (r5 == 0) goto L20
            java.lang.Class r5 = r4.getDeclaringClass()     // Catch: java.lang.SecurityException -> L1e
            int r5 = r5.getModifiers()     // Catch: java.lang.SecurityException -> L1e
            boolean r5 = java.lang.reflect.Modifier.isPublic(r5)     // Catch: java.lang.SecurityException -> L1e
            if (r5 != 0) goto L2b
            goto L20
        L1e:
            r5 = move-exception
            goto L25
        L20:
            r5 = 1
            r0.setAccessible(r5)     // Catch: java.lang.SecurityException -> L1e
            return
        L25:
            boolean r0 = r0.isAccessible()
            if (r0 == 0) goto L2c
        L2b:
            return
        L2c:
            java.lang.Class r0 = r4.getDeclaringClass()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Cannot access "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = " (from class "
            r2.append(r4)
            java.lang.String r4 = r0.getName()
            r2.append(r4)
            java.lang.String r4 = "; failed to set access: "
            r2.append(r4)
            java.lang.String r4 = r5.getMessage()
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r1.<init>(r4)
            throw r1
    }

    public static java.lang.String d(java.lang.Object r0) {
            if (r0 != 0) goto L5
            java.lang.String r0 = "[null]"
            return r0
        L5:
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = o(r0)
            return r0
    }

    public static <T> T e(java.lang.Class<T> r4, boolean r5) throws java.lang.IllegalArgumentException {
            java.lang.String r0 = ", problem: "
            java.lang.String r1 = "Default constructor for "
            r2 = 0
            java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            java.lang.reflect.Constructor r3 = r4.getDeclaredConstructor(r3)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            if (r5 == 0) goto L13
            c(r3, r5)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            goto L71
        L11:
            r5 = move-exception
            goto L39
        L13:
            int r5 = r3.getModifiers()     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            boolean r5 = java.lang.reflect.Modifier.isPublic(r5)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            if (r5 == 0) goto L1e
            goto L71
        L1e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            r3.<init>(r1)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            java.lang.String r1 = r4.getName()     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            r3.append(r1)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            java.lang.String r1 = " is not accessible (non-public?): not allowed to try modify access via Reflection: cannot instantiate type"
            r3.append(r1)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            r5.<init>(r1)     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
            throw r5     // Catch: java.lang.Exception -> L11 java.lang.NoSuchMethodException -> L70
        L39:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to find default constructor of class "
            r1.<init>(r2)
            java.lang.String r4 = r4.getName()
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = r5.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
        L55:
            java.lang.Throwable r0 = r5.getCause()
            if (r0 == 0) goto L60
            java.lang.Throwable r5 = r5.getCause()
            goto L55
        L60:
            q(r5)
            boolean r0 = r5 instanceof java.lang.Error
            if (r0 != 0) goto L6d
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4, r5)
            throw r0
        L6d:
            java.lang.Error r5 = (java.lang.Error) r5
            throw r5
        L70:
            r3 = 0
        L71:
            if (r3 == 0) goto Lb2
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L7a
            java.lang.Object r4 = r3.newInstance(r5)     // Catch: java.lang.Exception -> L7a
            return r4
        L7a:
            r5 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to instantiate class "
            r1.<init>(r2)
            java.lang.String r4 = r4.getName()
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = r5.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
        L97:
            java.lang.Throwable r0 = r5.getCause()
            if (r0 == 0) goto La2
            java.lang.Throwable r5 = r5.getCause()
            goto L97
        La2:
            q(r5)
            boolean r0 = r5 instanceof java.lang.Error
            if (r0 != 0) goto Laf
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r4, r5)
            throw r0
        Laf:
            java.lang.Error r5 = (java.lang.Error) r5
            throw r5
        Lb2:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Class "
            r0.<init>(r1)
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            java.lang.String r4 = " has no default (no arg) constructor"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            throw r5
    }

    public static java.lang.String f(java.lang.Throwable r1) {
            boolean r0 = r1 instanceof com.fasterxml.jackson.core.i
            if (r0 == 0) goto Lb
            com.fasterxml.jackson.core.i r1 = (com.fasterxml.jackson.core.i) r1
            java.lang.String r1 = r1.a()
            return r1
        Lb:
            java.lang.String r1 = r1.getMessage()
            return r1
    }

    public static java.lang.annotation.Annotation[] g(java.lang.Class<?> r1) {
            boolean r0 = n(r1)
            if (r0 == 0) goto L9
            java.lang.annotation.Annotation[] r1 = Bd.g.f1245a
            return r1
        L9:
            java.lang.annotation.Annotation[] r1 = r1.getDeclaredAnnotations()
            return r1
    }

    public static java.lang.reflect.Method[] h(java.lang.Class<?> r2) {
            java.lang.reflect.Method[] r2 = r2.getDeclaredMethods()     // Catch: java.lang.NoClassDefFoundError -> L5
            return r2
        L5:
            r0 = move-exception
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.ClassLoader r1 = r1.getContextClassLoader()
            if (r1 == 0) goto L22
            java.lang.String r2 = r2.getName()     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.Class r2 = r1.loadClass(r2)     // Catch: java.lang.ClassNotFoundException -> L1d
            java.lang.reflect.Method[] r2 = r2.getDeclaredMethods()
            return r2
        L1d:
            r2 = move-exception
            r0.addSuppressed(r2)
            throw r0
        L22:
            throw r0
    }

    public static Bd.g.a[] i(java.lang.Class<?> r5) {
            boolean r0 = r5.isInterface()
            if (r0 != 0) goto L24
            boolean r0 = n(r5)
            if (r0 == 0) goto Ld
            goto L24
        Ld:
            java.lang.reflect.Constructor[] r5 = r5.getDeclaredConstructors()
            int r0 = r5.length
            Bd.g$a[] r1 = new Bd.g.a[r0]
            r2 = 0
        L15:
            if (r2 >= r0) goto L23
            Bd.g$a r3 = new Bd.g$a
            r4 = r5[r2]
            r3.<init>(r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L15
        L23:
            return r1
        L24:
            Bd.g$a[] r5 = Bd.g.f1246b
            return r5
    }

    public static java.lang.Class<?> j(java.lang.Class<?> r2) {
            r0 = 0
            boolean r1 = n(r2)     // Catch: java.lang.SecurityException -> L24
            if (r1 != 0) goto Le
            java.lang.reflect.Method r1 = r2.getEnclosingMethod()     // Catch: java.lang.SecurityException -> L24
            if (r1 == 0) goto Le
            return r0
        Le:
            int r1 = r2.getModifiers()     // Catch: java.lang.SecurityException -> L24
            boolean r1 = java.lang.reflect.Modifier.isStatic(r1)     // Catch: java.lang.SecurityException -> L24
            if (r1 != 0) goto L24
            boolean r1 = n(r2)     // Catch: java.lang.SecurityException -> L24
            if (r1 == 0) goto L1f
            return r0
        L1f:
            java.lang.Class r2 = r2.getEnclosingClass()     // Catch: java.lang.SecurityException -> L24
            return r2
        L24:
            return r0
    }

    public static boolean k(java.lang.Class r0, java.lang.Object r1) {
            if (r1 == 0) goto La
            java.lang.Class r1 = r1.getClass()
            if (r1 != r0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    public static boolean l(java.lang.Class<?> r1) {
            java.lang.Class<java.lang.Void> r0 = java.lang.Void.class
            if (r1 == r0) goto Lf
            java.lang.Class r0 = java.lang.Void.TYPE
            if (r1 == r0) goto Lf
            java.lang.Class<pd.h> r0 = p323pd.h.class
            if (r1 != r0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public static boolean m(p303od.l r1) {
            if (r1 == 0) goto L11
            java.lang.Class r1 = r1.getClass()
            java.lang.Class<pd.a> r0 = p323pd.a.class
            java.lang.annotation.Annotation r1 = r1.getAnnotation(r0)
            if (r1 == 0) goto Lf
            goto L11
        Lf:
            r1 = 0
            return r1
        L11:
            r1 = 1
            return r1
    }

    public static boolean n(java.lang.Class<?> r1) {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            if (r1 == r0) goto Ld
            boolean r1 = r1.isPrimitive()
            if (r1 == 0) goto Lb
            goto Ld
        Lb:
            r1 = 0
            return r1
        Ld:
            r1 = 1
            return r1
    }

    public static java.lang.String o(java.lang.Class<?> r3) {
            java.lang.String r0 = "[null]"
            if (r3 != 0) goto L5
            return r0
        L5:
            r1 = 0
        L6:
            boolean r2 = r3.isArray()
            if (r2 == 0) goto L13
            int r1 = r1 + 1
            java.lang.Class r3 = r3.getComponentType()
            goto L6
        L13:
            boolean r2 = r3.isPrimitive()
            if (r2 == 0) goto L1e
            java.lang.String r3 = r3.getSimpleName()
            goto L22
        L1e:
            java.lang.String r3 = r3.getName()
        L22:
            if (r1 <= 0) goto L36
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r3)
        L29:
            java.lang.String r3 = "[]"
            r2.append(r3)
            int r1 = r1 + (-1)
            if (r1 > 0) goto L29
            java.lang.String r3 = r2.toString()
        L36:
            if (r3 != 0) goto L39
            return r0
        L39:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r3.length()
            int r1 = r1 + 2
            r0.<init>(r1)
            r1 = 96
            r0.append(r1)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public static java.lang.Class<?> p(java.lang.Class<?> r1) {
            boolean r0 = r1.isPrimitive()
            if (r0 == 0) goto L7
            return r1
        L7:
            java.lang.Class<java.lang.Integer> r0 = java.lang.Integer.class
            if (r1 != r0) goto Le
            java.lang.Class r1 = java.lang.Integer.TYPE
            return r1
        Le:
            java.lang.Class<java.lang.Long> r0 = java.lang.Long.class
            if (r1 != r0) goto L15
            java.lang.Class r1 = java.lang.Long.TYPE
            return r1
        L15:
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            if (r1 != r0) goto L1c
            java.lang.Class r1 = java.lang.Boolean.TYPE
            return r1
        L1c:
            java.lang.Class<java.lang.Double> r0 = java.lang.Double.class
            if (r1 != r0) goto L23
            java.lang.Class r1 = java.lang.Double.TYPE
            return r1
        L23:
            java.lang.Class<java.lang.Float> r0 = java.lang.Float.class
            if (r1 != r0) goto L2a
            java.lang.Class r1 = java.lang.Float.TYPE
            return r1
        L2a:
            java.lang.Class<java.lang.Byte> r0 = java.lang.Byte.class
            if (r1 != r0) goto L31
            java.lang.Class r1 = java.lang.Byte.TYPE
            return r1
        L31:
            java.lang.Class<java.lang.Short> r0 = java.lang.Short.class
            if (r1 != r0) goto L38
            java.lang.Class r1 = java.lang.Short.TYPE
            return r1
        L38:
            java.lang.Class<java.lang.Character> r0 = java.lang.Character.class
            if (r1 != r0) goto L3f
            java.lang.Class r1 = java.lang.Character.TYPE
            return r1
        L3f:
            r1 = 0
            return r1
    }

    public static void q(java.lang.Throwable r1) {
            boolean r0 = r1 instanceof java.lang.RuntimeException
            if (r0 != 0) goto L5
            return
        L5:
            java.lang.RuntimeException r1 = (java.lang.RuntimeException) r1
            throw r1
    }

    public static void r(java.lang.Class r4, p518zd.U r5, java.lang.String r6) {
            java.lang.Class r0 = r5.getClass()
            if (r0 != r4) goto L7
            return
        L7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.Class r5 = r5.getClass()
            java.lang.String r5 = r5.getName()
            java.lang.String r4 = r4.getName()
            java.lang.String r1 = "Sub-class "
            java.lang.String r2 = " (of class "
            java.lang.String r3 = ") must override method '"
            java.lang.StringBuilder r4 = A6.m.b(r1, r5, r2, r4, r3)
            java.lang.String r5 = "'"
            java.lang.String r4 = J3.B.a(r4, r6, r5)
            r0.<init>(r4)
            throw r0
    }
}
