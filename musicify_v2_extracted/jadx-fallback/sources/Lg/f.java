package Lg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Ig.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.nio.charset.Charset f11739f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f11740g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Ig.c f11741h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Lg.e f11742i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.io.OutputStream f11743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.HashMap f11744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.HashMap f11745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lg.g f11746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lg.i f11747e;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11748a = null;

        static {
                Lg.d$a[] r0 = Lg.d.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Lg.f.a.f11748a = r0
                Lg.d$a r1 = Lg.d.a.DEFAULT     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = Lg.f.a.f11748a     // Catch: java.lang.NoSuchFieldError -> L1d
                Lg.d$a r1 = Lg.d.a.SIGNED     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = Lg.f.a.f11748a     // Catch: java.lang.NoSuchFieldError -> L28
                Lg.d$a r1 = Lg.d.a.FIXED     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                return
        }
    }

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            Lg.f.f11739f = r0
            Lg.a r0 = Lg.a.b()
            r1 = 1
            r0.f11734a = r1
            Lg.a$a r0 = r0.a()
            java.lang.Class<Lg.d> r1 = Lg.d.class
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r2 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r3 = "key"
            r2.<init>(r3, r0)
            Lg.f.f11740g = r2
            Lg.a r0 = Lg.a.b()
            r2 = 2
            r0.f11734a = r2
            Lg.a$a r0 = r0.a()
            java.util.HashMap r0 = Hd.a.f(r1, r0)
            Ig.c r1 = new Ig.c
            java.util.Map r0 = Hd.b.b(r0)
            java.lang.String r2 = "value"
            r1.<init>(r2, r0)
            Lg.f.f11741h = r1
            Lg.e r0 = new Lg.e
            r0.<init>()
            Lg.f.f11742i = r0
            return
    }

    public f(java.io.OutputStream r2, java.util.HashMap r3, java.util.HashMap r4, Lg.g r5) {
            r1 = this;
            r1.<init>()
            Lg.i r0 = new Lg.i
            r0.<init>(r1)
            r1.f11747e = r0
            r1.f11743a = r2
            r1.f11744b = r3
            r1.f11745c = r4
            r1.f11746d = r5
            return
    }

    public static int k(Ig.c r1) {
            java.lang.Class<Lg.d> r0 = Lg.d.class
            java.util.Map<java.lang.Class<?>, java.lang.Object> r1 = r1.f7632b
            java.lang.Object r1 = r1.get(r0)
            java.lang.annotation.Annotation r1 = (java.lang.annotation.Annotation) r1
            Lg.d r1 = (Lg.d) r1
            if (r1 == 0) goto L13
            Lg.a$a r1 = (Lg.a.C0103a) r1
            int r1 = r1.f11736a
            return r1
        L13:
            Ig.b r1 = new Ig.b
            java.lang.String r0 = "Field has no @Protobuf config"
            r1.<init>(r0)
            throw r1
    }

    @Override // Ig.e
    public final Ig.e a(Ig.c r2, double r3) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.f(r2, r3, r0)
            return r1
    }

    @Override // Ig.e
    public final Ig.e b(Ig.c r2, long r3) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.h(r2, r3, r0)
            return r1
    }

    @Override // Ig.e
    public final Ig.e c(Ig.c r2, int r3) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.g(r2, r3, r0)
            return r1
    }

    @Override // Ig.e
    public final Ig.e d(Ig.c r2, java.lang.Object r3) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.i(r2, r3, r0)
            return r1
    }

    @Override // Ig.e
    public final Ig.e e(Ig.c r2, boolean r3) throws java.io.IOException {
            r1 = this;
            r0 = 1
            r1.g(r2, r3, r0)
            return r1
    }

    public final void f(Ig.c r3, double r4, boolean r6) throws java.io.IOException {
            r2 = this;
            if (r6 == 0) goto L9
            r0 = 0
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 != 0) goto L9
            return
        L9:
            int r3 = k(r3)
            int r3 = r3 << 3
            r3 = r3 | 1
            r2.l(r3)
            java.io.OutputStream r2 = r2.f11743a
            r3 = 8
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r3 = r3.order(r6)
            java.nio.ByteBuffer r3 = r3.putDouble(r4)
            byte[] r3 = r3.array()
            r2.write(r3)
            return
    }

    public final void g(Ig.c r3, int r4, boolean r5) throws java.io.IOException {
            r2 = this;
            if (r5 == 0) goto L5
            if (r4 != 0) goto L5
            goto L2a
        L5:
            java.lang.Class<Lg.d> r5 = Lg.d.class
            java.util.Map<java.lang.Class<?>, java.lang.Object> r3 = r3.f7632b
            java.lang.Object r3 = r3.get(r5)
            java.lang.annotation.Annotation r3 = (java.lang.annotation.Annotation) r3
            Lg.d r3 = (Lg.d) r3
            if (r3 == 0) goto L5f
            int[] r5 = Lg.f.a.f11748a
            Lg.a$a r3 = (Lg.a.C0103a) r3
            Lg.d$a r0 = r3.f11737b
            int r0 = r0.ordinal()
            r5 = r5[r0]
            r0 = 1
            r1 = 3
            int r3 = r3.f11736a
            if (r5 == r0) goto L57
            r0 = 2
            if (r5 == r0) goto L4a
            if (r5 == r1) goto L2b
        L2a:
            return
        L2b:
            int r3 = r3 << r1
            r3 = r3 | 5
            r2.l(r3)
            java.io.OutputStream r2 = r2.f11743a
            r3 = 4
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r3)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r3 = r3.order(r5)
            java.nio.ByteBuffer r3 = r3.putInt(r4)
            byte[] r3 = r3.array()
            r2.write(r3)
            return
        L4a:
            int r3 = r3 << r1
            r2.l(r3)
            int r3 = r4 << 1
            int r4 = r4 >> 31
            r3 = r3 ^ r4
            r2.l(r3)
            return
        L57:
            int r3 = r3 << r1
            r2.l(r3)
            r2.l(r4)
            return
        L5f:
            Ig.b r2 = new Ig.b
            java.lang.String r3 = "Field has no @Protobuf config"
            r2.<init>(r3)
            throw r2
    }

    public final void h(Ig.c r4, long r5, boolean r7) throws java.io.IOException {
            r3 = this;
            if (r7 == 0) goto L9
            r0 = 0
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 != 0) goto L9
            goto L2e
        L9:
            java.lang.Class<Lg.d> r7 = Lg.d.class
            java.util.Map<java.lang.Class<?>, java.lang.Object> r4 = r4.f7632b
            java.lang.Object r4 = r4.get(r7)
            java.lang.annotation.Annotation r4 = (java.lang.annotation.Annotation) r4
            Lg.d r4 = (Lg.d) r4
            if (r4 == 0) goto L65
            int[] r7 = Lg.f.a.f11748a
            Lg.a$a r4 = (Lg.a.C0103a) r4
            Lg.d$a r0 = r4.f11737b
            int r0 = r0.ordinal()
            r7 = r7[r0]
            r0 = 1
            r1 = 3
            int r4 = r4.f11736a
            if (r7 == r0) goto L5d
            r2 = 2
            if (r7 == r2) goto L4e
            if (r7 == r1) goto L2f
        L2e:
            return
        L2f:
            int r4 = r4 << r1
            r4 = r4 | r0
            r3.l(r4)
            java.io.OutputStream r3 = r3.f11743a
            r4 = 8
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r4 = r4.order(r7)
            java.nio.ByteBuffer r4 = r4.putLong(r5)
            byte[] r4 = r4.array()
            r3.write(r4)
            return
        L4e:
            int r4 = r4 << r1
            r3.l(r4)
            long r0 = r5 << r0
            r4 = 63
            long r4 = r5 >> r4
            long r4 = r4 ^ r0
            r3.m(r4)
            return
        L5d:
            int r4 = r4 << r1
            r3.l(r4)
            r3.m(r5)
            return
        L65:
            Ig.b r3 = new Ig.b
            java.lang.String r4 = "Field has no @Protobuf config"
            r3.<init>(r4)
            throw r3
    }

    public final void i(Ig.c r4, java.lang.Object r5, boolean r6) throws java.io.IOException {
            r3 = this;
            if (r5 != 0) goto L4
            goto Ld7
        L4:
            boolean r0 = r5 instanceof java.lang.CharSequence
            if (r0 == 0) goto L33
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            if (r6 == 0) goto L14
            int r6 = r5.length()
            if (r6 != 0) goto L14
            goto Ld7
        L14:
            int r4 = k(r4)
            int r4 = r4 << 3
            r4 = r4 | 2
            r3.l(r4)
            java.lang.String r4 = r5.toString()
            java.nio.charset.Charset r5 = Lg.f.f11739f
            byte[] r4 = r4.getBytes(r5)
            int r5 = r4.length
            r3.l(r5)
            java.io.OutputStream r3 = r3.f11743a
            r3.write(r4)
            return
        L33:
            boolean r0 = r5 instanceof java.util.Collection
            r1 = 0
            if (r0 == 0) goto L4c
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.Iterator r5 = r5.iterator()
        L3e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Ld7
            java.lang.Object r6 = r5.next()
            r3.i(r4, r6, r1)
            goto L3e
        L4c:
            boolean r0 = r5 instanceof java.util.Map
            if (r0 == 0) goto L6c
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L5a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto Ld7
            java.lang.Object r6 = r5.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            Lg.e r0 = Lg.f.f11742i
            r3.j(r0, r4, r6, r1)
            goto L5a
        L6c:
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto L7a
            java.lang.Double r5 = (java.lang.Double) r5
            double r0 = r5.doubleValue()
            r3.f(r4, r0, r6)
            return
        L7a:
            boolean r0 = r5 instanceof java.lang.Float
            if (r0 == 0) goto Lb0
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            if (r6 == 0) goto L8c
            r6 = 0
            int r6 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r6 != 0) goto L8c
            goto Ld7
        L8c:
            int r4 = k(r4)
            int r4 = r4 << 3
            r4 = r4 | 5
            r3.l(r4)
            java.io.OutputStream r3 = r3.f11743a
            r4 = 4
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN
            java.nio.ByteBuffer r4 = r4.order(r6)
            java.nio.ByteBuffer r4 = r4.putFloat(r5)
            byte[] r4 = r4.array()
            r3.write(r4)
            return
        Lb0:
            boolean r0 = r5 instanceof java.lang.Number
            if (r0 == 0) goto Lbe
            java.lang.Number r5 = (java.lang.Number) r5
            long r0 = r5.longValue()
            r3.h(r4, r0, r6)
            return
        Lbe:
            boolean r0 = r5 instanceof java.lang.Boolean
            if (r0 == 0) goto Lcc
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            r3.g(r4, r5, r6)
            return
        Lcc:
            boolean r0 = r5 instanceof byte[]
            if (r0 == 0) goto Led
            byte[] r5 = (byte[]) r5
            if (r6 == 0) goto Ld8
            int r6 = r5.length
            if (r6 != 0) goto Ld8
        Ld7:
            return
        Ld8:
            int r4 = k(r4)
            int r4 = r4 << 3
            r4 = r4 | 2
            r3.l(r4)
            int r4 = r5.length
            r3.l(r4)
            java.io.OutputStream r3 = r3.f11743a
            r3.write(r5)
            return
        Led:
            java.lang.Class r0 = r5.getClass()
            java.util.HashMap r2 = r3.f11744b
            java.lang.Object r0 = r2.get(r0)
            Ig.d r0 = (Ig.d) r0
            if (r0 == 0) goto Lff
            r3.j(r0, r4, r5, r6)
            return
        Lff:
            java.lang.Class r0 = r5.getClass()
            java.util.HashMap r2 = r3.f11745c
            java.lang.Object r0 = r2.get(r0)
            Ig.f r0 = (Ig.f) r0
            if (r0 == 0) goto L119
            Lg.i r3 = r3.f11747e
            r3.f11756a = r1
            r3.f11758c = r4
            r3.f11757b = r6
            r0.encode(r5, r3)
            return
        L119:
            boolean r0 = r5 instanceof Lg.c
            r1 = 1
            if (r0 == 0) goto L128
            Lg.c r5 = (Lg.c) r5
            int r5 = r5.getNumber()
            r3.g(r4, r5, r1)
            return
        L128:
            boolean r0 = r5 instanceof java.lang.Enum
            if (r0 == 0) goto L136
            java.lang.Enum r5 = (java.lang.Enum) r5
            int r5 = r5.ordinal()
            r3.g(r4, r5, r1)
            return
        L136:
            Lg.g r0 = r3.f11746d
            r3.j(r0, r4, r5, r6)
            return
    }

    public final void j(Ig.d r6, Ig.c r7, java.lang.Object r8, boolean r9) throws java.io.IOException {
            r5 = this;
            Lg.b r0 = new Lg.b
            r0.<init>()
            r1 = 0
            r0.f11738a = r1
            java.io.OutputStream r3 = r5.f11743a     // Catch: java.lang.Throwable -> L30
            r5.f11743a = r0     // Catch: java.lang.Throwable -> L30
            r6.encode(r8, r5)     // Catch: java.lang.Throwable -> L32
            r5.f11743a = r3     // Catch: java.lang.Throwable -> L30
            long r3 = r0.f11738a     // Catch: java.lang.Throwable -> L30
            r0.close()
            if (r9 == 0) goto L1e
            int r9 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r9 != 0) goto L1e
            return
        L1e:
            int r7 = k(r7)
            int r7 = r7 << 3
            r7 = r7 | 2
            r5.l(r7)
            r5.m(r3)
            r6.encode(r8, r5)
            return
        L30:
            r5 = move-exception
            goto L36
        L32:
            r6 = move-exception
            r5.f11743a = r3     // Catch: java.lang.Throwable -> L30
            throw r6     // Catch: java.lang.Throwable -> L30
        L36:
            r0.close()     // Catch: java.lang.Throwable -> L3a
            goto L3e
        L3a:
            r6 = move-exception
            r5.addSuppressed(r6)
        L3e:
            throw r5
    }

    public final void l(int r5) throws java.io.IOException {
            r4 = this;
        L0:
            r0 = r5 & (-128(0xffffffffffffff80, float:NaN))
            long r0 = (long) r0
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L15
            java.io.OutputStream r0 = r4.f11743a
            r1 = r5 & 127(0x7f, float:1.78E-43)
            r1 = r1 | 128(0x80, float:1.8E-43)
            r0.write(r1)
            int r5 = r5 >>> 7
            goto L0
        L15:
            java.io.OutputStream r4 = r4.f11743a
            r5 = r5 & 127(0x7f, float:1.78E-43)
            r4.write(r5)
            return
    }

    public final void m(long r5) throws java.io.IOException {
            r4 = this;
        L0:
            r0 = -128(0xffffffffffffff80, double:NaN)
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            java.io.OutputStream r0 = r4.f11743a
            int r1 = (int) r5
            r1 = r1 & 127(0x7f, float:1.78E-43)
            r1 = r1 | 128(0x80, float:1.8E-43)
            r0.write(r1)
            r0 = 7
            long r5 = r5 >>> r0
            goto L0
        L16:
            java.io.OutputStream r4 = r4.f11743a
            int r5 = (int) r5
            r5 = r5 & 127(0x7f, float:1.78E-43)
            r4.write(r5)
            return
    }
}
