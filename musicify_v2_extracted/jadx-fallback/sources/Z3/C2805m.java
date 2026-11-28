package Z3;

/* JADX INFO: renamed from: Z3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2805m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f28108a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f28109b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f28110c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f28111d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f28112e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f28113f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f28114g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f28115h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f28116i = null;

    /* JADX INFO: renamed from: Z3.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f28117a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28118b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28119c;

        public a(int r1, long r2, java.lang.String r4, int r5, int r6) {
                r0 = this;
                r0.<init>()
                r0.f28117a = r4
                r0.f28119c = r1
                r0.f28118b = r5
                return
        }
    }

    static {
            r0 = 8
            r1 = 2
            r2 = 4
            r3 = 5
            r4 = 6
            r5 = 16
            int[] r6 = new int[r5]
            r6 = {x0052: FILL_ARRAY_DATA , data: [1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8} // fill-array
            Z3.C2805m.f28108a = r6
            int[] r6 = new int[r5]
            r6 = {x0076: FILL_ARRAY_DATA , data: [-1, 8000, 16000, 32000, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1} // fill-array
            Z3.C2805m.f28109b = r6
            r6 = 29
            int[] r6 = new int[r6]
            r6 = {x009a: FILL_ARRAY_DATA , data: [64, 112, 128, 192, 224, 256, 384, 448, 512, 640, 768, 896, 1024, 1152, 1280, 1536, 1920, 2048, 2304, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680} // fill-array
            Z3.C2805m.f28110c = r6
            int[] r6 = new int[r5]
            r6 = {x00d8: FILL_ARRAY_DATA , data: [8000, 16000, 32000, 64000, 128000, 22050, 44100, 88200, 176400, 352800, 12000, 24000, 48000, 96000, 192000, 384000} // fill-array
            Z3.C2805m.f28111d = r6
            r6 = 10
            r7 = 12
            int[] r8 = new int[]{r3, r0, r6, r7}
            Z3.C2805m.f28112e = r8
            r8 = 15
            r9 = 9
            int[] r8 = new int[]{r4, r9, r7, r8}
            Z3.C2805m.f28113f = r8
            int[] r1 = new int[]{r1, r2, r4, r0}
            Z3.C2805m.f28114g = r1
            r1 = 13
            r2 = 11
            int[] r1 = new int[]{r9, r2, r1, r5}
            Z3.C2805m.f28115h = r1
            int[] r0 = new int[]{r3, r0, r6, r7}
            Z3.C2805m.f28116i = r0
            return
    }

    public static int a(byte[] r7) {
            r0 = 0
            r1 = r7[r0]
            r2 = -2
            r3 = 7
            r4 = 6
            r5 = 1
            r6 = 4
            if (r1 == r2) goto L4f
            r2 = -1
            if (r1 == r2) goto L3e
            r2 = 31
            if (r1 == r2) goto L26
            r1 = 5
            r1 = r7[r1]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r3]
        L20:
            r7 = r7 & 240(0xf0, float:3.36E-43)
            int r7 = r7 >> r6
            r7 = r7 | r1
            int r7 = r7 + r5
            goto L5e
        L26:
            r0 = r7[r4]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r3]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 8
            r7 = r7[r1]
        L36:
            r7 = r7 & 60
            int r7 = r7 >> 2
            r7 = r7 | r0
            int r7 = r7 + r5
            r0 = r5
            goto L5e
        L3e:
            r0 = r7[r3]
            r0 = r0 & 3
            int r0 = r0 << 12
            r1 = r7[r4]
            r1 = r1 & 255(0xff, float:3.57E-43)
            int r1 = r1 << r6
            r0 = r0 | r1
            r1 = 9
            r7 = r7[r1]
            goto L36
        L4f:
            r1 = r7[r6]
            r1 = r1 & 3
            int r1 = r1 << 12
            r2 = r7[r3]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r6
            r1 = r1 | r2
            r7 = r7[r4]
            goto L20
        L5e:
            if (r0 == 0) goto L64
            int r7 = r7 * 16
            int r7 = r7 / 14
        L64:
            return r7
    }

    public static int b(int r1) {
            r0 = 2147385345(0x7ffe8001, float:NaN)
            if (r1 == r0) goto L3e
            r0 = -25230976(0xfffffffffe7f0180, float:-8.474023E37)
            if (r1 == r0) goto L3e
            r0 = 536864768(0x1fffe800, float:1.0838051E-19)
            if (r1 == r0) goto L3e
            r0 = -14745368(0xffffffffff1f00e8, float:-2.1135196E38)
            if (r1 != r0) goto L15
            goto L3e
        L15:
            r0 = 1683496997(0x64582025, float:1.5947252E22)
            if (r1 == r0) goto L3c
            r0 = 622876772(0x25205864, float:1.3907736E-16)
            if (r1 != r0) goto L20
            goto L3c
        L20:
            r0 = 1078008818(0x40411bf2, float:3.0173306)
            if (r1 == r0) goto L3a
            r0 = -233094848(0xfffffffff21b4140, float:-3.0751398E30)
            if (r1 != r0) goto L2b
            goto L3a
        L2b:
            r0 = 1908687592(0x71c442e8, float:1.9436783E30)
            if (r1 == r0) goto L38
            r0 = -398277519(0xffffffffe842c471, float:-3.6790512E24)
            if (r1 != r0) goto L36
            goto L38
        L36:
            r1 = 0
            return r1
        L38:
            r1 = 4
            return r1
        L3a:
            r1 = 3
            return r1
        L3c:
            r1 = 2
            return r1
        L3e:
            r1 = 1
            return r1
    }

    public static C3.I c(byte[] r12) {
            r0 = 0
            r1 = r12[r0]
            r2 = 127(0x7f, float:1.78E-43)
            if (r1 == r2) goto Lc7
            r2 = 100
            if (r1 == r2) goto Lc7
            r2 = 64
            if (r1 == r2) goto Lc7
            r2 = 113(0x71, float:1.58E-43)
            if (r1 != r2) goto L15
            goto Lc7
        L15:
            int r1 = r12.length
            byte[] r12 = java.util.Arrays.copyOf(r12, r1)
            r1 = r12[r0]
            r2 = -2
            r3 = 1
            if (r1 == r2) goto L2f
            r2 = -1
            if (r1 == r2) goto L2f
            r2 = 37
            if (r1 == r2) goto L2f
            r2 = -14
            if (r1 == r2) goto L2f
            r2 = -24
            if (r1 != r2) goto L41
        L2f:
            r1 = r0
        L30:
            int r2 = r12.length
            int r2 = r2 - r3
            if (r1 >= r2) goto L41
            r2 = r12[r1]
            int r4 = r1 + 1
            r5 = r12[r4]
            r12[r1] = r5
            r12[r4] = r2
            int r1 = r1 + 2
            goto L30
        L41:
            C3.I r1 = new C3.I
            int r2 = r12.length
            r1.<init>(r12, r2)
            r0 = r12[r0]
            r2 = 31
            if (r0 != r2) goto Lc2
            C3.I r0 = new C3.I
            int r2 = r12.length
            r0.<init>(r12, r2)
        L53:
            int r2 = r0.b()
            r4 = 16
            if (r2 < r4) goto Lc2
            r2 = 2
            r0.o(r2)
            r2 = 14
            int r4 = r0.g(r2)
            r4 = r4 & 16383(0x3fff, float:2.2957E-41)
            int r5 = r1.f1632c
            r6 = 8
            int r5 = 8 - r5
            int r5 = java.lang.Math.min(r5, r2)
            int r7 = r1.f1632c
            int r8 = 8 - r7
            int r8 = r8 - r5
            r9 = 65280(0xff00, float:9.1477E-41)
            int r7 = r9 >> r7
            int r9 = r3 << r8
            int r9 = r9 - r3
            r7 = r7 | r9
            byte[] r9 = r1.f1630a
            int r10 = r1.f1631b
            r11 = r9[r10]
            r7 = r7 & r11
            byte r7 = (byte) r7
            r9[r10] = r7
            int r5 = 14 - r5
            int r11 = r4 >>> r5
            int r8 = r11 << r8
            r7 = r7 | r8
            byte r7 = (byte) r7
            r9[r10] = r7
            int r10 = r10 + r3
        L94:
            if (r5 <= r6) goto La5
            byte[] r7 = r1.f1630a
            int r8 = r10 + 1
            int r9 = r5 + (-8)
            int r9 = r4 >>> r9
            byte r9 = (byte) r9
            r7[r10] = r9
            int r5 = r5 + (-8)
            r10 = r8
            goto L94
        La5:
            int r6 = 8 - r5
            byte[] r7 = r1.f1630a
            r8 = r7[r10]
            int r9 = r3 << r6
            int r9 = r9 - r3
            r8 = r8 & r9
            byte r8 = (byte) r8
            r7[r10] = r8
            int r5 = r3 << r5
            int r5 = r5 - r3
            r4 = r4 & r5
            int r4 = r4 << r6
            r4 = r4 | r8
            byte r4 = (byte) r4
            r7[r10] = r4
            r1.o(r2)
            r1.a()
            goto L53
        Lc2:
            int r0 = r12.length
            r1.l(r12, r0)
            return r1
        Lc7:
            C3.I r0 = new C3.I
            int r1 = r12.length
            r0.<init>(r12, r1)
            return r0
    }

    public static int d(C3.I r5, int[] r6) {
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            r3 = 3
            if (r1 >= r3) goto L11
            boolean r3 = r5.f()
            if (r3 == 0) goto L11
            int r2 = r2 + 1
            int r1 = r1 + 1
            goto L3
        L11:
            r1 = r0
        L12:
            if (r0 >= r2) goto L1d
            r3 = r6[r0]
            r4 = 1
            int r3 = r4 << r3
            int r1 = r1 + r3
            int r0 = r0 + 1
            goto L12
        L1d:
            r6 = r6[r2]
            int r5 = r5.g(r6)
            int r5 = r5 + r1
            return r5
    }
}
