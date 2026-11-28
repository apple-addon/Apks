package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sun.misc.Unsafe f31360a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.Class<?> f31361b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.glance.appwidget.protobuf.p0.e f31362c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f31363d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f31364e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f31365f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f31366g = false;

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
    public static final class b extends androidx.glance.appwidget.protobuf.p0.e {
        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean c(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r2 = androidx.glance.appwidget.protobuf.p0.f31366g
                r0 = 0
                r1 = 1
                if (r2 == 0) goto Le
                byte r2 = androidx.glance.appwidget.protobuf.p0.h(r3, r5)
                if (r2 == 0) goto Ld
                return r1
            Ld:
                return r0
            Le:
                byte r2 = androidx.glance.appwidget.protobuf.p0.i(r3, r5)
                if (r2 == 0) goto L15
                return r1
            L15:
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final byte d(long r1, java.lang.Object r3) {
                r0 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.p0.f31366g
                if (r0 == 0) goto L9
                byte r0 = androidx.glance.appwidget.protobuf.p0.h(r1, r3)
                return r0
            L9:
                byte r0 = androidx.glance.appwidget.protobuf.p0.i(r1, r3)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final double e(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.h(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final float f(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.g(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void k(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.p0.f31366g
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                androidx.glance.appwidget.protobuf.p0.l(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                androidx.glance.appwidget.protobuf.p0.m(r4, r2, r0)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void l(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.p0.f31366g
                if (r0 == 0) goto L8
                androidx.glance.appwidget.protobuf.p0.l(r1, r2, r4)
                return
            L8:
                androidx.glance.appwidget.protobuf.p0.m(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void m(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.p(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void n(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.o(r4, r2, r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean s() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends androidx.glance.appwidget.protobuf.p0.e {
        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean c(long r3, java.lang.Object r5) {
                r2 = this;
                boolean r2 = androidx.glance.appwidget.protobuf.p0.f31366g
                r0 = 0
                r1 = 1
                if (r2 == 0) goto Le
                byte r2 = androidx.glance.appwidget.protobuf.p0.h(r3, r5)
                if (r2 == 0) goto Ld
                return r1
            Ld:
                return r0
            Le:
                byte r2 = androidx.glance.appwidget.protobuf.p0.i(r3, r5)
                if (r2 == 0) goto L15
                return r1
            L15:
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final byte d(long r1, java.lang.Object r3) {
                r0 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.p0.f31366g
                if (r0 == 0) goto L9
                byte r0 = androidx.glance.appwidget.protobuf.p0.h(r1, r3)
                return r0
            L9:
                byte r0 = androidx.glance.appwidget.protobuf.p0.i(r1, r3)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final double e(long r1, java.lang.Object r3) {
                r0 = this;
                long r0 = r0.h(r1, r3)
                double r0 = java.lang.Double.longBitsToDouble(r0)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final float f(long r1, java.lang.Object r3) {
                r0 = this;
                int r0 = r0.g(r1, r3)
                float r0 = java.lang.Float.intBitsToFloat(r0)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void k(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.p0.f31366g
                if (r0 == 0) goto L9
                byte r0 = (byte) r1
                androidx.glance.appwidget.protobuf.p0.l(r4, r2, r0)
                return
            L9:
                byte r0 = (byte) r1
                androidx.glance.appwidget.protobuf.p0.m(r4, r2, r0)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void l(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                boolean r0 = androidx.glance.appwidget.protobuf.p0.f31366g
                if (r0 == 0) goto L8
                androidx.glance.appwidget.protobuf.p0.l(r1, r2, r4)
                return
            L8:
                androidx.glance.appwidget.protobuf.p0.m(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void m(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                long r4 = java.lang.Double.doubleToLongBits(r4)
                r0.p(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void n(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                int r4 = java.lang.Float.floatToIntBits(r4)
                r0.o(r4, r2, r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean s() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends androidx.glance.appwidget.protobuf.p0.e {
        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean c(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                boolean r0 = r0.getBoolean(r3, r1)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final byte d(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                byte r0 = r0.getByte(r3, r1)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final double e(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                double r0 = r0.getDouble(r3, r1)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final float f(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                float r0 = r0.getFloat(r3, r1)
                return r0
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void k(boolean r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putBoolean(r4, r2, r1)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void l(java.lang.Object r1, long r2, byte r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putByte(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void m(java.lang.Object r1, long r2, double r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putDouble(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void n(java.lang.Object r1, long r2, float r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putFloat(r1, r2, r4)
                return
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean r() {
                r5 = this;
                java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
                boolean r1 = super.r()
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                sun.misc.Unsafe r5 = r5.f31367a     // Catch: java.lang.Throwable -> L64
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
                androidx.glance.appwidget.protobuf.p0.a(r5)
                return r2
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean s() {
                r7 = this;
                java.lang.String r0 = "copyMemory"
                java.lang.String r1 = "getLong"
                java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
                sun.misc.Unsafe r3 = r7.f31367a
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
                java.lang.reflect.Field r3 = androidx.glance.appwidget.protobuf.p0.e()     // Catch: java.lang.Throwable -> L7e
                if (r3 != 0) goto L2b
                goto L82
            L2b:
                sun.misc.Unsafe r7 = r7.f31367a     // Catch: java.lang.Throwable -> L79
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
                androidx.glance.appwidget.protobuf.p0.a(r7)
                return r4
            L7e:
                r7 = move-exception
                androidx.glance.appwidget.protobuf.p0.a(r7)
            L82:
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final sun.misc.Unsafe f31367a;

        public e(sun.misc.Unsafe r1) {
                r0 = this;
                r0.<init>()
                r0.f31367a = r1
                return
        }

        public final int a(java.lang.Class<?> r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                int r0 = r0.arrayBaseOffset(r1)
                return r0
        }

        public final int b(java.lang.Class<?> r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                int r0 = r0.arrayIndexScale(r1)
                return r0
        }

        public abstract boolean c(long r1, java.lang.Object r3);

        public abstract byte d(long r1, java.lang.Object r3);

        public abstract double e(long r1, java.lang.Object r3);

        public abstract float f(long r1, java.lang.Object r3);

        public final int g(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                int r0 = r0.getInt(r3, r1)
                return r0
        }

        public final long h(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                long r0 = r0.getLong(r3, r1)
                return r0
        }

        public final java.lang.Object i(long r1, java.lang.Object r3) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                java.lang.Object r0 = r0.getObject(r3, r1)
                return r0
        }

        public final long j(java.lang.reflect.Field r1) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                long r0 = r0.objectFieldOffset(r1)
                return r0
        }

        public abstract void k(boolean r1, long r2, java.lang.Object r4);

        public abstract void l(java.lang.Object r1, long r2, byte r4);

        public abstract void m(java.lang.Object r1, long r2, double r4);

        public abstract void n(java.lang.Object r1, long r2, float r4);

        public final void o(int r1, long r2, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putInt(r4, r2, r1)
                return
        }

        public final void p(java.lang.Object r1, long r2, long r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putLong(r1, r2, r4)
                return
        }

        public final void q(long r1, java.lang.Object r3, java.lang.Object r4) {
                r0 = this;
                sun.misc.Unsafe r0 = r0.f31367a
                r0.putObject(r3, r1, r4)
                return
        }

        public boolean r() {
                r5 = this;
                java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
                java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
                sun.misc.Unsafe r5 = r5.f31367a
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
                androidx.glance.appwidget.protobuf.p0.a(r5)
                return r2
        }

        public abstract boolean s();
    }

    static {
            sun.misc.Unsafe r0 = j()
            androidx.glance.appwidget.protobuf.p0.f31360a = r0
            java.lang.Class<?> r1 = androidx.glance.appwidget.protobuf.C2881d.f31263a
            androidx.glance.appwidget.protobuf.p0.f31361b = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r1 = f(r1)
            java.lang.Class r2 = java.lang.Integer.TYPE
            boolean r2 = f(r2)
            r3 = 0
            if (r0 != 0) goto L1a
            goto L35
        L1a:
            boolean r4 = androidx.glance.appwidget.protobuf.C2881d.a()
            if (r4 == 0) goto L30
            if (r1 == 0) goto L28
            androidx.glance.appwidget.protobuf.p0$c r3 = new androidx.glance.appwidget.protobuf.p0$c
            r3.<init>(r0)
            goto L35
        L28:
            if (r2 == 0) goto L35
            androidx.glance.appwidget.protobuf.p0$b r3 = new androidx.glance.appwidget.protobuf.p0$b
            r3.<init>(r0)
            goto L35
        L30:
            androidx.glance.appwidget.protobuf.p0$d r3 = new androidx.glance.appwidget.protobuf.p0$d
            r3.<init>(r0)
        L35:
            androidx.glance.appwidget.protobuf.p0.f31362c = r3
            r0 = 0
            if (r3 != 0) goto L3c
            r1 = r0
            goto L40
        L3c:
            boolean r1 = r3.s()
        L40:
            androidx.glance.appwidget.protobuf.p0.f31363d = r1
            if (r3 != 0) goto L46
            r1 = r0
            goto L4a
        L46:
            boolean r1 = r3.r()
        L4a:
            androidx.glance.appwidget.protobuf.p0.f31364e = r1
            java.lang.Class<byte[]> r1 = byte[].class
            int r1 = c(r1)
            long r1 = (long) r1
            androidx.glance.appwidget.protobuf.p0.f31365f = r1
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
            if (r1 == 0) goto L91
            if (r3 != 0) goto L8e
            goto L91
        L8e:
            r3.j(r1)
        L91:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r2 = java.nio.ByteOrder.BIG_ENDIAN
            if (r1 != r2) goto L9a
            r0 = 1
        L9a:
            androidx.glance.appwidget.protobuf.p0.f31366g = r0
            return
    }

    public p0() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void a(java.lang.Throwable r4) {
            java.lang.Class<androidx.glance.appwidget.protobuf.p0> r0 = androidx.glance.appwidget.protobuf.p0.class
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
            sun.misc.Unsafe r0 = androidx.glance.appwidget.protobuf.p0.f31360a     // Catch: java.lang.InstantiationException -> L7
            java.lang.Object r1 = r0.allocateInstance(r1)     // Catch: java.lang.InstantiationException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r1)
            throw r0
    }

    public static int c(java.lang.Class<?> r1) {
            boolean r0 = androidx.glance.appwidget.protobuf.p0.f31364e
            if (r0 == 0) goto Lb
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            int r1 = r0.a(r1)
            return r1
        Lb:
            r1 = -1
            return r1
    }

    public static void d(java.lang.Class r1) {
            boolean r0 = androidx.glance.appwidget.protobuf.p0.f31364e
            if (r0 == 0) goto L9
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            r0.b(r1)
        L9:
            return
    }

    public static java.lang.reflect.Field e() {
            boolean r0 = androidx.glance.appwidget.protobuf.C2881d.a()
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
            boolean r1 = androidx.glance.appwidget.protobuf.C2881d.a()
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            java.lang.Class<?> r1 = androidx.glance.appwidget.protobuf.p0.f31361b     // Catch: java.lang.Throwable -> L5e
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
            long r0 = androidx.glance.appwidget.protobuf.p0.f31365f
            long r0 = r0 + r3
            androidx.glance.appwidget.protobuf.p0$e r3 = androidx.glance.appwidget.protobuf.p0.f31362c
            byte r2 = r3.d(r0, r2)
            return r2
    }

    public static byte h(long r3, java.lang.Object r5) {
            r0 = -4
            long r0 = r0 & r3
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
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

    public static byte i(long r3, java.lang.Object r5) {
            r0 = -4
            long r0 = r0 & r3
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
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

    public static sun.misc.Unsafe j() {
            androidx.glance.appwidget.protobuf.p0$a r0 = new androidx.glance.appwidget.protobuf.p0$a     // Catch: java.lang.Throwable -> Lc
            r0.<init>()     // Catch: java.lang.Throwable -> Lc
            java.lang.Object r0 = java.security.AccessController.doPrivileged(r0)     // Catch: java.lang.Throwable -> Lc
            sun.misc.Unsafe r0 = (sun.misc.Unsafe) r0     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = 0
            return r0
    }

    public static void k(byte[] r2, long r3, byte r5) {
            long r0 = androidx.glance.appwidget.protobuf.p0.f31365f
            long r0 = r0 + r3
            androidx.glance.appwidget.protobuf.p0$e r3 = androidx.glance.appwidget.protobuf.p0.f31362c
            r3.l(r2, r0, r5)
            return
    }

    public static void l(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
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
            n(r5, r0, r4)
            return
    }

    public static void m(java.lang.Object r4, long r5, byte r7) {
            r0 = -4
            long r0 = r0 & r5
            androidx.glance.appwidget.protobuf.p0$e r2 = androidx.glance.appwidget.protobuf.p0.f31362c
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
            n(r5, r0, r4)
            return
    }

    public static void n(int r1, long r2, java.lang.Object r4) {
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            r0.o(r1, r2, r4)
            return
    }

    public static void o(java.lang.Object r6, long r7, long r9) {
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            r1 = r6
            r2 = r7
            r4 = r9
            r0.p(r1, r2, r4)
            return
    }

    public static void p(long r1, java.lang.Object r3, java.lang.Object r4) {
            androidx.glance.appwidget.protobuf.p0$e r0 = androidx.glance.appwidget.protobuf.p0.f31362c
            r0.q(r1, r3, r4)
            return
    }
}
