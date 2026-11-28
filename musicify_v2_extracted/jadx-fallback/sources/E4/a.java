package E4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p450w4.n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p450w4.c f3176e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f3177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3.K f3178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final E4.a.C0034a f3179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.zip.Inflater f3180d;

    /* JADX INFO: renamed from: E4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0034a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f3181a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3182b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f3183c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f3184d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3185e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f3186f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3187g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3188h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public android.graphics.Rect f3189i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3190j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3191k;

        public C0034a() {
                r2 = this;
                r2.<init>()
                r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                r2.f3182b = r0
                r2.f3183c = r0
                r0 = 4
                int[] r0 = new int[r0]
                r2.f3181a = r0
                r0 = -1
                r2.f3190j = r0
                r2.f3191k = r0
                return
        }

        public static int a(int r1, int[] r2) {
                if (r1 < 0) goto L8
                int r0 = r2.length
                if (r1 >= r0) goto L8
                r1 = r2[r1]
                return r1
            L8:
                r1 = 0
                r1 = r2[r1]
                return r1
        }

        public static int c(int r1, int r2) {
                r0 = 16777215(0xffffff, float:2.3509886E-38)
                r1 = r1 & r0
                int r2 = r2 * 17
                int r2 = r2 << 24
                r1 = r1 | r2
                return r1
        }

        public final void b(C3.I r10, boolean r11, android.graphics.Rect r12, int[] r13) {
                r9 = this;
                int r0 = r12.width()
                int r12 = r12.height()
                r1 = 1
                r11 = r11 ^ r1
                int r2 = r11 * r0
                r3 = 0
            Ld:
                r4 = r3
            Le:
                r6 = r1
                r5 = r3
            L10:
                r7 = 4
                if (r5 >= r6) goto L2b
                r8 = 64
                if (r6 > r8) goto L2b
                int r8 = r10.b()
                if (r8 >= r7) goto L21
                r5 = -1
                r6 = r5
                r5 = r3
                goto L33
            L21:
                int r5 = r5 << 4
                int r7 = r10.g(r7)
                r5 = r5 | r7
                int r6 = r6 << 2
                goto L10
            L2b:
                r6 = r5 & 3
                if (r5 >= r7) goto L31
                r5 = r0
                goto L33
            L31:
                int r5 = r5 >> 2
            L33:
                int r7 = r0 - r4
                int r5 = java.lang.Math.min(r5, r7)
                if (r5 <= 0) goto L46
                int r7 = r2 + r5
                int[] r8 = r9.f3181a
                r6 = r8[r6]
                java.util.Arrays.fill(r13, r2, r7, r6)
                int r4 = r4 + r5
                r2 = r7
            L46:
                if (r4 < r0) goto Le
                int r11 = r11 + 2
                if (r11 < r12) goto L4d
                return
            L4d:
                int r2 = r11 * r0
                r10.c()
                goto Ld
        }
    }

    static {
            w4.c r0 = new w4.c
            Uf.E$b r1 = Uf.E.f22670b
            Uf.l0 r1 = Uf.l0.f22820e
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.<init>(r1, r2, r4)
            E4.a.f3176e = r0
            return
    }

    public a(java.util.List<byte[]> r11) {
            r10 = this;
            r0 = 1
            r10.<init>()
            C3.K r1 = new C3.K
            r1.<init>()
            r10.f3177a = r1
            C3.K r1 = new C3.K
            r1.<init>()
            r10.f3178b = r1
            E4.a$a r1 = new E4.a$a
            r1.<init>()
            r10.f3179c = r1
            java.lang.String r10 = new java.lang.String
            r2 = 0
            java.lang.Object r11 = r11.get(r2)
            byte[] r11 = (byte[]) r11
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r10.<init>(r11, r3)
            java.lang.String r10 = r10.trim()
            int r11 = C3.d0.f1720a
            java.lang.String r11 = "\\r?\\n"
            r3 = -1
            java.lang.String[] r10 = r10.split(r11, r3)
            int r11 = r10.length
            r4 = r2
        L36:
            if (r4 >= r11) goto Lbf
            r5 = r10[r4]
            java.lang.String r6 = "palette: "
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto L71
            r6 = 9
            java.lang.String r5 = r5.substring(r6)
            java.lang.String r6 = ","
            java.lang.String[] r5 = r5.split(r6, r3)
            int r6 = r5.length
            int[] r6 = new int[r6]
            r1.f3186f = r6
            r6 = r2
        L54:
            int r7 = r5.length
            if (r6 >= r7) goto Lbc
            int[] r7 = r1.f3186f
            r8 = r5[r6]
            java.lang.String r8 = r8.trim()
            r9 = 16
            int r8 = java.lang.Integer.parseInt(r8, r9)     // Catch: java.lang.RuntimeException -> L66
            goto L6d
        L66:
            r8 = move-exception
            java.lang.String r9 = "Parsing color failed"
            C3.C1005x.h(r9, r8)
            r8 = r2
        L6d:
            r7[r6] = r8
            int r6 = r6 + r0
            goto L54
        L71:
            java.lang.String r6 = "size: "
            boolean r6 = r5.startsWith(r6)
            if (r6 == 0) goto Lbc
            r6 = 6
            java.lang.String r6 = r5.substring(r6)
            java.lang.String r6 = r6.trim()
            java.lang.String r7 = "x"
            java.lang.String[] r6 = r6.split(r7, r3)
            int r7 = r6.length
            r8 = 2
            if (r7 == r8) goto La3
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Ignoring malformed IDX size line: '"
            r6.<init>(r7)
            r6.append(r5)
            java.lang.String r5 = "'"
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            C3.C1005x.g(r5)
            goto Lbc
        La3:
            r5 = r6[r2]     // Catch: java.lang.RuntimeException -> Lb6
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.RuntimeException -> Lb6
            r1.f3187g = r5     // Catch: java.lang.RuntimeException -> Lb6
            r5 = r6[r0]     // Catch: java.lang.RuntimeException -> Lb6
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.RuntimeException -> Lb6
            r1.f3188h = r5     // Catch: java.lang.RuntimeException -> Lb6
            r1.f3184d = r0     // Catch: java.lang.RuntimeException -> Lb6
            goto Lbc
        Lb6:
            r5 = move-exception
            java.lang.String r6 = "Parsing IDX failed"
            C3.C1005x.h(r6, r5)
        Lbc:
            int r4 = r4 + r0
            goto L36
        Lbf:
            return
    }

    @Override // p450w4.n
    public final void b(byte[] r19, int r20, int r21, w4.n.b r22, C3.InterfaceC0997o<p450w4.c> r23) {
            r18 = this;
            r0 = r18
            r1 = r20
            r2 = 4
            int r3 = r1 + r21
            C3.K r4 = r0.f3177a
            r5 = r19
            r4.L(r5, r3)
            r4.N(r1)
            java.util.zip.Inflater r1 = r0.f3180d
            if (r1 != 0) goto L1c
            java.util.zip.Inflater r1 = new java.util.zip.Inflater
            r1.<init>()
            r0.f3180d = r1
        L1c:
            java.util.zip.Inflater r1 = r0.f3180d
            int r3 = C3.d0.f1720a
            int r3 = r4.a()
            if (r3 <= 0) goto L3d
            int r3 = r4.j()
            r5 = 120(0x78, float:1.68E-43)
            if (r3 != r5) goto L3d
            C3.K r3 = r0.f3178b
            boolean r1 = C3.d0.G(r4, r3, r1)
            if (r1 == 0) goto L3d
            byte[] r1 = r3.f1638a
            int r3 = r3.f1640c
            r4.L(r1, r3)
        L3d:
            E4.a$a r0 = r0.f3179c
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r0.f3182b = r5
            r0.f3183c = r5
            r1 = 0
            r0.f3185e = r1
            r3 = 0
            r0.f3189i = r3
            r7 = -1
            r0.f3190j = r7
            r0.f3191k = r7
            int r8 = r4.a()
            r9 = 2
            if (r8 < r9) goto L2ad
            int r10 = r4.H()
            if (r10 == r8) goto L62
            goto L2ad
        L62:
            int[] r8 = r0.f3186f
            r10 = 1
            if (r8 != 0) goto L70
            java.lang.String r2 = "Skipping SPU (no palette)"
            C3.C1005x.g(r2)
        L6c:
            r18 = r5
            goto L1df
        L70:
            boolean r8 = r0.f3184d
            if (r8 != 0) goto L7a
            java.lang.String r2 = "Skipping SPU (no plane)"
            C3.C1005x.g(r2)
            goto L6c
        L7a:
            int r8 = r4.f1639b
            int r8 = r8 - r9
            int r11 = r4.H()
            int r11 = r11 + r8
            r4.N(r11)
        L85:
            int r11 = r4.a()
            if (r11 >= r2) goto L92
            r11 = r1
            r22 = r2
            r18 = r5
            goto L1dd
        L92:
            int r11 = r4.f1639b
            int r12 = r4.H()
            int r12 = r12 * 10000
            int r13 = r4.H()
            int r13 = r13 + r8
            if (r13 == r11) goto La7
            int r11 = r4.f1640c
            if (r13 >= r11) goto La7
            r11 = r10
            goto La8
        La7:
            r11 = r1
        La8:
            if (r11 == 0) goto Lac
            r14 = r13
            goto Lae
        Lac:
            int r14 = r4.f1640c
        Lae:
            r18 = r5
            r15 = r10
        Lb1:
            int r5 = r4.f1639b
            if (r5 >= r14) goto L1d6
            if (r15 == 0) goto L1d6
            long r5 = (long) r12
            int r15 = r4.A()
            r3 = 255(0xff, float:3.57E-43)
            if (r15 == r3) goto L1cd
            int[] r3 = r0.f3181a
            r16 = 3
            switch(r15) {
                case 0: goto Le9;
                case 1: goto L1c7;
                case 2: goto L1c1;
                case 3: goto L17f;
                case 4: goto L133;
                case 5: goto Lee;
                case 6: goto Ld1;
                default: goto Lc7;
            }
        Lc7:
            java.lang.String r3 = "Unrecognized command: "
            A3.f.f(r15, r3)
        Lcc:
            r15 = r1
            r22 = r2
            goto L1d1
        Ld1:
            int r3 = r4.a()
            if (r3 >= r2) goto Ldd
            java.lang.String r3 = "Incomplete offsets command"
            C3.C1005x.g(r3)
            goto Lcc
        Ldd:
            int r3 = r4.H()
            r0.f3190j = r3
            int r3 = r4.H()
            r0.f3191k = r3
        Le9:
            r22 = r2
        Leb:
            r15 = r10
            goto L1d1
        Lee:
            int r3 = r4.a()
            r5 = 6
            if (r3 >= r5) goto Lfb
            java.lang.String r3 = "Incomplete area command"
            C3.C1005x.g(r3)
            goto Lcc
        Lfb:
            int r3 = r4.A()
            int r5 = r4.A()
            int r6 = r4.A()
            int r3 = r3 << r2
            int r15 = r5 >> 4
            r3 = r3 | r15
            r5 = r5 & 15
            int r5 = r5 << 8
            r5 = r5 | r6
            int r6 = r4.A()
            int r15 = r4.A()
            int r16 = r4.A()
            int r6 = r6 << r2
            int r17 = r15 >> 4
            r6 = r6 | r17
            r15 = r15 & 15
            int r15 = r15 << 8
            r15 = r15 | r16
            r22 = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            int r5 = r5 + r10
            int r15 = r15 + r10
            r2.<init>(r3, r6, r5, r15)
            r0.f3189i = r2
            goto Leb
        L133:
            r22 = r2
            int r2 = r4.a()
            if (r2 >= r9) goto L143
            java.lang.String r2 = "Incomplete alpha command"
            C3.C1005x.g(r2)
        L140:
            r15 = r1
            goto L1d1
        L143:
            boolean r2 = r0.f3185e
            if (r2 != 0) goto L14d
            java.lang.String r2 = "Ignoring alpha command before color command"
            C3.C1005x.g(r2)
            goto L140
        L14d:
            int r2 = r4.A()
            int r5 = r4.A()
            r6 = r3[r16]
            int r15 = r2 >> 4
            int r6 = E4.a.C0034a.c(r6, r15)
            r3[r16] = r6
            r6 = r3[r9]
            r2 = r2 & 15
            int r2 = E4.a.C0034a.c(r6, r2)
            r3[r9] = r2
            r2 = r3[r10]
            int r6 = r5 >> 4
            int r2 = E4.a.C0034a.c(r2, r6)
            r3[r10] = r2
            r2 = r3[r1]
            r5 = r5 & 15
            int r2 = E4.a.C0034a.c(r2, r5)
            r3[r1] = r2
            goto Leb
        L17f:
            r22 = r2
            int r2 = r4.a()
            if (r2 >= r9) goto L18d
            java.lang.String r2 = "Incomplete color command"
            C3.C1005x.g(r2)
            goto L140
        L18d:
            int r2 = r4.A()
            int r5 = r4.A()
            int[] r6 = r0.f3186f
            int r15 = r2 >> 4
            int r6 = E4.a.C0034a.a(r15, r6)
            r3[r16] = r6
            int[] r6 = r0.f3186f
            r2 = r2 & 15
            int r2 = E4.a.C0034a.a(r2, r6)
            r3[r9] = r2
            int[] r2 = r0.f3186f
            int r6 = r5 >> 4
            int r2 = E4.a.C0034a.a(r6, r2)
            r3[r10] = r2
            int[] r2 = r0.f3186f
            r5 = r5 & 15
            int r2 = E4.a.C0034a.a(r5, r2)
            r3[r1] = r2
            r0.f3185e = r10
            goto Leb
        L1c1:
            r22 = r2
            r0.f3183c = r5
            goto Leb
        L1c7:
            r22 = r2
            r0.f3182b = r5
            goto Leb
        L1cd:
            r22 = r2
            goto L140
        L1d1:
            r2 = r22
            r3 = 0
            goto Lb1
        L1d6:
            r22 = r2
            if (r11 == 0) goto L1dd
            r4.N(r13)
        L1dd:
            if (r11 != 0) goto L2a6
        L1df:
            int[] r2 = r0.f3186f
            if (r2 == 0) goto L205
            boolean r2 = r0.f3184d
            if (r2 == 0) goto L205
            boolean r2 = r0.f3185e
            if (r2 == 0) goto L205
            android.graphics.Rect r2 = r0.f3189i
            if (r2 == 0) goto L205
            int r3 = r0.f3190j
            if (r3 == r7) goto L205
            int r3 = r0.f3191k
            if (r3 == r7) goto L205
            int r2 = r2.width()
            if (r2 < r9) goto L205
            android.graphics.Rect r2 = r0.f3189i
            int r2 = r2.height()
            if (r2 >= r9) goto L207
        L205:
            r3 = 0
            goto L279
        L207:
            android.graphics.Rect r2 = r0.f3189i
            int r3 = r2.width()
            int r5 = r2.height()
            int r5 = r5 * r3
            int[] r3 = new int[r5]
            C3.I r5 = new C3.I
            r5.<init>()
            int r6 = r0.f3190j
            r4.N(r6)
            r5.k(r4)
            r0.b(r5, r10, r2, r3)
            int r6 = r0.f3191k
            r4.N(r6)
            r5.k(r4)
            r0.b(r5, r1, r2, r3)
            int r4 = r2.width()
            int r5 = r2.height()
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r3 = android.graphics.Bitmap.createBitmap(r3, r4, r5, r6)
            B3.a$a r4 = new B3.a$a
            r4.<init>()
            r4.f852b = r3
            r3 = 0
            r4.f851a = r3
            int r3 = r2.left
            float r3 = (float) r3
            int r5 = r0.f3187g
            float r5 = (float) r5
            float r3 = r3 / r5
            r4.f858h = r3
            r4.f859i = r1
            int r3 = r2.top
            float r3 = (float) r3
            int r5 = r0.f3188h
            float r5 = (float) r5
            float r3 = r3 / r5
            r4.f855e = r3
            r4.f856f = r1
            r4.f857g = r1
            int r1 = r2.width()
            float r1 = (float) r1
            int r3 = r0.f3187g
            float r3 = (float) r3
            float r1 = r1 / r3
            r4.l = r1
            int r1 = r2.height()
            float r1 = (float) r1
            int r2 = r0.f3188h
            float r2 = (float) r2
            float r1 = r1 / r2
            r4.f862m = r1
            B3.a r3 = r4.a()
        L279:
            long r1 = r0.f3183c
            int r4 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r4 == 0) goto L28f
            long r4 = r0.f3182b
            int r6 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r6 == 0) goto L28d
            int r6 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r6 <= 0) goto L28d
            long r5 = r1 - r4
            r11 = r5
            goto L291
        L28d:
            r11 = r1
            goto L291
        L28f:
            r11 = r18
        L291:
            w4.c r7 = new w4.c
            if (r3 == 0) goto L29b
            Uf.l0 r1 = Uf.E.E(r3)
        L299:
            r8 = r1
            goto L29e
        L29b:
            Uf.l0 r1 = Uf.l0.f22820e
            goto L299
        L29e:
            long r9 = r0.f3182b
            r7.<init>(r8, r9, r11)
        L2a3:
            r0 = r23
            goto L2b0
        L2a6:
            r3 = 0
            r5 = r18
            r2 = r22
            goto L85
        L2ad:
            w4.c r7 = E4.a.f3176e
            goto L2a3
        L2b0:
            r0.accept(r7)
            return
    }
}
