package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44725a;

    public /* synthetic */ p(int r1) {
            r0 = this;
            r0.f44725a = r1
            r0.<init>()
            return
    }

    public static final void b(java.lang.String r9, p507z1.X r10, int r11, p308oi.l r12, H0.h r13, p506z0.InterfaceC6988n r14, int r15) {
            java.lang.String r0 = "text"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "computeDisplayText"
            kotlin.jvm.internal.l.g(r12, r0)
            r0 = -1001612013(0xffffffffc44c9d13, float:-818.4543)
            z0.q r14 = r14.i(r0)
            r0 = r15 & 6
            r1 = 2
            if (r0 != 0) goto L26
            boolean r0 = r14.O(r9)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = r1
        L24:
            r0 = r0 | r15
            goto L27
        L26:
            r0 = r15
        L27:
            r2 = r15 & 48
            if (r2 != 0) goto L37
            boolean r2 = r14.O(r10)
            if (r2 == 0) goto L34
            r2 = 32
            goto L36
        L34:
            r2 = 16
        L36:
            r0 = r0 | r2
        L37:
            r2 = r15 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L47
            boolean r1 = r14.e(r1)
            if (r1 == 0) goto L44
            r1 = 256(0x100, float:3.59E-43)
            goto L46
        L44:
            r1 = 128(0x80, float:1.8E-43)
        L46:
            r0 = r0 | r1
        L47:
            r1 = r15 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L57
            boolean r1 = r14.e(r11)
            if (r1 == 0) goto L54
            r1 = 2048(0x800, float:2.87E-42)
            goto L56
        L54:
            r1 = 1024(0x400, float:1.435E-42)
        L56:
            r0 = r0 | r1
        L57:
            r1 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L67
            boolean r1 = r14.C(r12)
            if (r1 == 0) goto L64
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L66
        L64:
            r1 = 8192(0x2000, float:1.148E-41)
        L66:
            r0 = r0 | r1
        L67:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r15
            if (r1 != 0) goto L78
            boolean r1 = r14.C(r13)
            if (r1 == 0) goto L75
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L77
        L75:
            r1 = 65536(0x10000, float:9.1835E-41)
        L77:
            r0 = r0 | r1
        L78:
            r1 = 74899(0x12493, float:1.04956E-40)
            r0 = r0 & r1
            r1 = 74898(0x12492, float:1.04954E-40)
            if (r0 != r1) goto L92
            boolean r0 = r14.j()
            if (r0 != 0) goto L88
            goto L92
        L88:
            r14.I()
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r12 = r14
            goto Lad
        L92:
            Xb.o r1 = new Xb.o
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r1.<init>(r2, r3, r4, r5, r6)
            r9 = 183373693(0xaee0f7d, float:2.2924392E-32)
            r10 = 1
            H0.h r11 = H0.i.c(r9, r10, r1, r14)
            r9 = 0
            r10 = 0
            r13 = 3072(0xc00, float:4.305E-42)
            r12 = r14
            r14 = 7
            S.C2093u.a(r9, r10, r11, r12, r13, r14)
        Lad:
            z0.S0 r9 = r12.a0()
            if (r9 == 0) goto Lc0
            r7 = r6
            r6 = r5
            r5 = r4
            r4 = r3
            r3 = r2
            Xb.n r2 = new Xb.n
            r8 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9.f85921d = r2
        Lc0:
            return
    }

    public static final void c(Wi.v r17, p173i1.x r18, long r19) {
            r0 = r18
            r1 = r19
            r3 = r17
            java.lang.Object r3 = r3.f25150c
            j1.b r3 = (p193j1.b) r3
            r3.getClass()
            boolean r4 = Oc.c.e(r0)
            r5 = 0
            r7 = 0
            r8 = 0
            j1.d r9 = r3.f59983b
            j1.d r10 = r3.f59982a
            if (r4 == 0) goto L2b
            j1.a[] r4 = r10.f59990d
            p242la.C5335f0.y(r4, r7)
            r10.f59991e = r8
            j1.a[] r4 = r9.f59990d
            p242la.C5335f0.y(r4, r7)
            r9.f59991e = r8
            r3.f59984c = r5
        L2b:
            boolean r4 = Oc.c.g(r0)
            long r11 = r0.f59532b
            if (r4 != 0) goto L6a
            java.util.ArrayList r4 = r0.f59541k
            if (r4 != 0) goto L39
            bi.x r4 = p042bi.x.f36258a
        L39:
            r13 = r4
            java.util.Collection r13 = (java.util.Collection) r13
            int r13 = r13.size()
            r14 = r8
        L41:
            if (r14 >= r13) goto L5e
            java.lang.Object r15 = r4.get(r14)
            i1.e r15 = (p173i1.C5048e) r15
            long r5 = r15.f59479a
            r16 = r9
            long r8 = r15.f59481c
            long r8 = U0.c.f(r8, r1)
            r3.a(r5, r8)
            int r14 = r14 + 1
            r9 = r16
            r5 = 0
            r8 = 0
            goto L41
        L5e:
            r16 = r9
            long r4 = r0.l
            long r1 = U0.c.f(r4, r1)
            r3.a(r11, r1)
            goto L6c
        L6a:
            r16 = r9
        L6c:
            boolean r0 = Oc.c.g(r0)
            if (r0 == 0) goto L91
            long r0 = r3.f59984c
            long r0 = r11 - r0
            r4 = 40
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L91
            j1.a[] r0 = r10.f59990d
            p242la.C5335f0.y(r0, r7)
            r0 = 0
            r10.f59991e = r0
            r1 = r16
            j1.a[] r2 = r1.f59990d
            p242la.C5335f0.y(r2, r7)
            r1.f59991e = r0
            r0 = 0
            r3.f59984c = r0
        L91:
            r3.f59984c = r11
            return
    }

    public static boolean d(p215k2.t r4, p215k2.t r5) {
            r0 = 1
            if (r4 != 0) goto L6
            if (r5 != 0) goto L6
            return r0
        L6:
            r1 = 0
            if (r4 == 0) goto L5c
            if (r5 != 0) goto Lc
            goto L5c
        Lc:
            java.lang.String r2 = r4.f61833d
            java.lang.String r3 = r5.f61833d
            if (r2 != 0) goto L57
            if (r3 == 0) goto L15
            goto L57
        L15:
            java.lang.CharSequence r2 = r4.f61830a
            java.lang.String r2 = java.util.Objects.toString(r2)
            java.lang.CharSequence r3 = r5.f61830a
            java.lang.String r3 = java.util.Objects.toString(r3)
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L56
            java.lang.String r2 = r4.f61832c
            java.lang.String r3 = r5.f61832c
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 == 0) goto L56
            boolean r2 = r4.f61834e
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            boolean r3 = r5.f61834e
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L56
            boolean r4 = r4.f61835f
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            boolean r5 = r5.f61835f
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L56
            return r0
        L56:
            return r1
        L57:
            boolean r4 = java.util.Objects.equals(r2, r3)
            return r4
        L5c:
            return r1
    }

    public static void e(java.io.Reader r3, java.io.Writer r4) {
            r0 = 8192(0x2000, float:1.148E-41)
            char[] r0 = new char[r0]
            int r1 = r3.read(r0)
        L8:
            if (r1 < 0) goto L13
            r2 = 0
            r4.write(r0, r2, r1)
            int r1 = r3.read(r0)
            goto L8
        L13:
            return
    }

    public static final float f(float[] r5, float[] r6) {
            int r0 = r5.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto Le
            r3 = r5[r2]
            r4 = r6[r2]
            float r3 = r3 * r4
            float r1 = r1 + r3
            int r2 = r2 + 1
            goto L3
        Le:
            return r1
    }

    public static final androidx.fragment.app.ComponentCallbacksC2867o g(android.view.View r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            androidx.fragment.app.o r0 = androidx.fragment.app.G.F(r3)
            if (r0 == 0) goto Lc
            return r0
        Lc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "View "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " does not have a Fragment set"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static int h(p215k2.t r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.lang.String r0 = r3.f61833d
            if (r0 == 0) goto Ld
            int r3 = r0.hashCode()
            return r3
        Ld:
            boolean r0 = r3.f61834e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r3.f61835f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.CharSequence r2 = r3.f61830a
            java.lang.String r3 = r3.f61832c
            java.lang.Object[] r3 = new java.lang.Object[]{r2, r3, r0, r1}
            int r3 = java.util.Objects.hash(r3)
            return r3
    }

    public static final K1.g i(p507z1.Q r4, int r5) {
            z1.P r0 = r4.f86313a
            z1.c r1 = r0.f86303a
            java.lang.String r1 = r1.f86347b
            int r1 = r1.length()
            if (r1 != 0) goto Ld
            goto L35
        Ld:
            z1.s r1 = r4.f86314b
            int r2 = r1.d(r5)
            if (r5 == 0) goto L1d
            int r3 = r5 + (-1)
            int r3 = r1.d(r3)
            if (r2 == r3) goto L30
        L1d:
            z1.c r0 = r0.f86303a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            if (r5 == r0) goto L35
            int r0 = r5 + 1
            int r0 = r1.d(r0)
            if (r2 == r0) goto L30
            goto L35
        L30:
            K1.g r4 = r4.a(r5)
            return r4
        L35:
            K1.g r4 = r4.i(r5)
            return r4
    }

    public static final boolean j(android.text.Spanned r2, java.lang.Class r3) {
            int r0 = r2.length()
            r1 = -1
            int r3 = r2.nextSpanTransition(r1, r0, r3)
            int r2 = r2.length()
            if (r3 == r2) goto L11
            r2 = 1
            return r2
        L11:
            r2 = 0
            return r2
    }

    public static final boolean k(float[] r5) {
            int r0 = r5.length
            r1 = 16
            r2 = 0
            if (r0 >= r1) goto L7
            return r2
        L7:
            r0 = r5[r2]
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L82
            r0 = 1
            r3 = r5[r0]
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 2
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 3
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 4
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 5
            r3 = r5[r3]
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 6
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 7
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 8
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 9
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 10
            r3 = r5[r3]
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 11
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 12
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 13
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 14
            r3 = r5[r3]
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 != 0) goto L82
            r3 = 15
            r5 = r5[r3]
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 != 0) goto L82
            return r0
        L82:
            return r2
    }

    public static float l(float r1, p425ui.a r2, p258m7.i r3, boolean r4) {
            java.lang.String r0 = "curve"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L43
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L43
            if (r4 == 0) goto L1f
            r4 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 > 0) goto L1c
            float r1 = r1 * r0
            goto L1f
        L1c:
            float r1 = r1 * r0
            float r1 = r0 - r1
        L1f:
            float r1 = r3.a(r1)
            float r3 = r2.f76975b
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            float r3 = r3.floatValue()
            float r2 = r2.f76974a
            java.lang.Float r4 = java.lang.Float.valueOf(r2)
            float r4 = r4.floatValue()
            float r3 = r3 - r4
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            float r2 = r2.floatValue()
            float r1 = r1 * r3
            float r1 = r1 + r2
            return r1
        L43:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "CurveMap.map() - Luminance value must be in range 0.0-1.0, got "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static final void m(float[] r16, float[] r17, int r18, float[] r19) {
            r0 = r18
            if (r0 != 0) goto L9
            java.lang.String r1 = "At least one point must be provided"
            p234l1.a.a(r1)
        L9:
            r1 = 2
            if (r1 < r0) goto Le
            int r1 = r0 + (-1)
        Le:
            int r2 = r1 + 1
            float[][] r3 = new float[r2][]
            r4 = 0
            r5 = r4
        L14:
            if (r5 >= r2) goto L1d
            float[] r6 = new float[r0]
            r3[r5] = r6
            int r5 = r5 + 1
            goto L14
        L1d:
            r5 = r4
        L1e:
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r5 >= r0) goto L3c
            r7 = r3[r4]
            r7[r5] = r6
            r6 = 1
        L27:
            if (r6 >= r2) goto L39
            int r7 = r6 + (-1)
            r7 = r3[r7]
            r7 = r7[r5]
            r8 = r16[r5]
            float r7 = r7 * r8
            r8 = r3[r6]
            r8[r5] = r7
            int r6 = r6 + 1
            goto L27
        L39:
            int r5 = r5 + 1
            goto L1e
        L3c:
            float[][] r5 = new float[r2][]
            r7 = r4
        L3f:
            if (r7 >= r2) goto L48
            float[] r8 = new float[r0]
            r5[r7] = r8
            int r7 = r7 + 1
            goto L3f
        L48:
            float[][] r7 = new float[r2][]
            r8 = r4
        L4b:
            if (r8 >= r2) goto L54
            float[] r9 = new float[r2]
            r7[r8] = r9
            int r8 = r8 + 1
            goto L4b
        L54:
            r8 = r4
        L55:
            if (r8 >= r2) goto Lb8
            r9 = r5[r8]
            r10 = r3[r8]
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.l.g(r10, r11)
            java.lang.String r11 = "destination"
            kotlin.jvm.internal.l.g(r9, r11)
            java.lang.System.arraycopy(r10, r4, r9, r4, r0)
            r10 = r4
        L69:
            if (r10 >= r8) goto L82
            r11 = r5[r10]
            float r12 = f(r9, r11)
            r13 = r4
        L72:
            if (r13 >= r0) goto L7f
            r14 = r9[r13]
            r15 = r11[r13]
            float r15 = r15 * r12
            float r14 = r14 - r15
            r9[r13] = r14
            int r13 = r13 + 1
            goto L72
        L7f:
            int r10 = r10 + 1
            goto L69
        L82:
            float r10 = f(r9, r9)
            double r10 = (double) r10
            double r10 = java.lang.Math.sqrt(r10)
            float r10 = (float) r10
            r11 = 897988541(0x358637bd, float:1.0E-6)
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 >= 0) goto L94
            r10 = r11
        L94:
            float r10 = r6 / r10
            r11 = r4
        L97:
            if (r11 >= r0) goto La1
            r12 = r9[r11]
            float r12 = r12 * r10
            r9[r11] = r12
            int r11 = r11 + 1
            goto L97
        La1:
            r10 = r7[r8]
            r11 = r4
        La4:
            if (r11 >= r2) goto Lb5
            if (r11 >= r8) goto Laa
            r12 = 0
            goto Lb0
        Laa:
            r12 = r3[r11]
            float r12 = f(r9, r12)
        Lb0:
            r10[r11] = r12
            int r11 = r11 + 1
            goto La4
        Lb5:
            int r8 = r8 + 1
            goto L55
        Lb8:
            r0 = r1
        Lb9:
            r2 = -1
            if (r2 >= r0) goto Lde
            r2 = r5[r0]
            r3 = r17
            float r2 = f(r2, r3)
            r4 = r7[r0]
            int r6 = r0 + 1
            if (r6 > r1) goto Ld6
            r8 = r1
        Lcb:
            r9 = r4[r8]
            r10 = r19[r8]
            float r9 = r9 * r10
            float r2 = r2 - r9
            if (r8 == r6) goto Ld6
            int r8 = r8 + (-1)
            goto Lcb
        Ld6:
            r4 = r4[r0]
            float r2 = r2 / r4
            r19[r0] = r2
            int r0 = r0 + (-1)
            goto Lb9
        Lde:
            return
    }

    public static final java.lang.String n(java.io.Reader r1) {
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            e(r1, r0)
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public static final boolean o(androidx.paging.o0 r4, androidx.paging.o0 r5, T4.D r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "loadType"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 1
            if (r5 != 0) goto Le
            return r0
        Le:
            boolean r1 = r5 instanceof androidx.paging.o0.b
            if (r1 == 0) goto L17
            boolean r1 = r4 instanceof androidx.paging.o0.a
            if (r1 == 0) goto L17
            return r0
        L17:
            boolean r1 = r4 instanceof androidx.paging.o0.b
            r2 = 0
            if (r1 == 0) goto L21
            boolean r1 = r5 instanceof androidx.paging.o0.a
            if (r1 == 0) goto L21
            return r2
        L21:
            int r1 = r4.f32833c
            int r3 = r5.f32833c
            if (r1 == r3) goto L28
            return r0
        L28:
            int r1 = r4.f32834d
            int r3 = r5.f32834d
            if (r1 == r3) goto L2f
            return r0
        L2f:
            int r5 = r5.a(r6)
            int r4 = r4.a(r6)
            if (r5 > r4) goto L3a
            return r2
        L3a:
            return r0
    }

    public static final java.lang.String p(Ei.InterfaceC1072e r1, java.lang.String r2) {
            java.lang.String r0 = "classDescriptor"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "jvmDescriptor"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = Di.c.f2901a
            dj.c r0 = p232kj.d.g(r1)
            dj.d r0 = r0.f56897a
            dj.b r0 = Di.c.f(r0)
            if (r0 == 0) goto L1d
            java.lang.String r1 = p249lj.b.e(r0)
            goto L23
        L1d:
            Wi.C r0 = Wi.C.f25069a
            java.lang.String r1 = Bd.c.h(r1, r0)
        L23:
            java.lang.String r0 = "internalName"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r1 = 46
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = r0.toString()
            return r1
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f44725a
            switch(r2) {
                case 2: goto L17;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.i()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        L17:
            com.google.android.gms.internal.measurement.R5 r2 = com.google.android.gms.internal.measurement.R5.f53591b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.Q5 r2 = (com.google.android.gms.internal.measurement.Q5) r2
            boolean r2 = r2.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
