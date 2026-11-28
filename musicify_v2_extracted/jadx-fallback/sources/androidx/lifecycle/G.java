package androidx.lifecycle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.HashMap f31441a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashMap f31442b = null;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.lifecycle.G.f31441a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.lifecycle.G.f31442b = r0
            return
    }

    public static androidx.lifecycle.InterfaceC2918p a(java.lang.reflect.Constructor r0, androidx.lifecycle.B r1) {
            java.lang.Object[] r1 = new java.lang.Object[]{r1}     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L1c
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L1c
            kotlin.jvm.internal.l.d(r0)     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L1c
            androidx.lifecycle.p r0 = (androidx.lifecycle.InterfaceC2918p) r0     // Catch: java.lang.reflect.InvocationTargetException -> Le java.lang.InstantiationException -> L15 java.lang.IllegalAccessException -> L1c
            return r0
        Le:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L15:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L1c:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    public static int b(java.lang.Class r13) {
            java.util.HashMap r0 = androidx.lifecycle.G.f31441a
            java.lang.Object r1 = r0.get(r13)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto Lf
            int r13 = r1.intValue()
            return r13
        Lf:
            java.lang.String r1 = r13.getCanonicalName()
            r2 = 1
            if (r1 != 0) goto L18
            goto L145
        L18:
            r1 = 0
            java.lang.Package r3 = r13.getPackage()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = r13.getCanonicalName()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            if (r3 == 0) goto L28
            java.lang.String r3 = r3.getName()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            goto L2a
        L28:
            java.lang.String r3 = ""
        L2a:
            kotlin.jvm.internal.l.d(r3)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            int r5 = r3.length()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            if (r5 != 0) goto L34
            goto L45
        L34:
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            int r5 = r3.length()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            int r5 = r5 + r2
            java.lang.String r4 = r4.substring(r5)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.l.f(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
        L45:
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.String r5 = "."
            java.lang.String r6 = "_"
            java.lang.String r4 = Gj.w.B(r4, r5, r6)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.String r5 = "_LifecycleAdapter"
            java.lang.String r4 = r4.concat(r5)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            int r5 = r3.length()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            if (r5 != 0) goto L5d
            goto L71
        L5d:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            r5.<init>()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            r5.append(r3)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            r3 = 46
            r5.append(r3)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            r5.append(r4)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.String r4 = r5.toString()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
        L71:
            java.lang.Class r3 = java.lang.Class.forName(r4)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.Class[] r4 = new java.lang.Class[]{r13}     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r4)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            boolean r4 = r3.isAccessible()     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            if (r4 != 0) goto L8f
            r3.setAccessible(r2)     // Catch: java.lang.NoSuchMethodException -> L87 java.lang.ClassNotFoundException -> L8e
            goto L8f
        L87:
            r13 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r13)
            throw r0
        L8e:
            r3 = r1
        L8f:
            java.util.HashMap r4 = androidx.lifecycle.G.f31442b
            r5 = 2
            if (r3 == 0) goto L9e
            java.util.List r1 = Bd.c.l(r3)
            r4.put(r13, r1)
        L9b:
            r2 = r5
            goto L145
        L9e:
            androidx.lifecycle.d r3 = androidx.lifecycle.C2906d.f31537c
            java.util.HashMap r6 = r3.f31539b
            java.lang.Object r7 = r6.get(r13)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r8 = 0
            if (r7 == 0) goto Lb0
            boolean r3 = r7.booleanValue()
            goto Ld2
        Lb0:
            java.lang.reflect.Method[] r7 = r13.getDeclaredMethods()     // Catch: java.lang.NoClassDefFoundError -> L14d
            int r9 = r7.length
            r10 = r8
        Lb6:
            if (r10 >= r9) goto Lcc
            r11 = r7[r10]
            java.lang.Class<androidx.lifecycle.L> r12 = androidx.lifecycle.L.class
            java.lang.annotation.Annotation r11 = r11.getAnnotation(r12)
            androidx.lifecycle.L r11 = (androidx.lifecycle.L) r11
            if (r11 == 0) goto Lc9
            r3.a(r13, r7)
            r3 = r2
            goto Ld2
        Lc9:
            int r10 = r10 + 1
            goto Lb6
        Lcc:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r6.put(r13, r3)
            r3 = r8
        Ld2:
            if (r3 == 0) goto Ld6
            goto L145
        Ld6:
            java.lang.Class r3 = r13.getSuperclass()
            java.lang.Class<androidx.lifecycle.B> r6 = androidx.lifecycle.B.class
            if (r3 == 0) goto Le6
            boolean r7 = r6.isAssignableFrom(r3)
            if (r7 == 0) goto Le6
            r7 = r2
            goto Le7
        Le6:
            r7 = r8
        Le7:
            if (r7 == 0) goto L101
            kotlin.jvm.internal.l.d(r3)
            int r1 = b(r3)
            if (r1 != r2) goto Lf3
            goto L145
        Lf3:
            java.util.ArrayList r1 = new java.util.ArrayList
            java.lang.Object r3 = r4.get(r3)
            kotlin.jvm.internal.l.d(r3)
            java.util.Collection r3 = (java.util.Collection) r3
            r1.<init>(r3)
        L101:
            java.lang.Class[] r3 = r13.getInterfaces()
            java.lang.String r7 = "getInterfaces(...)"
            kotlin.jvm.internal.l.f(r3, r7)
            int r7 = r3.length
            r9 = r8
        L10c:
            if (r9 >= r7) goto L13e
            r10 = r3[r9]
            if (r10 == 0) goto L11a
            boolean r11 = r6.isAssignableFrom(r10)
            if (r11 == 0) goto L11a
            r11 = r2
            goto L11b
        L11a:
            r11 = r8
        L11b:
            if (r11 != 0) goto L11e
            goto L13b
        L11e:
            kotlin.jvm.internal.l.d(r10)
            int r11 = b(r10)
            if (r11 != r2) goto L128
            goto L145
        L128:
            if (r1 != 0) goto L12f
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L12f:
            java.lang.Object r10 = r4.get(r10)
            kotlin.jvm.internal.l.d(r10)
            java.util.Collection r10 = (java.util.Collection) r10
            r1.addAll(r10)
        L13b:
            int r9 = r9 + 1
            goto L10c
        L13e:
            if (r1 == 0) goto L145
            r4.put(r13, r1)
            goto L9b
        L145:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r0.put(r13, r1)
            return r2
        L14d:
            r13 = move-exception
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor."
            r0.<init>(r1, r13)
            throw r0
    }
}
