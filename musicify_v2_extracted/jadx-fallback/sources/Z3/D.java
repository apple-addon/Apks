package Z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.String[] f27960a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f27961b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f27962c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f27963d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f27964e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f27965f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f27966g = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f27967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f27968b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f27969c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f27970d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f27971e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f27972f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f27973g;

        public final boolean a(int r9) {
                r8 = this;
                r0 = -2097152(0xffffffffffe00000, float:NaN)
                r1 = r9 & r0
                r2 = 0
                r3 = 1
                if (r1 != r0) goto La
                r0 = r3
                goto Lb
            La:
                r0 = r2
            Lb:
                if (r0 != 0) goto Lf
                goto Lba
            Lf:
                int r0 = r9 >>> 19
                r1 = 3
                r0 = r0 & r1
                if (r0 != r3) goto L17
                goto Lba
            L17:
                int r4 = r9 >>> 17
                r4 = r4 & r1
                if (r4 != 0) goto L1e
                goto Lba
            L1e:
                int r5 = r9 >>> 12
                r6 = 15
                r5 = r5 & r6
                if (r5 == 0) goto Lba
                if (r5 != r6) goto L29
                goto Lba
            L29:
                int r6 = r9 >>> 10
                r6 = r6 & r1
                if (r6 != r1) goto L30
                goto Lba
            L30:
                r8.f27967a = r0
                java.lang.String[] r2 = Z3.D.f27960a
                int r7 = 3 - r4
                r2 = r2[r7]
                r8.f27968b = r2
                int[] r2 = Z3.D.f27961b
                r2 = r2[r6]
                r8.f27970d = r2
                r6 = 2
                if (r0 != r6) goto L47
                int r2 = r2 / r6
                r8.f27970d = r2
                goto L4d
            L47:
                if (r0 != 0) goto L4d
                int r2 = r2 / 4
                r8.f27970d = r2
            L4d:
                int r2 = r9 >>> 9
                r2 = r2 & r3
                r7 = 1152(0x480, float:1.614E-42)
                if (r4 == r3) goto L61
                if (r4 == r6) goto L66
                if (r4 != r1) goto L5b
                r7 = 384(0x180, float:5.38E-43)
                goto L66
            L5b:
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                r8.<init>()
                throw r8
            L61:
                if (r0 != r1) goto L64
                goto L66
            L64:
                r7 = 576(0x240, float:8.07E-43)
            L66:
                r8.f27973g = r7
                if (r4 != r1) goto L84
                if (r0 != r1) goto L72
                int[] r0 = Z3.D.f27962c
                int r5 = r5 - r3
                r0 = r0[r5]
                goto L77
            L72:
                int[] r0 = Z3.D.f27963d
                int r5 = r5 - r3
                r0 = r0[r5]
            L77:
                r8.f27972f = r0
                int r0 = r0 * 12
                int r4 = r8.f27970d
                int r0 = r0 / r4
                int r0 = r0 + r2
                int r0 = r0 * 4
                r8.f27969c = r0
                goto Lb1
            L84:
                r7 = 144(0x90, float:2.02E-43)
                if (r0 != r1) goto L9f
                if (r4 != r6) goto L90
                int[] r0 = Z3.D.f27964e
                int r5 = r5 - r3
                r0 = r0[r5]
                goto L95
            L90:
                int[] r0 = Z3.D.f27965f
                int r5 = r5 - r3
                r0 = r0[r5]
            L95:
                r8.f27972f = r0
                int r0 = r0 * r7
                int r4 = r8.f27970d
                int r0 = r0 / r4
                int r0 = r0 + r2
                r8.f27969c = r0
                goto Lb1
            L9f:
                int[] r0 = Z3.D.f27966g
                int r5 = r5 - r3
                r0 = r0[r5]
                r8.f27972f = r0
                if (r4 != r3) goto Laa
                r7 = 72
            Laa:
                int r7 = r7 * r0
                int r0 = r8.f27970d
                int r7 = r7 / r0
                int r7 = r7 + r2
                r8.f27969c = r7
            Lb1:
                int r9 = r9 >> 6
                r9 = r9 & r1
                if (r9 != r1) goto Lb7
                r6 = r3
            Lb7:
                r8.f27971e = r6
                return r3
            Lba:
                return r2
        }
    }

    static {
            java.lang.String r0 = "audio/mpeg-L2"
            java.lang.String r1 = "audio/mpeg"
            java.lang.String r2 = "audio/mpeg-L1"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            Z3.D.f27960a = r0
            r0 = 48000(0xbb80, float:6.7262E-41)
            r1 = 32000(0x7d00, float:4.4842E-41)
            r2 = 44100(0xac44, float:6.1797E-41)
            int[] r0 = new int[]{r2, r0, r1}
            Z3.D.f27961b = r0
            r0 = 14
            int[] r1 = new int[r0]
            r1 = {x0040: FILL_ARRAY_DATA , data: [32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000} // fill-array
            Z3.D.f27962c = r1
            int[] r1 = new int[r0]
            r1 = {x0060: FILL_ARRAY_DATA , data: [32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000} // fill-array
            Z3.D.f27963d = r1
            int[] r1 = new int[r0]
            r1 = {x0080: FILL_ARRAY_DATA , data: [32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000} // fill-array
            Z3.D.f27964e = r1
            int[] r1 = new int[r0]
            r1 = {x00a0: FILL_ARRAY_DATA , data: [32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000} // fill-array
            Z3.D.f27965f = r1
            int[] r0 = new int[r0]
            r0 = {x00c0: FILL_ARRAY_DATA , data: [8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000} // fill-array
            Z3.D.f27966g = r0
            return
    }

    public static int a(int r7) {
            r0 = -2097152(0xffffffffffe00000, float:NaN)
            r1 = r7 & r0
            r2 = 1
            if (r1 != r0) goto L9
            r0 = r2
            goto La
        L9:
            r0 = 0
        La:
            if (r0 != 0) goto Le
            goto L7a
        Le:
            int r0 = r7 >>> 19
            r1 = 3
            r0 = r0 & r1
            if (r0 != r2) goto L16
            goto L7a
        L16:
            int r3 = r7 >>> 17
            r3 = r3 & r1
            if (r3 != 0) goto L1c
            goto L7a
        L1c:
            int r4 = r7 >>> 12
            r5 = 15
            r4 = r4 & r5
            if (r4 == 0) goto L7a
            if (r4 != r5) goto L26
            goto L7a
        L26:
            int r5 = r7 >>> 10
            r5 = r5 & r1
            if (r5 != r1) goto L2c
            goto L7a
        L2c:
            int[] r6 = Z3.D.f27961b
            r5 = r6[r5]
            r6 = 2
            if (r0 != r6) goto L36
            int r5 = r5 / 2
            goto L3a
        L36:
            if (r0 != 0) goto L3a
            int r5 = r5 / 4
        L3a:
            int r7 = r7 >>> 9
            r7 = r7 & r2
            if (r3 != r1) goto L53
            if (r0 != r1) goto L47
            int[] r0 = Z3.D.f27962c
            int r4 = r4 - r2
            r0 = r0[r4]
            goto L4c
        L47:
            int[] r0 = Z3.D.f27963d
            int r4 = r4 - r2
            r0 = r0[r4]
        L4c:
            int r0 = r0 * 12
            int r0 = r0 / r5
            int r0 = r0 + r7
            int r0 = r0 * 4
            return r0
        L53:
            if (r0 != r1) goto L63
            if (r3 != r6) goto L5d
            int[] r6 = Z3.D.f27964e
            int r4 = r4 - r2
            r4 = r6[r4]
            goto L68
        L5d:
            int[] r6 = Z3.D.f27965f
            int r4 = r4 - r2
            r4 = r6[r4]
            goto L68
        L63:
            int[] r6 = Z3.D.f27966g
            int r4 = r4 - r2
            r4 = r6[r4]
        L68:
            r6 = 144(0x90, float:2.02E-43)
            if (r0 != r1) goto L71
            int r7 = J3.F.a(r4, r6, r5, r7)
            return r7
        L71:
            if (r3 != r2) goto L75
            r6 = 72
        L75:
            int r7 = J3.F.a(r6, r4, r5, r7)
            return r7
        L7a:
            r7 = -1
            return r7
    }
}
