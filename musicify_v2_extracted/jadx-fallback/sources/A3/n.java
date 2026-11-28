package A3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final A3.n.b<?> f224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f226k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f228n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f229o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f230p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f231q;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements A3.n.b<float[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float[] f232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f234c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f235d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f236e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f237f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f238g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ A3.n f239h;

        public a(A3.n r3) {
                r2 = this;
                r2.<init>()
                r2.f239h = r3
                int r0 = r3.f223h
                float[] r1 = new float[r0]
                r2.f232a = r1
                int r3 = r3.f217b
                int r1 = r0 * r3
                float[] r1 = new float[r1]
                r2.f233b = r1
                int r1 = r0 * r3
                float[] r1 = new float[r1]
                r2.f234c = r1
                int r0 = r0 * r3
                float[] r3 = new float[r0]
                r2.f235d = r3
                return
        }

        @Override // A3.n.b
        public final void a(int r4, java.nio.ByteBuffer r5) {
                r3 = this;
                java.nio.FloatBuffer r0 = r5.asFloatBuffer()
                float[] r1 = r3.f233b
                A3.n r3 = r3.f239h
                int r2 = r3.f225j
                int r3 = r3.f217b
                int r2 = r2 * r3
                int r3 = r4 / 4
                r0.get(r1, r2, r3)
                int r3 = r5.position()
                int r3 = r3 + r4
                r5.position(r3)
                return
        }

        @Override // A3.n.b
        public final void b(int r5, java.nio.ByteBuffer r6) {
                r4 = this;
                java.nio.FloatBuffer r0 = r6.asFloatBuffer()
                float[] r1 = r4.f234c
                A3.n r4 = r4.f239h
                int r2 = r4.f217b
                int r2 = r2 * r5
                r3 = 0
                r0.put(r1, r3, r2)
                int r0 = r6.position()
                int r5 = r5 * 4
                int r4 = r4.f217b
                int r5 = r5 * r4
                int r5 = r5 + r0
                r6.position(r5)
                return
        }

        @Override // A3.n.b
        public final void c(int r5, int r6) {
                r4 = this;
                r0 = 0
            L1:
                A3.n r1 = r4.f239h
                int r1 = r1.f217b
                int r1 = r1 * r6
                if (r0 >= r1) goto L12
                float[] r1 = r4.f233b
                int r2 = r5 + r0
                r3 = 0
                r1[r2] = r3
                int r0 = r0 + 1
                goto L1
            L12:
                return
        }

        @Override // A3.n.b
        public final void d(int r9, int r10) {
                r8 = this;
                A3.n r0 = r8.f239h
                int r1 = r0.f223h
                int r1 = r1 / r10
                int r0 = r0.f217b
                int r10 = r10 * r0
                int r9 = r9 * r0
                r0 = 0
                r2 = r0
            Lb:
                if (r2 >= r1) goto L29
                r3 = 0
                r5 = r0
            L10:
                if (r5 >= r10) goto L1f
                float[] r6 = r8.f233b
                int r7 = r2 * r10
                int r7 = r7 + r9
                int r7 = r7 + r5
                r6 = r6[r7]
                double r6 = (double) r6
                double r3 = r3 + r6
                int r5 = r5 + 1
                goto L10
            L1f:
                double r5 = (double) r10
                double r3 = r3 / r5
                float[] r5 = r8.f232a
                float r3 = (float) r3
                r5[r2] = r3
                int r2 = r2 + 1
                goto Lb
            L29:
                return
        }

        @Override // A3.n.b
        public final int e(int r2, int r3, int r4) {
                r1 = this;
                float[] r0 = r1.f233b
                int r1 = r1.s(r2, r3, r4, r0)
                return r1
        }

        @Override // A3.n.b
        public final void f(int r3) {
                r2 = this;
                float[] r0 = r2.f234c
                A3.n r1 = r2.f239h
                int r1 = r1.f226k
                float[] r3 = r2.r(r0, r1, r3)
                r2.f234c = r3
                return
        }

        @Override // A3.n.b
        public final void flush() {
                r2 = this;
                r0 = 0
                r2.f238g = r0
                r2.f236e = r0
                r2.f237f = r0
                return
        }

        @Override // A3.n.b
        public final boolean g() {
                r10 = this;
                double r0 = r10.f236e
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = 0
                if (r2 == 0) goto L28
                A3.n r2 = r10.f239h
                int r2 = r2.f230p
                if (r2 != 0) goto L10
                goto L28
            L10:
                double r4 = r10.f237f
                r6 = 4613937818241073152(0x4008000000000000, double:3.0)
                double r8 = r0 * r6
                int r2 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r2 <= 0) goto L1b
                return r3
            L1b:
                r4 = 4611686018427387904(0x4000000000000000, double:2.0)
                double r0 = r0 * r4
                double r4 = r10.f238g
                double r4 = r4 * r6
                int r10 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r10 > 0) goto L26
                return r3
            L26:
                r10 = 1
                return r10
            L28:
                return r3
        }

        @Override // A3.n.b
        public final void h(int r11, int r12, int r13, int r14, int r15) {
                r10 = this;
                float[] r0 = r10.f234c
                float[] r10 = r10.f233b
                r1 = 0
                r2 = r1
            L6:
                if (r2 >= r12) goto L2c
                int r3 = r13 * r12
                int r3 = r3 + r2
                int r4 = r15 * r12
                int r4 = r4 + r2
                int r5 = r14 * r12
                int r5 = r5 + r2
                r6 = r1
            L12:
                if (r6 >= r11) goto L29
                r7 = r10[r5]
                int r8 = r11 - r6
                float r8 = (float) r8
                float r7 = r7 * r8
                r8 = r10[r4]
                float r9 = (float) r6
                float r8 = r8 * r9
                float r8 = r8 + r7
                float r7 = (float) r11
                float r8 = r8 / r7
                r0[r3] = r8
                int r3 = r3 + r12
                int r5 = r5 + r12
                int r4 = r4 + r12
                int r6 = r6 + 1
                goto L12
            L29:
                int r2 = r2 + 1
                goto L6
            L2c:
                return
        }

        @Override // A3.n.b
        public final void i(int r3) {
                r2 = this;
                float[] r0 = r2.f233b
                A3.n r1 = r2.f239h
                int r1 = r1.f225j
                float[] r3 = r2.r(r0, r1, r3)
                r2.f233b = r3
                return
        }

        @Override // A3.n.b
        public final int j(int r3, int r4) {
                r2 = this;
                float[] r0 = r2.f232a
                r1 = 0
                int r2 = r2.s(r1, r3, r4, r0)
                return r2
        }

        @Override // A3.n.b
        public final void k(int r13, long r14, long r16) {
                r12 = this;
                r0 = 0
            L1:
                A3.n r1 = r12.f239h
                int r2 = r1.f217b
                if (r0 >= r2) goto L36
                float[] r3 = r12.f234c
                int r4 = r1.f226k
                int r4 = r4 * r2
                int r4 = r4 + r0
                float[] r5 = r12.f235d
                int r6 = r13 * r2
                int r6 = r6 + r0
                r7 = r5[r6]
                int r6 = r6 + r2
                r2 = r5[r6]
                int r5 = r1.f228n
                long r5 = (long) r5
                long r5 = r5 * r14
                int r1 = r1.f227m
                long r8 = (long) r1
                long r8 = r8 * r16
                int r1 = r1 + 1
                long r10 = (long) r1
                long r10 = r10 * r16
                long r5 = r10 - r5
                long r10 = r10 - r8
                float r1 = (float) r5
                float r1 = r1 * r7
                long r5 = r10 - r5
                float r5 = (float) r5
                float r5 = r5 * r2
                float r5 = r5 + r1
                float r1 = (float) r10
                float r5 = r5 / r1
                r3[r4] = r5
                int r0 = r0 + 1
                goto L1
            L36:
                return
        }

        @Override // A3.n.b
        public final void l() {
                r2 = this;
                double r0 = r2.f236e
                r2.f238g = r0
                return
        }

        @Override // A3.n.b
        public final float[] m() {
                r0 = this;
                float[] r0 = r0.f233b
                return r0
        }

        @Override // A3.n.b
        public final float[] n() {
                r0 = this;
                float[] r0 = r0.f234c
                return r0
        }

        @Override // A3.n.b
        public final float[] o() {
                r0 = this;
                float[] r0 = r0.f235d
                return r0
        }

        @Override // A3.n.b
        public final void p(int r3) {
                r2 = this;
                float[] r0 = r2.f235d
                A3.n r1 = r2.f239h
                int r1 = r1.l
                float[] r3 = r2.r(r0, r1, r3)
                r2.f235d = r3
                return
        }

        @Override // A3.n.b
        public final int q() {
                r0 = this;
                r0 = 4
                return r0
        }

        public final float[] r(float[] r2, int r3, int r4) {
                r1 = this;
                int r0 = r2.length
                A3.n r1 = r1.f239h
                int r1 = r1.f217b
                int r0 = r0 / r1
                int r3 = r3 + r4
                if (r3 > r0) goto La
                return r2
            La:
                int r0 = r0 * 3
                int r0 = r0 / 2
                int r0 = r0 + r4
                int r0 = r0 * r1
                float[] r1 = java.util.Arrays.copyOf(r2, r0)
                return r1
        }

        public final int s(int r21, int r22, int r23, float[] r24) {
                r20 = this;
                r0 = r20
                A3.n r1 = r0.f239h
                int r1 = r1.f217b
                int r1 = r1 * r21
                r3 = 255(0xff, float:3.57E-43)
                r4 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                r8 = r4
                r10 = 0
                r11 = 0
                r5 = r23
                r4 = r3
                r3 = r22
            L15:
                if (r3 > r5) goto L4a
                r13 = 0
                r14 = 0
            L1a:
                if (r13 >= r3) goto L31
                int r16 = r1 + r13
                r16 = r24[r16]
                int r17 = r1 + r3
                int r17 = r17 + r13
                r17 = r24[r17]
                float r16 = r16 - r17
                float r2 = java.lang.Math.abs(r16)
                double r6 = (double) r2
                double r14 = r14 + r6
                int r13 = r13 + 1
                goto L1a
            L31:
                double r6 = (double) r10
                double r6 = r6 * r14
                r13 = r1
                double r1 = (double) r3
                double r18 = r8 * r1
                int r6 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
                if (r6 >= 0) goto L3d
                r10 = r3
                r8 = r14
            L3d:
                double r6 = (double) r4
                double r6 = r6 * r14
                double r1 = r1 * r11
                int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r1 <= 0) goto L46
                r4 = r3
                r11 = r14
            L46:
                int r3 = r3 + 1
                r1 = r13
                goto L15
            L4a:
                double r1 = (double) r10
                double r8 = r8 / r1
                r0.f236e = r8
                double r1 = (double) r4
                double r11 = r11 / r1
                r0.f237f = r11
                return r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        void a(int r1, java.nio.ByteBuffer r2);

        void b(int r1, java.nio.ByteBuffer r2);

        void c(int r1, int r2);

        void d(int r1, int r2);

        int e(int r1, int r2, int r3);

        void f(int r1);

        void flush();

        boolean g();

        void h(int r1, int r2, int r3, int r4, int r5);

        void i(int r1);

        int j(int r1, int r2);

        void k(int r1, long r2, long r4);

        void l();

        T m();

        T n();

        T o();

        void p(int r1);

        int q();
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class c implements A3.n.b<short[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final short[] f240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public short[] f241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public short[] f242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public short[] f243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f245f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f246g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ A3.n f247h;

        public c(A3.n r3) {
                r2 = this;
                r2.<init>()
                r2.f247h = r3
                int r0 = r3.f223h
                short[] r1 = new short[r0]
                r2.f240a = r1
                int r3 = r3.f217b
                int r1 = r0 * r3
                short[] r1 = new short[r1]
                r2.f241b = r1
                int r1 = r0 * r3
                short[] r1 = new short[r1]
                r2.f242c = r1
                int r0 = r0 * r3
                short[] r3 = new short[r0]
                r2.f243d = r3
                return
        }

        @Override // A3.n.b
        public final void a(int r4, java.nio.ByteBuffer r5) {
                r3 = this;
                java.nio.ShortBuffer r0 = r5.asShortBuffer()
                short[] r1 = r3.f241b
                A3.n r3 = r3.f247h
                int r2 = r3.f225j
                int r3 = r3.f217b
                int r2 = r2 * r3
                int r3 = r4 / 2
                r0.get(r1, r2, r3)
                int r3 = r5.position()
                int r3 = r3 + r4
                r5.position(r3)
                return
        }

        @Override // A3.n.b
        public final void b(int r5, java.nio.ByteBuffer r6) {
                r4 = this;
                java.nio.ShortBuffer r0 = r6.asShortBuffer()
                short[] r1 = r4.f242c
                A3.n r4 = r4.f247h
                int r2 = r4.f217b
                int r2 = r2 * r5
                r3 = 0
                r0.put(r1, r3, r2)
                int r0 = r6.position()
                int r5 = r5 * 2
                int r4 = r4.f217b
                int r5 = r5 * r4
                int r5 = r5 + r0
                r6.position(r5)
                return
        }

        @Override // A3.n.b
        public final void c(int r5, int r6) {
                r4 = this;
                r0 = 0
                r1 = r0
            L2:
                A3.n r2 = r4.f247h
                int r2 = r2.f217b
                int r2 = r2 * r6
                if (r1 >= r2) goto L12
                short[] r2 = r4.f241b
                int r3 = r5 + r1
                r2[r3] = r0
                int r1 = r1 + 1
                goto L2
            L12:
                return
        }

        @Override // A3.n.b
        public final void d(int r8, int r9) {
                r7 = this;
                short[] r0 = r7.f241b
                A3.n r1 = r7.f247h
                int r2 = r1.f223h
                int r2 = r2 / r9
                int r1 = r1.f217b
                int r9 = r9 * r1
                int r8 = r8 * r1
                r1 = 0
                r3 = r1
            Ld:
                if (r3 >= r2) goto L26
                r4 = r1
                r5 = r4
            L11:
                if (r4 >= r9) goto L1d
                int r6 = r3 * r9
                int r6 = r6 + r8
                int r6 = r6 + r4
                short r6 = r0[r6]
                int r5 = r5 + r6
                int r4 = r4 + 1
                goto L11
            L1d:
                int r5 = r5 / r9
                short[] r4 = r7.f240a
                short r5 = (short) r5
                r4[r3] = r5
                int r3 = r3 + 1
                goto Ld
            L26:
                return
        }

        @Override // A3.n.b
        public final int e(int r2, int r3, int r4) {
                r1 = this;
                short[] r0 = r1.f241b
                int r1 = r1.s(r0, r2, r3, r4)
                return r1
        }

        @Override // A3.n.b
        public final void f(int r3) {
                r2 = this;
                short[] r0 = r2.f242c
                A3.n r1 = r2.f247h
                int r1 = r1.f226k
                short[] r3 = r2.r(r0, r1, r3)
                r2.f242c = r3
                return
        }

        @Override // A3.n.b
        public final void flush() {
                r1 = this;
                r0 = 0
                r1.f246g = r0
                r1.f244e = r0
                r1.f245f = r0
                return
        }

        @Override // A3.n.b
        public final boolean g() {
                r4 = this;
                int r0 = r4.f244e
                r1 = 0
                if (r0 == 0) goto L1e
                A3.n r2 = r4.f247h
                int r2 = r2.f230p
                if (r2 != 0) goto Lc
                goto L1e
            Lc:
                int r2 = r4.f245f
                int r3 = r0 * 3
                if (r2 <= r3) goto L13
                return r1
            L13:
                int r0 = r0 * 2
                int r4 = r4.f246g
                int r4 = r4 * 3
                if (r0 > r4) goto L1c
                return r1
            L1c:
                r4 = 1
                return r4
            L1e:
                return r1
        }

        @Override // A3.n.b
        public final void h(int r10, int r11, int r12, int r13, int r14) {
                r9 = this;
                short[] r0 = r9.f242c
                short[] r9 = r9.f241b
                r1 = 0
                r2 = r1
            L6:
                if (r2 >= r11) goto L2a
                int r3 = r12 * r11
                int r3 = r3 + r2
                int r4 = r14 * r11
                int r4 = r4 + r2
                int r5 = r13 * r11
                int r5 = r5 + r2
                r6 = r1
            L12:
                if (r6 >= r10) goto L27
                short r7 = r9[r5]
                int r8 = r10 - r6
                int r8 = r8 * r7
                short r7 = r9[r4]
                int r7 = r7 * r6
                int r7 = r7 + r8
                int r7 = r7 / r10
                short r7 = (short) r7
                r0[r3] = r7
                int r3 = r3 + r11
                int r5 = r5 + r11
                int r4 = r4 + r11
                int r6 = r6 + 1
                goto L12
            L27:
                int r2 = r2 + 1
                goto L6
            L2a:
                return
        }

        @Override // A3.n.b
        public final void i(int r3) {
                r2 = this;
                short[] r0 = r2.f241b
                A3.n r1 = r2.f247h
                int r1 = r1.f225j
                short[] r3 = r2.r(r0, r1, r3)
                r2.f241b = r3
                return
        }

        @Override // A3.n.b
        public final int j(int r3, int r4) {
                r2 = this;
                short[] r0 = r2.f240a
                r1 = 0
                int r2 = r2.s(r0, r1, r3, r4)
                return r2
        }

        @Override // A3.n.b
        public final void k(int r13, long r14, long r16) {
                r12 = this;
                r0 = 0
            L1:
                A3.n r1 = r12.f247h
                int r2 = r1.f217b
                if (r0 >= r2) goto L37
                short[] r3 = r12.f242c
                int r4 = r1.f226k
                int r4 = r4 * r2
                int r4 = r4 + r0
                short[] r5 = r12.f243d
                int r6 = r13 * r2
                int r6 = r6 + r0
                short r7 = r5[r6]
                int r6 = r6 + r2
                short r2 = r5[r6]
                int r5 = r1.f228n
                long r5 = (long) r5
                long r5 = r5 * r14
                int r1 = r1.f227m
                long r8 = (long) r1
                long r8 = r8 * r16
                int r1 = r1 + 1
                long r10 = (long) r1
                long r10 = r10 * r16
                long r5 = r10 - r5
                long r10 = r10 - r8
                long r7 = (long) r7
                long r7 = r7 * r5
                long r5 = r10 - r5
                long r1 = (long) r2
                long r5 = r5 * r1
                long r5 = r5 + r7
                long r5 = r5 / r10
                int r1 = (int) r5
                short r1 = (short) r1
                r3[r4] = r1
                int r0 = r0 + 1
                goto L1
            L37:
                return
        }

        @Override // A3.n.b
        public final void l() {
                r1 = this;
                int r0 = r1.f244e
                r1.f246g = r0
                return
        }

        @Override // A3.n.b
        public final short[] m() {
                r0 = this;
                short[] r0 = r0.f241b
                return r0
        }

        @Override // A3.n.b
        public final short[] n() {
                r0 = this;
                short[] r0 = r0.f242c
                return r0
        }

        @Override // A3.n.b
        public final short[] o() {
                r0 = this;
                short[] r0 = r0.f243d
                return r0
        }

        @Override // A3.n.b
        public final void p(int r3) {
                r2 = this;
                short[] r0 = r2.f243d
                A3.n r1 = r2.f247h
                int r1 = r1.l
                short[] r3 = r2.r(r0, r1, r3)
                r2.f243d = r3
                return
        }

        @Override // A3.n.b
        public final int q() {
                r0 = this;
                r0 = 2
                return r0
        }

        public final short[] r(short[] r2, int r3, int r4) {
                r1 = this;
                int r0 = r2.length
                A3.n r1 = r1.f247h
                int r1 = r1.f217b
                int r0 = r0 / r1
                int r3 = r3 + r4
                if (r3 > r0) goto La
                return r2
            La:
                int r0 = r0 * 3
                int r0 = r0 / 2
                int r0 = r0 + r4
                int r0 = r0 * r1
                short[] r1 = java.util.Arrays.copyOf(r2, r0)
                return r1
        }

        public final int s(short[] r10, int r11, int r12, int r13) {
                r9 = this;
                A3.n r0 = r9.f247h
                int r0 = r0.f217b
                int r11 = r11 * r0
                r0 = 0
                r1 = 255(0xff, float:3.57E-43)
                r2 = 1
                r3 = r0
                r4 = r3
            Lb:
                if (r12 > r13) goto L36
                r5 = r0
                r6 = r5
            Lf:
                if (r5 >= r12) goto L23
                int r7 = r11 + r5
                short r7 = r10[r7]
                int r8 = r11 + r12
                int r8 = r8 + r5
                short r8 = r10[r8]
                int r7 = r7 - r8
                int r7 = java.lang.Math.abs(r7)
                int r6 = r6 + r7
                int r5 = r5 + 1
                goto Lf
            L23:
                int r5 = r6 * r3
                int r7 = r2 * r12
                if (r5 >= r7) goto L2b
                r3 = r12
                r2 = r6
            L2b:
                int r5 = r6 * r1
                int r7 = r4 * r12
                if (r5 <= r7) goto L33
                r1 = r12
                r4 = r6
            L33:
                int r12 = r12 + 1
                goto Lb
            L36:
                int r2 = r2 / r3
                r9.f244e = r2
                int r4 = r4 / r1
                r9.f245f = r4
                return r3
        }
    }

    public n(int r1, int r2, float r3, float r4, int r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.f216a = r1
            r0.f217b = r2
            r0.f218c = r3
            r0.f219d = r4
            float r2 = (float) r1
            float r3 = (float) r5
            float r2 = r2 / r3
            r0.f220e = r2
            int r2 = r1 / 400
            r0.f221f = r2
            int r1 = r1 / 65
            r0.f222g = r1
            int r1 = r1 * 2
            r0.f223h = r1
            if (r6 == 0) goto L24
            A3.n$a r1 = new A3.n$a
            r1.<init>(r0)
            goto L29
        L24:
            A3.n$c r1 = new A3.n$c
            r1.<init>(r0)
        L29:
            r0.f224i = r1
            return
    }

    public final void a(int r5, int r6) {
            r4 = this;
            A3.n$b<?> r0 = r4.f224i
            r0.f(r6)
            java.lang.Object r1 = r0.m()
            int r2 = r4.f217b
            int r5 = r5 * r2
            java.lang.Object r0 = r0.n()
            int r3 = r4.f226k
            int r3 = r3 * r2
            int r2 = r2 * r6
            java.lang.System.arraycopy(r1, r5, r0, r3, r2)
            int r5 = r4.f226k
            int r5 = r5 + r6
            r4.f226k = r5
            return
    }

    public final void b() {
            r24 = this;
            r0 = r24
            int r1 = r0.f226k
            float r2 = r0.f218c
            float r3 = r0.f219d
            float r2 = r2 / r3
            double r4 = (double) r2
            float r2 = r0.f220e
            float r2 = r2 * r3
            r6 = 4607182463897174016(0x3ff0000a80000000, double:1.0000100135803223)
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            A3.n$b<?> r6 = r0.f224i
            int r12 = r0.f216a
            int r13 = r0.f217b
            r14 = 0
            r15 = 1
            if (r3 > 0) goto L35
            r7 = 4607182328605704192(0x3fefffeb00000000, double:0.9999899864196777)
            int r3 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r3 >= 0) goto L28
            goto L35
        L28:
            int r3 = r0.f225j
            r0.a(r14, r3)
            r0.f225j = r14
        L2f:
            r17 = r2
            r18 = r15
            goto L188
        L35:
            int r3 = r0.f225j
            int r7 = r0.f223h
            if (r3 >= r7) goto L3c
            goto L2f
        L3c:
            r10 = r14
        L3d:
            int r8 = r0.f229o
            if (r8 <= 0) goto L57
            int r8 = java.lang.Math.min(r7, r8)
            r0.a(r10, r8)
            int r9 = r0.f229o
            int r9 = r9 - r8
            r0.f229o = r9
            int r10 = r10 + r8
            r17 = r2
            r22 = r4
            r14 = r7
        L53:
            r18 = r15
            goto L170
        L57:
            r8 = 4000(0xfa0, float:5.605E-42)
            if (r12 <= r8) goto L5e
            int r8 = r12 / 4000
            goto L5f
        L5e:
            r8 = r15
        L5f:
            int r9 = r0.f222g
            int r11 = r0.f221f
            if (r13 != r15) goto L6e
            if (r8 != r15) goto L6e
            int r8 = r6.e(r10, r11, r9)
            r17 = r2
            goto L9b
        L6e:
            r6.d(r10, r8)
            int r14 = r11 / r8
            r17 = r2
            int r2 = r9 / r8
            int r2 = r6.j(r14, r2)
            if (r8 == r15) goto L9a
            int r2 = r2 * r8
            int r8 = r8 * 4
            int r14 = r2 - r8
            int r2 = r2 + r8
            if (r14 >= r11) goto L86
            goto L87
        L86:
            r11 = r14
        L87:
            if (r2 <= r9) goto L8a
            goto L8b
        L8a:
            r9 = r2
        L8b:
            if (r13 != r15) goto L92
            int r8 = r6.e(r10, r11, r9)
            goto L9b
        L92:
            r6.d(r10, r15)
            int r8 = r6.j(r11, r9)
            goto L9b
        L9a:
            r8 = r2
        L9b:
            boolean r2 = r6.g()
            if (r2 == 0) goto La4
            int r2 = r0.f230p
            goto La5
        La4:
            r2 = r8
        La5:
            r6.l()
            r0.f230p = r8
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r11 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            r18 = 4611686018427387904(0x4000000000000000, double:2.0)
            if (r11 <= 0) goto L107
            int r11 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r11 < 0) goto Ld1
            r20 = r8
            double r8 = (double) r2
            double r18 = r4 - r20
            double r8 = r8 / r18
            r22 = r4
            double r4 = r0.f231q
            double r8 = r8 + r4
            long r4 = java.lang.Math.round(r8)
            int r4 = (int) r4
            r5 = r7
            r18 = r8
            double r7 = (double) r4
            double r8 = r18 - r7
            r0.f231q = r8
            r7 = r4
            goto Lf0
        Ld1:
            r22 = r4
            r5 = r7
            r20 = r8
            double r7 = (double) r2
            double r18 = r18 - r22
            double r18 = r18 * r7
            double r7 = r22 - r20
            double r18 = r18 / r7
            double r7 = r0.f231q
            double r18 = r18 + r7
            long r7 = java.lang.Math.round(r18)
            int r4 = (int) r7
            r0.f229o = r4
            double r7 = (double) r4
            double r7 = r18 - r7
            r0.f231q = r7
            r7 = r2
        Lf0:
            r6.f(r7)
            int r9 = r0.f226k
            int r11 = r10 + r2
            int r8 = r0.f217b
            r6.h(r7, r8, r9, r10, r11)
            int r4 = r0.f226k
            int r4 = r4 + r7
            r0.f226k = r4
            int r2 = r2 + r7
            int r2 = r2 + r10
            r10 = r2
            r14 = r5
            goto L53
        L107:
            r22 = r4
            r5 = r7
            r20 = r8
            r7 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r4 = (r22 > r7 ? 1 : (r22 == r7 ? 0 : -1))
            if (r4 >= 0) goto L12b
            double r7 = (double) r2
            double r7 = r7 * r22
            double r18 = r20 - r22
            double r7 = r7 / r18
            r14 = r5
            double r4 = r0.f231q
            double r7 = r7 + r4
            long r4 = java.lang.Math.round(r7)
            int r4 = (int) r4
            r18 = r7
            double r7 = (double) r4
            double r7 = r18 - r7
            r0.f231q = r7
            r7 = r4
            goto L144
        L12b:
            r14 = r5
            double r4 = (double) r2
            double r7 = r22 * r18
            double r7 = r7 - r20
            double r7 = r7 * r4
            double r4 = r20 - r22
            double r7 = r7 / r4
            double r4 = r0.f231q
            double r7 = r7 + r4
            long r4 = java.lang.Math.round(r7)
            int r4 = (int) r4
            r0.f229o = r4
            double r4 = (double) r4
            double r7 = r7 - r4
            r0.f231q = r7
            r7 = r2
        L144:
            int r4 = r2 + r7
            r6.f(r4)
            java.lang.Object r5 = r6.m()
            int r8 = r10 * r13
            java.lang.Object r9 = r6.n()
            int r11 = r0.f226k
            int r11 = r11 * r13
            r18 = r15
            int r15 = r2 * r13
            java.lang.System.arraycopy(r5, r8, r9, r11, r15)
            int r5 = r0.f226k
            int r9 = r5 + r2
            int r2 = r2 + r10
            int r8 = r0.f217b
            r11 = r10
            r10 = r2
            r6.h(r7, r8, r9, r10, r11)
            r10 = r11
            int r2 = r0.f226k
            int r2 = r2 + r4
            r0.f226k = r2
            int r10 = r10 + r7
        L170:
            int r7 = r10 + r14
            if (r7 <= r3) goto L238
            int r2 = r0.f225j
            int r2 = r2 - r10
            java.lang.Object r3 = r6.m()
            int r10 = r10 * r13
            java.lang.Object r4 = r6.m()
            int r5 = r2 * r13
            r7 = 0
            java.lang.System.arraycopy(r3, r10, r4, r7, r5)
            r0.f225j = r2
        L188:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r17 > r2 ? 1 : (r17 == r2 ? 0 : -1))
            if (r2 == 0) goto L237
            int r2 = r0.f226k
            if (r2 != r1) goto L194
            goto L237
        L194:
            float r2 = (float) r12
            float r2 = r2 / r17
            long r2 = (long) r2
            long r4 = (long) r12
            r10 = r2
            r8 = r4
        L19b:
            r2 = 0
            int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r4 == 0) goto L1b6
            int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r4 == 0) goto L1b6
            r4 = 2
            long r14 = r10 % r4
            int r7 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r7 != 0) goto L1b6
            long r14 = r8 % r4
            int r2 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r2 != 0) goto L1b6
            long r10 = r10 / r4
            long r8 = r8 / r4
            goto L19b
        L1b6:
            int r2 = r0.f226k
            int r2 = r2 - r1
            r6.p(r2)
            java.lang.Object r3 = r6.n()
            int r4 = r1 * r13
            java.lang.Object r5 = r6.o()
            int r7 = r0.l
            int r7 = r7 * r13
            int r12 = r2 * r13
            java.lang.System.arraycopy(r3, r4, r5, r7, r12)
            r0.f226k = r1
            int r1 = r0.l
            int r1 = r1 + r2
            r0.l = r1
            r7 = 0
        L1d6:
            int r1 = r0.l
            int r1 = r1 + (-1)
            if (r7 >= r1) goto L21d
        L1dc:
            int r1 = r0.f227m
            int r1 = r1 + 1
            long r2 = (long) r1
            long r4 = r2 * r10
            int r12 = r0.f228n
            long r14 = (long) r12
            long r19 = r14 * r8
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 <= 0) goto L1ff
            r4 = r18
            r6.f(r4)
            r6.k(r7, r8, r10)
            int r1 = r0.f228n
            int r1 = r1 + r4
            r0.f228n = r1
            int r1 = r0.f226k
            int r1 = r1 + r4
            r0.f226k = r1
            goto L1dc
        L1ff:
            r4 = r18
            r0.f227m = r1
            int r1 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r1 != 0) goto L218
            r1 = 0
            r0.f227m = r1
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 != 0) goto L211
            r16 = r4
            goto L213
        L211:
            r16 = r1
        L213:
            F3.m.y(r16)
            r0.f228n = r1
        L218:
            int r7 = r7 + 1
            r18 = r4
            goto L1d6
        L21d:
            if (r1 != 0) goto L220
            goto L237
        L220:
            java.lang.Object r2 = r6.o()
            int r3 = r1 * r13
            java.lang.Object r4 = r6.o()
            int r5 = r0.l
            int r5 = r5 - r1
            int r5 = r5 * r13
            r7 = 0
            java.lang.System.arraycopy(r2, r3, r4, r7, r5)
            int r2 = r0.l
            int r2 = r2 - r1
            r0.l = r2
        L237:
            return
        L238:
            r7 = r14
            r2 = r17
            r15 = r18
            r4 = r22
            r14 = 0
            goto L3d
    }
}
