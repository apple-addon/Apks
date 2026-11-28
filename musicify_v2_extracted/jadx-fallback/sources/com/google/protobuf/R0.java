package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f55806a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Class<?> f55807b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.protobuf.R0.e f55808c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f55809d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f55810e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f55811f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f55812g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f55813h = false;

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
    public static final class b extends com.google.protobuf.R0.e {
        @Override // com.google.protobuf.R0.e
        public final void c(long r1, byte[] r3, long r4, long r6) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // com.google.protobuf.R0.e
        public final boolean d(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r2 = com.google.protobuf.R0.f55813h
                r0 = 0
                r1 = 1
                if (r2 == 0) goto Le
                byte r2 = com.google.protobuf.R0.h(r3, r5)
                if (r2 == 0) goto Ld
                return r1
            Ld:
                return r0
            Le:
                byte r2 = com.google.protobuf.R0.i(r3, r5)
                if (r2 == 0) goto L15
                return r1
            L15:
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final byte e(long r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // com.google.protobuf.R0.e
        public final byte f(long r1, java.lang.Object r3) {
                r0 = this;
                boolean r0 = com.google.protobuf.R0.f55813h
                if (r0 == 0) goto L9
                byte r0 = com.google.protobuf.R0.h(r1, r3)
                return r0
            L9:
                byte r0 = com.google.protobuf.R0.i(r1, r3)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final double g(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.j(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final float h(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.i(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final java.lang.Object l(java.lang.reflect.Field r1) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.IllegalAccessException -> L5
            L5:
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final void n(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = com.google.protobuf.R0.f55813h
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                com.google.protobuf.R0.l(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                com.google.protobuf.R0.m(r4, r2, r0)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void o(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = com.google.protobuf.R0.f55813h
                if (r0 == 0) goto L8
                com.google.protobuf.R0.l(r1, r2, r4)
                return
            L8:
                com.google.protobuf.R0.m(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void p(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.s(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void q(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.r(r4, r2, r1)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final boolean v() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends com.google.protobuf.R0.e {
        @Override // com.google.protobuf.R0.e
        public final void c(long r1, byte[] r3, long r4, long r6) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // com.google.protobuf.R0.e
        public final boolean d(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r2 = com.google.protobuf.R0.f55813h
                r0 = 0
                r1 = 1
                if (r2 == 0) goto Le
                byte r2 = com.google.protobuf.R0.h(r3, r5)
                if (r2 == 0) goto Ld
                return r1
            Ld:
                return r0
            Le:
                byte r2 = com.google.protobuf.R0.i(r3, r5)
                if (r2 == 0) goto L15
                return r1
            L15:
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final byte e(long r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                r0.<init>()
                throw r0
        }

        @Override // com.google.protobuf.R0.e
        public final byte f(long r1, java.lang.Object r3) {
                r0 = this;
                boolean r0 = com.google.protobuf.R0.f55813h
                if (r0 == 0) goto L9
                byte r0 = com.google.protobuf.R0.h(r1, r3)
                return r0
            L9:
                byte r0 = com.google.protobuf.R0.i(r1, r3)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final double g(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.j(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final float h(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.i(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final java.lang.Object l(java.lang.reflect.Field r1) {
                r0 = this;
                r0 = 0
                java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.IllegalAccessException -> L5
            L5:
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final void n(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = com.google.protobuf.R0.f55813h
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                com.google.protobuf.R0.l(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                com.google.protobuf.R0.m(r4, r2, r0)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void o(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = com.google.protobuf.R0.f55813h
                if (r0 == 0) goto L8
                com.google.protobuf.R0.l(r1, r2, r4)
                return
            L8:
                com.google.protobuf.R0.m(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void p(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.s(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void q(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.r(r4, r2, r1)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final boolean v() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends com.google.protobuf.R0.e {
        @Override // com.google.protobuf.R0.e
        public final void c(long r10, byte[] r12, long r13, long r15) {
                r9 = this;
                sun.misc.Unsafe r0 = r9.f55814a
                long r1 = com.google.protobuf.R0.f55811f
                long r5 = r1 + r13
                r1 = 0
                r2 = r10
                r4 = r12
                r7 = r15
                r0.copyMemory(r1, r2, r4, r5, r7)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final boolean d(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                boolean r0 = r0.getBoolean(r3, r1)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final byte e(long r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                byte r0 = r0.getByte(r1)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final byte f(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                byte r0 = r0.getByte(r3, r1)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final double g(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                double r0 = r0.getDouble(r3, r1)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final float h(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                float r0 = r0.getFloat(r3, r1)
                return r0
        }

        @Override // com.google.protobuf.R0.e
        public final java.lang.Object l(java.lang.reflect.Field r4) {
                r3 = this;
                sun.misc.Unsafe r0 = r3.f55814a
                java.lang.Object r0 = r0.staticFieldBase(r4)
                sun.misc.Unsafe r1 = r3.f55814a
                long r1 = r1.staticFieldOffset(r4)
                java.lang.Object r3 = r3.k(r1, r0)
                return r3
        }

        @Override // com.google.protobuf.R0.e
        public final void n(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putBoolean(r4, r2, r1)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void o(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putByte(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void p(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putDouble(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final void q(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putFloat(r1, r2, r4)
                return
        }

        @Override // com.google.protobuf.R0.e
        public final boolean u() {
                r5 = this;
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                boolean r1 = super.u()
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                sun.misc.Unsafe r5 = r5.f55814a     // Catch: java.lang.Throwable -> L64
                java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "getByte"
                java.lang.Class r3 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L64
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "putByte"
                java.lang.Class r4 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L64
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3, r4}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "getBoolean"
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "putBoolean"
                java.lang.Class r4 = java.lang.Boolean.TYPE     // Catch: java.lang.Throwable -> L64
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3, r4}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "getFloat"
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "putFloat"
                java.lang.Class r4 = java.lang.Float.TYPE     // Catch: java.lang.Throwable -> L64
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3, r4}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "getDouble"
                java.lang.Class[] r4 = new java.lang.Class[]{r0, r3}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r4)     // Catch: java.lang.Throwable -> L64
                java.lang.String r1 = "putDouble"
                java.lang.Class r4 = java.lang.Double.TYPE     // Catch: java.lang.Throwable -> L64
                java.lang.Class[] r0 = new java.lang.Class[]{r0, r3, r4}     // Catch: java.lang.Throwable -> L64
                r5.getMethod(r1, r0)     // Catch: java.lang.Throwable -> L64
                r5 = 1
                return r5
            L64:
                r5 = move-exception
                com.google.protobuf.R0.a(r5)
                return r2
        }

        @Override // com.google.protobuf.R0.e
        public final boolean v() {
                r7 = this;
                java.lang.String r0 = "copyMemory"
                java.lang.String r1 = "getLong"
                java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
                sun.misc.Unsafe r3 = r7.f55814a
                r4 = 0
                if (r3 != 0) goto Lc
                goto L82
            Lc:
                java.lang.Class r3 = r3.getClass()     // Catch: java.lang.Throwable -> L7e
                java.lang.String r5 = "objectFieldOffset"
                java.lang.Class<java.lang.reflect.Field> r6 = java.lang.reflect.Field.class
                java.lang.Class[] r6 = new java.lang.Class[]{r6}     // Catch: java.lang.Throwable -> L7e
                r3.getMethod(r5, r6)     // Catch: java.lang.Throwable -> L7e
                java.lang.Class r5 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L7e
                java.lang.Class[] r6 = new java.lang.Class[]{r2, r5}     // Catch: java.lang.Throwable -> L7e
                r3.getMethod(r1, r6)     // Catch: java.lang.Throwable -> L7e
                java.lang.reflect.Field r3 = com.google.protobuf.R0.e()     // Catch: java.lang.Throwable -> L7e
                if (r3 != 0) goto L2b
                goto L82
            L2b:
                sun.misc.Unsafe r7 = r7.f55814a     // Catch: java.lang.Throwable -> L79
                java.lang.Class r7 = r7.getClass()     // Catch: java.lang.Throwable -> L79
                java.lang.String r3 = "getByte"
                java.lang.Class[] r6 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r3, r6)     // Catch: java.lang.Throwable -> L79
                java.lang.String r3 = "putByte"
                java.lang.Class r6 = java.lang.Byte.TYPE     // Catch: java.lang.Throwable -> L79
                java.lang.Class[] r6 = new java.lang.Class[]{r5, r6}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r3, r6)     // Catch: java.lang.Throwable -> L79
                java.lang.String r3 = "getInt"
                java.lang.Class[] r6 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r3, r6)     // Catch: java.lang.Throwable -> L79
                java.lang.String r3 = "putInt"
                java.lang.Class r6 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L79
                java.lang.Class[] r6 = new java.lang.Class[]{r5, r6}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r3, r6)     // Catch: java.lang.Throwable -> L79
                java.lang.Class[] r3 = new java.lang.Class[]{r5}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r1, r3)     // Catch: java.lang.Throwable -> L79
                java.lang.String r1 = "putLong"
                java.lang.Class[] r3 = new java.lang.Class[]{r5, r5}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r1, r3)     // Catch: java.lang.Throwable -> L79
                java.lang.Class[] r1 = new java.lang.Class[]{r5, r5, r5}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r0, r1)     // Catch: java.lang.Throwable -> L79
                java.lang.Class[] r1 = new java.lang.Class[]{r2, r5, r2, r5, r5}     // Catch: java.lang.Throwable -> L79
                r7.getMethod(r0, r1)     // Catch: java.lang.Throwable -> L79
                r7 = 1
                return r7
            L79:
                r7 = move-exception
                com.google.protobuf.R0.a(r7)
                return r4
            L7e:
                r7 = move-exception
                com.google.protobuf.R0.a(r7)
            L82:
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sun.misc.Unsafe f55814a;

        public e(sun.misc.Unsafe r1) {
                r0 = this;
                r0.<init>()
                r0.f55814a = r1
                return
        }

        public final int a(java.lang.Class<?> r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                int r0 = r0.arrayBaseOffset(r1)
                return r0
        }

        public final int b(java.lang.Class<?> r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                int r0 = r0.arrayIndexScale(r1)
                return r0
        }

        public abstract void c(long r1, byte[] r3, long r4, long r6);

        public abstract boolean d(long r1, java.lang.Object r3);

        public abstract byte e(long r1);

        public abstract byte f(long r1, java.lang.Object r3);

        public abstract double g(long r1, java.lang.Object r3);

        public abstract float h(long r1, java.lang.Object r3);

        public final int i(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                int r0 = r0.getInt(r3, r1)
                return r0
        }

        public final long j(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                long r0 = r0.getLong(r3, r1)
                return r0
        }

        public final java.lang.Object k(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                java.lang.Object r0 = r0.getObject(r3, r1)
                return r0
        }

        public abstract java.lang.Object l(java.lang.reflect.Field r1);

        public final long m(java.lang.reflect.Field r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                long r0 = r0.objectFieldOffset(r1)
                return r0
        }

        public abstract void n(boolean r1, long r2, java.lang.Object r4);

        public abstract void o(java.lang.Object r1, long r2, byte r4);

        public abstract void p(java.lang.Object r1, long r2, double r4);

        public abstract void q(java.lang.Object r1, long r2, float r4);

        public final void r(int r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putInt(r4, r2, r1)
                return
        }

        public final void s(java.lang.Object r1, long r2, long r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putLong(r1, r2, r4)
                return
        }

        public final void t(long r1, java.lang.Object r3, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f55814a
                r0.putObject(r3, r1, r4)
                return
        }

        public boolean u() {
                r5 = this;
                java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
                java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
                sun.misc.Unsafe r5 = r5.f55814a
                r2 = 0
                if (r5 != 0) goto La
                return r2
            La:
                java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L67
                java.lang.String r3 = "objectFieldOffset"
                java.lang.Class<java.lang.reflect.Field> r4 = java.lang.reflect.Field.class
                java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r3 = "arrayBaseOffset"
                java.lang.Class[] r4 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r3 = "arrayIndexScale"
                java.lang.Class[] r0 = new java.lang.Class[]{r0}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r3, r0)     // Catch: java.lang.Throwable -> L67
                java.lang.String r0 = "getInt"
                java.lang.Class r3 = java.lang.Long.TYPE     // Catch: java.lang.Throwable -> L67
                java.lang.Class[] r4 = new java.lang.Class[]{r1, r3}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r0, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r0 = "putInt"
                java.lang.Class r4 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L67
                java.lang.Class[] r4 = new java.lang.Class[]{r1, r3, r4}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r0, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r0 = "getLong"
                java.lang.Class[] r4 = new java.lang.Class[]{r1, r3}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r0, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r0 = "putLong"
                java.lang.Class[] r4 = new java.lang.Class[]{r1, r3, r3}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r0, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r0 = "getObject"
                java.lang.Class[] r4 = new java.lang.Class[]{r1, r3}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r0, r4)     // Catch: java.lang.Throwable -> L67
                java.lang.String r0 = "putObject"
                java.lang.Class[] r1 = new java.lang.Class[]{r1, r3, r1}     // Catch: java.lang.Throwable -> L67
                r5.getMethod(r0, r1)     // Catch: java.lang.Throwable -> L67
                r5 = 1
                return r5
            L67:
                r5 = move-exception
                com.google.protobuf.R0.a(r5)
                return r2
        }

        public abstract boolean v();
    }

    static {
            sun.misc.Unsafe r0 = j()
            com.google.protobuf.R0.f55806a = r0
            java.lang.Class<?> r1 = com.google.protobuf.C4884e.f55849a
            com.google.protobuf.R0.f55807b = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r1 = f(r1)
            java.lang.Class r2 = java.lang.Integer.TYPE
            boolean r2 = f(r2)
            r3 = 0
            if (r0 != 0) goto L1a
            goto L35
        L1a:
            boolean r4 = com.google.protobuf.C4884e.a()
            if (r4 == 0) goto L30
            if (r1 == 0) goto L28
            com.google.protobuf.R0$c r3 = new com.google.protobuf.R0$c
            r3.<init>(r0)
            goto L35
        L28:
            if (r2 == 0) goto L35
            com.google.protobuf.R0$b r3 = new com.google.protobuf.R0$b
            r3.<init>(r0)
            goto L35
        L30:
            com.google.protobuf.R0$d r3 = new com.google.protobuf.R0$d
            r3.<init>(r0)
        L35:
            com.google.protobuf.R0.f55808c = r3
            r0 = 0
            if (r3 != 0) goto L3c
            r1 = r0
            goto L40
        L3c:
            boolean r1 = r3.v()
        L40:
            com.google.protobuf.R0.f55809d = r1
            if (r3 != 0) goto L46
            r1 = r0
            goto L4a
        L46:
            boolean r1 = r3.u()
        L4a:
            com.google.protobuf.R0.f55810e = r1
            java.lang.Class<byte[]> r1 = byte[].class
            int r1 = c(r1)
            long r1 = (long) r1
            com.google.protobuf.R0.f55811f = r1
            java.lang.Class<boolean[]> r1 = boolean[].class
            c(r1)
            d(r1)
            java.lang.Class<int[]> r1 = int[].class
            c(r1)
            d(r1)
            java.lang.Class<long[]> r1 = long[].class
            c(r1)
            d(r1)
            java.lang.Class<float[]> r1 = float[].class
            c(r1)
            d(r1)
            java.lang.Class<double[]> r1 = double[].class
            c(r1)
            d(r1)
            java.lang.Class<java.lang.Object[]> r1 = java.lang.Object[].class
            c(r1)
            d(r1)
            java.lang.reflect.Field r1 = e()
            if (r1 == 0) goto L93
            if (r3 != 0) goto L8e
            goto L93
        L8e:
            long r1 = r3.m(r1)
            goto L95
        L93:
            r1 = -1
        L95:
            com.google.protobuf.R0.f55812g = r1
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r2 = java.nio.ByteOrder.BIG_ENDIAN
            if (r1 != r2) goto La0
            r0 = 1
        La0:
            com.google.protobuf.R0.f55813h = r0
            return
    }

    public R0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a(java.lang.Throwable r4) {
            java.lang.Class<com.google.protobuf.R0> r0 = com.google.protobuf.R0.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            java.util.logging.Level r1 = java.util.logging.Level.WARNING
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "platform method missing - proto runtime falling back to safer methods: "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = r2.toString()
            r0.log(r1, r4)
            return
    }

    public static <T> T b(java.lang.Class<T> r1) {
            sun.misc.Unsafe r0 = com.google.protobuf.R0.f55806a     // Catch: java.lang.InstantiationException -> L7
            java.lang.Object r1 = r0.allocateInstance(r1)     // Catch: java.lang.InstantiationException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static int c(java.lang.Class<?> r1) {
            boolean r0 = com.google.protobuf.R0.f55810e
            if (r0 == 0) goto Lb
            com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
            int r1 = r0.a(r1)
            return r1
        Lb:
            r1 = -1
            return r1
    }

    public static void d(java.lang.Class r1) {
            boolean r0 = com.google.protobuf.R0.f55810e
            if (r0 == 0) goto L9
            com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
            r0.b(r1)
        L9:
            return
    }

    public static java.lang.reflect.Field e() {
            boolean r0 = com.google.protobuf.C4884e.a()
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

    public static boolean f(java.lang.Class<?> r7) {
            java.lang.Class<byte[]> r0 = byte[].class
            boolean r1 = com.google.protobuf.C4884e.a()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.Class<?> r1 = com.google.protobuf.R0.f55807b     // Catch: java.lang.Throwable -> L5e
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

    public static byte g(byte[] r2, long r3) {
            long r0 = com.google.protobuf.R0.f55811f
            long r0 = r0 + r3
            com.google.protobuf.R0$e r3 = com.google.protobuf.R0.f55808c
            byte r2 = r3.f(r0, r2)
            return r2
    }

    public static byte h(long r3, java.lang.Object r5) {
            r0 = -4
            long r0 = r0 & r3
            com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
            int r5 = r2.i(r0, r5)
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

    public static byte i(long r3, java.lang.Object r5) {
            r0 = -4
            long r0 = r0 & r3
            com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
            int r5 = r2.i(r0, r5)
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

    public static sun.misc.Unsafe j() {
            com.google.protobuf.R0$a r0 = new com.google.protobuf.R0$a     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch: java.lang.Throwable -> Lc
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static void k(byte[] r2, long r3, byte r5) {
            long r0 = com.google.protobuf.R0.f55811f
            long r0 = r0 + r3
            com.google.protobuf.R0$e r3 = com.google.protobuf.R0.f55808c
            r3.o(r2, r0, r5)
            return
    }

    public static void l(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
            int r2 = r2.i(r0, r4)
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
            n(r5, r0, r4)
            return
    }

    public static void m(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            com.google.protobuf.R0$e r2 = com.google.protobuf.R0.f55808c
            int r2 = r2.i(r0, r4)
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
            n(r5, r0, r4)
            return
    }

    public static void n(int r1, long r2, java.lang.Object r4) {
            com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
            r0.r(r1, r2, r4)
            return
    }

    public static void o(java.lang.Object r6, long r7, long r9) {
            com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
            r1 = r6
            r2 = r7
            r4 = r9
            r0.s(r1, r2, r4)
            return
    }

    public static void p(long r1, java.lang.Object r3, java.lang.Object r4) {
            com.google.protobuf.R0$e r0 = com.google.protobuf.R0.f55808c
            r0.t(r1, r3, r4)
            return
    }
}
