package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4416i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f53150a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Class f53151b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.AbstractC4408h f53152c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f53153d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f53154e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f53155f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f53156g = false;

    static {
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            sun.misc.Unsafe r0 = k()
            com.google.android.gms.internal.cast.C4416i.f53150a = r0
            int r2 = com.google.android.gms.internal.cast.C4455m6.f53209a
            java.lang.Class<libcore.io.Memory> r2 = libcore.io.Memory.class
            com.google.android.gms.internal.cast.C4416i.f53151b = r2
            java.lang.Class r2 = java.lang.Long.TYPE
            boolean r3 = l(r2)
            java.lang.Class r4 = java.lang.Integer.TYPE
            boolean r5 = l(r4)
            if (r0 != 0) goto L1e
        L1c:
            r3 = 0
            goto L2d
        L1e:
            if (r3 == 0) goto L26
            com.google.android.gms.internal.cast.g r3 = new com.google.android.gms.internal.cast.g
            r3.<init>(r0)
            goto L2d
        L26:
            if (r5 == 0) goto L1c
            com.google.android.gms.internal.cast.f r3 = new com.google.android.gms.internal.cast.f
            r3.<init>(r0)
        L2d:
            com.google.android.gms.internal.cast.C4416i.f53152c = r3
            java.lang.String r5 = "logMissingMethod"
            java.lang.String r7 = "com.google.protobuf.UnsafeUtil"
            java.lang.String r8 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.Class<com.google.android.gms.internal.cast.i> r9 = com.google.android.gms.internal.cast.C4416i.class
            java.lang.String r10 = "address"
            java.lang.String r11 = "effectiveDirectAddress"
            java.lang.Class<java.nio.Buffer> r12 = java.nio.Buffer.class
            java.lang.String r13 = "getLong"
            java.lang.Class<java.lang.reflect.Field> r14 = java.lang.reflect.Field.class
            java.lang.String r15 = "objectFieldOffset"
            r16 = 1
            r17 = 0
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            if (r3 != 0) goto L50
        L4b:
            r19 = r1
        L4d:
            r0 = r17
            goto L9f
        L50:
            sun.misc.Unsafe r0 = r3.f53143a
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L84
            java.lang.Class[] r3 = new java.lang.Class[]{r14}     // Catch: java.lang.Throwable -> L84
            r0.getMethod(r15, r3)     // Catch: java.lang.Throwable -> L84
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> L84
            r0.getMethod(r13, r3)     // Catch: java.lang.Throwable -> L84
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch: java.lang.Throwable -> L69
            goto L6a
        L69:
            r0 = 0
        L6a:
            if (r0 != 0) goto L7c
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L71
            goto L72
        L71:
            r0 = 0
        L72:
            if (r0 == 0) goto L7b
            java.lang.Class r3 = r0.getType()     // Catch: java.lang.Throwable -> L84
            if (r3 != r2) goto L7b
            goto L7c
        L7b:
            r0 = 0
        L7c:
            if (r0 != 0) goto L7f
            goto L4b
        L7f:
            r19 = r1
            r0 = r16
            goto L9f
        L84:
            r0 = move-exception
            java.lang.String r3 = r9.getName()
            java.util.logging.Logger r3 = java.util.logging.Logger.getLogger(r3)
            r18 = r0
            java.util.logging.Level r0 = java.util.logging.Level.WARNING
            r19 = r1
            java.lang.String r1 = r18.toString()
            java.lang.String r1 = r8.concat(r1)
            r3.logp(r0, r7, r5, r1)
            goto L4d
        L9f:
            com.google.android.gms.internal.cast.C4416i.f53153d = r0
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            if (r0 != 0) goto La8
        La5:
            r0 = r17
            goto L115
        La8:
            sun.misc.Unsafe r0 = r0.f53143a
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> Lfe
            java.lang.Class[] r1 = new java.lang.Class[]{r14}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r15, r1)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "arrayBaseOffset"
            java.lang.Class[] r3 = new java.lang.Class[]{r19}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "arrayIndexScale"
            java.lang.Class[] r3 = new java.lang.Class[]{r19}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "getInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "putInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r4}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            java.lang.Class[] r1 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r13, r1)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "putLong"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r2}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "getObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            java.lang.String r1 = "putObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2, r6}     // Catch: java.lang.Throwable -> Lfe
            r0.getMethod(r1, r3)     // Catch: java.lang.Throwable -> Lfe
            r0 = r16
            goto L115
        Lfe:
            r0 = move-exception
            java.lang.String r1 = r9.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r8.concat(r0)
            r1.logp(r3, r7, r5, r0)
            goto La5
        L115:
            com.google.android.gms.internal.cast.C4416i.f53154e = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = o(r0)
            long r0 = (long) r0
            com.google.android.gms.internal.cast.C4416i.f53155f = r0
            java.lang.Class<boolean[]> r0 = boolean[].class
            o(r0)
            a(r0)
            java.lang.Class<int[]> r0 = int[].class
            o(r0)
            a(r0)
            java.lang.Class<long[]> r0 = long[].class
            o(r0)
            a(r0)
            java.lang.Class<float[]> r0 = float[].class
            o(r0)
            a(r0)
            java.lang.Class<double[]> r0 = double[].class
            o(r0)
            a(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            o(r0)
            a(r0)
            int r0 = com.google.android.gms.internal.cast.C4455m6.f53209a
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch: java.lang.Throwable -> L157
            goto L158
        L157:
            r0 = 0
        L158:
            if (r0 != 0) goto L168
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L15f
            goto L160
        L15f:
            r0 = 0
        L160:
            if (r0 == 0) goto L16a
            java.lang.Class r1 = r0.getType()
            if (r1 != r2) goto L16a
        L168:
            r6 = r0
            goto L16b
        L16a:
            r6 = 0
        L16b:
            if (r6 == 0) goto L176
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            if (r0 == 0) goto L176
            sun.misc.Unsafe r0 = r0.f53143a
            r0.objectFieldOffset(r6)
        L176:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L17f
            goto L181
        L17f:
            r16 = r17
        L181:
            com.google.android.gms.internal.cast.C4416i.f53156g = r16
            return
    }

    public C4416i() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a(java.lang.Class r1) {
            boolean r0 = com.google.android.gms.internal.cast.C4416i.f53154e
            if (r0 == 0) goto Lb
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r0.arrayIndexScale(r1)
        Lb:
            return
    }

    public static void b(java.lang.Object r5, long r6, byte r8) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r1 = -4
            long r1 = r1 & r6
            int r3 = r0.getInt(r5, r1)
            int r6 = (int) r6
            int r6 = ~r6
            r6 = r6 & 3
            int r6 = r6 << 3
            r7 = 255(0xff, float:3.57E-43)
            int r4 = r7 << r6
            int r4 = ~r4
            r3 = r3 & r4
            r7 = r7 & r8
            int r6 = r7 << r6
            r6 = r6 | r3
            r0.putInt(r5, r1, r6)
            return
    }

    public static void c(java.lang.Object r5, long r6, byte r8) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r1 = -4
            long r1 = r1 & r6
            int r3 = r0.getInt(r5, r1)
            int r6 = (int) r6
            r6 = r6 & 3
            int r6 = r6 << 3
            r7 = 255(0xff, float:3.57E-43)
            int r4 = r7 << r6
            int r4 = ~r4
            r3 = r3 & r4
            r7 = r7 & r8
            int r6 = r7 << r6
            r6 = r6 | r3
            r0.putInt(r5, r1, r6)
            return
    }

    public static java.lang.Object d(java.lang.Class r1) {
            sun.misc.Unsafe r0 = com.google.android.gms.internal.cast.C4416i.f53150a     // Catch: java.lang.InstantiationException -> L7
            java.lang.Object r1 = r0.allocateInstance(r1)     // Catch: java.lang.InstantiationException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static int e(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            int r1 = r0.getInt(r3, r1)
            return r1
    }

    public static void f(int r1, long r2, java.lang.Object r4) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r0.putInt(r4, r2, r1)
            return
    }

    public static long g(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            long r1 = r0.getLong(r3, r1)
            return r1
    }

    public static void h(java.lang.Object r7, long r8, long r10) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r1 = r0.f53143a
            r2 = r7
            r3 = r8
            r5 = r10
            r1.putLong(r2, r3, r5)
            return
    }

    public static java.lang.Object i(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            java.lang.Object r1 = r0.getObject(r3, r1)
            return r1
    }

    public static void j(long r1, java.lang.Object r3, java.lang.Object r4) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r0.putObject(r3, r1, r4)
            return
    }

    public static sun.misc.Unsafe k() {
            com.google.android.gms.internal.cast.e r0 = new com.google.android.gms.internal.cast.e     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch: java.lang.Throwable -> Lc
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static boolean l(java.lang.Class r6) {
            java.lang.Class<byte[]> r0 = byte[].class
            int r1 = com.google.android.gms.internal.cast.C4455m6.f53209a
            java.lang.Class r1 = com.google.android.gms.internal.cast.C4416i.f53151b     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "peekLong"
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L58
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r3}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r4)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "pokeLong"
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L58
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r4, r3}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r4)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "pokeInt"
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L58
            java.lang.Class[] r5 = new java.lang.Class[]{r6, r4, r3}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r5)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "peekInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r3}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "pokeByte"
            java.lang.Class r3 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L58
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r3}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "peekByte"
            java.lang.Class[] r3 = new java.lang.Class[]{r6}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "pokeByteArray"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r0, r4, r4}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L58
            java.lang.String r2 = "peekByteArray"
            java.lang.Class[] r6 = new java.lang.Class[]{r6, r0, r4, r4}     // Catch: java.lang.Throwable -> L58
            r1.getMethod(r2, r6)     // Catch: java.lang.Throwable -> L58
            r6 = 1
            return r6
        L58:
            r6 = 0
            return r6
    }

    public static /* synthetic */ boolean m(long r3, java.lang.Object r5) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r1 = -4
            long r1 = r1 & r3
            int r5 = r0.getInt(r5, r1)
            long r3 = ~r3
            r0 = 3
            long r3 = r3 & r0
            r0 = 3
            long r3 = r3 << r0
            int r3 = (int) r3
            int r3 = r5 >>> r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            if (r3 == 0) goto L1b
            r3 = 1
            return r3
        L1b:
            r3 = 0
            return r3
    }

    public static /* synthetic */ boolean n(long r3, java.lang.Object r5) {
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            r1 = -4
            long r1 = r1 & r3
            int r5 = r0.getInt(r5, r1)
            r0 = 3
            long r3 = r3 & r0
            r0 = 3
            long r3 = r3 << r0
            int r3 = (int) r3
            int r3 = r5 >>> r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            if (r3 == 0) goto L1a
            r3 = 1
            return r3
        L1a:
            r3 = 0
            return r3
    }

    public static int o(java.lang.Class r1) {
            boolean r0 = com.google.android.gms.internal.cast.C4416i.f53154e
            if (r0 == 0) goto Ld
            com.google.android.gms.internal.cast.h r0 = com.google.android.gms.internal.cast.C4416i.f53152c
            sun.misc.Unsafe r0 = r0.f53143a
            int r1 = r0.arrayBaseOffset(r1)
            return r1
        Ld:
            r1 = -1
            return r1
    }
}
