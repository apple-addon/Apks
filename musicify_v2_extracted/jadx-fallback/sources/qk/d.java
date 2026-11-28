package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qk.c[] f74506a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Map<wk.C6719i, java.lang.Integer> f74507b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f74508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f74509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final wk.C f74510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public qk.c[] f74511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f74512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74514g;

        public a(qk.q.b r2) {
                r1 = this;
                r1.<init>()
                r0 = 4096(0x1000, float:5.74E-42)
                r1.f74508a = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f74509b = r0
                wk.C r2 = wk.v.b(r2)
                r1.f74510c = r2
                r2 = 8
                qk.c[] r2 = new qk.c[r2]
                r1.f74511d = r2
                r2 = 7
                r1.f74512e = r2
                return
        }

        public final int a(int r5) {
                r4 = this;
                r0 = 0
                if (r5 <= 0) goto L39
                qk.c[] r1 = r4.f74511d
                int r1 = r1.length
                int r1 = r1 + (-1)
            L8:
                int r2 = r4.f74512e
                if (r1 < r2) goto L28
                if (r5 <= 0) goto L28
                qk.c[] r2 = r4.f74511d
                r2 = r2[r1]
                kotlin.jvm.internal.l.d(r2)
                int r2 = r2.f74505c
                int r5 = r5 - r2
                int r3 = r4.f74514g
                int r3 = r3 - r2
                r4.f74514g = r3
                int r2 = r4.f74513f
                int r2 = r2 + (-1)
                r4.f74513f = r2
                int r0 = r0 + 1
                int r1 = r1 + (-1)
                goto L8
            L28:
                qk.c[] r5 = r4.f74511d
                int r1 = r2 + 1
                int r2 = r2 + 1
                int r2 = r2 + r0
                int r3 = r4.f74513f
                java.lang.System.arraycopy(r5, r1, r5, r2, r3)
                int r5 = r4.f74512e
                int r5 = r5 + r0
                r4.f74512e = r5
            L39:
                return r0
        }

        public final wk.C6719i b(int r3) throws java.io.IOException {
                r2 = this;
                if (r3 < 0) goto Le
                qk.c[] r0 = qk.d.f74506a
                int r1 = r0.length
                int r1 = r1 + (-1)
                if (r3 > r1) goto Le
                r2 = r0[r3]
                wk.i r2 = r2.f74503a
                return r2
            Le:
                qk.c[] r0 = qk.d.f74506a
                int r0 = r0.length
                int r0 = r3 - r0
                int r1 = r2.f74512e
                int r1 = r1 + 1
                int r1 = r1 + r0
                if (r1 < 0) goto L27
                qk.c[] r2 = r2.f74511d
                int r0 = r2.length
                if (r1 >= r0) goto L27
                r2 = r2[r1]
                kotlin.jvm.internal.l.d(r2)
                wk.i r2 = r2.f74503a
                return r2
            L27:
                java.io.IOException r2 = new java.io.IOException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Header index too large "
                r0.<init>(r1)
                int r3 = r3 + 1
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                r2.<init>(r3)
                throw r2
        }

        public final void c(qk.c r7) {
                r6 = this;
                java.util.ArrayList r0 = r6.f74509b
                r0.add(r7)
                int r0 = r6.f74508a
                r1 = 0
                int r2 = r7.f74505c
                if (r2 <= r0) goto L1e
                qk.c[] r7 = r6.f74511d
                r0 = 0
                p242la.C5335f0.y(r7, r0)
                qk.c[] r7 = r6.f74511d
                int r7 = r7.length
                int r7 = r7 + (-1)
                r6.f74512e = r7
                r6.f74513f = r1
                r6.f74514g = r1
                return
            L1e:
                int r3 = r6.f74514g
                int r3 = r3 + r2
                int r3 = r3 - r0
                r6.a(r3)
                int r0 = r6.f74513f
                int r0 = r0 + 1
                qk.c[] r3 = r6.f74511d
                int r4 = r3.length
                if (r0 <= r4) goto L41
                int r0 = r3.length
                int r0 = r0 * 2
                qk.c[] r0 = new qk.c[r0]
                int r4 = r3.length
                int r5 = r3.length
                java.lang.System.arraycopy(r3, r1, r0, r4, r5)
                qk.c[] r1 = r6.f74511d
                int r1 = r1.length
                int r1 = r1 + (-1)
                r6.f74512e = r1
                r6.f74511d = r0
            L41:
                int r0 = r6.f74512e
                int r1 = r0 + (-1)
                r6.f74512e = r1
                qk.c[] r1 = r6.f74511d
                r1[r0] = r7
                int r7 = r6.f74513f
                int r7 = r7 + 1
                r6.f74513f = r7
                int r7 = r6.f74514g
                int r7 = r7 + r2
                r6.f74514g = r7
                return
        }

        public final wk.C6719i d() throws java.io.IOException {
                r12 = this;
                r0 = 8
                wk.C r1 = r12.f74510c
                byte r2 = r1.c()
                byte[] r3 = kk.b.f62957a
                r3 = r2 & 255(0xff, float:3.57E-43)
                r4 = 128(0x80, float:1.8E-43)
                r2 = r2 & r4
                r5 = 0
                if (r2 != r4) goto L14
                r2 = 1
                goto L15
            L14:
                r2 = r5
            L15:
                r4 = 127(0x7f, float:1.78E-43)
                int r12 = r12.e(r3, r4)
                long r3 = (long) r12
                if (r2 == 0) goto L91
                wk.f r12 = new wk.f
                r12.<init>()
                int[] r2 = qk.t.f74639a
                java.lang.String r2 = "source"
                kotlin.jvm.internal.l.g(r1, r2)
                qk.t$a r2 = qk.t.f74641c
                r6 = 0
                r9 = r2
                r7 = r6
                r6 = r5
            L31:
                int r10 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r10 >= 0) goto L67
                byte r10 = r1.c()
                byte[] r11 = kk.b.f62957a
                r10 = r10 & 255(0xff, float:3.57E-43)
                int r5 = r5 << r0
                r5 = r5 | r10
                int r6 = r6 + r0
            L40:
                if (r6 < r0) goto L63
                int r10 = r6 + (-8)
                int r10 = r5 >>> r10
                r10 = r10 & 255(0xff, float:3.57E-43)
                qk.t$a[] r9 = r9.f74642a
                kotlin.jvm.internal.l.d(r9)
                r9 = r9[r10]
                kotlin.jvm.internal.l.d(r9)
                qk.t$a[] r10 = r9.f74642a
                if (r10 != 0) goto L60
                int r10 = r9.f74643b
                r12.o0(r10)
                int r9 = r9.f74644c
                int r6 = r6 - r9
                r9 = r2
                goto L40
            L60:
                int r6 = r6 + (-8)
                goto L40
            L63:
                r10 = 1
                long r7 = r7 + r10
                goto L31
            L67:
                if (r6 <= 0) goto L8a
                int r1 = 8 - r6
                int r1 = r5 << r1
                r1 = r1 & 255(0xff, float:3.57E-43)
                qk.t$a[] r3 = r9.f74642a
                kotlin.jvm.internal.l.d(r3)
                r1 = r3[r1]
                kotlin.jvm.internal.l.d(r1)
                qk.t$a[] r3 = r1.f74642a
                if (r3 != 0) goto L8a
                int r3 = r1.f74644c
                if (r3 <= r6) goto L82
                goto L8a
            L82:
                int r1 = r1.f74643b
                r12.o0(r1)
                int r6 = r6 - r3
                r9 = r2
                goto L67
            L8a:
                long r0 = r12.f82414b
                wk.i r12 = r12.o(r0)
                return r12
            L91:
                wk.i r12 = r1.h(r3)
                return r12
        }

        public final int e(int r4, int r5) throws java.io.IOException {
                r3 = this;
                r4 = r4 & r5
                if (r4 >= r5) goto L4
                return r4
            L4:
                r4 = 0
            L5:
                wk.C r0 = r3.f74510c
                byte r0 = r0.c()
                byte[] r1 = kk.b.f62957a
                r1 = r0 & 255(0xff, float:3.57E-43)
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L1a
                r0 = r0 & 127(0x7f, float:1.78E-43)
                int r0 = r0 << r4
                int r5 = r5 + r0
                int r4 = r4 + 7
                goto L5
            L1a:
                int r3 = r1 << r4
                int r5 = r5 + r3
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final wk.C6716f f74515a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f74516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f74517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f74518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public qk.c[] f74519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f74520f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f74521g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f74522h;

        public b(wk.C6716f r1) {
                r0 = this;
                r0.<init>()
                r0.f74515a = r1
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0.f74516b = r1
                r1 = 4096(0x1000, float:5.74E-42)
                r0.f74518d = r1
                r1 = 8
                qk.c[] r1 = new qk.c[r1]
                r0.f74519e = r1
                r1 = 7
                r0.f74520f = r1
                return
        }

        public final void a(int r5) {
                r4 = this;
                if (r5 <= 0) goto L4d
                qk.c[] r0 = r4.f74519e
                int r0 = r0.length
                int r0 = r0 + (-1)
                r1 = 0
            L8:
                int r2 = r4.f74520f
                if (r0 < r2) goto L31
                if (r5 <= 0) goto L31
                qk.c[] r2 = r4.f74519e
                r2 = r2[r0]
                kotlin.jvm.internal.l.d(r2)
                int r2 = r2.f74505c
                int r5 = r5 - r2
                int r2 = r4.f74522h
                qk.c[] r3 = r4.f74519e
                r3 = r3[r0]
                kotlin.jvm.internal.l.d(r3)
                int r3 = r3.f74505c
                int r2 = r2 - r3
                r4.f74522h = r2
                int r2 = r4.f74521g
                int r2 = r2 + (-1)
                r4.f74521g = r2
                int r1 = r1 + 1
                int r0 = r0 + (-1)
                goto L8
            L31:
                qk.c[] r5 = r4.f74519e
                int r2 = r2 + 1
                int r0 = r2 + r1
                int r3 = r4.f74521g
                java.lang.System.arraycopy(r5, r2, r5, r0, r3)
                qk.c[] r5 = r4.f74519e
                int r0 = r4.f74520f
                int r0 = r0 + 1
                int r2 = r0 + r1
                r3 = 0
                java.util.Arrays.fill(r5, r0, r2, r3)
                int r5 = r4.f74520f
                int r5 = r5 + r1
                r4.f74520f = r5
            L4d:
                return
        }

        public final void b(qk.c r7) {
                r6 = this;
                int r0 = r6.f74518d
                r1 = 0
                int r2 = r7.f74505c
                if (r2 <= r0) goto L1a
                qk.c[] r7 = r6.f74519e
                int r0 = r7.length
                r2 = 0
                p242la.C5335f0.v(r7, r2, r1, r0)
                qk.c[] r7 = r6.f74519e
                int r7 = r7.length
                int r7 = r7 + (-1)
                r6.f74520f = r7
                r6.f74521g = r1
                r6.f74522h = r1
                return
            L1a:
                int r3 = r6.f74522h
                int r3 = r3 + r2
                int r3 = r3 - r0
                r6.a(r3)
                int r0 = r6.f74521g
                int r0 = r0 + 1
                qk.c[] r3 = r6.f74519e
                int r4 = r3.length
                if (r0 <= r4) goto L3d
                int r0 = r3.length
                int r0 = r0 * 2
                qk.c[] r0 = new qk.c[r0]
                int r4 = r3.length
                int r5 = r3.length
                java.lang.System.arraycopy(r3, r1, r0, r4, r5)
                qk.c[] r1 = r6.f74519e
                int r1 = r1.length
                int r1 = r1 + (-1)
                r6.f74520f = r1
                r6.f74519e = r0
            L3d:
                int r0 = r6.f74520f
                int r1 = r0 + (-1)
                r6.f74520f = r1
                qk.c[] r1 = r6.f74519e
                r1[r0] = r7
                int r7 = r6.f74521g
                int r7 = r7 + 1
                r6.f74521g = r7
                int r7 = r6.f74522h
                int r7 = r7 + r2
                r6.f74522h = r7
                return
        }

        public final void c(wk.C6719i r13) throws java.io.IOException {
                r12 = this;
                r0 = 8
                java.lang.String r1 = "data"
                kotlin.jvm.internal.l.g(r13, r1)
                wk.f r1 = r12.f74515a
                int[] r2 = qk.t.f74639a
                int r2 = r13.n()
                r3 = 0
                r4 = 0
                r6 = r3
                r7 = r4
            L14:
                if (r6 >= r2) goto L27
                byte r9 = r13.s(r6)
                byte[] r10 = kk.b.f62957a
                r9 = r9 & 255(0xff, float:3.57E-43)
                byte[] r10 = qk.t.f74640b
                r9 = r10[r9]
                long r9 = (long) r9
                long r7 = r7 + r9
                int r6 = r6 + 1
                goto L14
            L27:
                r2 = 7
                long r9 = (long) r2
                long r7 = r7 + r9
                r2 = 3
                long r6 = r7 >> r2
                int r2 = (int) r6
                int r6 = r13.n()
                r7 = 127(0x7f, float:1.78E-43)
                if (r2 >= r6) goto L88
                wk.f r2 = new wk.f
                r2.<init>()
                int[] r6 = qk.t.f74639a
                int r6 = r13.n()
                r8 = r4
                r4 = r3
            L43:
                if (r3 >= r6) goto L67
                byte r5 = r13.s(r3)
                byte[] r10 = kk.b.f62957a
                r5 = r5 & 255(0xff, float:3.57E-43)
                int[] r10 = qk.t.f74639a
                r10 = r10[r5]
                byte[] r11 = qk.t.f74640b
                r5 = r11[r5]
                long r8 = r8 << r5
                long r10 = (long) r10
                long r8 = r8 | r10
                int r4 = r4 + r5
            L59:
                if (r4 < r0) goto L64
                int r4 = r4 + (-8)
                long r10 = r8 >> r4
                int r5 = (int) r10
                r2.o0(r5)
                goto L59
            L64:
                int r3 = r3 + 1
                goto L43
            L67:
                if (r4 <= 0) goto L75
                int r0 = r0 - r4
                long r5 = r8 << r0
                r8 = 255(0xff, double:1.26E-321)
                long r3 = r8 >>> r4
                long r3 = r3 | r5
                int r13 = (int) r3
                r2.o0(r13)
            L75:
                long r3 = r2.f82414b
                wk.i r13 = r2.o(r3)
                int r0 = r13.n()
                r2 = 128(0x80, float:1.8E-43)
                r12.e(r0, r7, r2)
                r1.e0(r13)
                return
            L88:
                int r0 = r13.n()
                r12.e(r0, r7, r3)
                r1.e0(r13)
                return
        }

        public final void d(java.util.ArrayList r14) throws java.io.IOException {
                r13 = this;
                boolean r0 = r13.f74517c
                r1 = 0
                if (r0 == 0) goto L1e
                int r0 = r13.f74516b
                int r2 = r13.f74518d
                r3 = 32
                r4 = 31
                if (r0 >= r2) goto L12
                r13.e(r0, r4, r3)
            L12:
                r13.f74517c = r1
                r0 = 2147483647(0x7fffffff, float:NaN)
                r13.f74516b = r0
                int r0 = r13.f74518d
                r13.e(r0, r4, r3)
            L1e:
                int r0 = r14.size()
                r2 = r1
            L23:
                if (r2 >= r0) goto Lfd
                java.lang.Object r3 = r14.get(r2)
                qk.c r3 = (qk.c) r3
                wk.i r4 = r3.f74503a
                wk.i r4 = r4.z()
                java.util.Map<wk.i, java.lang.Integer> r5 = qk.d.f74507b
                java.lang.Object r5 = r5.get(r4)
                java.lang.Integer r5 = (java.lang.Integer) r5
                r6 = -1
                wk.i r7 = r3.f74504b
                if (r5 == 0) goto L6c
                int r5 = r5.intValue()
                int r8 = r5 + 1
                r9 = 2
                if (r9 > r8) goto L69
                r9 = 8
                if (r8 >= r9) goto L69
                qk.c[] r9 = qk.d.f74506a
                r10 = r9[r5]
                wk.i r10 = r10.f74504b
                boolean r10 = kotlin.jvm.internal.l.c(r10, r7)
                if (r10 == 0) goto L59
                r5 = r8
                goto L6e
            L59:
                r9 = r9[r8]
                wk.i r9 = r9.f74504b
                boolean r9 = kotlin.jvm.internal.l.c(r9, r7)
                if (r9 == 0) goto L69
                int r5 = r5 + 2
                r12 = r8
                r8 = r5
                r5 = r12
                goto L6e
            L69:
                r5 = r8
                r8 = r6
                goto L6e
            L6c:
                r5 = r6
                r8 = r5
            L6e:
                if (r8 != r6) goto Lac
                int r9 = r13.f74520f
                int r9 = r9 + 1
                qk.c[] r10 = r13.f74519e
                int r10 = r10.length
            L77:
                if (r9 >= r10) goto Lac
                qk.c[] r11 = r13.f74519e
                r11 = r11[r9]
                kotlin.jvm.internal.l.d(r11)
                wk.i r11 = r11.f74503a
                boolean r11 = kotlin.jvm.internal.l.c(r11, r4)
                if (r11 == 0) goto La9
                qk.c[] r11 = r13.f74519e
                r11 = r11[r9]
                kotlin.jvm.internal.l.d(r11)
                wk.i r11 = r11.f74504b
                boolean r11 = kotlin.jvm.internal.l.c(r11, r7)
                if (r11 == 0) goto L9f
                int r8 = r13.f74520f
                int r9 = r9 - r8
                qk.c[] r8 = qk.d.f74506a
                int r8 = r8.length
                int r8 = r8 + r9
                goto Lac
            L9f:
                if (r5 != r6) goto La9
                int r5 = r13.f74520f
                int r5 = r9 - r5
                qk.c[] r11 = qk.d.f74506a
                int r11 = r11.length
                int r5 = r5 + r11
            La9:
                int r9 = r9 + 1
                goto L77
            Lac:
                if (r8 == r6) goto Lb6
                r3 = 127(0x7f, float:1.78E-43)
                r4 = 128(0x80, float:1.8E-43)
                r13.e(r8, r3, r4)
                goto Lf9
            Lb6:
                r8 = 64
                if (r5 != r6) goto Lc9
                wk.f r5 = r13.f74515a
                r5.o0(r8)
                r13.c(r4)
                r13.c(r7)
                r13.b(r3)
                goto Lf9
            Lc9:
                wk.i r6 = qk.c.f74497d
                r4.getClass()
                java.lang.String r9 = "prefix"
                kotlin.jvm.internal.l.g(r6, r9)
                int r9 = r6.n()
                boolean r6 = r4.w(r1, r6, r9)
                if (r6 == 0) goto Lee
                wk.i r6 = qk.c.f74502i
                boolean r4 = kotlin.jvm.internal.l.c(r6, r4)
                if (r4 != 0) goto Lee
                r3 = 15
                r13.e(r5, r3, r1)
                r13.c(r7)
                goto Lf9
            Lee:
                r4 = 63
                r13.e(r5, r4, r8)
                r13.c(r7)
                r13.b(r3)
            Lf9:
                int r2 = r2 + 1
                goto L23
            Lfd:
                return
        }

        public final void e(int r1, int r2, int r3) {
                r0 = this;
                wk.f r0 = r0.f74515a
                if (r1 >= r2) goto L9
                r1 = r1 | r3
                r0.o0(r1)
                return
            L9:
                r3 = r3 | r2
                r0.o0(r3)
                int r1 = r1 - r2
            Le:
                r2 = 128(0x80, float:1.8E-43)
                if (r1 < r2) goto L1b
                r3 = r1 & 127(0x7f, float:1.78E-43)
                r2 = r2 | r3
                r0.o0(r2)
                int r1 = r1 >>> 7
                goto Le
            L1b:
                r0.o0(r1)
                return
        }
    }

    static {
            qk.c r1 = new qk.c
            wk.i r0 = qk.c.f74502i
            java.lang.String r2 = ""
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            wk.i r3 = qk.c.f74499f
            java.lang.String r4 = "GET"
            r0.<init>(r3, r4)
            qk.c r4 = new qk.c
            java.lang.String r5 = "POST"
            r4.<init>(r3, r5)
            r3 = r4
            qk.c r4 = new qk.c
            wk.i r5 = qk.c.f74500g
            java.lang.String r6 = "/"
            r4.<init>(r5, r6)
            qk.c r6 = new qk.c
            java.lang.String r7 = "/index.html"
            r6.<init>(r5, r7)
            r5 = r6
            qk.c r6 = new qk.c
            wk.i r7 = qk.c.f74501h
            java.lang.String r8 = "http"
            r6.<init>(r7, r8)
            qk.c r8 = new qk.c
            java.lang.String r9 = "https"
            r8.<init>(r7, r9)
            r7 = r8
            qk.c r8 = new qk.c
            wk.i r9 = qk.c.f74498e
            java.lang.String r10 = "200"
            r8.<init>(r9, r10)
            qk.c r10 = new qk.c
            java.lang.String r11 = "204"
            r10.<init>(r9, r11)
            r11 = r10
            qk.c r10 = new qk.c
            java.lang.String r12 = "206"
            r10.<init>(r9, r12)
            r12 = r11
            qk.c r11 = new qk.c
            java.lang.String r13 = "304"
            r11.<init>(r9, r13)
            r13 = r12
            qk.c r12 = new qk.c
            java.lang.String r14 = "400"
            r12.<init>(r9, r14)
            r14 = r13
            qk.c r13 = new qk.c
            java.lang.String r15 = "404"
            r13.<init>(r9, r15)
            r15 = r14
            qk.c r14 = new qk.c
            r16 = r0
            java.lang.String r0 = "500"
            r14.<init>(r9, r0)
            r9 = r15
            qk.c r15 = new qk.c
            java.lang.String r0 = "accept-charset"
            r15.<init>(r0, r2)
            qk.c r0 = new qk.c
            r17 = r1
            java.lang.String r1 = "accept-encoding"
            r18 = r3
            java.lang.String r3 = "gzip, deflate"
            r0.<init>(r1, r3)
            qk.c r1 = new qk.c
            java.lang.String r3 = "accept-language"
            r1.<init>(r3, r2)
            qk.c r3 = new qk.c
            r19 = r0
            java.lang.String r0 = "accept-ranges"
            r3.<init>(r0, r2)
            qk.c r0 = new qk.c
            r20 = r1
            java.lang.String r1 = "accept"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r21 = r0
            java.lang.String r0 = "access-control-allow-origin"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r22 = r1
            java.lang.String r1 = "age"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r23 = r0
            java.lang.String r0 = "allow"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r24 = r1
            java.lang.String r1 = "authorization"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r25 = r0
            java.lang.String r0 = "cache-control"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r26 = r1
            java.lang.String r1 = "content-disposition"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r27 = r0
            java.lang.String r0 = "content-encoding"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r28 = r1
            java.lang.String r1 = "content-language"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r29 = r0
            java.lang.String r0 = "content-length"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r30 = r1
            java.lang.String r1 = "content-location"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r31 = r0
            java.lang.String r0 = "content-range"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r32 = r1
            java.lang.String r1 = "content-type"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r33 = r0
            java.lang.String r0 = "cookie"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r34 = r1
            java.lang.String r1 = "date"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r35 = r0
            java.lang.String r0 = "etag"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r36 = r1
            java.lang.String r1 = "expect"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r37 = r0
            java.lang.String r0 = "expires"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r38 = r1
            java.lang.String r1 = "from"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r39 = r0
            java.lang.String r0 = "host"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r40 = r1
            java.lang.String r1 = "if-match"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r41 = r0
            java.lang.String r0 = "if-modified-since"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r42 = r1
            java.lang.String r1 = "if-none-match"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r43 = r0
            java.lang.String r0 = "if-range"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r44 = r1
            java.lang.String r1 = "if-unmodified-since"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r45 = r0
            java.lang.String r0 = "last-modified"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r46 = r1
            java.lang.String r1 = "link"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r47 = r0
            java.lang.String r0 = "location"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r48 = r1
            java.lang.String r1 = "max-forwards"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r49 = r0
            java.lang.String r0 = "proxy-authenticate"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r50 = r1
            java.lang.String r1 = "proxy-authorization"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r51 = r0
            java.lang.String r0 = "range"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r52 = r1
            java.lang.String r1 = "referer"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r53 = r0
            java.lang.String r0 = "refresh"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r54 = r1
            java.lang.String r1 = "retry-after"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r55 = r0
            java.lang.String r0 = "server"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r56 = r1
            java.lang.String r1 = "set-cookie"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r57 = r0
            java.lang.String r0 = "strict-transport-security"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r58 = r1
            java.lang.String r1 = "transfer-encoding"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r59 = r0
            java.lang.String r0 = "user-agent"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r60 = r1
            java.lang.String r1 = "vary"
            r0.<init>(r1, r2)
            qk.c r1 = new qk.c
            r61 = r0
            java.lang.String r0 = "via"
            r1.<init>(r0, r2)
            qk.c r0 = new qk.c
            r62 = r1
            java.lang.String r1 = "www-authenticate"
            r0.<init>(r1, r2)
            r1 = r18
            r18 = r3
            r3 = r1
            r2 = r16
            r1 = r17
            r16 = r19
            r17 = r20
            r19 = r21
            r20 = r22
            r21 = r23
            r22 = r24
            r23 = r25
            r24 = r26
            r25 = r27
            r26 = r28
            r27 = r29
            r28 = r30
            r29 = r31
            r30 = r32
            r31 = r33
            r32 = r34
            r33 = r35
            r34 = r36
            r35 = r37
            r36 = r38
            r37 = r39
            r38 = r40
            r39 = r41
            r40 = r42
            r41 = r43
            r42 = r44
            r43 = r45
            r44 = r46
            r45 = r47
            r46 = r48
            r47 = r49
            r48 = r50
            r49 = r51
            r50 = r52
            r51 = r53
            r52 = r54
            r53 = r55
            r54 = r56
            r55 = r57
            r56 = r58
            r57 = r59
            r58 = r60
            r59 = r61
            r60 = r62
            r61 = r0
            qk.c[] r0 = new qk.c[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61}
            qk.d.f74506a = r0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r2 = 61
            r1.<init>(r2)
            r3 = 0
        L28f:
            if (r3 >= r2) goto L2a9
            r4 = r0[r3]
            wk.i r4 = r4.f74503a
            boolean r4 = r1.containsKey(r4)
            if (r4 != 0) goto L2a6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5 = r0[r3]
            wk.i r5 = r5.f74503a
            r1.put(r5, r4)
        L2a6:
            int r3 = r3 + 1
            goto L28f
        L2a9:
            java.util.Map r0 = java.util.Collections.unmodifiableMap(r1)
            java.lang.String r1 = "unmodifiableMap(result)"
            kotlin.jvm.internal.l.f(r0, r1)
            qk.d.f74507b = r0
            return
    }

    public static void a(wk.C6719i r4) throws java.io.IOException {
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r4.n()
            r1 = 0
        La:
            if (r1 >= r0) goto L2c
            byte r2 = r4.s(r1)
            r3 = 65
            if (r3 > r2) goto L29
            r3 = 91
            if (r2 < r3) goto L19
            goto L29
        L19:
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r4 = r4.A()
            java.lang.String r1 = "PROTOCOL_ERROR response malformed: mixed case name: "
            java.lang.String r4 = r1.concat(r4)
            r0.<init>(r4)
            throw r0
        L29:
            int r1 = r1 + 1
            goto La
        L2c:
            return
    }
}
