package p470x4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends p470x4.c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final int[] f82900A = null;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final int[] f82901B = null;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f82902C = null;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f82903D = null;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f82904E = null;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final int[] f82905F = null;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final boolean[] f82906G = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f82907z = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3.K f82908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f82909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f82910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f82911k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.util.ArrayList<p470x4.a.C0884a> f82912m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p470x4.a.C0884a f82913n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.util.List<B3.a> f82914o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public java.util.List<B3.a> f82915p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f82916q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f82917r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f82918s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f82919t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte f82920u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte f82921v;
    public int w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f82922x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f82923y;

    /* JADX INFO: renamed from: x4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0884a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f82924a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f82925b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.StringBuilder f82926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f82927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f82928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f82929f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f82930g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f82931h;

        /* JADX INFO: renamed from: x4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0885a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f82932a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final boolean f82933b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f82934c;

            public C0885a(int r1, boolean r2, int r3) {
                    r0 = this;
                    r0.<init>()
                    r0.f82932a = r1
                    r0.f82933b = r2
                    r0.f82934c = r3
                    return
            }
        }

        public C0884a(int r4, int r5) {
                r3 = this;
                r3.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r3.f82924a = r0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r3.f82925b = r1
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r3.f82926c = r2
                r3.f82930g = r4
                r0.clear()
                r1.clear()
                r4 = 0
                r2.setLength(r4)
                r0 = 15
                r3.f82927d = r0
                r3.f82928e = r4
                r3.f82929f = r4
                r3.f82931h = r5
                return
        }

        public final void a(char r3) {
                r2 = this;
                java.lang.StringBuilder r2 = r2.f82926c
                int r0 = r2.length()
                r1 = 32
                if (r0 >= r1) goto Ld
                r2.append(r3)
            Ld:
                return
        }

        public final void b() {
                r4 = this;
                java.lang.StringBuilder r0 = r4.f82926c
                int r1 = r0.length()
                if (r1 <= 0) goto L28
                int r2 = r1 + (-1)
                r0.delete(r2, r1)
                java.util.ArrayList r4 = r4.f82924a
                int r0 = r4.size()
                int r0 = r0 + (-1)
            L15:
                if (r0 < 0) goto L28
                java.lang.Object r2 = r4.get(r0)
                x4.a$a$a r2 = (p470x4.a.C0884a.C0885a) r2
                int r3 = r2.f82934c
                if (r3 != r1) goto L28
                int r3 = r3 + (-1)
                r2.f82934c = r3
                int r0 = r0 + (-1)
                goto L15
            L28:
                return
        }

        public final B3.a c(int r10) {
                r9 = this;
                android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
                r0.<init>()
                r1 = 0
                r2 = r1
            L7:
                java.util.ArrayList r3 = r9.f82925b
                int r4 = r3.size()
                if (r2 >= r4) goto L20
                java.lang.Object r3 = r3.get(r2)
                java.lang.CharSequence r3 = (java.lang.CharSequence) r3
                r0.append(r3)
                r3 = 10
                r0.append(r3)
                int r2 = r2 + 1
                goto L7
            L20:
                android.text.SpannableString r2 = r9.d()
                r0.append(r2)
                int r2 = r0.length()
                r3 = 0
                if (r2 != 0) goto L2f
                return r3
            L2f:
                int r2 = r9.f82928e
                int r4 = r9.f82929f
                int r2 = r2 + r4
                int r4 = 32 - r2
                int r5 = r0.length()
                int r4 = r4 - r5
                int r5 = r2 - r4
                r6 = 1
                r7 = -2147483648(0xffffffff80000000, float:-0.0)
                r8 = 2
                if (r10 == r7) goto L44
                goto L5c
            L44:
                int r10 = r9.f82930g
                if (r10 != r8) goto L53
                int r10 = java.lang.Math.abs(r5)
                r7 = 3
                if (r10 < r7) goto L51
                if (r4 >= 0) goto L53
            L51:
                r10 = r6
                goto L5c
            L53:
                int r10 = r9.f82930g
                if (r10 != r8) goto L5b
                if (r5 <= 0) goto L5b
                r10 = r8
                goto L5c
            L5b:
                r10 = r1
            L5c:
                if (r10 == r6) goto L70
                r1 = 1036831949(0x3dcccccd, float:0.1)
                r5 = 1061997773(0x3f4ccccd, float:0.8)
                r7 = 1107296256(0x42000000, float:32.0)
                if (r10 == r8) goto L6d
            L68:
                float r2 = (float) r2
                float r2 = r2 / r7
                float r2 = r2 * r5
                float r2 = r2 + r1
                goto L72
            L6d:
                int r2 = 32 - r4
                goto L68
            L70:
                r2 = 1056964608(0x3f000000, float:0.5)
            L72:
                int r1 = r9.f82927d
                r4 = 7
                if (r1 <= r4) goto L7a
                int r1 = r1 + (-17)
                goto L82
            L7a:
                int r4 = r9.f82930g
                if (r4 != r6) goto L82
                int r9 = r9.f82931h
                int r9 = r9 - r6
                int r1 = r1 - r9
            L82:
                B3.a$a r9 = new B3.a$a
                r9.<init>()
                r9.f851a = r0
                r9.f852b = r3
                android.text.Layout$Alignment r0 = android.text.Layout.Alignment.ALIGN_NORMAL
                r9.f853c = r0
                float r0 = (float) r1
                r9.f855e = r0
                r9.f856f = r6
                r9.f858h = r2
                r9.f859i = r10
                B3.a r9 = r9.a()
                return r9
        }

        public final android.text.SpannableString d() {
                r16 = this;
                r0 = r16
                android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
                java.lang.StringBuilder r2 = r0.f82926c
                r1.<init>(r2)
                int r2 = r1.length()
                r3 = -1
                r6 = r3
                r7 = r6
                r9 = r7
                r10 = r9
                r5 = 0
                r8 = 0
                r11 = 0
            L15:
                java.util.ArrayList r12 = r0.f82924a
                int r13 = r12.size()
                if (r5 >= r13) goto L8d
                java.lang.Object r13 = r12.get(r5)
                x4.a$a$a r13 = (p470x4.a.C0884a.C0885a) r13
                boolean r4 = r13.f82933b
                r14 = 8
                int r15 = r13.f82932a
                if (r15 == r14) goto L39
                r11 = 7
                if (r15 != r11) goto L30
                r14 = 1
                goto L31
            L30:
                r14 = 0
            L31:
                if (r15 != r11) goto L34
                goto L38
            L34:
                int[] r10 = p470x4.a.f82901B
                r10 = r10[r15]
            L38:
                r11 = r14
            L39:
                int r13 = r13.f82934c
                int r5 = r5 + 1
                int r14 = r12.size()
                if (r5 >= r14) goto L4c
                java.lang.Object r12 = r12.get(r5)
                x4.a$a$a r12 = (p470x4.a.C0884a.C0885a) r12
                int r12 = r12.f82934c
                goto L4d
            L4c:
                r12 = r2
            L4d:
                if (r13 != r12) goto L50
                goto L15
            L50:
                if (r6 == r3) goto L60
                if (r4 != 0) goto L60
                android.text.style.UnderlineSpan r4 = new android.text.style.UnderlineSpan
                r4.<init>()
                r12 = 33
                r1.setSpan(r4, r6, r13, r12)
                r6 = r3
                goto L65
            L60:
                if (r6 != r3) goto L65
                if (r4 == 0) goto L65
                r6 = r13
            L65:
                if (r7 == r3) goto L76
                if (r11 != 0) goto L76
                android.text.style.StyleSpan r4 = new android.text.style.StyleSpan
                r12 = 2
                r4.<init>(r12)
                r12 = 33
                r1.setSpan(r4, r7, r13, r12)
                r7 = r3
                goto L7b
            L76:
                if (r7 != r3) goto L7b
                if (r11 == 0) goto L7b
                r7 = r13
            L7b:
                if (r10 == r9) goto L15
                if (r9 != r3) goto L80
                goto L8a
            L80:
                android.text.style.ForegroundColorSpan r4 = new android.text.style.ForegroundColorSpan
                r4.<init>(r9)
                r12 = 33
                r1.setSpan(r4, r8, r13, r12)
            L8a:
                r9 = r10
                r8 = r13
                goto L15
            L8d:
                r12 = 33
                if (r6 == r3) goto L9b
                if (r6 == r2) goto L9b
                android.text.style.UnderlineSpan r0 = new android.text.style.UnderlineSpan
                r0.<init>()
                r1.setSpan(r0, r6, r2, r12)
            L9b:
                if (r7 == r3) goto La8
                if (r7 == r2) goto La8
                android.text.style.StyleSpan r0 = new android.text.style.StyleSpan
                r4 = 2
                r0.<init>(r4)
                r1.setSpan(r0, r7, r2, r12)
            La8:
                if (r8 == r2) goto Lb5
                if (r9 != r3) goto Lad
                goto Lb5
            Lad:
                android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
                r0.<init>(r9)
                r1.setSpan(r0, r8, r2, r12)
            Lb5:
                android.text.SpannableString r0 = new android.text.SpannableString
                r0.<init>(r1)
                return r0
        }

        public final boolean e() {
                r1 = this;
                java.util.ArrayList r0 = r1.f82924a
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1a
                java.util.ArrayList r0 = r1.f82925b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1a
                java.lang.StringBuilder r1 = r1.f82926c
                int r1 = r1.length()
                if (r1 != 0) goto L1a
                r1 = 1
                return r1
            L1a:
                r1 = 0
                return r1
        }
    }

    static {
            r0 = 7
            r1 = 8
            int[] r2 = new int[r1]
            r2 = {x0044: FILL_ARRAY_DATA , data: [11, 1, 3, 12, 14, 5, 7, 9} // fill-array
            p470x4.a.f82907z = r2
            r2 = 16
            int[] r1 = new int[r1]
            r1 = {x0058: FILL_ARRAY_DATA , data: [0, 4, 8, 12, 16, 20, 24, 28} // fill-array
            p470x4.a.f82900A = r1
            int[] r0 = new int[r0]
            r0 = {x006c: FILL_ARRAY_DATA , data: [-1, -16711936, -16776961, -16711681, -65536, -256, -65281} // fill-array
            p470x4.a.f82901B = r0
            r0 = 32
            r1 = 96
            int[] r1 = new int[r1]
            r1 = {x007e: FILL_ARRAY_DATA , data: [32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632} // fill-array
            p470x4.a.f82902C = r1
            int[] r1 = new int[r2]
            r1 = {x0142: FILL_ARRAY_DATA , data: [174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251} // fill-array
            p470x4.a.f82903D = r1
            int[] r1 = new int[r0]
            r1 = {x0166: FILL_ARRAY_DATA , data: [193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187} // fill-array
            p470x4.a.f82904E = r1
            int[] r0 = new int[r0]
            r0 = {x01aa: FILL_ARRAY_DATA , data: [195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496} // fill-array
            p470x4.a.f82905F = r0
            r0 = 256(0x100, float:3.59E-43)
            boolean[] r0 = new boolean[r0]
            r0 = {x01ee: FILL_ARRAY_DATA , data: [0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 1, 0, 0, 1, 0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0} // fill-array
            p470x4.a.f82906G = r0
            return
    }

    public a(int r6) {
            r5 = this;
            r5.<init>()
            r0 = -1
            r5.f82909i = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r5.f82908h = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r5.f82912m = r0
            x4.a$a r0 = new x4.a$a
            r1 = 0
            r2 = 4
            r0.<init>(r1, r2)
            r5.f82913n = r0
            r5.w = r1
            r3 = 16000000(0xf42400, double:7.9050503E-317)
            r5.l = r3
            r0 = 1
            if (r6 == r0) goto L48
            r3 = 2
            if (r6 == r3) goto L43
            r3 = 3
            if (r6 == r3) goto L3e
            if (r6 == r2) goto L39
            java.lang.String r6 = "Invalid channel. Defaulting to CC1."
            C3.C1005x.g(r6)
            r5.f82911k = r1
            r5.f82910j = r1
            goto L4c
        L39:
            r5.f82911k = r0
            r5.f82910j = r0
            goto L4c
        L3e:
            r5.f82911k = r1
            r5.f82910j = r0
            goto L4c
        L43:
            r5.f82911k = r0
            r5.f82910j = r1
            goto L4c
        L48:
            r5.f82911k = r1
            r5.f82910j = r1
        L4c:
            r5.i(r1)
            r5.h()
            r5.f82922x = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r5.f82923y = r0
            return
    }

    @Override // p470x4.c
    public final Dg.i c() {
            r1 = this;
            java.util.List<B3.a> r0 = r1.f82914o
            r1.f82915p = r0
            Dg.i r1 = new Dg.i
            r0.getClass()
            java.util.List r0 = (java.util.List) r0
            r1.<init>(r0)
            return r1
    }

    @Override // p470x4.c
    public final void d(x4.c.a r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            java.nio.ByteBuffer r1 = r1.f6068d
            r1.getClass()
            byte[] r2 = r1.array()
            int r1 = r1.limit()
            C3.K r3 = r0.f82908h
            r3.L(r2, r1)
            int r1 = r0.f82909i
            r2 = 2
            r4 = 3
            r5 = -1
            if (r1 != r5) goto L51
            int r1 = r3.a()
            if (r1 <= r2) goto L51
            int r1 = r3.j()
            r6 = r1 & 248(0xf8, float:3.48E-43)
            r7 = 248(0xf8, float:3.48E-43)
            if (r6 != r7) goto L30
            r0.f82909i = r4
            goto L32
        L30:
            r0.f82909i = r2
        L32:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "First byte: "
            r6.<init>(r7)
            java.lang.String r1 = java.lang.Integer.toBinaryString(r1)
            r6.append(r1)
            java.lang.String r1 = ".  Packet length set to "
            r6.append(r1)
            int r1 = r0.f82909i
            r6.append(r1)
            java.lang.String r1 = r6.toString()
            C3.C1005x.f(r1)
        L51:
            r1 = 0
            r6 = r1
        L53:
            int r7 = r0.f82909i
            r8 = 1
            if (r7 == r5) goto L2aa
            int r7 = r3.a()
            int r9 = r0.f82909i
            if (r7 < r9) goto L2aa
            if (r9 != r2) goto L64
            r7 = -4
            goto L68
        L64:
            int r7 = r3.A()
        L68:
            int r9 = r3.A()
            int r10 = r3.A()
            r11 = r7 & 2
            if (r11 == 0) goto L76
            goto L2a7
        L76:
            r11 = r7 & 1
            int r12 = r0.f82910j
            if (r11 == r12) goto L7e
            goto L2a7
        L7e:
            r11 = r9 & 127(0x7f, float:1.78E-43)
            byte r11 = (byte) r11
            r12 = r10 & 127(0x7f, float:1.78E-43)
            byte r12 = (byte) r12
            if (r11 != 0) goto L8a
            if (r12 != 0) goto L8a
            goto L2a7
        L8a:
            boolean r13 = r0.f82918s
            r7 = r7 & 4
            r14 = 4
            if (r7 != r14) goto L9d
            boolean[] r7 = p470x4.a.f82906G
            boolean r9 = r7[r9]
            if (r9 == 0) goto L9d
            boolean r7 = r7[r10]
            if (r7 == 0) goto L9d
            r7 = r8
            goto L9e
        L9d:
            r7 = r1
        L9e:
            r0.f82918s = r7
            r9 = 16
            if (r7 == 0) goto Lbf
            r10 = r11 & 240(0xf0, float:3.36E-43)
            if (r10 != r9) goto Lbf
            boolean r10 = r0.f82919t
            if (r10 == 0) goto Lb8
            byte r10 = r0.f82920u
            if (r10 != r11) goto Lb8
            byte r10 = r0.f82921v
            if (r10 != r12) goto Lb8
            r0.f82919t = r1
            goto L2a7
        Lb8:
            r0.f82919t = r8
            r0.f82920u = r11
            r0.f82921v = r12
            goto Lc1
        Lbf:
            r0.f82919t = r1
        Lc1:
            if (r7 != 0) goto Lca
            if (r13 == 0) goto L2a7
            r0.h()
            r6 = r8
            goto L53
        Lca:
            r7 = 32
            r10 = 20
            if (r8 > r11) goto Ld7
            r13 = 15
            if (r11 > r13) goto Ld7
            r0.f82922x = r1
            goto Led
        Ld7:
            r13 = r11 & 246(0xf6, float:3.45E-43)
            if (r13 != r10) goto Led
            if (r12 == r7) goto Leb
            r13 = 47
            if (r12 == r13) goto Leb
            switch(r12) {
                case 37: goto Leb;
                case 38: goto Leb;
                case 39: goto Leb;
                default: goto Le4;
            }
        Le4:
            switch(r12) {
                case 41: goto Leb;
                case 42: goto Le8;
                case 43: goto Le8;
                default: goto Le7;
            }
        Le7:
            goto Led
        Le8:
            r0.f82922x = r1
            goto Led
        Leb:
            r0.f82922x = r8
        Led:
            boolean r13 = r0.f82922x
            if (r13 != 0) goto Lf3
            goto L2a7
        Lf3:
            r13 = r11 & 224(0xe0, float:3.14E-43)
            if (r13 != 0) goto Lfc
            int r15 = r11 >> 3
            r15 = r15 & r8
            r0.w = r15
        Lfc:
            int r15 = r0.w
            int r5 = r0.f82911k
            if (r15 != r5) goto L2a7
            if (r13 != 0) goto L28a
            r5 = r11 & 247(0xf7, float:3.46E-43)
            r6 = 17
            if (r5 != r6) goto L11e
            r13 = r12 & 240(0xf0, float:3.36E-43)
            r15 = 48
            if (r13 != r15) goto L11e
            x4.a$a r5 = r0.f82913n
            r6 = r12 & 15
            int[] r7 = p470x4.a.f82903D
            r6 = r7[r6]
            char r6 = (char) r6
            r5.a(r6)
            goto L2a6
        L11e:
            r13 = r11 & 246(0xf6, float:3.45E-43)
            r15 = 18
            if (r13 != r15) goto L147
            r15 = r12 & 224(0xe0, float:3.14E-43)
            if (r15 != r7) goto L147
            x4.a$a r5 = r0.f82913n
            r5.b()
            x4.a$a r5 = r0.f82913n
            r6 = r11 & 1
            if (r6 != 0) goto L13b
            r6 = r12 & 31
            int[] r7 = p470x4.a.f82904E
            r6 = r7[r6]
        L139:
            char r6 = (char) r6
            goto L142
        L13b:
            r6 = r12 & 31
            int[] r7 = p470x4.a.f82905F
            r6 = r7[r6]
            goto L139
        L142:
            r5.a(r6)
            goto L2a6
        L147:
            if (r5 != r6) goto L171
            r6 = r12 & 240(0xf0, float:3.36E-43)
            if (r6 != r7) goto L171
            x4.a$a r5 = r0.f82913n
            r5.a(r7)
            r5 = r12 & 1
            if (r5 != r8) goto L158
            r5 = r8
            goto L159
        L158:
            r5 = r1
        L159:
            int r6 = r12 >> 1
            r6 = r6 & 7
            x4.a$a r7 = r0.f82913n
            java.util.ArrayList r9 = r7.f82924a
            x4.a$a$a r10 = new x4.a$a$a
            java.lang.StringBuilder r7 = r7.f82926c
            int r7 = r7.length()
            r10.<init>(r6, r5, r7)
            r9.add(r10)
            goto L2a6
        L171:
            r6 = r11 & 240(0xf0, float:3.36E-43)
            if (r6 != r9) goto L1e1
            r6 = r12 & 192(0xc0, float:2.69E-43)
            r15 = 64
            if (r6 != r15) goto L1e1
            int[] r5 = p470x4.a.f82907z
            r6 = r11 & 7
            r5 = r5[r6]
            r6 = r12 & 32
            if (r6 == 0) goto L187
            int r5 = r5 + 1
        L187:
            x4.a$a r6 = r0.f82913n
            int r7 = r6.f82927d
            if (r5 == r7) goto L1ab
            int r7 = r0.f82916q
            if (r7 == r8) goto L1a7
            boolean r6 = r6.e()
            if (r6 != 0) goto L1a7
            x4.a$a r6 = new x4.a$a
            int r7 = r0.f82916q
            int r10 = r0.f82917r
            r6.<init>(r7, r10)
            r0.f82913n = r6
            java.util.ArrayList<x4.a$a> r7 = r0.f82912m
            r7.add(r6)
        L1a7:
            x4.a$a r6 = r0.f82913n
            r6.f82927d = r5
        L1ab:
            r5 = r12 & 16
            if (r5 != r9) goto L1b1
            r5 = r8
            goto L1b2
        L1b1:
            r5 = r1
        L1b2:
            r6 = r12 & 1
            if (r6 != r8) goto L1b8
            r6 = r8
            goto L1b9
        L1b8:
            r6 = r1
        L1b9:
            int r7 = r12 >> 1
            r7 = r7 & 7
            x4.a$a r9 = r0.f82913n
            if (r5 == 0) goto L1c4
            r10 = 8
            goto L1c5
        L1c4:
            r10 = r7
        L1c5:
            java.util.ArrayList r11 = r9.f82924a
            x4.a$a$a r12 = new x4.a$a$a
            java.lang.StringBuilder r9 = r9.f82926c
            int r9 = r9.length()
            r12.<init>(r10, r6, r9)
            r11.add(r12)
            if (r5 == 0) goto L2a6
            x4.a$a r5 = r0.f82913n
            int[] r6 = p470x4.a.f82900A
            r6 = r6[r7]
            r5.f82928e = r6
            goto L2a6
        L1e1:
            r6 = 23
            r9 = 33
            if (r5 != r6) goto L1f5
            if (r12 < r9) goto L1f5
            r5 = 35
            if (r12 > r5) goto L1f5
            x4.a$a r5 = r0.f82913n
            int r12 = r12 + (-32)
            r5.f82929f = r12
            goto L2a6
        L1f5:
            if (r13 != r10) goto L2a6
            r5 = r12 & 240(0xf0, float:3.36E-43)
            if (r5 != r7) goto L2a6
            if (r12 == r7) goto L286
            r5 = 41
            if (r12 == r5) goto L282
            switch(r12) {
                case 37: goto L278;
                case 38: goto L26e;
                case 39: goto L264;
                default: goto L204;
            }
        L204:
            int r5 = r0.f82916q
            if (r5 != 0) goto L20a
            goto L2a6
        L20a:
            if (r12 == r9) goto L25e
            switch(r12) {
                case 44: goto L252;
                case 45: goto L221;
                case 46: goto L21c;
                case 47: goto L211;
                default: goto L20f;
            }
        L20f:
            goto L2a6
        L211:
            java.util.ArrayList r5 = r0.g()
            r0.f82914o = r5
            r0.h()
            goto L2a6
        L21c:
            r0.h()
            goto L2a6
        L221:
            if (r5 != r8) goto L2a6
            x4.a$a r5 = r0.f82913n
            boolean r5 = r5.e()
            if (r5 != 0) goto L2a6
            x4.a$a r5 = r0.f82913n
            java.util.ArrayList r6 = r5.f82925b
            android.text.SpannableString r7 = r5.d()
            r6.add(r7)
            java.lang.StringBuilder r7 = r5.f82926c
            r7.setLength(r1)
            java.util.ArrayList r7 = r5.f82924a
            r7.clear()
            int r7 = r5.f82931h
            int r5 = r5.f82927d
            int r5 = java.lang.Math.min(r7, r5)
        L248:
            int r7 = r6.size()
            if (r7 < r5) goto L2a6
            r6.remove(r1)
            goto L248
        L252:
            java.util.List r6 = java.util.Collections.EMPTY_LIST
            r0.f82914o = r6
            if (r5 == r8) goto L25a
            if (r5 != r4) goto L2a6
        L25a:
            r0.h()
            goto L2a6
        L25e:
            x4.a$a r5 = r0.f82913n
            r5.b()
            goto L2a6
        L264:
            r0.i(r8)
            r0.f82917r = r14
            x4.a$a r5 = r0.f82913n
            r5.f82931h = r14
            goto L2a6
        L26e:
            r0.i(r8)
            r0.f82917r = r4
            x4.a$a r5 = r0.f82913n
            r5.f82931h = r4
            goto L2a6
        L278:
            r0.i(r8)
            r0.f82917r = r2
            x4.a$a r5 = r0.f82913n
            r5.f82931h = r2
            goto L2a6
        L282:
            r0.i(r4)
            goto L2a6
        L286:
            r0.i(r2)
            goto L2a6
        L28a:
            x4.a$a r5 = r0.f82913n
            r6 = r11 & 127(0x7f, float:1.78E-43)
            int r6 = r6 - r7
            int[] r9 = p470x4.a.f82902C
            r6 = r9[r6]
            char r6 = (char) r6
            r5.a(r6)
            r5 = r12 & 224(0xe0, float:3.14E-43)
            if (r5 == 0) goto L2a6
            x4.a$a r5 = r0.f82913n
            r6 = r12 & 127(0x7f, float:1.78E-43)
            int r6 = r6 - r7
            r6 = r9[r6]
            char r6 = (char) r6
            r5.a(r6)
        L2a6:
            r6 = r8
        L2a7:
            r5 = -1
            goto L53
        L2aa:
            if (r6 == 0) goto L2bc
            int r1 = r0.f82916q
            if (r1 == r8) goto L2b2
            if (r1 != r4) goto L2bc
        L2b2:
            java.util.ArrayList r1 = r0.g()
            r0.f82914o = r1
            long r1 = r0.f82984e
            r0.f82923y = r1
        L2bc:
            return
    }

    @Override // p470x4.c, H3.d
    public final /* bridge */ /* synthetic */ p450w4.m dequeueOutputBuffer() throws H3.e {
            r0 = this;
            w4.m r0 = r0.e()
            return r0
    }

    @Override // p470x4.c
    public final p450w4.m e() throws p450w4.j {
            r8 = this;
            w4.m r0 = super.e()
            if (r0 == 0) goto L7
            return r0
        L7:
            long r0 = r8.l
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L3d
            long r4 = r8.f82923y
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L19
            goto L3d
        L19:
            long r6 = r8.f82984e
            long r6 = r6 - r4
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 < 0) goto L3d
            java.util.ArrayDeque<w4.m> r0 = r8.f82981b
            java.lang.Object r0 = r0.pollFirst()
            w4.m r0 = (p450w4.m) r0
            if (r0 == 0) goto L3d
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r8.f82914o = r1
            r8.f82923y = r2
            Dg.i r1 = r8.c()
            long r2 = r8.f82984e
            r0.f6073b = r2
            r0.f80231d = r1
            r0.f80232e = r2
            return r0
        L3d:
            r8 = 0
            return r8
    }

    @Override // p470x4.c
    public final boolean f() {
            r1 = this;
            java.util.List<B3.a> r0 = r1.f82914o
            java.util.List<B3.a> r1 = r1.f82915p
            if (r0 == r1) goto L8
            r1 = 1
            return r1
        L8:
            r1 = 0
            return r1
    }

    @Override // p470x4.c, H3.d
    public final void flush() {
            r3 = this;
            super.flush()
            r0 = 0
            r3.f82914o = r0
            r3.f82915p = r0
            r0 = 0
            r3.i(r0)
            r1 = 4
            r3.f82917r = r1
            x4.a$a r2 = r3.f82913n
            r2.f82931h = r1
            r3.h()
            r3.f82918s = r0
            r3.f82919t = r0
            r3.f82920u = r0
            r3.f82921v = r0
            r3.w = r0
            r0 = 1
            r3.f82922x = r0
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r3.f82923y = r0
            r0 = -1
            r3.f82909i = r0
            return
    }

    public final java.util.ArrayList g() {
            r7 = this;
            java.util.ArrayList<x4.a$a> r7 = r7.f82912m
            int r0 = r7.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 2
            r3 = 0
            r4 = r3
        Le:
            if (r4 >= r0) goto L2a
            java.lang.Object r5 = r7.get(r4)
            x4.a$a r5 = (p470x4.a.C0884a) r5
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            B3.a r5 = r5.c(r6)
            r1.add(r5)
            if (r5 == 0) goto L27
            int r5 = r5.f842i
            int r2 = java.lang.Math.min(r2, r5)
        L27:
            int r4 = r4 + 1
            goto Le
        L2a:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r0)
        L2f:
            if (r3 >= r0) goto L50
            java.lang.Object r5 = r1.get(r3)
            B3.a r5 = (B3.a) r5
            if (r5 == 0) goto L4d
            int r6 = r5.f842i
            if (r6 == r2) goto L4a
            java.lang.Object r5 = r7.get(r3)
            x4.a$a r5 = (p470x4.a.C0884a) r5
            B3.a r5 = r5.c(r2)
            r5.getClass()
        L4a:
            r4.add(r5)
        L4d:
            int r3 = r3 + 1
            goto L2f
        L50:
            return r4
    }

    public final void h() {
            r3 = this;
            x4.a$a r0 = r3.f82913n
            int r1 = r3.f82916q
            r0.f82930g = r1
            java.util.ArrayList r1 = r0.f82924a
            r1.clear()
            java.util.ArrayList r1 = r0.f82925b
            r1.clear()
            java.lang.StringBuilder r1 = r0.f82926c
            r2 = 0
            r1.setLength(r2)
            r1 = 15
            r0.f82927d = r1
            r0.f82928e = r2
            r0.f82929f = r2
            java.util.ArrayList<x4.a$a> r0 = r3.f82912m
            r0.clear()
            x4.a$a r3 = r3.f82913n
            r0.add(r3)
            return
    }

    public final void i(int r4) {
            r3 = this;
            int r0 = r3.f82916q
            if (r0 != r4) goto L5
            goto L29
        L5:
            r3.f82916q = r4
            r1 = 3
            if (r4 != r1) goto L1e
            r0 = 0
        Lb:
            java.util.ArrayList<x4.a$a> r1 = r3.f82912m
            int r2 = r1.size()
            if (r0 >= r2) goto L29
            java.lang.Object r1 = r1.get(r0)
            x4.a$a r1 = (p470x4.a.C0884a) r1
            r1.f82930g = r4
            int r0 = r0 + 1
            goto Lb
        L1e:
            r3.h()
            if (r0 == r1) goto L2a
            r0 = 1
            if (r4 == r0) goto L2a
            if (r4 != 0) goto L29
            goto L2a
        L29:
            return
        L2a:
            java.util.List r4 = java.util.Collections.EMPTY_LIST
            r3.f82914o = r4
            return
    }

    @Override // p470x4.c, H3.d
    public final void release() {
            r0 = this;
            return
    }
}
