package p507z1;

/* JADX INFO: renamed from: z1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7030s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7031t f86397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f86398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f86399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f86400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f86401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f86402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.ArrayList f86403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.ArrayList f86404h;

    public C7030s(p507z1.C7031t r20, long r21, int r23, int r24) {
            r19 = this;
            r0 = r19
            r1 = r20
            r0.<init>()
            r0.f86397a = r1
            r2 = r23
            r0.f86398b = r2
            int r2 = O1.a.j(r21)
            if (r2 != 0) goto L1a
            int r2 = O1.a.i(r21)
            if (r2 != 0) goto L1a
            goto L1f
        L1a:
            java.lang.String r2 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            F1.a.a(r2)
        L1f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r1 = r1.f86409e
            int r3 = r1.size()
            r5 = 0
            r12 = r5
            r5 = 0
            r10 = 0
        L2e:
            if (r5 >= r3) goto La4
            java.lang.Object r6 = r1.get(r5)
            z1.v r6 = (p507z1.C7033v) r6
            H1.d r14 = r6.f86417a
            int r7 = O1.a.h(r21)
            boolean r8 = O1.a.c(r21)
            if (r8 == 0) goto L54
            int r8 = O1.a.g(r21)
            r23 = r5
            double r4 = (double) r12
            double r4 = java.lang.Math.ceil(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            int r8 = r8 - r4
            if (r8 >= 0) goto L5a
            r8 = 0
            goto L5a
        L54:
            r23 = r5
            int r8 = O1.a.g(r21)
        L5a:
            r4 = 5
            long r17 = O1.b.b(r7, r8, r4)
            int r4 = r0.f86398b
            int r15 = r4 - r10
            z1.b r13 = new z1.b
            r16 = r24
            r13.<init>(r14, r15, r16, r17)
            float r4 = r13.d()
            float r4 = r4 + r12
            A1.D r5 = r13.f86340d
            int r7 = r5.f125g
            int r11 = r10 + r7
            z1.u r7 = new z1.u
            int r8 = r6.f86418b
            int r9 = r6.f86419c
            r6 = r7
            r7 = r13
            r13 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r2.add(r6)
            boolean r4 = r5.f122d
            if (r4 != 0) goto La0
            int r4 = r0.f86398b
            if (r11 != r4) goto L99
            z1.t r4 = r0.f86397a
            java.util.ArrayList r4 = r4.f86409e
            int r4 = p042bi.o.s(r4)
            r5 = r23
            if (r5 == r4) goto L9b
            goto La0
        L99:
            r5 = r23
        L9b:
            int r5 = r5 + 1
            r10 = r11
            r12 = r13
            goto L2e
        La0:
            r1 = 1
            r10 = r11
            r12 = r13
            goto La5
        La4:
            r1 = 0
        La5:
            r0.f86401e = r12
            r0.f86402f = r10
            r0.f86399c = r1
            r0.f86404h = r2
            int r1 = O1.a.h(r21)
            float r1 = (float) r1
            r0.f86400d = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r3 = r2.size()
            r1.<init>(r3)
            int r3 = r2.size()
            r4 = 0
        Lc2:
            r5 = 0
            if (r4 >= r3) goto Lfe
            java.lang.Object r6 = r2.get(r4)
            z1.u r6 = (p507z1.C7032u) r6
            z1.b r7 = r6.f86410a
            java.util.List r7 = r7.g()
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = r7.size()
            r8.<init>(r9)
            r9 = r7
            java.util.Collection r9 = (java.util.Collection) r9
            int r9 = r9.size()
            r10 = 0
        Le2:
            if (r10 >= r9) goto Lf8
            java.lang.Object r11 = r7.get(r10)
            U0.d r11 = (U0.d) r11
            if (r11 == 0) goto Lf1
            U0.d r11 = r6.a(r11)
            goto Lf2
        Lf1:
            r11 = r5
        Lf2:
            r8.add(r11)
            int r10 = r10 + 1
            goto Le2
        Lf8:
            p042bi.s.D(r8, r1)
            int r4 = r4 + 1
            goto Lc2
        Lfe:
            int r2 = r1.size()
            z1.t r3 = r0.f86397a
            java.util.List<z1.c$d<z1.A>> r3 = r3.f86406b
            int r3 = r3.size()
            if (r2 >= r3) goto L12b
            z1.t r2 = r0.f86397a
            java.util.List<z1.c$d<z1.A>> r2 = r2.f86406b
            int r2 = r2.size()
            int r3 = r1.size()
            int r2 = r2 - r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r4 = 0
        L11f:
            if (r4 >= r2) goto L127
            r3.add(r5)
            int r4 = r4 + 1
            goto L11f
        L127:
            java.util.ArrayList r1 = p042bi.v.u0(r3, r1)
        L12b:
            r0.f86403g = r1
            return
    }

    public static void i(p507z1.C7030s r10, V0.InterfaceC2557x r11, long r12, V0.e0 r14, K1.i r15, X0.f r16) {
            r11.save()
            java.util.ArrayList r10 = r10.f86404h
            int r0 = r10.size()
            r1 = 0
        La:
            if (r1 >= r0) goto L2a
            java.lang.Object r2 = r10.get(r1)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r3 = r2.f86410a
            r4 = r11
            r5 = r12
            r7 = r14
            r8 = r15
            r9 = r16
            r3.k(r4, r5, r7, r8, r9)
            z1.b r2 = r2.f86410a
            float r2 = r2.d()
            r3 = 0
            r11.a(r3, r2)
            int r1 = r1 + 1
            goto La
        L2a:
            r11.g()
            return
    }

    public static void j(p507z1.C7030s r9, V0.InterfaceC2557x r10, V0.AbstractC2555v r11, float r12, V0.e0 r13, K1.i r14, X0.f r15) {
            r10.save()
            java.util.ArrayList r0 = r9.f86404h
            int r1 = r0.size()
            r2 = 1
            if (r1 > r2) goto L11
            H1.a.i(r9, r10, r11, r12, r13, r14, r15)
            goto L93
        L11:
            boolean r1 = r11 instanceof V0.i0
            if (r1 == 0) goto L1a
            H1.a.i(r9, r10, r11, r12, r13, r14, r15)
            goto L93
        L1a:
            boolean r9 = r11 instanceof V0.d0
            if (r9 == 0) goto L97
            int r9 = r0.size()
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
            r5 = r4
        L27:
            if (r3 >= r9) goto L43
            java.lang.Object r6 = r0.get(r3)
            z1.u r6 = (p507z1.C7032u) r6
            z1.b r7 = r6.f86410a
            float r7 = r7.d()
            float r5 = r5 + r7
            z1.b r6 = r6.f86410a
            float r6 = r6.i()
            float r4 = java.lang.Math.max(r4, r6)
            int r3 = r3 + 1
            goto L27
        L43:
            V0.d0 r11 = (V0.d0) r11
            int r9 = java.lang.Float.floatToRawIntBits(r4)
            long r3 = (long) r9
            int r9 = java.lang.Float.floatToRawIntBits(r5)
            long r5 = (long) r9
            r9 = 32
            long r3 = r3 << r9
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r3 = r3 | r5
            android.graphics.Shader r3 = r11.b(r3)
            android.graphics.Matrix r4 = new android.graphics.Matrix
            r4.<init>()
            r3.getLocalMatrix(r4)
            int r5 = r0.size()
        L69:
            if (r1 >= r5) goto L93
            java.lang.Object r9 = r0.get(r1)
            r6 = r9
            z1.u r6 = (p507z1.C7032u) r6
            z1.b r9 = r6.f86410a
            V0.w r11 = new V0.w
            r11.<init>(r3)
            r9.l(r10, r11, r12, r13, r14, r15)
            z1.b r9 = r6.f86410a
            float r11 = r9.d()
            r10.a(r2, r11)
            float r9 = r9.d()
            float r9 = -r9
            r4.setTranslate(r2, r9)
            r3.setLocalMatrix(r4)
            int r1 = r1 + 1
            goto L69
        L93:
            r10.g()
            return
        L97:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
    }

    public final void a(long r8, float[] r10) {
            r7 = this;
            int r0 = p507z1.W.g(r8)
            r7.k(r0)
            int r0 = p507z1.W.f(r8)
            r7.l(r0)
            kotlin.jvm.internal.D r5 = new kotlin.jvm.internal.D
            r5.<init>()
            r0 = 0
            r5.f62967a = r0
            kotlin.jvm.internal.C r6 = new kotlin.jvm.internal.C
            r6.<init>()
            java.util.ArrayList r7 = r7.f86404h
            z1.q r1 = new z1.q
            r2 = r8
            r4 = r10
            r1.<init>(r2, r4, r5, r6)
            com.apple.android.music.library3.Q0.u(r7, r2, r1)
            return
    }

    public final float b(int r3) {
            r2 = this;
            r2.m(r3)
            java.util.ArrayList r2 = r2.f86404h
            int r0 = com.apple.android.music.library3.Q0.s(r3, r2)
            java.lang.Object r2 = r2.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r0 = r2.f86410a
            int r1 = r2.f86413d
            int r3 = r3 - r1
            A1.D r0 = r0.f86340d
            float r3 = r0.e(r3)
            float r2 = r2.f86415f
            float r3 = r3 + r2
            return r3
    }

    public final int c(int r4, boolean r5) {
            r3 = this;
            r3.m(r4)
            java.util.ArrayList r3 = r3.f86404h
            int r0 = com.apple.android.music.library3.Q0.s(r4, r3)
            java.lang.Object r3 = r3.get(r0)
            z1.u r3 = (p507z1.C7032u) r3
            z1.b r0 = r3.f86410a
            int r1 = r3.f86413d
            int r4 = r4 - r1
            A1.D r0 = r0.f86340d
            if (r5 == 0) goto L45
            android.text.Layout r5 = r0.f124f
            java.lang.ThreadLocal<A1.C> r1 = A1.F.f135a
            int r1 = r5.getEllipsisCount(r4)
            if (r1 <= 0) goto L32
            android.text.TextUtils$TruncateAt r1 = r0.f120b
            android.text.TextUtils$TruncateAt r2 = android.text.TextUtils.TruncateAt.END
            if (r1 != r2) goto L32
            int r0 = r5.getLineStart(r4)
            int r4 = r5.getEllipsisStart(r4)
            int r4 = r4 + r0
            goto L49
        L32:
            A1.o r5 = r0.c()
            android.text.Layout r0 = r5.f145a
            int r1 = r0.getLineEnd(r4)
            int r4 = r0.getLineStart(r4)
            int r4 = r5.f(r1, r4)
            goto L49
        L45:
            int r4 = r0.f(r4)
        L49:
            int r3 = r3.f86411b
            int r4 = r4 + r3
            return r4
    }

    public final int d(int r2) {
            r1 = this;
            z1.t r0 = r1.f86397a
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            java.util.ArrayList r1 = r1.f86404h
            if (r2 < r0) goto L13
            int r0 = p042bi.o.s(r1)
            goto L1b
        L13:
            if (r2 >= 0) goto L17
            r0 = 0
            goto L1b
        L17:
            int r0 = com.apple.android.music.library3.Q0.r(r2, r1)
        L1b:
            java.lang.Object r1 = r1.get(r0)
            z1.u r1 = (p507z1.C7032u) r1
            z1.b r0 = r1.f86410a
            int r2 = r1.d(r2)
            A1.D r0 = r0.f86340d
            android.text.Layout r0 = r0.f124f
            int r2 = r0.getLineForOffset(r2)
            int r1 = r1.f86413d
            int r2 = r2 + r1
            return r2
    }

    public final int e(float r3) {
            r2 = this;
            java.util.ArrayList r2 = r2.f86404h
            int r0 = com.apple.android.music.library3.Q0.t(r2, r3)
            java.lang.Object r2 = r2.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            int r0 = r2.f86412c
            int r1 = r2.f86411b
            int r0 = r0 - r1
            int r1 = r2.f86413d
            if (r0 != 0) goto L16
            return r1
        L16:
            float r0 = r2.f86415f
            float r3 = r3 - r0
            z1.b r2 = r2.f86410a
            int r3 = (int) r3
            A1.D r2 = r2.f86340d
            int r0 = r2.f126h
            int r3 = r3 - r0
            android.text.Layout r2 = r2.f124f
            int r2 = r2.getLineForVertical(r3)
            int r2 = r2 + r1
            return r2
    }

    public final float f(int r3) {
            r2 = this;
            r2.m(r3)
            java.util.ArrayList r2 = r2.f86404h
            int r0 = com.apple.android.music.library3.Q0.s(r3, r2)
            java.lang.Object r2 = r2.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r0 = r2.f86410a
            int r1 = r2.f86413d
            int r3 = r3 - r1
            A1.D r0 = r0.f86340d
            float r3 = r0.g(r3)
            float r2 = r2.f86415f
            float r3 = r3 + r2
            return r3
    }

    public final int g(long r8) {
            r7 = this;
            java.util.ArrayList r7 = r7.f86404h
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r8 & r0
            int r2 = (int) r2
            float r3 = java.lang.Float.intBitsToFloat(r2)
            int r3 = com.apple.android.music.library3.Q0.t(r7, r3)
            java.lang.Object r7 = r7.get(r3)
            z1.u r7 = (p507z1.C7032u) r7
            int r3 = r7.f86412c
            int r4 = r7.f86411b
            int r3 = r3 - r4
            if (r3 != 0) goto L20
            return r4
        L20:
            r3 = 32
            long r8 = r8 >> r3
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            float r9 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r7.f86415f
            float r9 = r9 - r2
            int r8 = java.lang.Float.floatToRawIntBits(r8)
            long r5 = (long) r8
            int r8 = java.lang.Float.floatToRawIntBits(r9)
            long r8 = (long) r8
            long r5 = r5 << r3
            long r8 = r8 & r0
            long r8 = r8 | r5
            z1.b r7 = r7.f86410a
            long r0 = r0 & r8
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = (int) r0
            A1.D r7 = r7.f86340d
            int r1 = r7.f126h
            int r0 = r0 - r1
            android.text.Layout r1 = r7.f124f
            int r0 = r1.getLineForVertical(r0)
            long r8 = r8 >> r3
            int r8 = (int) r8
            float r8 = java.lang.Float.intBitsToFloat(r8)
            r9 = -1
            float r9 = (float) r9
            float r7 = r7.b(r0)
            float r7 = r7 * r9
            float r7 = r7 + r8
            int r7 = r1.getOffsetForHorizontal(r0, r7)
            int r7 = r7 + r4
            return r7
    }

    public final long h(U0.d r11, int r12, p507z1.O r13) {
            r10 = this;
            java.util.ArrayList r10 = r10.f86404h
            float r0 = r11.f21746b
            int r0 = com.apple.android.music.library3.Q0.t(r10, r0)
            java.lang.Object r1 = r10.get(r0)
            z1.u r1 = (p507z1.C7032u) r1
            float r1 = r1.f86416g
            float r2 = r11.f21748d
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 1
            if (r1 >= 0) goto L85
            int r1 = p042bi.o.s(r10)
            if (r0 != r1) goto L1e
            goto L85
        L1e:
            int r1 = com.apple.android.music.library3.Q0.t(r10, r2)
            long r4 = p507z1.W.f86327b
        L24:
            long r6 = p507z1.W.f86327b
            boolean r2 = p507z1.W.c(r4, r6)
            if (r2 == 0) goto L45
            if (r0 > r1) goto L45
            java.lang.Object r2 = r10.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r4 = r2.f86410a
            U0.d r5 = r2.c(r11)
            long r4 = r4.h(r5, r12, r13)
            long r4 = r2.b(r4, r3)
            int r0 = r0 + 1
            goto L24
        L45:
            boolean r2 = p507z1.W.c(r4, r6)
            if (r2 == 0) goto L4c
            return r6
        L4c:
            long r8 = p507z1.W.f86327b
            boolean r2 = p507z1.W.c(r6, r8)
            if (r2 == 0) goto L6d
            if (r0 > r1) goto L6d
            java.lang.Object r2 = r10.get(r1)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r6 = r2.f86410a
            U0.d r7 = r2.c(r11)
            long r6 = r6.h(r7, r12, r13)
            long r6 = r2.b(r6, r3)
            int r1 = r1 + (-1)
            goto L4c
        L6d:
            boolean r10 = p507z1.W.c(r6, r8)
            if (r10 == 0) goto L74
            return r4
        L74:
            r10 = 32
            long r10 = r4 >> r10
            int r10 = (int) r10
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r6
            int r11 = (int) r11
            long r10 = Nj.C1727u0.d(r10, r11)
            return r10
        L85:
            java.lang.Object r10 = r10.get(r0)
            z1.u r10 = (p507z1.C7032u) r10
            z1.b r0 = r10.f86410a
            U0.d r11 = r10.c(r11)
            long r11 = r0.h(r11, r12, r13)
            long r10 = r10.b(r11, r3)
            return r10
    }

    public final void k(int r3) {
            r2 = this;
            r0 = 0
            z1.t r2 = r2.f86397a
            if (r3 < 0) goto L10
            z1.c r1 = r2.f86405a
            java.lang.String r1 = r1.f86347b
            int r1 = r1.length()
            if (r3 >= r1) goto L10
            r0 = 1
        L10:
            if (r0 != 0) goto L31
            java.lang.String r0 = "offset("
            java.lang.String r1 = ") is out of bounds [0, "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            z1.c r2 = r2.f86405a
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            r3.append(r2)
            r2 = 41
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            F1.a.a(r2)
        L31:
            return
    }

    public final void l(int r3) {
            r2 = this;
            r0 = 0
            z1.t r2 = r2.f86397a
            if (r3 < 0) goto L10
            z1.c r1 = r2.f86405a
            java.lang.String r1 = r1.f86347b
            int r1 = r1.length()
            if (r3 > r1) goto L10
            r0 = 1
        L10:
            if (r0 != 0) goto L31
            java.lang.String r0 = "offset("
            java.lang.String r1 = ") is out of bounds [0, "
            java.lang.StringBuilder r3 = J3.C1334e.c(r3, r0, r1)
            z1.c r2 = r2.f86405a
            java.lang.String r2 = r2.f86347b
            int r2 = r2.length()
            r3.append(r2)
            r2 = 93
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            F1.a.a(r2)
        L31:
            return
    }

    public final void m(int r3) {
            r2 = this;
            r0 = 0
            int r2 = r2.f86402f
            if (r3 < 0) goto L8
            if (r3 >= r2) goto L8
            r0 = 1
        L8:
            if (r0 != 0) goto L28
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "lineIndex("
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ") is out of bounds [0, "
            r0.append(r3)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            F1.a.a(r2)
        L28:
            return
    }
}
