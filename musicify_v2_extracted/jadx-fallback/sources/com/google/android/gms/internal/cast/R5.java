package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R5 extends com.google.android.gms.internal.cast.L5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f52977a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f52978b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f52979c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f52980d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f52981e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f52982f = 0;

    static {
            java.lang.String r0 = "b"
            java.lang.Class<com.google.android.gms.internal.cast.S5> r1 = com.google.android.gms.internal.cast.S5.class
            sun.misc.Unsafe r2 = sun.misc.Unsafe.getUnsafe()     // Catch: java.lang.SecurityException -> L9
            goto L11
        L9:
            com.google.android.gms.internal.cast.U5 r2 = com.google.android.gms.internal.cast.U5.f53009a     // Catch: java.security.PrivilegedActionException -> L55
            java.lang.Object r2 = java.security.AccessController.doPrivileged(r2)     // Catch: java.security.PrivilegedActionException -> L55
            sun.misc.Unsafe r2 = (sun.misc.Unsafe) r2     // Catch: java.security.PrivilegedActionException -> L55
        L11:
            java.lang.Class<com.google.android.gms.internal.cast.T5> r3 = com.google.android.gms.internal.cast.T5.class
            java.lang.String r4 = "d"
            java.lang.reflect.Field r4 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L4e
            long r4 = r2.objectFieldOffset(r4)     // Catch: java.lang.NoSuchFieldException -> L4e
            com.google.android.gms.internal.cast.R5.f52979c = r4     // Catch: java.lang.NoSuchFieldException -> L4e
            java.lang.String r4 = "c"
            java.lang.reflect.Field r4 = r3.getDeclaredField(r4)     // Catch: java.lang.NoSuchFieldException -> L4e
            long r4 = r2.objectFieldOffset(r4)     // Catch: java.lang.NoSuchFieldException -> L4e
            com.google.android.gms.internal.cast.R5.f52978b = r4     // Catch: java.lang.NoSuchFieldException -> L4e
            java.lang.reflect.Field r3 = r3.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L4e
            long r3 = r2.objectFieldOffset(r3)     // Catch: java.lang.NoSuchFieldException -> L4e
            com.google.android.gms.internal.cast.R5.f52980d = r3     // Catch: java.lang.NoSuchFieldException -> L4e
            java.lang.String r3 = "a"
            java.lang.reflect.Field r3 = r1.getDeclaredField(r3)     // Catch: java.lang.NoSuchFieldException -> L4e
            long r3 = r2.objectFieldOffset(r3)     // Catch: java.lang.NoSuchFieldException -> L4e
            com.google.android.gms.internal.cast.R5.f52981e = r3     // Catch: java.lang.NoSuchFieldException -> L4e
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.NoSuchFieldException -> L4e
            long r0 = r2.objectFieldOffset(r0)     // Catch: java.lang.NoSuchFieldException -> L4e
            com.google.android.gms.internal.cast.R5.f52982f = r0     // Catch: java.lang.NoSuchFieldException -> L4e
            com.google.android.gms.internal.cast.R5.f52977a = r2     // Catch: java.lang.NoSuchFieldException -> L4e
            return
        L4e:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L55:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not initialize intrinsics"
            java.lang.Throwable r0 = r0.getCause()
            r1.<init>(r2, r0)
            throw r1
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void a(com.google.android.gms.internal.cast.S5 r3, java.lang.Thread r4) {
            r2 = this;
            sun.misc.Unsafe r2 = com.google.android.gms.internal.cast.R5.f52977a
            long r0 = com.google.android.gms.internal.cast.R5.f52981e
            r2.putObject(r3, r0, r4)
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void b(com.google.android.gms.internal.cast.S5 r3, com.google.android.gms.internal.cast.S5 r4) {
            r2 = this;
            sun.misc.Unsafe r2 = com.google.android.gms.internal.cast.R5.f52977a
            long r0 = com.google.android.gms.internal.cast.R5.f52982f
            r2.putObject(r3, r0, r4)
            return
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean c(com.google.android.gms.internal.cast.T5 r7, com.google.android.gms.internal.cast.S5 r8, com.google.android.gms.internal.cast.S5 r9) {
            r6 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.cast.R5.f52977a
            long r2 = com.google.android.gms.internal.cast.R5.f52979c
            r1 = r7
            r4 = r8
            r5 = r9
            boolean r6 = com.google.android.gms.internal.cast.Q5.a(r0, r1, r2, r4, r5)
            return r6
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean d(com.google.android.gms.internal.cast.K5 r7, com.google.android.gms.internal.cast.I5 r8, com.google.android.gms.internal.cast.I5 r9) {
            r6 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.cast.R5.f52977a
            long r2 = com.google.android.gms.internal.cast.R5.f52978b
            r1 = r7
            r4 = r8
            r5 = r9
            boolean r6 = com.google.android.gms.internal.cast.P5.a(r0, r1, r2, r4, r5)
            return r6
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final com.google.android.gms.internal.cast.S5 e(com.google.android.gms.internal.cast.K5 r4) {
            r3 = this;
            com.google.android.gms.internal.cast.S5 r0 = com.google.android.gms.internal.cast.S5.f52986c
        L2:
            com.google.android.gms.internal.cast.S5 r1 = r4.f52998d
            if (r0 != r1) goto L7
            goto Ld
        L7:
            boolean r2 = r3.c(r4, r1, r0)
            if (r2 == 0) goto L2
        Ld:
            return r1
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final com.google.android.gms.internal.cast.I5 f(com.google.android.gms.internal.cast.K5 r3, com.google.android.gms.internal.cast.I5 r4) {
            r2 = this;
        L0:
            com.google.android.gms.internal.cast.I5 r0 = r3.f52997c
            if (r4 != r0) goto L5
            goto Lb
        L5:
            boolean r1 = r2.d(r3, r0, r4)
            if (r1 == 0) goto L0
        Lb:
            return r0
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean g(com.google.android.gms.internal.cast.T5 r7, java.lang.Object r8, java.lang.Object r9) {
            r6 = this;
            sun.misc.Unsafe r0 = com.google.android.gms.internal.cast.R5.f52977a
            long r2 = com.google.android.gms.internal.cast.R5.f52980d
            r1 = r7
            r4 = r8
            r5 = r9
            boolean r6 = com.google.android.gms.internal.cast.O5.a(r0, r1, r2, r4, r5)
            return r6
    }
}
