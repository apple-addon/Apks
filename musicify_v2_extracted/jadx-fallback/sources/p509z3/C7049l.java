package p509z3;

/* JADX INFO: renamed from: z3.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7049l {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p509z3.C7049l f86771h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final java.lang.String f86772i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final java.lang.String f86773j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final java.lang.String f86774k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final java.lang.String f86775m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final java.lang.String f86776n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f86779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f86780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f86781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86783g;

    static {
            z3.l r0 = new z3.l
            r1 = 1
            r2 = 2
            r3 = 3
            r6 = 0
            r4 = -1
            r5 = r4
            r0.<init>(r1, r2, r3, r4, r5, r6)
            p509z3.C7049l.f86771h = r0
            int r0 = C3.d0.f1720a
            r0 = 0
            r1 = 36
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7049l.f86772i = r0
            r0 = 1
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7049l.f86773j = r0
            r0 = 2
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7049l.f86774k = r0
            r0 = 3
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7049l.l = r0
            r0 = 4
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7049l.f86775m = r0
            r0 = 5
            java.lang.String r0 = java.lang.Integer.toString(r0, r1)
            p509z3.C7049l.f86776n = r0
            return
    }

    public C7049l(int r1, int r2, int r3, int r4, int r5, byte[] r6) {
            r0 = this;
            r0.<init>()
            r0.f86777a = r1
            r0.f86778b = r2
            r0.f86779c = r3
            r0.f86780d = r6
            r0.f86781e = r4
            r0.f86782f = r5
            return
    }

    public static java.lang.String a(int r1) {
            r0 = -1
            if (r1 == r0) goto L16
            r0 = 1
            if (r1 == r0) goto L13
            r0 = 2
            if (r1 == r0) goto L10
            java.lang.String r0 = "Undefined color range "
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
        L10:
            java.lang.String r1 = "Limited range"
            return r1
        L13:
            java.lang.String r1 = "Full range"
            return r1
        L16:
            java.lang.String r1 = "Unset color range"
            return r1
    }

    public static java.lang.String b(int r1) {
            r0 = -1
            if (r1 == r0) goto L1c
            r0 = 6
            if (r1 == r0) goto L19
            r0 = 1
            if (r1 == r0) goto L16
            r0 = 2
            if (r1 == r0) goto L13
            java.lang.String r0 = "Undefined color space "
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
        L13:
            java.lang.String r1 = "BT601"
            return r1
        L16:
            java.lang.String r1 = "BT709"
            return r1
        L19:
            java.lang.String r1 = "BT2020"
            return r1
        L1c:
            java.lang.String r1 = "Unset color space"
            return r1
    }

    public static java.lang.String c(int r1) {
            r0 = -1
            if (r1 == r0) goto L2f
            r0 = 10
            if (r1 == r0) goto L2c
            r0 = 1
            if (r1 == r0) goto L29
            r0 = 2
            if (r1 == r0) goto L26
            r0 = 3
            if (r1 == r0) goto L23
            r0 = 6
            if (r1 == r0) goto L20
            r0 = 7
            if (r1 == r0) goto L1d
            java.lang.String r0 = "Undefined color transfer "
            java.lang.String r1 = F9.c.a(r1, r0)
            return r1
        L1d:
            java.lang.String r1 = "HLG"
            return r1
        L20:
            java.lang.String r1 = "ST2084 PQ"
            return r1
        L23:
            java.lang.String r1 = "SDR SMPTE 170M"
            return r1
        L26:
            java.lang.String r1 = "sRGB"
            return r1
        L29:
            java.lang.String r1 = "Linear"
            return r1
        L2c:
            java.lang.String r1 = "Gamma 2.2"
            return r1
        L2f:
            java.lang.String r1 = "Unset color transfer"
            return r1
    }

    public static boolean e(p509z3.C7049l r4) {
            r0 = 1
            if (r4 != 0) goto L4
            return r0
        L4:
            r1 = 2
            r2 = -1
            int r3 = r4.f86777a
            if (r3 == r2) goto Le
            if (r3 == r0) goto Le
            if (r3 != r1) goto L2e
        Le:
            int r3 = r4.f86778b
            if (r3 == r2) goto L14
            if (r3 != r1) goto L2e
        L14:
            int r1 = r4.f86779c
            if (r1 == r2) goto L1b
            r3 = 3
            if (r1 != r3) goto L2e
        L1b:
            byte[] r1 = r4.f86780d
            if (r1 != 0) goto L2e
            r1 = 8
            int r3 = r4.f86782f
            if (r3 == r2) goto L27
            if (r3 != r1) goto L2e
        L27:
            int r4 = r4.f86781e
            if (r4 == r2) goto L2d
            if (r4 != r1) goto L2e
        L2d:
            return r0
        L2e:
            r4 = 0
            return r4
    }

    public static int f(int r2) {
            r0 = 1
            if (r2 == r0) goto L18
            r0 = 9
            r1 = 6
            if (r2 == r0) goto L17
            r0 = 4
            if (r2 == r0) goto L15
            r0 = 5
            if (r2 == r0) goto L15
            if (r2 == r1) goto L15
            r0 = 7
            if (r2 == r0) goto L15
            r2 = -1
            return r2
        L15:
            r2 = 2
            return r2
        L17:
            return r1
        L18:
            return r0
    }

    public static int g(int r3) {
            r0 = 1
            if (r3 == r0) goto L21
            r0 = 4
            if (r3 == r0) goto L1e
            r0 = 13
            if (r3 == r0) goto L1c
            r0 = 16
            r1 = 6
            if (r3 == r0) goto L1b
            r0 = 18
            r2 = 7
            if (r3 == r0) goto L1a
            if (r3 == r1) goto L21
            if (r3 == r2) goto L21
            r3 = -1
            return r3
        L1a:
            return r2
        L1b:
            return r1
        L1c:
            r3 = 2
            return r3
        L1e:
            r3 = 10
            return r3
        L21:
            r3 = 3
            return r3
    }

    public final boolean d() {
            r2 = this;
            int r0 = r2.f86777a
            r1 = -1
            if (r0 == r1) goto Lf
            int r0 = r2.f86778b
            if (r0 == r1) goto Lf
            int r2 = r2.f86779c
            if (r2 == r1) goto Lf
            r2 = 1
            return r2
        Lf:
            r2 = 0
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L3b
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.l> r3 = p509z3.C7049l.class
            if (r3 == r2) goto L10
            goto L3b
        L10:
            z3.l r5 = (p509z3.C7049l) r5
            int r2 = r4.f86777a
            int r3 = r5.f86777a
            if (r2 != r3) goto L3b
            int r2 = r4.f86778b
            int r3 = r5.f86778b
            if (r2 != r3) goto L3b
            int r2 = r4.f86779c
            int r3 = r5.f86779c
            if (r2 != r3) goto L3b
            byte[] r2 = r4.f86780d
            byte[] r3 = r5.f86780d
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L3b
            int r2 = r4.f86781e
            int r3 = r5.f86781e
            if (r2 != r3) goto L3b
            int r4 = r4.f86782f
            int r5 = r5.f86782f
            if (r4 != r5) goto L3b
            return r0
        L3b:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f86783g
            if (r0 != 0) goto L28
            r0 = 527(0x20f, float:7.38E-43)
            int r1 = r2.f86777a
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86778b
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.f86779c
            int r0 = r0 + r1
            int r0 = r0 * 31
            byte[] r1 = r2.f86780d
            int r1 = java.util.Arrays.hashCode(r1)
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f86781e
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f86782f
            int r1 = r1 + r0
            r2.f86783g = r1
        L28:
            int r2 = r2.f86783g
            return r2
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ColorInfo("
            r0.<init>(r1)
            int r1 = r6.f86777a
            java.lang.String r1 = b(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            int r2 = r6.f86778b
            java.lang.String r2 = a(r2)
            r0.append(r2)
            r0.append(r1)
            int r2 = r6.f86779c
            java.lang.String r2 = c(r2)
            r0.append(r2)
            r0.append(r1)
            byte[] r2 = r6.f86780d
            if (r2 == 0) goto L33
            r2 = 1
            goto L34
        L33:
            r2 = 0
        L34:
            r0.append(r2)
            r0.append(r1)
            java.lang.String r2 = "NA"
            r3 = -1
            int r4 = r6.f86781e
            if (r4 == r3) goto L53
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = "bit Luma"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            goto L54
        L53:
            r4 = r2
        L54:
            r0.append(r4)
            r0.append(r1)
            int r6 = r6.f86782f
            if (r6 == r3) goto L6f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            java.lang.String r6 = "bit Chroma"
            r1.append(r6)
            java.lang.String r2 = r1.toString()
        L6f:
            java.lang.String r6 = ")"
            java.lang.String r6 = J3.B.a(r0, r2, r6)
            return r6
    }
}
