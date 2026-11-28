package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4783k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f54120a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Class f54121b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.AbstractC4779j2 f54122c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f54123d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f54124e = false;

    static {
            java.lang.Class<java.lang.Class> r1 = java.lang.Class.class
            sun.misc.Unsafe r0 = e()
            com.google.android.gms.internal.play_billing.C4783k2.f54120a = r0
            int r2 = com.google.android.gms.internal.play_billing.M0.f53976a
            java.lang.Class<libcore.io.Memory> r2 = libcore.io.Memory.class
            com.google.android.gms.internal.play_billing.C4783k2.f54121b = r2
            java.lang.Class r2 = java.lang.Long.TYPE
            boolean r3 = m(r2)
            java.lang.Class r4 = java.lang.Integer.TYPE
            boolean r5 = m(r4)
            if (r0 != 0) goto L1e
        L1c:
            r3 = 0
            goto L2d
        L1e:
            if (r3 == 0) goto L26
            com.google.android.gms.internal.play_billing.i2 r3 = new com.google.android.gms.internal.play_billing.i2
            r3.<init>(r0)
            goto L2d
        L26:
            if (r5 == 0) goto L1c
            com.google.android.gms.internal.play_billing.h2 r3 = new com.google.android.gms.internal.play_billing.h2
            r3.<init>(r0)
        L2d:
            com.google.android.gms.internal.play_billing.C4783k2.f54122c = r3
            java.lang.String r5 = "logMissingMethod"
            java.lang.String r7 = "com.google.protobuf.UnsafeUtil"
            java.lang.String r8 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.Class<com.google.android.gms.internal.play_billing.k2> r9 = com.google.android.gms.internal.play_billing.C4783k2.class
            java.lang.String r10 = "address"
            java.lang.String r11 = "effectiveDirectAddress"
            java.lang.Class<java.nio.Buffer> r12 = java.nio.Buffer.class
            java.lang.String r13 = "getLong"
            java.lang.Class<java.lang.reflect.Field> r14 = java.lang.reflect.Field.class
            java.lang.String r15 = "objectFieldOffset"
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            if (r3 == 0) goto L6f
            sun.misc.Unsafe r0 = r3.f54118a
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L72
            java.lang.Class[] r3 = new java.lang.Class[]{r14}     // Catch: java.lang.Throwable -> L72
            r0.getMethod(r15, r3)     // Catch: java.lang.Throwable -> L72
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> L72
            r0.getMethod(r13, r3)     // Catch: java.lang.Throwable -> L72
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch: java.lang.Throwable -> L60
            goto L61
        L60:
            r0 = 0
        L61:
            if (r0 != 0) goto L6f
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L68
            goto L69
        L68:
            r0 = 0
        L69:
            if (r0 == 0) goto L6f
            java.lang.Class r0 = r0.getType()     // Catch: java.lang.Throwable -> L72
        L6f:
            r17 = r1
            goto L8c
        L72:
            r0 = move-exception
            java.lang.String r3 = r9.getName()
            java.util.logging.Logger r3 = java.util.logging.Logger.getLogger(r3)
            r16 = r0
            java.util.logging.Level r0 = java.util.logging.Level.WARNING
            r17 = r1
            java.lang.String r1 = r16.toString()
            java.lang.String r1 = r8.concat(r1)
            r3.logp(r0, r7, r5, r1)
        L8c:
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            r1 = 1
            r3 = 0
            if (r0 != 0) goto L94
        L92:
            r0 = r3
            goto L100
        L94:
            sun.misc.Unsafe r0 = r0.f54118a
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> Le9
            java.lang.Class[] r14 = new java.lang.Class[]{r14}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r15, r14)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r14 = "arrayBaseOffset"
            java.lang.Class[] r15 = new java.lang.Class[]{r17}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r14, r15)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r14 = "arrayIndexScale"
            java.lang.Class[] r15 = new java.lang.Class[]{r17}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r14, r15)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r14 = "getInt"
            java.lang.Class[] r15 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r14, r15)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r14 = "putInt"
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r2, r4}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r14, r4)     // Catch: java.lang.Throwable -> Le9
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r13, r4)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r4 = "putLong"
            java.lang.Class[] r13 = new java.lang.Class[]{r6, r2, r2}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r4, r13)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r4 = "getObject"
            java.lang.Class[] r13 = new java.lang.Class[]{r6, r2}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r4, r13)     // Catch: java.lang.Throwable -> Le9
            java.lang.String r4 = "putObject"
            java.lang.Class[] r6 = new java.lang.Class[]{r6, r2, r6}     // Catch: java.lang.Throwable -> Le9
            r0.getMethod(r4, r6)     // Catch: java.lang.Throwable -> Le9
            r0 = r1
            goto L100
        Le9:
            r0 = move-exception
            java.lang.String r4 = r9.getName()
            java.util.logging.Logger r4 = java.util.logging.Logger.getLogger(r4)
            java.util.logging.Level r6 = java.util.logging.Level.WARNING
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r8.concat(r0)
            r4.logp(r6, r7, r5, r0)
            goto L92
        L100:
            com.google.android.gms.internal.play_billing.C4783k2.f54123d = r0
            java.lang.Class<byte[]> r0 = byte[].class
            n(r0)
            java.lang.Class<boolean[]> r0 = boolean[].class
            n(r0)
            o(r0)
            java.lang.Class<int[]> r0 = int[].class
            n(r0)
            o(r0)
            java.lang.Class<long[]> r0 = long[].class
            n(r0)
            o(r0)
            java.lang.Class<float[]> r0 = float[].class
            n(r0)
            o(r0)
            java.lang.Class<double[]> r0 = double[].class
            n(r0)
            o(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            n(r0)
            o(r0)
            int r0 = com.google.android.gms.internal.play_billing.M0.f53976a
            java.lang.reflect.Field r0 = r12.getDeclaredField(r11)     // Catch: java.lang.Throwable -> L13e
            goto L13f
        L13e:
            r0 = 0
        L13f:
            if (r0 != 0) goto L14f
            java.lang.reflect.Field r0 = r12.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L146
            goto L147
        L146:
            r0 = 0
        L147:
            if (r0 == 0) goto L151
            java.lang.Class r4 = r0.getType()
            if (r4 != r2) goto L151
        L14f:
            r6 = r0
            goto L152
        L151:
            r6 = 0
        L152:
            if (r6 == 0) goto L15d
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            if (r0 == 0) goto L15d
            sun.misc.Unsafe r0 = r0.f54118a
            r0.objectFieldOffset(r6)
        L15d:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r2 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r2) goto L166
            goto L167
        L166:
            r1 = r3
        L167:
            com.google.android.gms.internal.play_billing.C4783k2.f54124e = r1
            return
    }

    public C4783k2() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int a(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            int r1 = r0.getInt(r3, r1)
            return r1
    }

    public static long b(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            long r1 = r0.getLong(r3, r1)
            return r1
    }

    public static java.lang.Object c(java.lang.Class r1) {
            sun.misc.Unsafe r0 = com.google.android.gms.internal.play_billing.C4783k2.f54120a     // Catch: java.lang.InstantiationException -> L7
            java.lang.Object r1 = r0.allocateInstance(r1)     // Catch: java.lang.InstantiationException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static java.lang.Object d(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            java.lang.Object r1 = r0.getObject(r3, r1)
            return r1
    }

    public static sun.misc.Unsafe e() {
            r0 = 0
            com.google.android.gms.internal.play_billing.g2 r1 = new com.google.android.gms.internal.play_billing.g2     // Catch: java.lang.Throwable -> Ld
            r1.<init>()     // Catch: java.lang.Throwable -> Ld
            java.lang.Object r1 = java.security.AccessController.doPrivileged(r1)     // Catch: java.lang.Throwable -> Ld
            sun.misc.Unsafe r1 = (sun.misc.Unsafe) r1     // Catch: java.lang.Throwable -> Ld
            goto Le
        Ld:
            r1 = r0
        Le:
            if (r1 != 0) goto L11
            return r0
        L11:
            java.lang.Class<byte[]> r2 = byte[].class
            r1.arrayBaseOffset(r2)     // Catch: java.lang.Exception -> L17
            return r1
        L17:
            java.lang.Class<com.google.android.gms.internal.play_billing.k2> r1 = com.google.android.gms.internal.play_billing.C4783k2.class
            java.lang.String r1 = r1.getName()
            java.util.logging.Logger r1 = java.util.logging.Logger.getLogger(r1)
            java.util.logging.Level r2 = java.util.logging.Level.WARNING
            java.lang.String r3 = "getUnsafe"
            java.lang.String r4 = "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely."
            java.lang.String r5 = "com.google.protobuf.UnsafeUtil"
            r1.logp(r2, r5, r3, r4)
            return r0
    }

    public static /* synthetic */ void f(boolean r4, long r5, java.lang.Object r7) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            r1 = -4
            long r1 = r1 & r5
            int r3 = r0.getInt(r7, r1)
            int r5 = (int) r5
            int r5 = ~r5
            r5 = r5 & 3
            int r5 = r5 << 3
            r6 = 255(0xff, float:3.57E-43)
            int r6 = r6 << r5
            int r6 = ~r6
            r6 = r6 & r3
            int r4 = r4 << r5
            r4 = r4 | r6
            r0.putInt(r7, r1, r4)
            return
    }

    public static /* synthetic */ void g(boolean r4, long r5, java.lang.Object r7) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            r1 = -4
            long r1 = r1 & r5
            int r3 = r0.getInt(r7, r1)
            int r5 = (int) r5
            r5 = r5 & 3
            int r5 = r5 << 3
            r6 = 255(0xff, float:3.57E-43)
            int r6 = r6 << r5
            int r6 = ~r6
            r6 = r6 & r3
            int r4 = r4 << r5
            r4 = r4 | r6
            r0.putInt(r7, r1, r4)
            return
    }

    public static void h(int r1, long r2, java.lang.Object r4) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            r0.putInt(r4, r2, r1)
            return
    }

    public static void i(java.lang.Object r7, long r8, long r10) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r1 = r0.f54118a
            r2 = r7
            r3 = r8
            r5 = r10
            r1.putLong(r2, r3, r5)
            return
    }

    public static void j(long r1, java.lang.Object r3, java.lang.Object r4) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            r0.putObject(r3, r1, r4)
            return
    }

    public static /* bridge */ /* synthetic */ boolean k(long r3, java.lang.Object r5) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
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

    public static /* bridge */ /* synthetic */ boolean l(long r3, java.lang.Object r5) {
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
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

    public static boolean m(java.lang.Class r6) {
            java.lang.Class<byte[]> r0 = byte[].class
            int r1 = com.google.android.gms.internal.play_billing.M0.f53976a
            java.lang.Class r1 = com.google.android.gms.internal.play_billing.C4783k2.f54121b     // Catch: java.lang.Throwable -> L58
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

    public static void n(java.lang.Class r1) {
            boolean r0 = com.google.android.gms.internal.play_billing.C4783k2.f54123d
            if (r0 == 0) goto Lb
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            r0.arrayBaseOffset(r1)
        Lb:
            return
    }

    public static void o(java.lang.Class r1) {
            boolean r0 = com.google.android.gms.internal.play_billing.C4783k2.f54123d
            if (r0 == 0) goto Lb
            com.google.android.gms.internal.play_billing.j2 r0 = com.google.android.gms.internal.play_billing.C4783k2.f54122c
            sun.misc.Unsafe r0 = r0.f54118a
            r0.arrayIndexScale(r1)
        Lb:
            return
    }
}
