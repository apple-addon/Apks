package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.C4612h3;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4681r3<T extends com.google.android.gms.internal.measurement.C4612h3> {
    public AbstractC4681r3() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.android.gms.internal.measurement.C4612h3 a() {
            java.lang.Class<com.google.android.gms.internal.measurement.r3> r0 = com.google.android.gms.internal.measurement.AbstractC4681r3.class
            java.lang.ClassLoader r1 = r0.getClassLoader()
            java.lang.Class<com.google.android.gms.internal.measurement.h3> r2 = com.google.android.gms.internal.measurement.C4612h3.class
            boolean r3 = r2.equals(r2)
            if (r3 == 0) goto L11
            java.lang.String r0 = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader"
            goto L33
        L11:
            java.lang.Package r3 = r2.getPackage()
            java.lang.Package r0 = r0.getPackage()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L107
            java.lang.Package r0 = r2.getPackage()
            java.lang.String r0 = r0.getName()
            java.lang.String r3 = r2.getSimpleName()
            java.lang.String r4 = ".BlazeGenerated"
            java.lang.String r5 = "Loader"
            java.lang.String r0 = I3.C1283d.d(r0, r4, r3, r5)
        L33:
            r3 = 0
            r4 = 1
            java.lang.Class r0 = java.lang.Class.forName(r0, r4, r1)     // Catch: java.lang.ClassNotFoundException -> L72
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L52 java.lang.IllegalAccessException -> L54 java.lang.InstantiationException -> L56 java.lang.NoSuchMethodException -> L58 java.lang.ClassNotFoundException -> L72
            java.lang.reflect.Constructor r0 = r0.getConstructor(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L52 java.lang.IllegalAccessException -> L54 java.lang.InstantiationException -> L56 java.lang.NoSuchMethodException -> L58 java.lang.ClassNotFoundException -> L72
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.reflect.InvocationTargetException -> L52 java.lang.IllegalAccessException -> L54 java.lang.InstantiationException -> L56 java.lang.NoSuchMethodException -> L58 java.lang.ClassNotFoundException -> L72
            java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.reflect.InvocationTargetException -> L52 java.lang.IllegalAccessException -> L54 java.lang.InstantiationException -> L56 java.lang.NoSuchMethodException -> L58 java.lang.ClassNotFoundException -> L72
            com.google.android.gms.internal.measurement.r3 r0 = (com.google.android.gms.internal.measurement.AbstractC4681r3) r0     // Catch: java.lang.reflect.InvocationTargetException -> L52 java.lang.IllegalAccessException -> L54 java.lang.InstantiationException -> L56 java.lang.NoSuchMethodException -> L58 java.lang.ClassNotFoundException -> L72
            com.google.android.gms.internal.measurement.h3 r0 = r0.b()     // Catch: java.lang.ClassNotFoundException -> L72
            java.lang.Object r0 = r2.cast(r0)     // Catch: java.lang.ClassNotFoundException -> L72
            com.google.android.gms.internal.measurement.h3 r0 = (com.google.android.gms.internal.measurement.C4612h3) r0     // Catch: java.lang.ClassNotFoundException -> L72
            return r0
        L52:
            r0 = move-exception
            goto L5a
        L54:
            r0 = move-exception
            goto L60
        L56:
            r0 = move-exception
            goto L66
        L58:
            r0 = move-exception
            goto L6c
        L5a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.ClassNotFoundException -> L72
            r1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L72
            throw r1     // Catch: java.lang.ClassNotFoundException -> L72
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.ClassNotFoundException -> L72
            r1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L72
            throw r1     // Catch: java.lang.ClassNotFoundException -> L72
        L66:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.ClassNotFoundException -> L72
            r1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L72
            throw r1     // Catch: java.lang.ClassNotFoundException -> L72
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.ClassNotFoundException -> L72
            r1.<init>(r0)     // Catch: java.lang.ClassNotFoundException -> L72
            throw r1     // Catch: java.lang.ClassNotFoundException -> L72
        L72:
            com.google.android.gms.internal.measurement.r3[] r0 = new com.google.android.gms.internal.measurement.AbstractC4681r3[r3]     // Catch: java.lang.Throwable -> Lfc
            java.util.List r0 = java.util.Arrays.asList(r0)     // Catch: java.lang.Throwable -> Lfc
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> Lfc
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        L81:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r1.next()     // Catch: java.util.ServiceConfigurationError -> L9b
            com.google.android.gms.internal.measurement.r3 r0 = (com.google.android.gms.internal.measurement.AbstractC4681r3) r0     // Catch: java.util.ServiceConfigurationError -> L9b
            com.google.android.gms.internal.measurement.h3 r0 = r0.b()     // Catch: java.util.ServiceConfigurationError -> L9b
            java.lang.Object r0 = r2.cast(r0)     // Catch: java.util.ServiceConfigurationError -> L9b
            com.google.android.gms.internal.measurement.h3 r0 = (com.google.android.gms.internal.measurement.C4612h3) r0     // Catch: java.util.ServiceConfigurationError -> L9b
            r5.add(r0)     // Catch: java.util.ServiceConfigurationError -> L9b
            goto L81
        L9b:
            r0 = move-exception
            r11 = r0
            java.lang.Class<com.google.android.gms.internal.measurement.e3> r0 = com.google.android.gms.internal.measurement.AbstractC4591e3.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r6 = java.util.logging.Logger.getLogger(r0)
            java.util.logging.Level r7 = java.util.logging.Level.SEVERE
            java.lang.String r0 = r2.getSimpleName()
            java.lang.String r8 = "Unable to load "
            java.lang.String r10 = r8.concat(r0)
            java.lang.String r8 = "com.google.protobuf.GeneratedExtensionRegistryLoader"
            java.lang.String r9 = "load"
            r6.logp(r7, r8, r9, r10, r11)
            goto L81
        Lbb:
            int r0 = r5.size()
            if (r0 != r4) goto Lc8
            java.lang.Object r0 = r5.get(r3)
            com.google.android.gms.internal.measurement.h3 r0 = (com.google.android.gms.internal.measurement.C4612h3) r0
            return r0
        Lc8:
            int r0 = r5.size()
            r1 = 0
            if (r0 != 0) goto Ld0
            return r1
        Ld0:
            java.lang.String r0 = "combine"
            java.lang.Class<java.util.Collection> r3 = java.util.Collection.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3}     // Catch: java.lang.reflect.InvocationTargetException -> Le7 java.lang.IllegalAccessException -> Lee java.lang.NoSuchMethodException -> Lf5
            java.lang.reflect.Method r0 = r2.getMethod(r0, r3)     // Catch: java.lang.reflect.InvocationTargetException -> Le7 java.lang.IllegalAccessException -> Lee java.lang.NoSuchMethodException -> Lf5
            java.lang.Object[] r2 = new java.lang.Object[]{r5}     // Catch: java.lang.reflect.InvocationTargetException -> Le7 java.lang.IllegalAccessException -> Lee java.lang.NoSuchMethodException -> Lf5
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> Le7 java.lang.IllegalAccessException -> Lee java.lang.NoSuchMethodException -> Lf5
            com.google.android.gms.internal.measurement.h3 r0 = (com.google.android.gms.internal.measurement.C4612h3) r0     // Catch: java.lang.reflect.InvocationTargetException -> Le7 java.lang.IllegalAccessException -> Lee java.lang.NoSuchMethodException -> Lf5
            return r0
        Le7:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        Lee:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        Lf5:
            r0 = move-exception
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
        Lfc:
            r0 = move-exception
            java.util.ServiceConfigurationError r1 = new java.util.ServiceConfigurationError
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
        L107:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r2.getName()
            r0.<init>(r1)
            throw r0
    }

    public abstract T b();
}
