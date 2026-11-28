package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4749c0 extends com.google.android.gms.internal.play_billing.Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f54080a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f54081b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f54082c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f54083d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f54084e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f54085f = 0;

    static {
            java.lang.String r0 = "a"
            java.lang.String r1 = "b"
            java.lang.Class<com.google.android.gms.internal.play_billing.d0> r2 = com.google.android.gms.internal.play_billing.C4753d0.class
            sun.misc.Unsafe r3 = sun.misc.Unsafe.getUnsafe()     // Catch: java.lang.SecurityException -> Lb
            goto L35
        Lb:
            com.google.android.gms.internal.play_billing.h0 r3 = new com.google.android.gms.internal.play_billing.h0     // Catch: java.lang.Exception -> L75
            r3.<init>()     // Catch: java.lang.Exception -> L75
            java.lang.String r4 = "java.security.AccessController"
            java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch: java.lang.Exception -> L2e
            java.lang.String r5 = "doPrivileged"
            java.lang.Class<java.security.PrivilegedExceptionAction> r6 = java.security.PrivilegedExceptionAction.class
            java.lang.Class[] r6 = new java.lang.Class[]{r6}     // Catch: java.lang.Exception -> L2e
            java.lang.reflect.Method r4 = r4.getMethod(r5, r6)     // Catch: java.lang.Exception -> L2e
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L2e
            r5 = 0
            java.lang.Object r3 = r4.invoke(r5, r3)     // Catch: java.lang.Exception -> L2e
            sun.misc.Unsafe r3 = (sun.misc.Unsafe) r3     // Catch: java.lang.Exception -> L2e
            goto L35
        L2e:
            sun.misc.Unsafe r3 = h()     // Catch: java.lang.Exception -> L75
            r4 = r3
            sun.misc.Unsafe r4 = (sun.misc.Unsafe) r4     // Catch: java.lang.Exception -> L75
        L35:
            java.lang.Class<com.google.android.gms.internal.play_billing.e0> r4 = com.google.android.gms.internal.play_billing.AbstractC4757e0.class
            java.lang.String r5 = "c"
            java.lang.reflect.Field r5 = r4.getDeclaredField(r5)     // Catch: java.lang.NoSuchFieldException -> L6e
            long r5 = r3.objectFieldOffset(r5)     // Catch: java.lang.NoSuchFieldException -> L6e
            com.google.android.gms.internal.play_billing.C4749c0.f54082c = r5     // Catch: java.lang.NoSuchFieldException -> L6e
            java.lang.reflect.Field r5 = r4.getDeclaredField(r1)     // Catch: java.lang.NoSuchFieldException -> L6e
            long r5 = r3.objectFieldOffset(r5)     // Catch: java.lang.NoSuchFieldException -> L6e
            com.google.android.gms.internal.play_billing.C4749c0.f54081b = r5     // Catch: java.lang.NoSuchFieldException -> L6e
            java.lang.reflect.Field r4 = r4.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L6e
            long r4 = r3.objectFieldOffset(r4)     // Catch: java.lang.NoSuchFieldException -> L6e
            com.google.android.gms.internal.play_billing.C4749c0.f54083d = r4     // Catch: java.lang.NoSuchFieldException -> L6e
            java.lang.reflect.Field r0 = r2.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L6e
            long r4 = r3.objectFieldOffset(r0)     // Catch: java.lang.NoSuchFieldException -> L6e
            com.google.android.gms.internal.play_billing.C4749c0.f54084e = r4     // Catch: java.lang.NoSuchFieldException -> L6e
            java.lang.reflect.Field r0 = r2.getDeclaredField(r1)     // Catch: java.lang.NoSuchFieldException -> L6e
            long r0 = r3.objectFieldOffset(r0)     // Catch: java.lang.NoSuchFieldException -> L6e
            com.google.android.gms.internal.play_billing.C4749c0.f54085f = r0     // Catch: java.lang.NoSuchFieldException -> L6e
            com.google.android.gms.internal.play_billing.C4749c0.f54080a = r3     // Catch: java.lang.NoSuchFieldException -> L6e
            return
        L6e:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L75:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not initialize intrinsics"
            r1.<init>(r2, r0)
            throw r1
    }

    public static /* synthetic */ sun.misc.Unsafe h() throws java.lang.Exception {
            java.lang.Class<sun.misc.Unsafe> r0 = sun.misc.Unsafe.class
            java.lang.reflect.Field[] r1 = r0.getDeclaredFields()
            int r2 = r1.length
            r3 = 0
        L8:
            if (r3 >= r2) goto L25
            r4 = r1[r3]
            r5 = 1
            r4.setAccessible(r5)
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            boolean r5 = r0.isInstance(r4)
            if (r5 == 0) goto L22
            java.lang.Object r0 = r0.cast(r4)
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0
            return r0
        L22:
            int r3 = r3 + 1
            goto L8
        L25:
            java.lang.NoSuchFieldError r0 = new java.lang.NoSuchFieldError
            java.lang.String r1 = "the Unsafe"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final com.google.android.gms.internal.play_billing.W a(com.google.android.gms.internal.play_billing.Y r3, com.google.android.gms.internal.play_billing.W r4) {
            r2 = this;
        L0:
            com.google.android.gms.internal.play_billing.W r0 = r3.f54098b
            if (r4 != r0) goto L5
            goto Lb
        L5:
            boolean r1 = r2.e(r3, r0, r4)
            if (r1 == 0) goto L0
        Lb:
            return r0
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final com.google.android.gms.internal.play_billing.C4753d0 b(com.google.android.gms.internal.play_billing.Y r4) {
            r3 = this;
            com.google.android.gms.internal.play_billing.d0 r0 = com.google.android.gms.internal.play_billing.C4753d0.f54089c
        L2:
            com.google.android.gms.internal.play_billing.d0 r1 = r4.f54099c
            if (r0 != r1) goto L7
            goto Ld
        L7:
            boolean r2 = r3.g(r4, r1, r0)
            if (r2 == 0) goto L2
        Ld:
            return r1
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void c(com.google.android.gms.internal.play_billing.C4753d0 r3, com.google.android.gms.internal.play_billing.C4753d0 r4) {
            r2 = this;
            sun.misc.Unsafe r2 = com.google.android.gms.internal.play_billing.C4749c0.f54080a
            long r0 = com.google.android.gms.internal.play_billing.C4749c0.f54085f
            r2.putObject(r3, r0, r4)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void d(com.google.android.gms.internal.play_billing.C4753d0 r3, java.lang.Thread r4) {
            r2 = this;
            sun.misc.Unsafe r2 = com.google.android.gms.internal.play_billing.C4749c0.f54080a
            long r0 = com.google.android.gms.internal.play_billing.C4749c0.f54084e
            r2.putObject(r3, r0, r4)
            return
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean e(com.google.android.gms.internal.play_billing.Y r7, com.google.android.gms.internal.play_billing.W r8, com.google.android.gms.internal.play_billing.W r9) {
            r6 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.C4749c0.f54080a
            long r2 = com.google.android.gms.internal.play_billing.C4749c0.f54081b
            r1 = r7
            r4 = r8
            r5 = r9
            boolean r6 = com.google.android.gms.internal.play_billing.C4765g0.a(r0, r1, r2, r4, r5)
            return r6
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean f(com.google.android.gms.internal.play_billing.AbstractC4757e0 r7, java.lang.Object r8, java.lang.Object r9) {
            r6 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.C4749c0.f54080a
            long r2 = com.google.android.gms.internal.play_billing.C4749c0.f54083d
            r1 = r7
            r4 = r8
            r5 = r9
            boolean r6 = com.google.android.gms.internal.play_billing.C4765g0.a(r0, r1, r2, r4, r5)
            return r6
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean g(com.google.android.gms.internal.play_billing.AbstractC4757e0 r7, com.google.android.gms.internal.play_billing.C4753d0 r8, com.google.android.gms.internal.play_billing.C4753d0 r9) {
            r6 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.C4749c0.f54080a
            long r2 = com.google.android.gms.internal.play_billing.C4749c0.f54082c
            r1 = r7
            r4 = r8
            r5 = r9
            boolean r6 = com.google.android.gms.internal.play_billing.C4765g0.a(r0, r1, r2, r4, r5)
            return r6
    }
}
