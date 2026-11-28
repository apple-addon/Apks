package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4676q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f53860a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Class<?> f53861b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.internal.measurement.C4676q4.b f53862c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f53863d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f53864e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f53865f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f53866g = false;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends com.google.android.gms.internal.measurement.C4676q4.b {
        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final double a(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.k(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void c(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53866g
                if (r0 == 0) goto L8
                com.google.android.gms.internal.measurement.C4676q4.g(r1, r2, r4)
                return
            L8:
                com.google.android.gms.internal.measurement.C4676q4.h(r1, r2, r4)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void d(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.f(r1, r2, r4)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void e(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.b(r4, r2, r1)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void g(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53866g
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                com.google.android.gms.internal.measurement.C4676q4.g(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                com.google.android.gms.internal.measurement.C4676q4.h(r4, r2, r0)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final float h(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.j(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final boolean i(long r8, java.lang.Object r10) {
                r7 = this;
                boolean r7 = com.google.android.gms.internal.measurement.C4676q4.f53866g
                r0 = 0
                r1 = 1
                r2 = 3
                r3 = 3
                r5 = -4
                if (r7 == 0) goto L1c
                long r5 = r5 & r8
                com.google.android.gms.internal.measurement.q4$b r7 = com.google.android.gms.internal.measurement.C4676q4.f53862c
                int r7 = r7.j(r5, r10)
                long r8 = ~r8
                long r8 = r8 & r3
                long r8 = r8 << r2
                int r8 = (int) r8
                int r7 = r7 >>> r8
                byte r7 = (byte) r7
                if (r7 == 0) goto L1b
                return r1
            L1b:
                return r0
            L1c:
                long r5 = r5 & r8
                com.google.android.gms.internal.measurement.q4$b r7 = com.google.android.gms.internal.measurement.C4676q4.f53862c
                int r7 = r7.j(r5, r10)
                long r8 = r8 & r3
                long r8 = r8 << r2
                int r8 = (int) r8
                int r7 = r7 >>> r8
                byte r7 = (byte) r7
                if (r7 == 0) goto L2b
                return r1
            L2b:
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sun.misc.Unsafe f53867a;

        public b(sun.misc.Unsafe r1) {
                r0 = this;
                r0.<init>()
                r0.f53867a = r1
                return
        }

        public abstract double a(long r1, java.lang.Object r3);

        public final void b(int r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f53867a
                r0.putInt(r4, r2, r1)
                return
        }

        public abstract void c(java.lang.Object r1, long r2, byte r4);

        public abstract void d(java.lang.Object r1, long r2, double r4);

        public abstract void e(java.lang.Object r1, long r2, float r4);

        public final void f(java.lang.Object r1, long r2, long r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f53867a
                r0.putLong(r1, r2, r4)
                return
        }

        public abstract void g(boolean r1, long r2, java.lang.Object r4);

        public abstract float h(long r1, java.lang.Object r3);

        public abstract boolean i(long r1, java.lang.Object r3);

        public final int j(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f53867a
                int r0 = r0.getInt(r3, r1)
                return r0
        }

        public final long k(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f53867a
                long r0 = r0.getLong(r3, r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.android.gms.internal.measurement.C4676q4.b {
        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final double a(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.k(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void c(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53866g
                if (r0 == 0) goto L8
                com.google.android.gms.internal.measurement.C4676q4.g(r1, r2, r4)
                return
            L8:
                com.google.android.gms.internal.measurement.C4676q4.h(r1, r2, r4)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void d(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.f(r1, r2, r4)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void e(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.b(r4, r2, r1)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void g(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53866g
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                com.google.android.gms.internal.measurement.C4676q4.g(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                com.google.android.gms.internal.measurement.C4676q4.h(r4, r2, r0)
                return
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final float h(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.j(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final boolean i(long r8, java.lang.Object r10) {
                r7 = this;
                boolean r7 = com.google.android.gms.internal.measurement.C4676q4.f53866g
                r0 = 0
                r1 = 1
                r2 = 3
                r3 = 3
                r5 = -4
                if (r7 == 0) goto L1c
                long r5 = r5 & r8
                com.google.android.gms.internal.measurement.q4$b r7 = com.google.android.gms.internal.measurement.C4676q4.f53862c
                int r7 = r7.j(r5, r10)
                long r8 = ~r8
                long r8 = r8 & r3
                long r8 = r8 << r2
                int r8 = (int) r8
                int r7 = r7 >>> r8
                byte r7 = (byte) r7
                if (r7 == 0) goto L1b
                return r1
            L1b:
                return r0
            L1c:
                long r5 = r5 & r8
                com.google.android.gms.internal.measurement.q4$b r7 = com.google.android.gms.internal.measurement.C4676q4.f53862c
                int r7 = r7.j(r5, r10)
                long r8 = r8 & r3
                long r8 = r8 << r2
                int r8 = (int) r8
                int r7 = r7 >>> r8
                byte r7 = (byte) r7
                if (r7 == 0) goto L2b
                return r1
            L2b:
                return r0
        }
    }

    static {
            sun.misc.Unsafe r0 = e()
            com.google.android.gms.internal.measurement.C4676q4.f53860a = r0
            java.lang.Class<?> r1 = com.google.android.gms.internal.measurement.U2.f53614a
            com.google.android.gms.internal.measurement.C4676q4.f53861b = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r2 = i(r1)
            java.lang.Class r3 = java.lang.Integer.TYPE
            boolean r4 = i(r3)
            if (r0 == 0) goto L28
            if (r2 == 0) goto L20
            com.google.android.gms.internal.measurement.q4$c r2 = new com.google.android.gms.internal.measurement.q4$c
            r2.<init>(r0)
            goto L29
        L20:
            if (r4 == 0) goto L28
            com.google.android.gms.internal.measurement.q4$a r2 = new com.google.android.gms.internal.measurement.q4$a
            r2.<init>(r0)
            goto L29
        L28:
            r2 = 0
        L29:
            com.google.android.gms.internal.measurement.C4676q4.f53862c = r2
            java.lang.String r4 = "logMissingMethod"
            java.lang.String r6 = "com.google.protobuf.UnsafeUtil"
            java.lang.String r7 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.Class<com.google.android.gms.internal.measurement.q4> r8 = com.google.android.gms.internal.measurement.C4676q4.class
            java.lang.String r9 = "address"
            java.lang.String r10 = "effectiveDirectAddress"
            java.lang.Class<java.nio.Buffer> r11 = java.nio.Buffer.class
            java.lang.Class<java.lang.Object> r12 = java.lang.Object.class
            java.lang.String r13 = "getLong"
            java.lang.Class<java.lang.reflect.Field> r14 = java.lang.reflect.Field.class
            java.lang.String r15 = "objectFieldOffset"
            r16 = 1
            r17 = 0
            if (r2 != 0) goto L4a
        L47:
            r0 = r17
            goto L97
        L4a:
            sun.misc.Unsafe r0 = r2.f53867a
            if (r0 != 0) goto L4f
            goto L47
        L4f:
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> L80
            java.lang.Class[] r2 = new java.lang.Class[]{r14}     // Catch: java.lang.Throwable -> L80
            r0.getMethod(r15, r2)     // Catch: java.lang.Throwable -> L80
            java.lang.Class[] r2 = new java.lang.Class[]{r12, r1}     // Catch: java.lang.Throwable -> L80
            r0.getMethod(r13, r2)     // Catch: java.lang.Throwable -> L80
            java.lang.reflect.Field r0 = r11.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L66
            goto L67
        L66:
            r0 = 0
        L67:
            if (r0 == 0) goto L6a
            goto L7a
        L6a:
            java.lang.reflect.Field r0 = r11.getDeclaredField(r9)     // Catch: java.lang.Throwable -> L6f
            goto L70
        L6f:
            r0 = 0
        L70:
            if (r0 == 0) goto L79
            java.lang.Class r2 = r0.getType()     // Catch: java.lang.Throwable -> L80
            if (r2 != r1) goto L79
            goto L7a
        L79:
            r0 = 0
        L7a:
            if (r0 != 0) goto L7d
            goto L47
        L7d:
            r0 = r16
            goto L97
        L80:
            r0 = move-exception
            java.lang.String r2 = r8.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            java.util.logging.Level r5 = java.util.logging.Level.WARNING
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r7.concat(r0)
            r2.logp(r5, r6, r4, r0)
            goto L47
        L97:
            com.google.android.gms.internal.measurement.C4676q4.f53863d = r0
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            if (r0 != 0) goto La0
        L9d:
            r0 = r17
            goto L112
        La0:
            java.lang.Class<java.lang.Class> r2 = java.lang.Class.class
            sun.misc.Unsafe r0 = r0.f53867a
            if (r0 != 0) goto La7
            goto L9d
        La7:
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> Lfb
            java.lang.Class[] r5 = new java.lang.Class[]{r14}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r15, r5)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r5 = "arrayBaseOffset"
            java.lang.Class[] r14 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r5, r14)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r5 = "arrayIndexScale"
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r5, r2)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = "getInt"
            java.lang.Class[] r5 = new java.lang.Class[]{r12, r1}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r2, r5)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = "putInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r12, r1, r3}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> Lfb
            java.lang.Class[] r2 = new java.lang.Class[]{r12, r1}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r13, r2)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = "putLong"
            java.lang.Class[] r3 = new java.lang.Class[]{r12, r1, r1}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = "getObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r12, r1}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> Lfb
            java.lang.String r2 = "putObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r12, r1, r12}     // Catch: java.lang.Throwable -> Lfb
            r0.getMethod(r2, r3)     // Catch: java.lang.Throwable -> Lfb
            r0 = r16
            goto L112
        Lfb:
            r0 = move-exception
            java.lang.String r2 = r8.getName()
            java.util.logging.Logger r2 = java.util.logging.Logger.getLogger(r2)
            java.util.logging.Level r3 = java.util.logging.Level.WARNING
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r0 = r7.concat(r0)
            r2.logp(r3, r6, r4, r0)
            goto L9d
        L112:
            com.google.android.gms.internal.measurement.C4676q4.f53864e = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = d(r0)
            long r2 = (long) r0
            com.google.android.gms.internal.measurement.C4676q4.f53865f = r2
            java.lang.Class<boolean[]> r0 = boolean[].class
            d(r0)
            f(r0)
            java.lang.Class<int[]> r0 = int[].class
            d(r0)
            f(r0)
            java.lang.Class<long[]> r0 = long[].class
            d(r0)
            f(r0)
            java.lang.Class<float[]> r0 = float[].class
            d(r0)
            f(r0)
            java.lang.Class<double[]> r0 = double[].class
            d(r0)
            f(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            d(r0)
            f(r0)
            java.lang.reflect.Field r0 = r11.getDeclaredField(r10)     // Catch: java.lang.Throwable -> L152
            goto L153
        L152:
            r0 = 0
        L153:
            if (r0 == 0) goto L157
        L155:
            r5 = r0
            goto L167
        L157:
            java.lang.reflect.Field r0 = r11.getDeclaredField(r9)     // Catch: java.lang.Throwable -> L15c
            goto L15d
        L15c:
            r0 = 0
        L15d:
            if (r0 == 0) goto L166
            java.lang.Class r2 = r0.getType()
            if (r2 != r1) goto L166
            goto L155
        L166:
            r5 = 0
        L167:
            if (r5 == 0) goto L173
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            if (r0 != 0) goto L16e
            goto L173
        L16e:
            sun.misc.Unsafe r0 = r0.f53867a
            r0.objectFieldOffset(r5)
        L173:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L17c
            goto L17e
        L17c:
            r16 = r17
        L17e:
            com.google.android.gms.internal.measurement.C4676q4.f53866g = r16
            return
    }

    public C4676q4() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <T> T a(java.lang.Class<T> r1) {
            sun.misc.Unsafe r0 = com.google.android.gms.internal.measurement.C4676q4.f53860a     // Catch: java.lang.InstantiationException -> L7
            java.lang.Object r1 = r0.allocateInstance(r1)     // Catch: java.lang.InstantiationException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static void b(int r1, long r2, java.lang.Object r4) {
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            r0.b(r1, r2, r4)
            return
    }

    public static void c(long r1, java.lang.Object r3, java.lang.Object r4) {
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            sun.misc.Unsafe r0 = r0.f53867a
            r0.putObject(r3, r1, r4)
            return
    }

    public static int d(java.lang.Class<?> r1) {
            boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53864e
            if (r0 == 0) goto Ld
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            sun.misc.Unsafe r0 = r0.f53867a
            int r1 = r0.arrayBaseOffset(r1)
            return r1
        Ld:
            r1 = -1
            return r1
    }

    public static sun.misc.Unsafe e() {
            com.google.android.gms.internal.measurement.r4 r0 = new com.google.android.gms.internal.measurement.r4     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch: java.lang.Throwable -> Lc
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static void f(java.lang.Class r1) {
            boolean r0 = com.google.android.gms.internal.measurement.C4676q4.f53864e
            if (r0 == 0) goto Lb
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            sun.misc.Unsafe r0 = r0.f53867a
            r0.arrayIndexScale(r1)
        Lb:
            return
    }

    public static void g(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            com.google.android.gms.internal.measurement.q4$b r2 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r2 = r2.j(r0, r4)
            int r5 = (int) r5
            int r5 = ~r5
            r5 = r5 & 3
            int r5 = r5 << 3
            r6 = 255(0xff, float:3.57E-43)
            int r3 = r6 << r5
            int r3 = ~r3
            r2 = r2 & r3
            r6 = r6 & r7
            int r5 = r6 << r5
            r5 = r5 | r2
            b(r5, r0, r4)
            return
    }

    public static void h(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            com.google.android.gms.internal.measurement.q4$b r2 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            int r2 = r2.j(r0, r4)
            int r5 = (int) r5
            r5 = r5 & 3
            int r5 = r5 << 3
            r6 = 255(0xff, float:3.57E-43)
            int r3 = r6 << r5
            int r3 = ~r3
            r2 = r2 & r3
            r6 = r6 & r7
            int r5 = r6 << r5
            r5 = r5 | r2
            b(r5, r0, r4)
            return
    }

    public static boolean i(java.lang.Class<?> r6) {
            java.lang.Class<byte[]> r0 = byte[].class
            java.lang.Class<?> r1 = com.google.android.gms.internal.measurement.C4676q4.f53861b     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "peekLong"
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L56
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r3}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r4)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "pokeLong"
            java.lang.Class r4 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L56
            java.lang.Class[] r4 = new java.lang.Class[]{r6, r4, r3}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r4)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "pokeInt"
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L56
            java.lang.Class[] r5 = new java.lang.Class[]{r6, r4, r3}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r5)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "peekInt"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r3}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "pokeByte"
            java.lang.Class r3 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L56
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r3}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "peekByte"
            java.lang.Class[] r3 = new java.lang.Class[]{r6}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "pokeByteArray"
            java.lang.Class[] r3 = new java.lang.Class[]{r6, r0, r4, r4}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r3)     // Catch: java.lang.Throwable -> L56
            java.lang.String r2 = "peekByteArray"
            java.lang.Class[] r6 = new java.lang.Class[]{r6, r0, r4, r4}     // Catch: java.lang.Throwable -> L56
            r1.getMethod(r2, r6)     // Catch: java.lang.Throwable -> L56
            r6 = 1
            return r6
        L56:
            r6 = 0
            return r6
    }

    public static java.lang.Object j(long r1, java.lang.Object r3) {
            com.google.android.gms.internal.measurement.q4$b r0 = com.google.android.gms.internal.measurement.C4676q4.f53862c
            sun.misc.Unsafe r0 = r0.f53867a
            java.lang.Object r1 = r0.getObject(r3, r1)
            return r1
    }
}
