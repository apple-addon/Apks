package p209jh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f61249a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.nio.charset.Charset f61250b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f61251a = null;

        static {
                ih.b[] r0 = p188ih.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                jh.c.a.f61251a = r0
                ih.b r1 = p188ih.b.NUMERIC     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = jh.c.a.f61251a     // Catch: java.lang.NoSuchFieldError -> L1d
                ih.b r1 = p188ih.b.ALPHANUMERIC     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = jh.c.a.f61251a     // Catch: java.lang.NoSuchFieldError -> L28
                ih.b r1 = p188ih.b.BYTE     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = jh.c.a.f61251a     // Catch: java.lang.NoSuchFieldError -> L33
                ih.b r1 = p188ih.b.KANJI     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                return
        }
    }

    static {
            r0 = 96
            int[] r0 = new int[r0]
            r0 = {x000e: FILL_ARRAY_DATA , data: [-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1} // fill-array
            p209jh.c.f61249a = r0
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.ISO_8859_1
            p209jh.c.f61250b = r0
            return
    }

    public static void a(java.lang.String r8, p188ih.b r9, p128fh.a r10, java.nio.charset.Charset r11) throws E8.i {
            int[] r0 = jh.c.a.f61251a
            int r1 = r9.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = 4
            r3 = 0
            if (r0 == r1) goto Ld4
            r4 = -1
            r5 = 2
            if (r0 == r5) goto L91
            r6 = 8
            r7 = 3
            if (r0 == r7) goto L82
            if (r0 != r2) goto L6e
            java.nio.charset.Charset r9 = p128fh.e.f58168b
            byte[] r8 = r8.getBytes(r9)
            int r9 = r8.length
            int r9 = r9 % r5
            if (r9 != 0) goto L66
            int r9 = r8.length
            int r9 = r9 - r1
        L24:
            if (r3 >= r9) goto L116
            r11 = r8[r3]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r0 = r3 + 1
            r0 = r8[r0]
            r0 = r0 & 255(0xff, float:3.57E-43)
            int r11 = r11 << r6
            r11 = r11 | r0
            r0 = 33088(0x8140, float:4.6366E-41)
            if (r11 < r0) goto L3e
            r1 = 40956(0x9ffc, float:5.7392E-41)
            if (r11 > r1) goto L3e
        L3c:
            int r11 = r11 - r0
            goto L4d
        L3e:
            r0 = 57408(0xe040, float:8.0446E-41)
            if (r11 < r0) goto L4c
            r0 = 60351(0xebbf, float:8.457E-41)
            if (r11 > r0) goto L4c
            r0 = 49472(0xc140, float:6.9325E-41)
            goto L3c
        L4c:
            r11 = r4
        L4d:
            if (r11 == r4) goto L5e
            int r0 = r11 >> 8
            int r0 = r0 * 192
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r0 = r0 + r11
            r11 = 13
            r10.b(r0, r11)
            int r3 = r3 + 2
            goto L24
        L5e:
            E8.i r8 = new E8.i
            java.lang.String r9 = "Invalid byte sequence"
            r8.<init>(r9)
            throw r8
        L66:
            E8.i r8 = new E8.i
            java.lang.String r9 = "Kanji byte size not even"
            r8.<init>(r9)
            throw r8
        L6e:
            E8.i r8 = new E8.i
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Invalid mode: "
            r10.<init>(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.<init>(r9)
            throw r8
        L82:
            byte[] r8 = r8.getBytes(r11)
            int r9 = r8.length
        L87:
            if (r3 >= r9) goto L116
            r11 = r8[r3]
            r10.b(r11, r6)
            int r3 = r3 + 1
            goto L87
        L91:
            int r9 = r8.length()
        L95:
            if (r3 >= r9) goto L116
            char r11 = r8.charAt(r3)
            int[] r0 = p209jh.c.f61249a
            r1 = 96
            if (r11 >= r1) goto La4
            r11 = r0[r11]
            goto La5
        La4:
            r11 = r4
        La5:
            if (r11 == r4) goto Lce
            int r2 = r3 + 1
            if (r2 >= r9) goto Lc8
            char r2 = r8.charAt(r2)
            if (r2 >= r1) goto Lb4
            r0 = r0[r2]
            goto Lb5
        Lb4:
            r0 = r4
        Lb5:
            if (r0 == r4) goto Lc2
            int r11 = r11 * 45
            int r11 = r11 + r0
            r0 = 11
            r10.b(r11, r0)
            int r3 = r3 + 2
            goto L95
        Lc2:
            E8.i r8 = new E8.i
            r8.<init>()
            throw r8
        Lc8:
            r0 = 6
            r10.b(r11, r0)
            r3 = r2
            goto L95
        Lce:
            E8.i r8 = new E8.i
            r8.<init>()
            throw r8
        Ld4:
            int r9 = r8.length()
        Ld8:
            if (r3 >= r9) goto L116
            char r11 = r8.charAt(r3)
            int r11 = r11 + (-48)
            int r0 = r3 + 2
            if (r0 >= r9) goto Lff
            int r1 = r3 + 1
            char r1 = r8.charAt(r1)
            int r1 = r1 + (-48)
            char r0 = r8.charAt(r0)
            int r0 = r0 + (-48)
            int r11 = r11 * 100
            r4 = 10
            int r1 = r1 * r4
            int r1 = r1 + r11
            int r1 = r1 + r0
            r10.b(r1, r4)
            int r3 = r3 + 3
            goto Ld8
        Lff:
            int r3 = r3 + 1
            if (r3 >= r9) goto L112
            char r1 = r8.charAt(r3)
            int r1 = r1 + (-48)
            int r11 = r11 * 10
            int r11 = r11 + r1
            r1 = 7
            r10.b(r11, r1)
            r3 = r0
            goto Ld8
        L112:
            r10.b(r11, r2)
            goto Ld8
        L116:
            return
    }

    public static boolean b(java.lang.String r5) {
            java.nio.charset.Charset r0 = p128fh.e.f58168b
            byte[] r5 = r5.getBytes(r0)
            int r0 = r5.length
            int r1 = r0 % 2
            r2 = 0
            if (r1 == 0) goto Ld
            return r2
        Ld:
            r1 = r2
        Le:
            if (r1 >= r0) goto L29
            r3 = r5[r1]
            r3 = r3 & 255(0xff, float:3.57E-43)
            r4 = 129(0x81, float:1.81E-43)
            if (r3 < r4) goto L1c
            r4 = 159(0x9f, float:2.23E-43)
            if (r3 <= r4) goto L25
        L1c:
            r4 = 224(0xe0, float:3.14E-43)
            if (r3 < r4) goto L28
            r4 = 235(0xeb, float:3.3E-43)
            if (r3 <= r4) goto L25
            goto L28
        L25:
            int r1 = r1 + 2
            goto Le
        L28:
            return r2
        L29:
            r5 = 1
            return r5
    }

    public static boolean c(int r6, p188ih.c r7, p188ih.a r8) {
            int r0 = r7.f59894c
            ih.c$b[] r7 = r7.f59893b
            int r8 = r8.ordinal()
            r7 = r7[r8]
            ih.c$a[] r8 = r7.f59898b
            int r1 = r8.length
            r2 = 0
            r3 = r2
            r4 = r3
        L10:
            if (r3 >= r1) goto L1a
            r5 = r8[r3]
            int r5 = r5.f59895a
            int r4 = r4 + r5
            int r3 = r3 + 1
            goto L10
        L1a:
            int r7 = r7.f59897a
            int r4 = r4 * r7
            int r0 = r0 - r4
            int r6 = r6 + 7
            int r6 = r6 / 8
            if (r0 < r6) goto L26
            r6 = 1
            return r6
        L26:
            return r2
    }
}
