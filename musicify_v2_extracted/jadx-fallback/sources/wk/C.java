package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C implements wk.InterfaceC6718h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.I f82376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.C6716f f82377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f82378c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.io.InputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ wk.C f82379a;

        public a(wk.C r1) {
                r0 = this;
                r0.f82379a = r1
                r0.<init>()
                return
        }

        @Override // java.io.InputStream
        public final int available() {
                r4 = this;
                wk.C r4 = r4.f82379a
                boolean r0 = r4.f82378c
                if (r0 != 0) goto L14
                wk.f r4 = r4.f82377b
                long r0 = r4.f82414b
                r4 = 2147483647(0x7fffffff, float:NaN)
                long r2 = (long) r4
                long r0 = java.lang.Math.min(r0, r2)
                int r4 = (int) r0
                return r4
            L14:
                java.io.IOException r4 = new java.io.IOException
                java.lang.String r0 = "closed"
                r4.<init>(r0)
                throw r4
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
                r0 = this;
                wk.C r0 = r0.f82379a
                r0.close()
                return
        }

        @Override // java.io.InputStream
        public final int read() {
                r5 = this;
                wk.C r5 = r5.f82379a
                boolean r0 = r5.f82378c
                if (r0 != 0) goto L27
                wk.f r0 = r5.f82377b
                long r1 = r0.f82414b
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L20
                wk.I r5 = r5.f82376a
                r1 = 8192(0x2000, double:4.0474E-320)
                long r1 = r5.m0(r0, r1)
                r3 = -1
                int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r5 != 0) goto L20
                r5 = -1
                return r5
            L20:
                byte r5 = r0.m()
                r5 = r5 & 255(0xff, float:3.57E-43)
                return r5
            L27:
                java.io.IOException r5 = new java.io.IOException
                java.lang.String r0 = "closed"
                r5.<init>(r0)
                throw r5
        }

        @Override // java.io.InputStream
        public final int read(byte[] r8, int r9, int r10) {
                r7 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r8, r0)
                wk.C r7 = r7.f82379a
                boolean r0 = r7.f82378c
                if (r0 != 0) goto L31
                int r0 = r8.length
                long r1 = (long) r0
                long r3 = (long) r9
                long r5 = (long) r10
                E0.x.l(r1, r3, r5)
                wk.f r0 = r7.f82377b
                long r1 = r0.f82414b
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L2c
                wk.I r7 = r7.f82376a
                r1 = 8192(0x2000, double:4.0474E-320)
                long r1 = r7.m0(r0, r1)
                r3 = -1
                int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r7 != 0) goto L2c
                r7 = -1
                return r7
            L2c:
                int r7 = r0.l(r8, r9, r10)
                return r7
            L31:
                java.io.IOException r7 = new java.io.IOException
                java.lang.String r8 = "closed"
                r7.<init>(r8)
                throw r7
        }

        public final java.lang.String toString() {
                r1 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                wk.C r1 = r1.f82379a
                r0.append(r1)
                java.lang.String r1 = ".inputStream()"
                r0.append(r1)
                java.lang.String r1 = r0.toString()
                return r1
        }
    }

    public C(wk.I r2) {
            r1 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f82376a = r2
            wk.f r2 = new wk.f
            r2.<init>()
            r1.f82377b = r2
            return
    }

    @Override // wk.InterfaceC6718h
    public final java.io.InputStream K0() {
            r1 = this;
            wk.C$a r0 = new wk.C$a
            r0.<init>(r1)
            return r0
    }

    @Override // wk.InterfaceC6718h
    public final long T(wk.InterfaceC6717g r11) {
            r10 = this;
            r0 = 0
            r2 = r0
        L3:
            wk.I r4 = r10.f82376a
            wk.f r5 = r10.f82377b
            r6 = 8192(0x2000, double:4.0474E-320)
            long r6 = r4.m0(r5, r6)
            r8 = -1
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 == 0) goto L20
            long r6 = r5.b()
            int r4 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r4 <= 0) goto L3
            long r2 = r2 + r6
            r11.a0(r5, r6)
            goto L3
        L20:
            long r6 = r5.f82414b
            int r10 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r10 <= 0) goto L2a
            long r2 = r2 + r6
            r11.a0(r5, r6)
        L2a:
            return r2
    }

    public final boolean a() {
            r4 = this;
            boolean r0 = r4.f82378c
            if (r0 != 0) goto L1e
            wk.f r0 = r4.f82377b
            boolean r1 = r0.h()
            if (r1 == 0) goto L1c
            wk.I r4 = r4.f82376a
            r1 = 8192(0x2000, double:4.0474E-320)
            long r0 = r4.m0(r0, r1)
            r2 = -1
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L1c
            r4 = 1
            return r4
        L1c:
            r4 = 0
            return r4
        L1e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "closed"
            r4.<init>(r0)
            throw r4
    }

    public final long b(long r19, long r21, byte r23) {
            r18 = this;
            r0 = r18
            r1 = r21
            r3 = r23
            boolean r4 = r0.f82378c
            if (r4 != 0) goto L134
            r4 = 0
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 > 0) goto L124
        L10:
            int r6 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r6 >= 0) goto L121
            wk.f r6 = r0.f82377b
            r6.getClass()
            r9 = 0
            int r11 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r11 > 0) goto Lfd
            int r11 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r11 > 0) goto Lfd
            long r11 = r6.f82414b
            int r13 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r13 <= 0) goto L2b
            r13 = r11
            goto L2c
        L2b:
            r13 = r1
        L2c:
            int r15 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r15 != 0) goto L34
        L30:
            r19 = -1
            goto Ldb
        L34:
            wk.D r6 = r6.f82413a
            if (r6 != 0) goto L39
            goto L30
        L39:
            long r15 = r11 - r4
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 >= 0) goto L8d
        L3f:
            int r9 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r9 <= 0) goto L50
            wk.D r6 = r6.f82386g
            kotlin.jvm.internal.l.d(r6)
            int r9 = r6.f82382c
            int r10 = r6.f82381b
            int r9 = r9 - r10
            long r9 = (long) r9
            long r11 = r11 - r9
            goto L3f
        L50:
            r9 = r4
        L51:
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L30
            int r15 = r6.f82382c
            r19 = -1
            long r7 = (long) r15
            int r15 = r6.f82381b
            r16 = r9
            long r9 = (long) r15
            long r9 = r9 + r13
            long r9 = r9 - r11
            long r7 = java.lang.Math.min(r7, r9)
            int r7 = (int) r7
            int r8 = r6.f82381b
            long r8 = (long) r8
            long r8 = r8 + r16
            long r8 = r8 - r11
            int r8 = (int) r8
        L6d:
            if (r8 >= r7) goto L7e
            byte[] r9 = r6.f82380a
            r9 = r9[r8]
            if (r9 != r3) goto L7b
            int r6 = r6.f82381b
            int r8 = r8 - r6
            long r6 = (long) r8
            long r6 = r6 + r11
            goto Ldd
        L7b:
            int r8 = r8 + 1
            goto L6d
        L7e:
            int r7 = r6.f82382c
            int r8 = r6.f82381b
            int r7 = r7 - r8
            long r7 = (long) r7
            long r9 = r11 + r7
            wk.D r6 = r6.f82385f
            kotlin.jvm.internal.l.d(r6)
            r11 = r9
            goto L51
        L8d:
            r19 = -1
        L8f:
            int r7 = r6.f82382c
            int r8 = r6.f82381b
            int r7 = r7 - r8
            long r7 = (long) r7
            long r7 = r7 + r9
            int r11 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r11 > 0) goto La1
            wk.D r6 = r6.f82385f
            kotlin.jvm.internal.l.d(r6)
            r9 = r7
            goto L8f
        La1:
            r7 = r4
        La2:
            int r11 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r11 >= 0) goto Ldb
            int r11 = r6.f82382c
            long r11 = (long) r11
            int r15 = r6.f82381b
            r16 = r7
            long r7 = (long) r15
            long r7 = r7 + r13
            long r7 = r7 - r9
            long r7 = java.lang.Math.min(r11, r7)
            int r7 = (int) r7
            int r8 = r6.f82381b
            long r11 = (long) r8
            long r11 = r11 + r16
            long r11 = r11 - r9
            int r8 = (int) r11
        Lbc:
            if (r8 >= r7) goto Lcd
            byte[] r11 = r6.f82380a
            r11 = r11[r8]
            if (r11 != r3) goto Lca
            int r6 = r6.f82381b
            int r8 = r8 - r6
            long r6 = (long) r8
            long r6 = r6 + r9
            goto Ldd
        Lca:
            int r8 = r8 + 1
            goto Lbc
        Lcd:
            int r7 = r6.f82382c
            int r8 = r6.f82381b
            int r7 = r7 - r8
            long r7 = (long) r7
            long r7 = r7 + r9
            wk.D r6 = r6.f82385f
            kotlin.jvm.internal.l.d(r6)
            r9 = r7
            goto La2
        Ldb:
            r6 = -1
        Ldd:
            int r8 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r8 == 0) goto Le2
            return r6
        Le2:
            wk.f r6 = r0.f82377b
            long r7 = r6.f82414b
            int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r9 >= 0) goto L123
            wk.I r9 = r0.f82376a
            r10 = 8192(0x2000, double:4.0474E-320)
            long r9 = r9.m0(r6, r10)
            int r6 = (r9 > r19 ? 1 : (r9 == r19 ? 0 : -1))
            if (r6 != 0) goto Lf7
            goto L123
        Lf7:
            long r4 = java.lang.Math.max(r4, r7)
            goto L10
        Lfd:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "size="
            r0.<init>(r3)
            long r6 = r6.f82414b
            r0.append(r6)
            java.lang.String r3 = " fromIndex="
            java.lang.String r6 = " toIndex="
            J3.B.c(r0, r3, r4, r6)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L121:
            r19 = -1
        L123:
            return r19
        L124:
            java.lang.String r0 = "fromIndex=0 toIndex="
            java.lang.String r0 = C3.J.b(r1, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L134:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "closed"
            r0.<init>(r1)
            throw r0
    }

    public final byte c() {
            r2 = this;
            r0 = 1
            r2.p(r0)
            wk.f r2 = r2.f82377b
            byte r2 = r2.m()
            return r2
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
            r1 = this;
            boolean r0 = r1.f82378c
            if (r0 != 0) goto L11
            r0 = 1
            r1.f82378c = r0
            wk.I r0 = r1.f82376a
            r0.close()
            wk.f r1 = r1.f82377b
            r1.a()
        L11:
            return
    }

    @Override // wk.InterfaceC6718h
    public final wk.C6716f g() {
            r0 = this;
            wk.f r0 = r0.f82377b
            return r0
    }

    public final wk.C6719i h(long r1) {
            r0 = this;
            r0.p(r1)
            wk.f r0 = r0.f82377b
            wk.i r0 = r0.o(r1)
            return r0
    }

    @Override // wk.InterfaceC6718h
    public final byte[] h0() {
            r3 = this;
            wk.f r0 = r3.f82377b
            wk.I r3 = r3.f82376a
            r0.f0(r3)
            long r1 = r0.f82414b
            byte[] r3 = r0.n(r1)
            return r3
    }

    public final int i() {
            r2 = this;
            r0 = 4
            r2.p(r0)
            wk.f r2 = r2.f82377b
            int r2 = r2.t()
            return r2
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
            r0 = this;
            boolean r0 = r0.f82378c
            r0 = r0 ^ 1
            return r0
    }

    public final int j() {
            r2 = this;
            r0 = 4
            r2.p(r0)
            wk.f r2 = r2.f82377b
            int r2 = r2.t()
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r2
            int r0 = r0 >>> 24
            r1 = 16711680(0xff0000, float:2.3418052E-38)
            r1 = r1 & r2
            int r1 = r1 >>> 8
            r0 = r0 | r1
            r1 = 65280(0xff00, float:9.1477E-41)
            r1 = r1 & r2
            int r1 = r1 << 8
            r0 = r0 | r1
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            r2 = r2 | r0
            return r2
    }

    public final long k() {
            r19 = this;
            r0 = r19
            r1 = 8
            r0.p(r1)
            wk.f r0 = r0.f82377b
            long r1 = r0.f82414b
            r3 = 8
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto Lde
            wk.D r1 = r0.f82413a
            kotlin.jvm.internal.l.d(r1)
            int r2 = r1.f82381b
            int r5 = r1.f82382c
            int r6 = r5 - r2
            long r6 = (long) r6
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            r9 = 40
            r10 = 56
            r11 = 255(0xff, double:1.26E-321)
            r13 = 32
            if (r6 >= 0) goto L44
            int r1 = r0.t()
            long r1 = (long) r1
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r3
            long r1 = r1 << r13
            int r0 = r0.t()
            long r5 = (long) r0
            long r3 = r3 & r5
            long r0 = r1 | r3
            r8 = r9
            r15 = r10
            r19 = 8
            r18 = 24
            goto La9
        L44:
            int r6 = r2 + 1
            byte[] r14 = r1.f82380a
            r15 = r14[r2]
            r16 = r3
            long r3 = (long) r15
            long r3 = r3 & r11
            long r3 = r3 << r10
            int r15 = r2 + 2
            r6 = r14[r6]
            r19 = 8
            r18 = 24
            long r7 = (long) r6
            long r6 = r7 & r11
            r8 = 48
            long r6 = r6 << r8
            long r3 = r3 | r6
            int r6 = r2 + 3
            r7 = r14[r15]
            long r7 = (long) r7
            long r7 = r7 & r11
            long r7 = r7 << r9
            long r3 = r3 | r7
            int r7 = r2 + 4
            r6 = r14[r6]
            r8 = r9
            r15 = r10
            long r9 = (long) r6
            long r9 = r9 & r11
            long r9 = r9 << r13
            long r3 = r3 | r9
            int r6 = r2 + 5
            r7 = r14[r7]
            long r9 = (long) r7
            long r9 = r9 & r11
            long r9 = r9 << r18
            long r3 = r3 | r9
            int r7 = r2 + 6
            r6 = r14[r6]
            long r9 = (long) r6
            long r9 = r9 & r11
            r6 = 16
            long r9 = r9 << r6
            long r3 = r3 | r9
            int r6 = r2 + 7
            r7 = r14[r7]
            long r9 = (long) r7
            long r9 = r9 & r11
            long r9 = r9 << r19
            long r3 = r3 | r9
            int r2 = r2 + 8
            r6 = r14[r6]
            long r6 = (long) r6
            long r6 = r6 & r11
            long r3 = r3 | r6
            long r6 = r0.f82414b
            long r6 = r6 - r16
            r0.f82414b = r6
            if (r2 != r5) goto La6
            wk.D r2 = r1.a()
            r0.f82413a = r2
            wk.E.a(r1)
        La4:
            r0 = r3
            goto La9
        La6:
            r1.f82381b = r2
            goto La4
        La9:
            r2 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r2 = r2 & r0
            long r2 = r2 >>> r15
            r4 = 71776119061217280(0xff000000000000, double:7.06327445644526E-304)
            long r4 = r4 & r0
            long r4 = r4 >>> r8
            long r2 = r2 | r4
            r4 = 280375465082880(0xff0000000000, double:1.38523885234213E-309)
            long r4 = r4 & r0
            long r4 = r4 >>> r18
            long r2 = r2 | r4
            r4 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r4 = r4 & r0
            long r4 = r4 >>> r19
            long r2 = r2 | r4
            r4 = 4278190080(0xff000000, double:2.113706745E-314)
            long r4 = r4 & r0
            long r4 = r4 << r19
            long r2 = r2 | r4
            r4 = 16711680(0xff0000, double:8.256667E-317)
            long r4 = r4 & r0
            long r4 = r4 << r18
            long r2 = r2 | r4
            r4 = 65280(0xff00, double:3.22526E-319)
            long r4 = r4 & r0
            long r4 = r4 << r8
            long r2 = r2 | r4
            long r0 = r0 & r11
            long r0 = r0 << r15
            long r0 = r0 | r2
            return r0
        Lde:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
    }

    public final short l() {
            r2 = this;
            r0 = 2
            r2.p(r0)
            wk.f r2 = r2.f82377b
            short r2 = r2.v()
            return r2
    }

    public final short m() {
            r2 = this;
            r0 = 2
            r2.p(r0)
            wk.f r2 = r2.f82377b
            short r2 = r2.w()
            return r2
    }

    @Override // wk.I
    public final long m0(wk.C6716f r6, long r7) {
            r5 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            int r2 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r2 < 0) goto L39
            boolean r2 = r5.f82378c
            if (r2 != 0) goto L31
            wk.f r2 = r5.f82377b
            long r3 = r2.f82414b
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L26
            wk.I r5 = r5.f82376a
            r0 = 8192(0x2000, double:4.0474E-320)
            long r0 = r5.m0(r2, r0)
            r3 = -1
            int r5 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r5 != 0) goto L26
            return r3
        L26:
            long r0 = r2.f82414b
            long r7 = java.lang.Math.min(r7, r0)
            long r5 = r2.m0(r6, r7)
            return r5
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "closed"
            r5.<init>(r6)
            throw r5
        L39:
            java.lang.String r5 = "byteCount < 0: "
            java.lang.String r5 = C3.J.b(r7, r5)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }

    public final java.lang.String n(long r2) {
            r1 = this;
            r1.p(r2)
            wk.f r1 = r1.f82377b
            r1.getClass()
            java.nio.charset.Charset r0 = Gj.C1150b.f5517b
            java.lang.String r1 = r1.x(r2, r0)
            return r1
    }

    public final java.lang.String o(long r19) {
            r18 = this;
            r6 = r19
            r0 = 0
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L9c
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            r10 = 1
            if (r0 != 0) goto L15
            r3 = r8
            goto L18
        L15:
            long r0 = r6 + r10
            r3 = r0
        L18:
            r5 = 10
            r1 = 0
            r0 = r18
            long r1 = r0.b(r1, r3, r5)
            r12 = -1
            int r5 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            wk.f r12 = r0.f82377b
            if (r5 == 0) goto L2f
            java.lang.String r0 = xk.a.a(r12, r1)
            return r0
        L2f:
            int r1 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r1 >= 0) goto L58
            boolean r1 = r0.s(r3)
            if (r1 == 0) goto L58
            long r1 = r3 - r10
            byte r1 = r12.i(r1)
            r2 = 13
            if (r1 != r2) goto L58
            long r1 = r3 + r10
            boolean r0 = r0.s(r1)
            if (r0 == 0) goto L58
            byte r0 = r12.i(r3)
            r1 = 10
            if (r0 != r1) goto L58
            java.lang.String r0 = xk.a.a(r12, r3)
            return r0
        L58:
            wk.f r13 = new wk.f
            r13.<init>()
            long r0 = r12.f82414b
            r2 = 32
            long r2 = (long) r2
            long r16 = java.lang.Math.min(r2, r0)
            r14 = 0
            r12.c(r13, r14, r16)
            java.io.EOFException r0 = new java.io.EOFException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "\\n not found: limit="
            r1.<init>(r2)
            long r2 = r12.f82414b
            long r2 = java.lang.Math.min(r2, r6)
            r1.append(r2)
            java.lang.String r2 = " content="
            r1.append(r2)
            long r2 = r13.f82414b
            wk.i r2 = r13.o(r2)
            java.lang.String r2 = r2.o()
            r1.append(r2)
            r2 = 8230(0x2026, float:1.1533E-41)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L9c:
            java.lang.String r0 = "limit < 0: "
            java.lang.String r0 = C3.J.b(r6, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final void p(long r1) {
            r0 = this;
            boolean r0 = r0.s(r1)
            if (r0 == 0) goto L7
            return
        L7:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
    }

    @Override // wk.I
    public final wk.J q() {
            r0 = this;
            wk.I r0 = r0.f82376a
            wk.J r0 = r0.q()
            return r0
    }

    public final void r(long r6) {
            r5 = this;
            boolean r0 = r5.f82378c
            if (r0 != 0) goto L33
        L4:
            r0 = 0
            int r2 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r2 <= 0) goto L32
            wk.f r2 = r5.f82377b
            long r3 = r2.f82414b
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 != 0) goto L27
            wk.I r0 = r5.f82376a
            r3 = 8192(0x2000, double:4.0474E-320)
            long r0 = r0.m0(r2, r3)
            r3 = -1
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 == 0) goto L21
            goto L27
        L21:
            java.io.EOFException r5 = new java.io.EOFException
            r5.<init>()
            throw r5
        L27:
            long r0 = r2.f82414b
            long r0 = java.lang.Math.min(r6, r0)
            r2.C(r0)
            long r6 = r6 - r0
            goto L4
        L32:
            return
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "closed"
            r5.<init>(r6)
            throw r5
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(java.nio.ByteBuffer r6) {
            r5 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.l.g(r6, r0)
            wk.f r0 = r5.f82377b
            long r1 = r0.f82414b
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L1f
            wk.I r5 = r5.f82376a
            r1 = 8192(0x2000, double:4.0474E-320)
            long r1 = r5.m0(r0, r1)
            r3 = -1
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 != 0) goto L1f
            r5 = -1
            return r5
        L1f:
            int r5 = r0.read(r6)
            return r5
    }

    @Override // wk.InterfaceC6718h
    public final boolean s(long r5) {
            r4 = this;
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L2c
            boolean r0 = r4.f82378c
            if (r0 != 0) goto L24
        La:
            wk.f r0 = r4.f82377b
            long r1 = r0.f82414b
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 >= 0) goto L22
            wk.I r1 = r4.f82376a
            r2 = 8192(0x2000, double:4.0474E-320)
            long r0 = r1.m0(r0, r2)
            r2 = -1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto La
            r4 = 0
            return r4
        L22:
            r4 = 1
            return r4
        L24:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "closed"
            r4.<init>(r5)
            throw r4
        L2c:
            java.lang.String r4 = "byteCount < 0: "
            java.lang.String r4 = C3.J.b(r5, r4)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "buffer("
            r0.<init>(r1)
            wk.I r2 = r2.f82376a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // wk.InterfaceC6718h
    public final java.lang.String w0(java.nio.charset.Charset r4) {
            r3 = this;
            wk.f r0 = r3.f82377b
            wk.I r3 = r3.f82376a
            r0.f0(r3)
            long r1 = r0.f82414b
            java.lang.String r3 = r0.x(r1, r4)
            return r3
    }

    @Override // wk.InterfaceC6718h
    public final int x0(wk.x r7) {
            r6 = this;
            java.lang.String r0 = "options"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r6.f82378c
            if (r0 != 0) goto L32
        L9:
            wk.f r0 = r6.f82377b
            r1 = 1
            int r1 = xk.a.b(r0, r7, r1)
            r2 = -2
            r3 = -1
            if (r1 == r2) goto L23
            if (r1 == r3) goto L31
            wk.i[] r6 = r7.f82451a
            r6 = r6[r1]
            int r6 = r6.n()
            long r6 = (long) r6
            r0.C(r6)
            return r1
        L23:
            wk.I r1 = r6.f82376a
            r4 = 8192(0x2000, double:4.0474E-320)
            long r0 = r1.m0(r0, r4)
            r4 = -1
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L9
        L31:
            return r3
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "closed"
            r6.<init>(r7)
            throw r6
    }
}
