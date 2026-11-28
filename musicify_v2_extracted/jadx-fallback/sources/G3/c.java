package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G3.a f4553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f4554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F3.B f4555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F3.f f4556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f4558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f4559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.net.Uri f4561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F3.n f4562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F3.n f4563k;
    public F3.f l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4564m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f4565n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4566o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public G3.h f4567p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4568q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4569r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f4570s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements F3.f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public G3.a f4571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public F3.s.a f4572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F3.p.a f4573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4574d;

        @Override // F3.f.a
        public final F3.f createDataSource() {
                r8 = this;
                F3.p$a r0 = r8.f4573c
                r1 = 0
                if (r0 == 0) goto Lb
                F3.f r0 = r0.createDataSource()
                r4 = r0
                goto Lc
            Lb:
                r4 = r1
            Lc:
                int r7 = r8.f4574d
                G3.a r3 = r8.f4571a
                r3.getClass()
                if (r4 != 0) goto L17
            L15:
                r6 = r1
                goto L1d
            L17:
                G3.b r1 = new G3.b
                r1.<init>(r3)
                goto L15
            L1d:
                G3.c r2 = new G3.c
                F3.s$a r8 = r8.f4572b
                F3.f r5 = r8.createDataSource()
                r2.<init>(r3, r4, r5, r6, r7)
                return r2
        }
    }

    public c(G3.a r1, F3.f r2, F3.f r3, G3.b r4, int r5) {
            r0 = this;
            r0.<init>()
            r0.f4553a = r1
            r0.f4554b = r3
            r1 = 0
            r0.f4557e = r1
            r3 = r5 & 2
            if (r3 == 0) goto L10
            r3 = 1
            goto L11
        L10:
            r3 = r1
        L11:
            r0.f4558f = r3
            r0.f4559g = r1
            r0.f4560h = r1
            r1 = 0
            if (r2 == 0) goto L26
            r0.f4556d = r2
            if (r4 == 0) goto L23
            F3.B r1 = new F3.B
            r1.<init>(r2, r4)
        L23:
            r0.f4555c = r1
            return
        L26:
            F3.y r2 = F3.y.f3815a
            r0.f4556d = r2
            r0.f4555c = r1
            return
    }

    @Override // F3.f
    public final void a(F3.C r2) {
            r1 = this;
            r2.getClass()
            F3.f r0 = r1.f4554b
            r0.a(r2)
            F3.f r1 = r1.f4556d
            r1.a(r2)
            return
    }

    @Override // F3.f
    public final long b(F3.n r20) throws java.io.IOException {
            r19 = this;
            r1 = r19
            r0 = r20
            G3.a r2 = r1.f4553a
            r3 = 1
            java.lang.String r4 = r0.f3766h     // Catch: java.lang.Throwable -> L7f
            long r5 = r0.f3764f
            android.net.Uri r7 = r0.f3759a
            if (r4 == 0) goto L10
            goto L14
        L10:
            java.lang.String r4 = r7.toString()     // Catch: java.lang.Throwable -> L7f
        L14:
            F3.n$a r8 = r0.a()     // Catch: java.lang.Throwable -> L7f
            r8.f3775h = r4     // Catch: java.lang.Throwable -> L7f
            F3.n r8 = r8.a()     // Catch: java.lang.Throwable -> L7f
            r1.f4562j = r8     // Catch: java.lang.Throwable -> L7f
            android.net.Uri r9 = r8.f3759a     // Catch: java.lang.Throwable -> L7f
            G3.m r10 = r2.getContentMetadata(r4)     // Catch: java.lang.Throwable -> L7f
            java.util.Map<java.lang.String, byte[]> r10 = r10.f4614b     // Catch: java.lang.Throwable -> L7f
            java.lang.String r11 = "exo_redir"
            java.lang.Object r10 = r10.get(r11)     // Catch: java.lang.Throwable -> L7f
            byte[] r10 = (byte[]) r10     // Catch: java.lang.Throwable -> L7f
            r11 = 0
            if (r10 == 0) goto L3b
            java.lang.String r12 = new java.lang.String     // Catch: java.lang.Throwable -> L7f
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L7f
            r12.<init>(r10, r13)     // Catch: java.lang.Throwable -> L7f
            goto L3c
        L3b:
            r12 = r11
        L3c:
            if (r12 != 0) goto L3f
            goto L43
        L3f:
            android.net.Uri r11 = android.net.Uri.parse(r12)     // Catch: java.lang.Throwable -> L7f
        L43:
            if (r11 == 0) goto L46
            r9 = r11
        L46:
            r1.f4561i = r9     // Catch: java.lang.Throwable -> L7f
            r1.f4565n = r5     // Catch: java.lang.Throwable -> L7f
            boolean r9 = r1.f4558f     // Catch: java.lang.Throwable -> L7f
            r10 = 0
            r11 = -1
            long r13 = r0.f3765g
            if (r9 == 0) goto L58
            boolean r0 = r1.f4568q     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L58
            goto L71
        L58:
            boolean r0 = r1.f4559g     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L61
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 != 0) goto L61
            goto L71
        L61:
            boolean r0 = r1.f4560h     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L73
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> L7f
            java.lang.String r7 = ".m3u8"
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> L7f
            if (r0 == 0) goto L73
        L71:
            r0 = r3
            goto L74
        L73:
            r0 = r10
        L74:
            r1.f4569r = r0     // Catch: java.lang.Throwable -> L7f
            r15 = 0
            if (r0 == 0) goto L81
            r1.f4566o = r11     // Catch: java.lang.Throwable -> L7f
            r17 = r11
            goto La1
        L7f:
            r0 = move-exception
            goto Lc6
        L81:
            G3.m r0 = r2.getContentMetadata(r4)     // Catch: java.lang.Throwable -> L7f
            r17 = r11
            long r11 = G3.k.a(r0)     // Catch: java.lang.Throwable -> L7f
            r1.f4566o = r11     // Catch: java.lang.Throwable -> L7f
            int r0 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r0 == 0) goto La1
            long r11 = r11 - r5
            r1.f4566o = r11     // Catch: java.lang.Throwable -> L7f
            int r0 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
            if (r0 < 0) goto L99
            goto La1
        L99:
            F3.k r0 = new F3.k     // Catch: java.lang.Throwable -> L7f
            r2 = 2008(0x7d8, float:2.814E-42)
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L7f
            throw r0     // Catch: java.lang.Throwable -> L7f
        La1:
            int r0 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r0 == 0) goto Lb3
            long r4 = r1.f4566o     // Catch: java.lang.Throwable -> L7f
            int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r2 != 0) goto Lad
            r4 = r13
            goto Lb1
        Lad:
            long r4 = java.lang.Math.min(r4, r13)     // Catch: java.lang.Throwable -> L7f
        Lb1:
            r1.f4566o = r4     // Catch: java.lang.Throwable -> L7f
        Lb3:
            long r4 = r1.f4566o     // Catch: java.lang.Throwable -> L7f
            int r2 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r2 > 0) goto Lbd
            int r2 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r2 != 0) goto Lc0
        Lbd:
            r1.d(r8, r10)     // Catch: java.lang.Throwable -> L7f
        Lc0:
            if (r0 == 0) goto Lc3
            return r13
        Lc3:
            long r0 = r1.f4566o     // Catch: java.lang.Throwable -> L7f
            return r0
        Lc6:
            F3.f r2 = r1.l
            F3.f r4 = r1.f4554b
            if (r2 == r4) goto Ld0
            boolean r2 = r0 instanceof G3.a.C0053a
            if (r2 == 0) goto Ld2
        Ld0:
            r1.f4568q = r3
        Ld2:
            throw r0
    }

    public final void c() throws java.io.IOException {
            r4 = this;
            G3.a r0 = r4.f4553a
            F3.f r1 = r4.l
            if (r1 != 0) goto L7
            goto L18
        L7:
            r2 = 0
            r1.close()     // Catch: java.lang.Throwable -> L19
            r4.f4563k = r2
            r4.l = r2
            G3.h r1 = r4.f4567p
            if (r1 == 0) goto L18
            r0.c(r1)
            r4.f4567p = r2
        L18:
            return
        L19:
            r1 = move-exception
            r4.f4563k = r2
            r4.l = r2
            G3.h r3 = r4.f4567p
            if (r3 == 0) goto L27
            r0.c(r3)
            r4.f4567p = r2
        L27:
            throw r1
    }

    @Override // F3.f
    public final void close() throws java.io.IOException {
            r3 = this;
            r0 = 0
            r3.f4562j = r0
            r3.f4561i = r0
            r0 = 0
            r3.f4565n = r0
            r3.c()     // Catch: java.lang.Throwable -> Ld
            return
        Ld:
            r0 = move-exception
            F3.f r1 = r3.l
            F3.f r2 = r3.f4554b
            if (r1 == r2) goto L18
            boolean r1 = r0 instanceof G3.a.C0053a
            if (r1 == 0) goto L1b
        L18:
            r1 = 1
            r3.f4568q = r1
        L1b:
            throw r0
    }

    public final void d(F3.n r21, boolean r22) throws java.io.IOException {
            r20 = this;
            r0 = r20
            r1 = r21
            java.lang.String r5 = r1.f3766h
            int r2 = C3.d0.f1720a
            boolean r2 = r0.f4569r
            if (r2 == 0) goto Le
            r2 = 0
            goto L34
        Le:
            boolean r2 = r0.f4557e
            if (r2 == 0) goto L2a
            G3.a r2 = r0.f4553a     // Catch: java.lang.InterruptedException -> L1d
            long r3 = r0.f4565n     // Catch: java.lang.InterruptedException -> L1d
            long r6 = r0.f4566o     // Catch: java.lang.InterruptedException -> L1d
            G3.s r2 = r2.d(r3, r5, r6)     // Catch: java.lang.InterruptedException -> L1d
            goto L34
        L1d:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            java.io.InterruptedIOException r0 = new java.io.InterruptedIOException
            r0.<init>()
            throw r0
        L2a:
            long r3 = r0.f4565n
            long r6 = r0.f4566o
            G3.a r2 = r0.f4553a
            G3.s r2 = r2.a(r3, r5, r6)
        L34:
            F3.B r3 = r0.f4555c
            F3.f r4 = r0.f4554b
            G3.a r6 = r0.f4553a
            F3.f r7 = r0.f4556d
            if (r2 != 0) goto L55
            F3.n$a r11 = r1.a()
            long r12 = r0.f4565n
            r11.f3773f = r12
            long r12 = r0.f4566o
            r11.f3774g = r12
            F3.n r11 = r11.a()
            r10 = r3
            r18 = r4
            r3 = r7
            r16 = -1
            goto Lb6
        L55:
            boolean r11 = r2.f4584d
            long r12 = r2.f4583c
            if (r11 == 0) goto L89
            java.io.File r11 = r2.f4585e
            android.net.Uri r11 = android.net.Uri.fromFile(r11)
            long r14 = r0.f4565n
            r16 = -1
            long r8 = r2.f4582b
            long r14 = r14 - r8
            long r12 = r12 - r14
            r10 = r3
            r18 = r4
            long r3 = r0.f4566o
            int r19 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r19 == 0) goto L76
            long r12 = java.lang.Math.min(r12, r3)
        L76:
            F3.n$a r3 = r1.a()
            r3.f3768a = r11
            r3.f3769b = r8
            r3.f3773f = r14
            r3.f3774g = r12
            F3.n r11 = r3.a()
            r3 = r18
            goto Lb6
        L89:
            r10 = r3
            r18 = r4
            r16 = -1
            int r3 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r3 != 0) goto L95
            long r12 = r0.f4566o
            goto L9f
        L95:
            long r3 = r0.f4566o
            int r8 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r8 == 0) goto L9f
            long r12 = java.lang.Math.min(r12, r3)
        L9f:
            F3.n$a r3 = r1.a()
            long r8 = r0.f4565n
            r3.f3773f = r8
            r3.f3774g = r12
            F3.n r11 = r3.a()
            if (r10 == 0) goto Lb1
            r3 = r10
            goto Lb6
        Lb1:
            r6.c(r2)
            r3 = r7
            r2 = 0
        Lb6:
            boolean r4 = r0.f4569r
            if (r4 != 0) goto Lc3
            if (r3 != r7) goto Lc3
            long r8 = r0.f4565n
            r12 = 102400(0x19000, double:5.05923E-319)
            long r8 = r8 + r12
            goto Lc8
        Lc3:
            r8 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        Lc8:
            r0.f4570s = r8
            r4 = 0
            r8 = 1
            if (r22 == 0) goto Le8
            F3.f r9 = r0.l
            if (r9 != r7) goto Ld4
            r9 = r8
            goto Ld5
        Ld4:
            r9 = r4
        Ld5:
            F3.m.y(r9)
            if (r3 != r7) goto Ldb
            return
        Ldb:
            r0.c()     // Catch: java.lang.Throwable -> Ldf
            goto Le8
        Ldf:
            r0 = move-exception
            boolean r1 = r2.f4584d
            if (r1 != 0) goto Le7
            r6.c(r2)
        Le7:
            throw r0
        Le8:
            if (r2 == 0) goto Lf0
            boolean r7 = r2.f4584d
            if (r7 != 0) goto Lf0
            r0.f4567p = r2
        Lf0:
            r0.l = r3
            r0.f4563k = r11
            r12 = 0
            r0.f4564m = r12
            long r12 = r3.b(r11)
            G3.l r2 = new G3.l
            r2.<init>()
            long r14 = r11.f3765g
            int r7 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r7 != 0) goto L119
            int r7 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r7 == 0) goto L119
            r0.f4566o = r12
            long r14 = r0.f4565n
            long r14 = r14 + r12
            java.lang.Long r7 = java.lang.Long.valueOf(r14)
            java.lang.String r9 = "exo_len"
            r2.a(r7, r9)
        L119:
            F3.f r7 = r0.l
            r9 = r18
            if (r7 != r9) goto L120
            r4 = r8
        L120:
            if (r4 != 0) goto L14a
            android.net.Uri r3 = r3.getUri()
            r0.f4561i = r3
            android.net.Uri r1 = r1.f3759a
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L133
            android.net.Uri r8 = r0.f4561i
            goto L134
        L133:
            r8 = 0
        L134:
            java.lang.String r1 = "exo_redir"
            if (r8 != 0) goto L143
            java.util.ArrayList r3 = r2.f4611b
            r3.add(r1)
            java.util.HashMap r3 = r2.f4610a
            r3.remove(r1)
            goto L14a
        L143:
            java.lang.String r3 = r8.toString()
            r2.a(r3, r1)
        L14a:
            F3.f r0 = r0.l
            if (r0 != r10) goto L151
            r6.b(r5, r2)
        L151:
            return
    }

    @Override // F3.f
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> getResponseHeaders() {
            r2 = this;
            F3.f r0 = r2.l
            F3.f r1 = r2.f4554b
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 != 0) goto L12
            F3.f r2 = r2.f4556d
            java.util.Map r2 = r2.getResponseHeaders()
            return r2
        L12:
            java.util.Map r2 = java.util.Collections.EMPTY_MAP
            return r2
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.f4561i
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r19, int r20, int r21) throws java.io.IOException {
            r18 = this;
            r1 = r18
            r0 = r21
            F3.f r2 = r1.f4554b
            r3 = 0
            if (r0 != 0) goto La
            return r3
        La:
            long r4 = r1.f4566o
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r5 = -1
            if (r4 != 0) goto L14
            return r5
        L14:
            F3.n r4 = r1.f4562j
            r4.getClass()
            F3.n r8 = r1.f4563k
            r8.getClass()
            r9 = 1
            long r10 = r1.f4565n     // Catch: java.lang.Throwable -> L2b
            long r12 = r1.f4570s     // Catch: java.lang.Throwable -> L2b
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L2e
            r1.d(r4, r9)     // Catch: java.lang.Throwable -> L2b
            goto L2e
        L2b:
            r0 = move-exception
            goto Laf
        L2e:
            F3.f r10 = r1.l     // Catch: java.lang.Throwable -> L2b
            r10.getClass()     // Catch: java.lang.Throwable -> L2b
            r11 = r19
            r12 = r20
            int r10 = r10.read(r11, r12, r0)     // Catch: java.lang.Throwable -> L2b
            r13 = -1
            if (r10 == r5) goto L57
            long r3 = r1.f4565n     // Catch: java.lang.Throwable -> L2b
            long r5 = (long) r10     // Catch: java.lang.Throwable -> L2b
            long r3 = r3 + r5
            r1.f4565n = r3     // Catch: java.lang.Throwable -> L2b
            long r3 = r1.f4564m     // Catch: java.lang.Throwable -> L2b
            long r3 = r3 + r5
            r1.f4564m = r3     // Catch: java.lang.Throwable -> L2b
            long r3 = r1.f4566o     // Catch: java.lang.Throwable -> L2b
            int r0 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r0 == 0) goto L54
            long r3 = r3 - r5
            r1.f4566o = r3     // Catch: java.lang.Throwable -> L2b
            return r10
        L54:
            r17 = r10
            goto La3
        L57:
            F3.f r5 = r1.l     // Catch: java.lang.Throwable -> L2b
            if (r5 != r2) goto L5d
            r15 = r9
            goto L5e
        L5d:
            r15 = r3
        L5e:
            if (r15 != 0) goto L95
            r15 = r13
            long r13 = r8.f3765g     // Catch: java.lang.Throwable -> L2b
            int r8 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r8 == 0) goto L70
            r17 = r10
            long r9 = r1.f4564m     // Catch: java.lang.Throwable -> L2b
            int r9 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r9 >= 0) goto L98
            goto L72
        L70:
            r17 = r10
        L72:
            java.lang.String r0 = r4.f3766h     // Catch: java.lang.Throwable -> L2b
            int r4 = C3.d0.f1720a     // Catch: java.lang.Throwable -> L2b
            r1.f4566o = r6     // Catch: java.lang.Throwable -> L2b
            F3.B r4 = r1.f4555c     // Catch: java.lang.Throwable -> L2b
            if (r5 != r4) goto L7d
            r3 = 1
        L7d:
            if (r3 == 0) goto La3
            G3.l r3 = new G3.l     // Catch: java.lang.Throwable -> L2b
            r3.<init>()     // Catch: java.lang.Throwable -> L2b
            long r4 = r1.f4565n     // Catch: java.lang.Throwable -> L2b
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r5 = "exo_len"
            r3.a(r4, r5)     // Catch: java.lang.Throwable -> L2b
            G3.a r4 = r1.f4553a     // Catch: java.lang.Throwable -> L2b
            r4.b(r0, r3)     // Catch: java.lang.Throwable -> L2b
            return r17
        L95:
            r17 = r10
            r15 = r13
        L98:
            long r9 = r1.f4566o     // Catch: java.lang.Throwable -> L2b
            int r5 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r5 > 0) goto La4
            int r5 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r5 != 0) goto La3
            goto La4
        La3:
            return r17
        La4:
            r1.c()     // Catch: java.lang.Throwable -> L2b
            r1.d(r4, r3)     // Catch: java.lang.Throwable -> L2b
            int r0 = r18.read(r19, r20, r21)     // Catch: java.lang.Throwable -> L2b
            return r0
        Laf:
            F3.f r3 = r1.l
            if (r3 == r2) goto Lb7
            boolean r2 = r0 instanceof G3.a.C0053a
            if (r2 == 0) goto Lba
        Lb7:
            r8 = 1
            r1.f4568q = r8
        Lba:
            throw r0
    }
}
