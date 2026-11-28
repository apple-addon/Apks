package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2623a;

        public a(D3.h.d r8, D3.h.c r9) throws D3.h.b {
                r7 = this;
                r7.<init>()
                int r0 = r9.f2624a
                r1 = 6
                r2 = 0
                r3 = 3
                r4 = 1
                if (r0 == r1) goto L10
                if (r0 != r3) goto Le
                goto L10
            Le:
                r0 = r2
                goto L11
            L10:
                r0 = r4
            L11:
                F3.m.n(r0)
                java.nio.ByteBuffer r9 = r9.f2625b
                int r0 = r9.remaining()
                r1 = 4
                int r0 = java.lang.Math.min(r1, r0)
                byte[] r1 = new byte[r0]
                java.nio.ByteBuffer r9 = r9.asReadOnlyBuffer()
                r9.get(r1)
                C3.I r9 = new C3.I
                r9.<init>(r1, r0)
                boolean r0 = r8.f2626a
                if (r0 != 0) goto Laf
                boolean r0 = r9.f()
                if (r0 == 0) goto L3a
                r7.f2623a = r2
                return
            L3a:
                r0 = 2
                int r1 = r9.g(r0)
                boolean r5 = r9.f()
                boolean r6 = r8.f2627b
                if (r6 != 0) goto La9
                if (r5 != 0) goto L4c
                r7.f2623a = r4
                return
            L4c:
                if (r1 == r3) goto L56
                if (r1 != 0) goto L51
                goto L56
            L51:
                boolean r5 = r9.f()
                goto L57
            L56:
                r5 = r4
            L57:
                r9.n()
                boolean r6 = r8.f2629d
                if (r6 == 0) goto La3
                boolean r6 = r9.f()
                if (r6 == 0) goto L72
                boolean r6 = r8.f2630e
                if (r6 == 0) goto L6c
                r9.n()
                goto L72
            L6c:
                D3.h$b r7 = new D3.h$b
                r7.<init>()
                throw r7
            L72:
                boolean r6 = r8.f2628c
                if (r6 != 0) goto L9d
                if (r1 == r3) goto L7b
                r9.n()
            L7b:
                int r8 = r8.f2631f
                r9.o(r8)
                if (r1 == r0) goto L89
                if (r1 == 0) goto L89
                if (r5 != 0) goto L89
                r9.o(r3)
            L89:
                if (r1 == r3) goto L95
                if (r1 != 0) goto L8e
                goto L95
            L8e:
                r8 = 8
                int r8 = r9.g(r8)
                goto L97
            L95:
                r8 = 255(0xff, float:3.57E-43)
            L97:
                if (r8 == 0) goto L9a
                r2 = r4
            L9a:
                r7.f2623a = r2
                return
            L9d:
                D3.h$b r7 = new D3.h$b
                r7.<init>()
                throw r7
            La3:
                D3.h$b r7 = new D3.h$b
                r7.<init>()
                throw r7
            La9:
                D3.h$b r7 = new D3.h$b
                r7.<init>()
                throw r7
            Laf:
                D3.h$b r7 = new D3.h$b
                r7.<init>()
                throw r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends java.lang.Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2624a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.nio.ByteBuffer f2625b;

        public c(int r1, java.nio.ByteBuffer r2) {
                r0 = this;
                r0.<init>()
                r0.f2624a = r1
                r0.f2625b = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f2626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2628c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f2629d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f2630e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2631f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f2632g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f2633h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f2634i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final boolean f2635j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final boolean f2636k;
        public final boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final byte f2637m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final byte f2638n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final byte f2639o;

        public d(D3.h.c r10) throws D3.h.b {
                r9 = this;
                r9.<init>()
                int r0 = r10.f2624a
                r1 = 0
                r2 = 1
                if (r0 != r2) goto Lb
                r0 = r2
                goto Lc
            Lb:
                r0 = r1
            Lc:
                F3.m.n(r0)
                java.nio.ByteBuffer r10 = r10.f2625b
                int r0 = r10.remaining()
                byte[] r3 = new byte[r0]
                java.nio.ByteBuffer r10 = r10.asReadOnlyBuffer()
                r10.get(r3)
                C3.I r10 = new C3.I
                r10.<init>(r3, r0)
                r0 = 3
                int r3 = r10.g(r0)
                r9.f2632g = r3
                r10.n()
                boolean r3 = r10.f()
                r9.f2626a = r3
                r4 = 5
                r5 = 4
                if (r3 == 0) goto L40
                r10.g(r4)
                r9.f2627b = r1
                r9.f2633h = r1
                goto Lb8
            L40:
                boolean r3 = r10.f()
                if (r3 == 0) goto L71
                r3 = 64
                r10.o(r3)
                boolean r3 = r10.f()
                if (r3 == 0) goto L63
                r3 = r1
            L52:
                boolean r6 = r10.f()
                if (r6 == 0) goto L60
                r6 = 32
                if (r3 >= r6) goto L63
                r10.o(r3)
                goto L63
            L60:
                int r3 = r3 + 1
                goto L52
            L63:
                boolean r3 = r10.f()
                r9.f2627b = r3
                if (r3 == 0) goto L73
                r3 = 47
                r10.o(r3)
                goto L73
            L71:
                r9.f2627b = r1
            L73:
                boolean r3 = r10.f()
                r9.f2633h = r3
                int r3 = r10.g(r4)
                r6 = r1
            L7e:
                if (r6 > r3) goto Lb8
                r7 = 12
                r10.o(r7)
                r7 = 7
                if (r6 != 0) goto L92
                int r8 = r10.g(r4)
                if (r8 <= r7) goto L9b
                r10.f()
                goto L9b
            L92:
                int r8 = r10.g(r4)
                if (r8 <= r7) goto L9b
                r10.n()
            L9b:
                boolean r7 = r9.f2627b
                if (r7 == 0) goto La2
                r10.n()
            La2:
                boolean r7 = r9.f2633h
                if (r7 == 0) goto Lb5
                boolean r7 = r10.f()
                if (r7 == 0) goto Lb5
                if (r6 != 0) goto Lb2
                r10.g(r5)
                goto Lb5
            Lb2:
                r10.o(r5)
            Lb5:
                int r6 = r6 + 1
                goto L7e
            Lb8:
                int r3 = r10.g(r5)
                int r4 = r10.g(r5)
                int r3 = r3 + r2
                r10.o(r3)
                int r4 = r4 + r2
                r10.o(r4)
                boolean r3 = r9.f2626a
                if (r3 != 0) goto Ld3
                boolean r3 = r10.f()
                r9.f2628c = r3
                goto Ld5
            Ld3:
                r9.f2628c = r1
            Ld5:
                boolean r3 = r9.f2628c
                if (r3 == 0) goto Ldf
                r10.o(r5)
                r10.o(r0)
            Ldf:
                r10.o(r0)
                boolean r3 = r9.f2626a
                r4 = 2
                if (r3 == 0) goto Lee
                r9.f2630e = r2
                r9.f2629d = r2
                r9.f2631f = r1
                goto L12b
            Lee:
                r10.o(r5)
                boolean r3 = r10.f()
                if (r3 == 0) goto Lfa
                r10.o(r4)
            Lfa:
                boolean r5 = r10.f()
                if (r5 == 0) goto L103
                r9.f2629d = r2
                goto L109
            L103:
                boolean r5 = r10.f()
                r9.f2629d = r5
            L109:
                boolean r5 = r9.f2629d
                if (r5 == 0) goto L11d
                boolean r5 = r10.f()
                if (r5 == 0) goto L116
                r9.f2630e = r2
                goto L11f
            L116:
                boolean r5 = r10.f()
                r9.f2630e = r5
                goto L11f
            L11d:
                r9.f2630e = r2
            L11f:
                if (r3 == 0) goto L129
                int r3 = r10.g(r0)
                int r3 = r3 + r2
                r9.f2631f = r3
                goto L12b
            L129:
                r9.f2631f = r1
            L12b:
                r10.o(r0)
                boolean r0 = r10.f()
                int r3 = r9.f2632g
                if (r3 != r4) goto L13f
                if (r0 == 0) goto L13f
                boolean r0 = r10.f()
                r9.f2634i = r0
                goto L141
            L13f:
                r9.f2634i = r1
            L141:
                int r0 = r9.f2632g
                if (r0 == r2) goto L14c
                boolean r0 = r10.f()
                r9.f2635j = r0
                goto L14e
            L14c:
                r9.f2635j = r1
            L14e:
                boolean r0 = r10.f()
                if (r0 == 0) goto L16c
                r0 = 8
                int r3 = r10.g(r0)
                byte r3 = (byte) r3
                r9.f2637m = r3
                int r3 = r10.g(r0)
                byte r3 = (byte) r3
                r9.f2638n = r3
                int r0 = r10.g(r0)
                byte r0 = (byte) r0
                r9.f2639o = r0
                goto L172
            L16c:
                r9.f2637m = r1
                r9.f2638n = r1
                r9.f2639o = r1
            L172:
                boolean r0 = r9.f2635j
                if (r0 == 0) goto L17e
                r10.n()
                r9.f2636k = r1
                r9.l = r1
                goto L1c9
            L17e:
                byte r0 = r9.f2637m
                if (r0 != r2) goto L191
                byte r0 = r9.f2638n
                r3 = 13
                if (r0 != r3) goto L191
                byte r0 = r9.f2639o
                if (r0 != 0) goto L191
                r9.f2636k = r1
                r9.l = r1
                goto L1c9
            L191:
                r10.n()
                int r0 = r9.f2632g
                if (r0 != 0) goto L19d
                r9.f2636k = r2
                r9.l = r2
                goto L1be
            L19d:
                if (r0 != r2) goto L1a4
                r9.f2636k = r1
                r9.l = r1
                goto L1be
            L1a4:
                boolean r0 = r9.f2634i
                if (r0 == 0) goto L1ba
                boolean r0 = r10.f()
                r9.f2636k = r0
                if (r0 == 0) goto L1b7
                boolean r0 = r10.f()
                r9.l = r0
                goto L1be
            L1b7:
                r9.l = r1
                goto L1be
            L1ba:
                r9.f2636k = r2
                r9.l = r1
            L1be:
                boolean r0 = r9.f2636k
                if (r0 == 0) goto L1c9
                boolean r9 = r9.l
                if (r9 == 0) goto L1c9
                r10.g(r4)
            L1c9:
                r10.n()
                return
        }
    }

    public static java.util.ArrayList a(java.nio.ByteBuffer r7) {
            java.nio.ByteBuffer r7 = r7.asReadOnlyBuffer()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L9:
            boolean r1 = r7.hasRemaining()
            if (r1 == 0) goto L6b
            byte r1 = r7.get()     // Catch: java.nio.BufferUnderflowException -> L6b
            int r2 = r1 >> 3
            r2 = r2 & 15
            int r3 = r1 >> 2
            r3 = r3 & 1
            if (r3 == 0) goto L20
            r7.get()     // Catch: java.nio.BufferUnderflowException -> L6b
        L20:
            int r1 = r1 >> 1
            r1 = r1 & 1
            if (r1 == 0) goto L3e
            r1 = 0
            r3 = r1
        L28:
            r4 = 8
            if (r1 >= r4) goto L42
            byte r4 = r7.get()     // Catch: java.nio.BufferUnderflowException -> L6b
            r5 = r4 & 127(0x7f, float:1.78E-43)
            int r6 = r1 * 7
            int r5 = r5 << r6
            r3 = r3 | r5
            r4 = r4 & 128(0x80, float:1.8E-43)
            if (r4 != 0) goto L3b
            goto L42
        L3b:
            int r1 = r1 + 1
            goto L28
        L3e:
            int r3 = r7.remaining()     // Catch: java.nio.BufferUnderflowException -> L6b
        L42:
            int r1 = r7.position()
            int r1 = r1 + r3
            int r4 = r7.limit()
            if (r1 <= r4) goto L4e
            goto L6b
        L4e:
            java.nio.ByteBuffer r1 = r7.duplicate()
            int r4 = r7.position()
            int r4 = r4 + r3
            r1.limit(r4)
            D3.h$c r4 = new D3.h$c
            r4.<init>(r2, r1)
            r0.add(r4)
            int r1 = r7.position()
            int r1 = r1 + r3
            r7.position(r1)
            goto L9
        L6b:
            return r0
    }
}
