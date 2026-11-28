package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.logging.Logger f55508a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final sun.misc.Unsafe f55509b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.Class<?> f55510c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.shaded.protobuf.p0.e f55511d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f55512e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f55513f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f55514g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f55515h = false;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.security.PrivilegedExceptionAction<sun.misc.Unsafe> {
        public static sun.misc.Unsafe a() throws java.lang.Exception {
                java.lang.Class<sun.misc.Unsafe> r0 = sun.misc.Unsafe.class
                java.lang.reflect.Field[] r1 = r0.getDeclaredFields()
                int r2 = r1.length
                r3 = 0
            L8:
                r4 = 0
                if (r3 >= r2) goto L25
                r5 = r1[r3]
                r6 = 1
                r5.setAccessible(r6)
                java.lang.Object r4 = r5.get(r4)
                boolean r5 = r0.isInstance(r4)
                if (r5 == 0) goto L22
                java.lang.Object r0 = r0.cast(r4)
                sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0
                return r0
            L22:
                int r3 = r3 + 1
                goto L8
            L25:
                return r4
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ sun.misc.Unsafe run() throws java.lang.Exception {
                r0 = this;
                sun.misc.Unsafe r0 = a()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends com.google.crypto.tink.shaded.protobuf.p0.e {
        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final boolean c(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r2 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                r0 = 0
                r1 = 1
                if (r2 == 0) goto Le
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.g(r3, r5)
                if (r2 == 0) goto Ld
                return r1
            Ld:
                return r0
            Le:
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.h(r3, r5)
                if (r2 == 0) goto L15
                return r1
            L15:
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final byte d(long r1, java.lang.Object r3) {
                r0 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                if (r0 == 0) goto L9
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.g(r1, r3)
                return r0
            L9:
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.h(r1, r3)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final double e(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.h(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final float f(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.g(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void k(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                com.google.crypto.tink.shaded.protobuf.p0.k(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                com.google.crypto.tink.shaded.protobuf.p0.l(r4, r2, r0)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void l(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                if (r0 == 0) goto L8
                com.google.crypto.tink.shaded.protobuf.p0.k(r1, r2, r4)
                return
            L8:
                com.google.crypto.tink.shaded.protobuf.p0.l(r1, r2, r4)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void m(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.p(r1, r2, r4)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void n(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.o(r4, r2, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.crypto.tink.shaded.protobuf.p0.e {
        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final boolean c(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r2 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                r0 = 0
                r1 = 1
                if (r2 == 0) goto Le
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.g(r3, r5)
                if (r2 == 0) goto Ld
                return r1
            Ld:
                return r0
            Le:
                byte r2 = com.google.crypto.tink.shaded.protobuf.p0.h(r3, r5)
                if (r2 == 0) goto L15
                return r1
            L15:
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final byte d(long r1, java.lang.Object r3) {
                r0 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                if (r0 == 0) goto L9
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.g(r1, r3)
                return r0
            L9:
                byte r0 = com.google.crypto.tink.shaded.protobuf.p0.h(r1, r3)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final double e(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.h(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final float f(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.g(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void k(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                com.google.crypto.tink.shaded.protobuf.p0.k(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                com.google.crypto.tink.shaded.protobuf.p0.l(r4, r2, r0)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void l(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55515h
                if (r0 == 0) goto L8
                com.google.crypto.tink.shaded.protobuf.p0.k(r1, r2, r4)
                return
            L8:
                com.google.crypto.tink.shaded.protobuf.p0.l(r1, r2, r4)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void m(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.p(r1, r2, r4)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void n(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.o(r4, r2, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.google.crypto.tink.shaded.protobuf.p0.e {
        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final boolean c(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                boolean r0 = r0.getBoolean(r3, r1)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final byte d(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                byte r0 = r0.getByte(r3, r1)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final double e(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                double r0 = r0.getDouble(r3, r1)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final float f(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                float r0 = r0.getFloat(r3, r1)
                return r0
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void k(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putBoolean(r4, r2, r1)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void l(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putByte(r1, r2, r4)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void m(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putDouble(r1, r2, r4)
                return
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void n(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putFloat(r1, r2, r4)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sun.misc.Unsafe f55516a;

        public e(sun.misc.Unsafe r1) {
                r0 = this;
                r0.<init>()
                r0.f55516a = r1
                return
        }

        public final int a(java.lang.Class<?> r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                int r0 = r0.arrayBaseOffset(r1)
                return r0
        }

        public final int b(java.lang.Class<?> r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                int r0 = r0.arrayIndexScale(r1)
                return r0
        }

        public abstract boolean c(long r1, java.lang.Object r3);

        public abstract byte d(long r1, java.lang.Object r3);

        public abstract double e(long r1, java.lang.Object r3);

        public abstract float f(long r1, java.lang.Object r3);

        public final int g(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                int r0 = r0.getInt(r3, r1)
                return r0
        }

        public final long h(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                long r0 = r0.getLong(r3, r1)
                return r0
        }

        public final java.lang.Object i(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                java.lang.Object r0 = r0.getObject(r3, r1)
                return r0
        }

        public final long j(java.lang.reflect.Field r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                long r0 = r0.objectFieldOffset(r1)
                return r0
        }

        public abstract void k(boolean r1, long r2, java.lang.Object r4);

        public abstract void l(java.lang.Object r1, long r2, byte r4);

        public abstract void m(java.lang.Object r1, long r2, double r4);

        public abstract void n(java.lang.Object r1, long r2, float r4);

        public final void o(int r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putInt(r4, r2, r1)
                return
        }

        public final void p(java.lang.Object r1, long r2, long r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putLong(r1, r2, r4)
                return
        }

        public final void q(long r1, java.lang.Object r3, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55516a
                r0.putObject(r3, r1, r4)
                return
        }
    }

    static {
            java.lang.Class<com.google.crypto.tink.shaded.protobuf.p0> r0 = com.google.crypto.tink.shaded.protobuf.p0.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            com.google.crypto.tink.shaded.protobuf.p0.f55508a = r0
            sun.misc.Unsafe r0 = i()
            com.google.crypto.tink.shaded.protobuf.p0.f55509b = r0
            java.lang.Class<?> r1 = com.google.crypto.tink.shaded.protobuf.C4853d.f55423a
            com.google.crypto.tink.shaded.protobuf.p0.f55510c = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r2 = e(r1)
            java.lang.Class r3 = java.lang.Integer.TYPE
            boolean r4 = e(r3)
            r5 = 0
            if (r0 != 0) goto L26
            goto L41
        L26:
            boolean r6 = com.google.crypto.tink.shaded.protobuf.C4853d.a()
            if (r6 == 0) goto L3c
            if (r2 == 0) goto L34
            com.google.crypto.tink.shaded.protobuf.p0$c r5 = new com.google.crypto.tink.shaded.protobuf.p0$c
            r5.<init>(r0)
            goto L41
        L34:
            if (r4 == 0) goto L41
            com.google.crypto.tink.shaded.protobuf.p0$b r5 = new com.google.crypto.tink.shaded.protobuf.p0$b
            r5.<init>(r0)
            goto L41
        L3c:
            com.google.crypto.tink.shaded.protobuf.p0$d r5 = new com.google.crypto.tink.shaded.protobuf.p0$d
            r5.<init>(r0)
        L41:
            com.google.crypto.tink.shaded.protobuf.p0.f55511d = r5
            java.lang.String r2 = "copyMemory"
            java.lang.String r4 = "platform method missing - proto runtime falling back to safer methods: "
            java.lang.String r5 = "putLong"
            java.lang.String r6 = "putInt"
            java.lang.String r7 = "getInt"
            java.lang.Class r8 = java.lang.Byte.TYPE
            java.lang.String r9 = "putByte"
            java.lang.String r10 = "getByte"
            java.lang.Class<java.lang.reflect.Field> r11 = java.lang.reflect.Field.class
            java.lang.String r12 = "objectFieldOffset"
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            java.lang.String r14 = "getLong"
            r16 = 0
            if (r0 != 0) goto L62
        L5f:
            r0 = r16
            goto Ld1
        L62:
            java.lang.Class r0 = r0.getClass()     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r11}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r12, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r14, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.reflect.Field r15 = d()     // Catch: java.lang.Throwable -> Lbc
            if (r15 != 0) goto L7b
            goto L5f
        L7b:
            boolean r15 = com.google.crypto.tink.shaded.protobuf.C4853d.a()     // Catch: java.lang.Throwable -> Lbc
            if (r15 == 0) goto L83
        L81:
            r0 = 1
            goto Ld1
        L83:
            java.lang.Class[] r15 = new java.lang.Class[]{r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r10, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r1, r8}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r9, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r7, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r1, r3}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r6, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r14, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r1, r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r5, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r1, r1, r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r2, r15)     // Catch: java.lang.Throwable -> Lbc
            java.lang.Class[] r15 = new java.lang.Class[]{r13, r1, r13, r1, r1}     // Catch: java.lang.Throwable -> Lbc
            r0.getMethod(r2, r15)     // Catch: java.lang.Throwable -> Lbc
            goto L81
        Lbc:
            r0 = move-exception
            java.util.logging.Level r2 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>(r4)
            r15.append(r0)
            java.lang.String r0 = r15.toString()
            java.util.logging.Logger r15 = com.google.crypto.tink.shaded.protobuf.p0.f55508a
            r15.log(r2, r0)
            goto L5f
        Ld1:
            com.google.crypto.tink.shaded.protobuf.p0.f55512e = r0
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            sun.misc.Unsafe r2 = com.google.crypto.tink.shaded.protobuf.p0.f55509b
            if (r2 != 0) goto Ldd
        Ld9:
            r0 = r16
            goto L191
        Ldd:
            java.lang.Class r2 = r2.getClass()     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r11 = new java.lang.Class[]{r11}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r12, r11)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r11 = "arrayBaseOffset"
            java.lang.Class[] r12 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r11, r12)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r11 = "arrayIndexScale"
            java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r11, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r7, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r1, r3}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r6, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r14, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r1, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r5, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "getObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "putObject"
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1, r13}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            boolean r0 = com.google.crypto.tink.shaded.protobuf.C4853d.a()     // Catch: java.lang.Throwable -> L17b
            if (r0 == 0) goto L130
        L12e:
            r0 = 1
            goto L191
        L130:
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r10, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r1, r8}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r9, r0)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "getBoolean"
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "putBoolean"
            java.lang.Class r3 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1, r3}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "getFloat"
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "putFloat"
            java.lang.Class r3 = java.lang.Float.TYPE     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1, r3}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "getDouble"
            java.lang.Class[] r3 = new java.lang.Class[]{r13, r1}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r3)     // Catch: java.lang.Throwable -> L17b
            java.lang.String r0 = "putDouble"
            java.lang.Class r3 = java.lang.Double.TYPE     // Catch: java.lang.Throwable -> L17b
            java.lang.Class[] r1 = new java.lang.Class[]{r13, r1, r3}     // Catch: java.lang.Throwable -> L17b
            r2.getMethod(r0, r1)     // Catch: java.lang.Throwable -> L17b
            goto L12e
        L17b:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.util.logging.Logger r2 = com.google.crypto.tink.shaded.protobuf.p0.f55508a
            r2.log(r1, r0)
            goto Ld9
        L191:
            com.google.crypto.tink.shaded.protobuf.p0.f55513f = r0
            java.lang.Class<byte[]> r0 = byte[].class
            int r0 = b(r0)
            long r0 = (long) r0
            com.google.crypto.tink.shaded.protobuf.p0.f55514g = r0
            java.lang.Class<boolean[]> r0 = boolean[].class
            b(r0)
            c(r0)
            java.lang.Class<int[]> r0 = int[].class
            b(r0)
            c(r0)
            java.lang.Class<long[]> r0 = long[].class
            b(r0)
            c(r0)
            java.lang.Class<float[]> r0 = float[].class
            b(r0)
            c(r0)
            java.lang.Class<double[]> r0 = double[].class
            b(r0)
            c(r0)
            java.lang.Class<java.lang.Object[]> r0 = java.lang.Object[].class
            b(r0)
            c(r0)
            java.lang.reflect.Field r0 = d()
            if (r0 == 0) goto L1da
            com.google.crypto.tink.shaded.protobuf.p0$e r1 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            if (r1 != 0) goto L1d7
            goto L1da
        L1d7:
            r1.j(r0)
        L1da:
            java.nio.ByteOrder r0 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.BIG_ENDIAN
            if (r0 != r1) goto L1e4
            r15 = 1
            goto L1e6
        L1e4:
            r15 = r16
        L1e6:
            com.google.crypto.tink.shaded.protobuf.p0.f55515h = r15
            return
    }

    public p0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <T> T a(java.lang.Class<T> r1) {
            sun.misc.Unsafe r0 = com.google.crypto.tink.shaded.protobuf.p0.f55509b     // Catch: java.lang.InstantiationException -> L7
            java.lang.Object r1 = r0.allocateInstance(r1)     // Catch: java.lang.InstantiationException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static int b(java.lang.Class<?> r1) {
            boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55513f
            if (r0 == 0) goto Lb
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r1 = r0.a(r1)
            return r1
        Lb:
            r1 = -1
            return r1
    }

    public static void c(java.lang.Class r1) {
            boolean r0 = com.google.crypto.tink.shaded.protobuf.p0.f55513f
            if (r0 == 0) goto L9
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r0.b(r1)
        L9:
            return
    }

    public static java.lang.reflect.Field d() {
            boolean r0 = com.google.crypto.tink.shaded.protobuf.C4853d.a()
            java.lang.Class<java.nio.Buffer> r1 = java.nio.Buffer.class
            r2 = 0
            if (r0 == 0) goto L14
            java.lang.String r0 = "effectiveDirectAddress"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L10
            goto L11
        L10:
            r0 = r2
        L11:
            if (r0 == 0) goto L14
            return r0
        L14:
            java.lang.String r0 = "address"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Throwable -> L1b
            goto L1c
        L1b:
            r0 = r2
        L1c:
            if (r0 == 0) goto L27
            java.lang.Class r1 = r0.getType()
            java.lang.Class r3 = java.lang.Long.TYPE
            if (r1 != r3) goto L27
            return r0
        L27:
            return r2
    }

    public static boolean e(java.lang.Class<?> r7) {
            java.lang.Class<byte[]> r0 = byte[].class
            boolean r1 = com.google.crypto.tink.shaded.protobuf.C4853d.a()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.Class<?> r1 = com.google.crypto.tink.shaded.protobuf.p0.f55510c     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "peekLong"
            java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L5e
            java.lang.Class[] r5 = new java.lang.Class[]{r7, r4}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r5)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "pokeLong"
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L5e
            java.lang.Class[] r5 = new java.lang.Class[]{r7, r5, r4}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r5)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "pokeInt"
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L5e
            java.lang.Class[] r6 = new java.lang.Class[]{r7, r5, r4}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r6)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "peekInt"
            java.lang.Class[] r4 = new java.lang.Class[]{r7, r4}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "pokeByte"
            java.lang.Class r4 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L5e
            java.lang.Class[] r4 = new java.lang.Class[]{r7, r4}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "peekByte"
            java.lang.Class[] r4 = new java.lang.Class[]{r7}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "pokeByteArray"
            java.lang.Class[] r4 = new java.lang.Class[]{r7, r0, r5, r5}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "peekByteArray"
            java.lang.Class[] r7 = new java.lang.Class[]{r7, r0, r5, r5}     // Catch: java.lang.Throwable -> L5e
            r1.getMethod(r3, r7)     // Catch: java.lang.Throwable -> L5e
            r7 = 1
            return r7
        L5e:
            return r2
    }

    public static byte f(byte[] r2, long r3) {
            long r0 = com.google.crypto.tink.shaded.protobuf.p0.f55514g
            long r0 = r0 + r3
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            byte r2 = r3.d(r0, r2)
            return r2
    }

    public static byte g(long r3, java.lang.Object r5) {
            r0 = -4
            long r0 = r0 & r3
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r2.g(r0, r5)
            long r3 = ~r3
            r0 = 3
            long r3 = r3 & r0
            r0 = 3
            long r3 = r3 << r0
            int r3 = (int) r3
            int r3 = r5 >>> r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            return r3
    }

    public static byte h(long r3, java.lang.Object r5) {
            r0 = -4
            long r0 = r0 & r3
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r5 = r2.g(r0, r5)
            r0 = 3
            long r3 = r3 & r0
            r0 = 3
            long r3 = r3 << r0
            int r3 = (int) r3
            int r3 = r5 >>> r3
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            return r3
    }

    public static sun.misc.Unsafe i() {
            com.google.crypto.tink.shaded.protobuf.p0$a r0 = new com.google.crypto.tink.shaded.protobuf.p0$a     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch: java.lang.Throwable -> Lc
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static void j(byte[] r2, long r3, byte r5) {
            long r0 = com.google.crypto.tink.shaded.protobuf.p0.f55514g
            long r0 = r0 + r3
            com.google.crypto.tink.shaded.protobuf.p0$e r3 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r3.l(r2, r0, r5)
            return
    }

    public static void k(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r2 = r2.g(r0, r4)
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
            m(r5, r0, r4)
            return
    }

    public static void l(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            com.google.crypto.tink.shaded.protobuf.p0$e r2 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            int r2 = r2.g(r0, r4)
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
            m(r5, r0, r4)
            return
    }

    public static void m(int r1, long r2, java.lang.Object r4) {
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r0.o(r1, r2, r4)
            return
    }

    public static void n(java.lang.Object r6, long r7, long r9) {
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r1 = r6
            r2 = r7
            r4 = r9
            r0.p(r1, r2, r4)
            return
    }

    public static void o(long r1, java.lang.Object r3, java.lang.Object r4) {
            com.google.crypto.tink.shaded.protobuf.p0$e r0 = com.google.crypto.tink.shaded.protobuf.p0.f55511d
            r0.q(r1, r3, r4)
            return
    }
}
