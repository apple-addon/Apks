package V0;

/* JADX INFO: renamed from: V0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C2558y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f23304b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f23305c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f23306d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f23307e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f23308f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f23309g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f23310h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f23311i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f23312j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f23313a;

    /* JADX INFO: renamed from: V0.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static long a(float r5, float r6, float r7) {
                int r0 = V0.C2558y.f23312j
                W0.o r0 = W0.e.f24666e
                r1 = 0
                int r2 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                r3 = 1065353216(0x3f800000, float:1.0)
                if (r2 > 0) goto L22
                r2 = 1135869952(0x43b40000, float:360.0)
                int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
                if (r2 > 0) goto L22
                int r2 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
                if (r2 > 0) goto L22
                int r2 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r2 > 0) goto L22
                int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                if (r1 > 0) goto L22
                int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r1 > 0) goto L22
                goto L46
            L22:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "HSL ("
                r1.<init>(r2)
                r1.append(r5)
                java.lang.String r2 = ", "
                r1.append(r2)
                r1.append(r6)
                r1.append(r2)
                r1.append(r7)
                java.lang.String r2 = ") must be in range (0..360, 0..1, 0..1)"
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                V0.Q.a(r1)
            L46:
                r1 = 0
                float r1 = b(r1, r5, r6, r7)
                r2 = 8
                float r2 = b(r2, r5, r6, r7)
                r4 = 4
                float r5 = b(r4, r5, r6, r7)
                long r5 = F3.m.b(r1, r2, r5, r3, r0)
                return r5
        }

        public static float b(int r2, float r3, float r4, float r5) {
                float r2 = (float) r2
                r0 = 1106247680(0x41f00000, float:30.0)
                float r3 = r3 / r0
                float r3 = r3 + r2
                r2 = 1094713344(0x41400000, float:12.0)
                float r3 = r3 % r2
                r2 = 1065353216(0x3f800000, float:1.0)
                float r0 = r2 - r5
                float r0 = java.lang.Math.min(r5, r0)
                float r0 = r0 * r4
                r4 = 3
                float r4 = (float) r4
                float r4 = r3 - r4
                r1 = 9
                float r1 = (float) r1
                float r1 = r1 - r3
                float r2 = java.lang.Math.min(r1, r2)
                float r2 = java.lang.Math.min(r4, r2)
                r3 = -1082130432(0xffffffffbf800000, float:-1.0)
                float r2 = java.lang.Math.max(r3, r2)
                float r2 = r2 * r0
                float r5 = r5 - r2
                return r5
        }
    }

    static {
            r0 = 4278190080(0xff000000, double:2.113706745E-314)
            long r0 = F3.m.e(r0)
            V0.C2558y.f23304b = r0
            r0 = 4282664004(0xff444444, double:2.115917157E-314)
            F3.m.e(r0)
            r0 = 4287137928(0xff888888, double:2.118127569E-314)
            long r0 = F3.m.e(r0)
            V0.C2558y.f23305c = r0
            r0 = 4291611852(0xffcccccc, double:2.1203379814E-314)
            long r0 = F3.m.e(r0)
            V0.C2558y.f23306d = r0
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = F3.m.e(r0)
            V0.C2558y.f23307e = r0
            r0 = 4294901760(0xffff0000, double:2.121963412E-314)
            long r0 = F3.m.e(r0)
            V0.C2558y.f23308f = r0
            r0 = 4278255360(0xff00ff00, double:2.1137389975E-314)
            F3.m.e(r0)
            r0 = 4278190335(0xff0000ff, double:2.113706871E-314)
            long r0 = F3.m.e(r0)
            V0.C2558y.f23309g = r0
            r0 = 4294967040(0xffffff00, double:2.1219956645E-314)
            F3.m.e(r0)
            r0 = 4278255615(0xff00ffff, double:2.1137391235E-314)
            F3.m.e(r0)
            r0 = 4294902015(0xffff00ff, double:2.121963538E-314)
            F3.m.e(r0)
            r0 = 0
            long r0 = F3.m.c(r0)
            V0.C2558y.f23310h = r0
            W0.o r0 = W0.e.f24681u
            r1 = 0
            long r0 = F3.m.b(r1, r1, r1, r1, r0)
            V0.C2558y.f23311i = r0
            return
    }

    public /* synthetic */ C2558y(long r1) {
            r0 = this;
            r0.<init>()
            r0.f23313a = r1
            return
    }

    public static final long a(long r4, W0.c r6) {
            W0.c r0 = f(r4)
            int r1 = r0.f24661c
            int r2 = r6.f24661c
            r3 = r1 | r2
            if (r3 >= 0) goto L11
            W0.g r6 = W0.d.d(r0, r6)
            goto L26
        L11:
            F.B<W0.g> r3 = W0.h.f24692a
            int r2 = r2 << 6
            r1 = r1 | r2
            java.lang.Object r2 = r3.b(r1)
            if (r2 != 0) goto L23
            W0.g r2 = W0.d.d(r0, r6)
            r3.i(r1, r2)
        L23:
            r6 = r2
            W0.g r6 = (W0.g) r6
        L26:
            long r4 = r6.a(r4)
            return r4
    }

    public static long b(long r3, float r5) {
            float r0 = h(r3)
            float r1 = g(r3)
            float r2 = e(r3)
            W0.c r3 = f(r3)
            long r3 = F3.m.b(r0, r1, r2, r5, r3)
            return r3
    }

    public static final boolean c(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public static final float d(long r4) {
            r0 = 63
            long r0 = r0 & r4
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r0 = 56
            long r4 = r4 >>> r0
            r0 = 255(0xff, double:1.26E-321)
            long r4 = r4 & r0
            double r4 = E1.M.t(r4)
            float r4 = (float) r4
            r5 = 1132396544(0x437f0000, float:255.0)
        L16:
            float r4 = r4 / r5
            return r4
        L18:
            r0 = 6
            long r4 = r4 >>> r0
            r0 = 1023(0x3ff, double:5.054E-321)
            long r4 = r4 & r0
            double r4 = E1.M.t(r4)
            float r4 = (float) r4
            r5 = 1149222912(0x447fc000, float:1023.0)
            goto L16
    }

    public static final float e(long r5) {
            r0 = 63
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r0 = 32
            long r5 = r5 >>> r0
            r0 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r0
            double r5 = E1.M.t(r5)
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            return r5
        L18:
            r0 = 16
            long r5 = r5 >>> r0
            r1 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r1
            int r5 = (int) r5
            short r5 = (short) r5
            r6 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r5
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r5
            int r6 = r6 >>> 10
            r2 = 31
            r6 = r6 & r2
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            if (r6 != 0) goto L46
            if (r5 == 0) goto L43
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = r5 + r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = V0.H.f23181a
            float r5 = r5 - r6
            if (r1 != 0) goto L41
            return r5
        L41:
            float r5 = -r5
            return r5
        L43:
            r5 = 0
            r6 = r5
            goto L58
        L46:
            int r5 = r5 << 13
            if (r6 != r2) goto L55
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == 0) goto L51
            r2 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 | r2
        L51:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L58
        L55:
            int r6 = r6 + 112
            goto L51
        L58:
            int r0 = r1 << 16
            int r5 = r5 << 23
            r5 = r5 | r0
            r5 = r5 | r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            return r5
    }

    public static final W0.c f(long r2) {
            float[] r0 = W0.e.f24662a
            r0 = 63
            long r2 = r2 & r0
            int r2 = (int) r2
            W0.c[] r3 = W0.e.f24684y
            r2 = r3[r2]
            return r2
    }

    public static final float g(long r5) {
            r0 = 63
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L18
            r0 = 40
            long r5 = r5 >>> r0
            r0 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r0
            double r5 = E1.M.t(r5)
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            return r5
        L18:
            r0 = 32
            long r5 = r5 >>> r0
            r0 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r0
            int r5 = (int) r5
            short r5 = (short) r5
            r6 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r5
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r5
            int r6 = r6 >>> 10
            r1 = 31
            r6 = r6 & r1
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            if (r6 != 0) goto L46
            if (r5 == 0) goto L43
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = r5 + r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = V0.H.f23181a
            float r5 = r5 - r6
            if (r0 != 0) goto L41
            return r5
        L41:
            float r5 = -r5
            return r5
        L43:
            r5 = 0
            r6 = r5
            goto L58
        L46:
            int r5 = r5 << 13
            if (r6 != r1) goto L55
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == 0) goto L51
            r1 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 | r1
        L51:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L58
        L55:
            int r6 = r6 + 112
            goto L51
        L58:
            int r0 = r0 << 16
            int r5 = r5 << 23
            r5 = r5 | r0
            r5 = r5 | r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            return r5
    }

    public static final float h(long r5) {
            r0 = 63
            long r0 = r0 & r5
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 48
            if (r0 != 0) goto L18
            long r5 = r5 >>> r1
            r0 = 255(0xff, double:1.26E-321)
            long r5 = r5 & r0
            double r5 = E1.M.t(r5)
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            return r5
        L18:
            long r5 = r5 >>> r1
            r0 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r0
            int r5 = (int) r5
            short r5 = (short) r5
            r6 = 65535(0xffff, float:9.1834E-41)
            r6 = r6 & r5
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r5
            int r6 = r6 >>> 10
            r1 = 31
            r6 = r6 & r1
            r5 = r5 & 1023(0x3ff, float:1.434E-42)
            if (r6 != 0) goto L44
            if (r5 == 0) goto L41
            r6 = 1056964608(0x3f000000, float:0.5)
            int r5 = r5 + r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            float r6 = V0.H.f23181a
            float r5 = r5 - r6
            if (r0 != 0) goto L3f
            return r5
        L3f:
            float r5 = -r5
            return r5
        L41:
            r5 = 0
            r6 = r5
            goto L56
        L44:
            int r5 = r5 << 13
            if (r6 != r1) goto L53
            r6 = 255(0xff, float:3.57E-43)
            if (r5 == 0) goto L4f
            r1 = 4194304(0x400000, float:5.877472E-39)
            r5 = r5 | r1
        L4f:
            r4 = r6
            r6 = r5
            r5 = r4
            goto L56
        L53:
            int r6 = r6 + 112
            goto L4f
        L56:
            int r0 = r0 << 16
            int r5 = r5 << 23
            r5 = r5 | r0
            r5 = r5 | r6
            float r5 = java.lang.Float.intBitsToFloat(r5)
            return r5
    }

    public static java.lang.String i(long r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Color("
            r0.<init>(r1)
            float r1 = h(r3)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            float r2 = g(r3)
            r0.append(r2)
            r0.append(r1)
            float r2 = e(r3)
            r0.append(r2)
            r0.append(r1)
            float r2 = d(r3)
            r0.append(r2)
            r0.append(r1)
            W0.c r3 = f(r3)
            java.lang.String r3 = r3.f24659a
            r4 = 41
            java.lang.String r3 = H.C1151a.f(r0, r3, r4)
            return r3
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof V0.C2558y
            if (r0 != 0) goto L5
            goto Lf
        L5:
            V0.y r3 = (V0.C2558y) r3
            long r0 = r3.f23313a
            long r2 = r2.f23313a
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L11
        Lf:
            r2 = 0
            return r2
        L11:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r2 = this;
            long r0 = r2.f23313a
            int r2 = java.lang.Long.hashCode(r0)
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            long r0 = r2.f23313a
            java.lang.String r2 = i(r0)
            return r2
    }
}
