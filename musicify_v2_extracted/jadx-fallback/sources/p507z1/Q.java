package p507z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.P f86313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.C7030s f86314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f86316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f86317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f86318f;

    public Q(p507z1.P r1, p507z1.C7030s r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f86313a = r1
            r0.f86314b = r2
            r0.f86315c = r3
            java.util.ArrayList r1 = r2.f86404h
            boolean r3 = r1.isEmpty()
            r4 = 0
            if (r3 == 0) goto L14
            r3 = r4
            goto L21
        L14:
            r3 = 0
            java.lang.Object r3 = r1.get(r3)
            z1.u r3 = (p507z1.C7032u) r3
            z1.b r3 = r3.f86410a
            float r3 = r3.c()
        L21:
            r0.f86316d = r3
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L2a
            goto L3a
        L2a:
            java.lang.Object r1 = p042bi.v.l0(r1)
            z1.u r1 = (p507z1.C7032u) r1
            z1.b r3 = r1.f86410a
            float r3 = r3.f()
            float r1 = r1.f86415f
            float r4 = r3 + r1
        L3a:
            r0.f86317e = r4
            java.util.ArrayList r1 = r2.f86403g
            r0.f86318f = r1
            return
    }

    public final K1.g a(int r2) {
            r1 = this;
            z1.s r1 = r1.f86314b
            r1.l(r2)
            z1.t r0 = r1.f86397a
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            java.util.ArrayList r1 = r1.f86404h
            if (r2 != r0) goto L18
            int r0 = p042bi.o.s(r1)
            goto L1c
        L18:
            int r0 = com.apple.android.music.library3.Q0.r(r2, r1)
        L1c:
            java.lang.Object r1 = r1.get(r0)
            z1.u r1 = (p507z1.C7032u) r1
            z1.b r0 = r1.f86410a
            int r1 = r1.d(r2)
            K1.g r1 = r0.b(r1)
            return r1
    }

    public final U0.d b(int r9) {
            r8 = this;
            z1.s r8 = r8.f86314b
            r8.k(r9)
            java.util.ArrayList r8 = r8.f86404h
            int r0 = com.apple.android.music.library3.Q0.r(r9, r8)
            java.lang.Object r8 = r8.get(r0)
            z1.u r8 = (p507z1.C7032u) r8
            z1.b r0 = r8.f86410a
            int r9 = r8.d(r9)
            java.lang.CharSequence r1 = r0.f86341e
            if (r9 < 0) goto L22
            int r2 = r1.length()
            if (r9 >= r2) goto L22
            goto L3d
        L22:
            java.lang.String r2 = "offset("
            java.lang.String r3 = ") is out of bounds [0,"
            java.lang.StringBuilder r2 = J3.C1334e.c(r9, r2, r3)
            int r1 = r1.length()
            r2.append(r1)
            r1 = 41
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            F1.a.a(r1)
        L3d:
            A1.D r0 = r0.f86340d
            android.text.Layout r1 = r0.f124f
            int r2 = r1.getLineForOffset(r9)
            float r3 = r0.g(r2)
            float r4 = r0.e(r2)
            int r2 = r1.getParagraphDirection(r2)
            r5 = 1
            r6 = 0
            if (r2 != r5) goto L57
            r2 = r5
            goto L58
        L57:
            r2 = r6
        L58:
            boolean r1 = r1.isRtlCharAt(r9)
            if (r2 == 0) goto L6a
            if (r1 != 0) goto L6a
            float r1 = r0.h(r9, r6)
            int r9 = r9 + r5
            float r9 = r0.h(r9, r5)
            goto L90
        L6a:
            if (r2 == 0) goto L7b
            if (r1 == 0) goto L7b
            float r1 = r0.i(r9, r6)
            int r9 = r9 + r5
            float r9 = r0.i(r9, r5)
        L77:
            r7 = r1
            r1 = r9
            r9 = r7
            goto L90
        L7b:
            if (r1 == 0) goto L87
            float r1 = r0.h(r9, r6)
            int r9 = r9 + r5
            float r9 = r0.h(r9, r5)
            goto L77
        L87:
            float r1 = r0.i(r9, r6)
            int r9 = r9 + r5
            float r9 = r0.i(r9, r5)
        L90:
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>(r1, r3, r9, r4)
            U0.d r9 = new U0.d
            float r1 = r0.left
            float r2 = r0.top
            float r3 = r0.right
            float r0 = r0.bottom
            r9.<init>(r1, r2, r3, r0)
            U0.d r8 = r8.a(r9)
            return r8
    }

    public final U0.d c(int r5) {
            r4 = this;
            z1.s r4 = r4.f86314b
            r4.l(r5)
            z1.t r0 = r4.f86397a
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            java.util.ArrayList r4 = r4.f86404h
            if (r5 != r0) goto L18
            int r0 = p042bi.o.s(r4)
            goto L1c
        L18:
            int r0 = com.apple.android.music.library3.Q0.r(r5, r4)
        L1c:
            java.lang.Object r4 = r4.get(r0)
            z1.u r4 = (p507z1.C7032u) r4
            z1.b r0 = r4.f86410a
            int r5 = r4.d(r5)
            java.lang.CharSequence r1 = r0.f86341e
            if (r5 < 0) goto L33
            int r2 = r1.length()
            if (r5 > r2) goto L33
            goto L4e
        L33:
            java.lang.String r2 = "offset("
            java.lang.String r3 = ") is out of bounds [0,"
            java.lang.StringBuilder r2 = J3.C1334e.c(r5, r2, r3)
            int r1 = r1.length()
            r2.append(r1)
            r1 = 93
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            F1.a.a(r1)
        L4e:
            A1.D r0 = r0.f86340d
            r1 = 0
            float r1 = r0.h(r5, r1)
            android.text.Layout r2 = r0.f124f
            int r5 = r2.getLineForOffset(r5)
            U0.d r2 = new U0.d
            float r3 = r0.g(r5)
            float r5 = r0.e(r5)
            r2.<init>(r1, r3, r1, r5)
            U0.d r4 = r4.a(r2)
            return r4
    }

    public final boolean d() {
            r5 = this;
            r0 = 32
            long r1 = r5.f86315c
            long r3 = r1 >> r0
            int r0 = (int) r3
            float r0 = (float) r0
            z1.s r5 = r5.f86314b
            float r3 = r5.f86400d
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L11
            goto L27
        L11:
            boolean r0 = r5.f86399c
            if (r0 != 0) goto L27
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r1 & r3
            int r0 = (int) r0
            float r0 = (float) r0
            float r5 = r5.f86401e
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 >= 0) goto L25
            goto L27
        L25:
            r5 = 0
            return r5
        L27:
            r5 = 1
            return r5
    }

    public final float e(int r2, boolean r3) {
            r1 = this;
            z1.s r1 = r1.f86314b
            r1.l(r2)
            z1.t r0 = r1.f86397a
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            java.util.ArrayList r1 = r1.f86404h
            if (r2 != r0) goto L18
            int r0 = p042bi.o.s(r1)
            goto L1c
        L18:
            int r0 = com.apple.android.music.library3.Q0.r(r2, r1)
        L1c:
            java.lang.Object r1 = r1.get(r0)
            z1.u r1 = (p507z1.C7032u) r1
            z1.b r0 = r1.f86410a
            int r1 = r1.d(r2)
            float r1 = r0.e(r1, r3)
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L46
        L3:
            boolean r0 = r5 instanceof p507z1.Q
            if (r0 != 0) goto L8
            goto L48
        L8:
            z1.Q r5 = (p507z1.Q) r5
            z1.P r0 = r5.f86313a
            z1.P r1 = r4.f86313a
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L15
            goto L48
        L15:
            z1.s r0 = r4.f86314b
            z1.s r1 = r5.f86314b
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L20
            goto L48
        L20:
            long r0 = r4.f86315c
            long r2 = r5.f86315c
            boolean r0 = O1.l.b(r0, r2)
            if (r0 != 0) goto L2b
            goto L48
        L2b:
            float r0 = r4.f86316d
            float r1 = r5.f86316d
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L48
            float r0 = r4.f86317e
            float r1 = r5.f86317e
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L48
            java.util.ArrayList r4 = r4.f86318f
            java.util.ArrayList r5 = r5.f86318f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L46
            goto L48
        L46:
            r4 = 1
            return r4
        L48:
            r4 = 0
            return r4
    }

    public final float f(int r3) {
            r2 = this;
            z1.s r2 = r2.f86314b
            r2.m(r3)
            java.util.ArrayList r2 = r2.f86404h
            int r0 = com.apple.android.music.library3.Q0.s(r3, r2)
            java.lang.Object r2 = r2.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r0 = r2.f86410a
            int r2 = r2.f86413d
            int r3 = r3 - r2
            A1.D r2 = r0.f86340d
            android.text.Layout r0 = r2.f124f
            float r0 = r0.getLineLeft(r3)
            int r1 = r2.f125g
            int r1 = r1 + (-1)
            if (r3 != r1) goto L27
            float r2 = r2.f128j
            goto L28
        L27:
            r2 = 0
        L28:
            float r0 = r0 + r2
            return r0
    }

    public final float g(int r3) {
            r2 = this;
            z1.s r2 = r2.f86314b
            r2.m(r3)
            java.util.ArrayList r2 = r2.f86404h
            int r0 = com.apple.android.music.library3.Q0.s(r3, r2)
            java.lang.Object r2 = r2.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r0 = r2.f86410a
            int r2 = r2.f86413d
            int r3 = r3 - r2
            A1.D r2 = r0.f86340d
            android.text.Layout r0 = r2.f124f
            float r0 = r0.getLineRight(r3)
            int r1 = r2.f125g
            int r1 = r1 + (-1)
            if (r3 != r1) goto L27
            float r2 = r2.f129k
            goto L28
        L27:
            r2 = 0
        L28:
            float r0 = r0 + r2
            return r0
    }

    public final int h(int r3) {
            r2 = this;
            z1.s r2 = r2.f86314b
            r2.m(r3)
            java.util.ArrayList r2 = r2.f86404h
            int r0 = com.apple.android.music.library3.Q0.s(r3, r2)
            java.lang.Object r2 = r2.get(r0)
            z1.u r2 = (p507z1.C7032u) r2
            z1.b r0 = r2.f86410a
            int r1 = r2.f86413d
            int r3 = r3 - r1
            A1.D r0 = r0.f86340d
            android.text.Layout r0 = r0.f124f
            int r3 = r0.getLineStart(r3)
            int r2 = r2.f86411b
            int r3 = r3 + r2
            return r3
    }

    public final int hashCode() {
            r5 = this;
            z1.P r0 = r5.f86313a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z1.s r2 = r5.f86314b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f86315c
            int r0 = F9.h.b(r2, r1, r3)
            float r2 = r5.f86316d
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r5.f86317e
            int r0 = F9.g.b(r2, r0, r1)
            java.util.ArrayList r5 = r5.f86318f
            int r5 = r5.hashCode()
            int r5 = r5 + r0
            return r5
    }

    public final K1.g i(int r2) {
            r1 = this;
            z1.s r1 = r1.f86314b
            r1.l(r2)
            z1.t r0 = r1.f86397a
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            java.util.ArrayList r1 = r1.f86404h
            if (r2 != r0) goto L18
            int r0 = p042bi.o.s(r1)
            goto L1c
        L18:
            int r0 = com.apple.android.music.library3.Q0.r(r2, r1)
        L1c:
            java.lang.Object r1 = r1.get(r0)
            z1.u r1 = (p507z1.C7032u) r1
            z1.b r0 = r1.f86410a
            int r1 = r1.d(r2)
            A1.D r2 = r0.f86340d
            android.text.Layout r0 = r2.f124f
            int r1 = r0.getLineForOffset(r1)
            android.text.Layout r2 = r2.f124f
            int r1 = r2.getParagraphDirection(r1)
            r2 = 1
            if (r1 != r2) goto L3c
            K1.g r1 = K1.g.Ltr
            return r1
        L3c:
            K1.g r1 = K1.g.Rtl
            return r1
    }

    public final V0.C2545k j(int r5, int r6) {
            r4 = this;
            z1.s r4 = r4.f86314b
            z1.t r0 = r4.f86397a
            if (r5 < 0) goto L13
            if (r5 > r6) goto L13
            z1.c r1 = r0.f86405a
            java.lang.String r1 = r1.f86347b
            int r1 = r1.length()
            if (r6 > r1) goto L13
            goto L34
        L13:
            java.lang.String r1 = "Start("
            java.lang.String r2 = ") or End("
            java.lang.String r3 = ") is out of range [0.."
            java.lang.StringBuilder r1 = A.e.d(r1, r5, r2, r6, r3)
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            r1.append(r0)
            java.lang.String r0 = "), or start > end!"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            F1.a.a(r0)
        L34:
            if (r5 != r6) goto L3b
            V0.k r4 = V0.C2547m.a()
            return r4
        L3b:
            V0.k r0 = V0.C2547m.a()
            java.util.ArrayList r4 = r4.f86404h
            long r1 = Nj.C1727u0.d(r5, r6)
            z1.r r3 = new z1.r
            r3.<init>(r0, r5, r6)
            com.apple.android.music.library3.Q0.u(r4, r1, r3)
            return r0
    }

    public final long k(int r6) {
            r5 = this;
            z1.s r5 = r5.f86314b
            r5.l(r6)
            z1.t r0 = r5.f86397a
            z1.c r0 = r0.f86405a
            java.lang.String r0 = r0.f86347b
            int r0 = r0.length()
            java.util.ArrayList r5 = r5.f86404h
            if (r6 != r0) goto L18
            int r0 = p042bi.o.s(r5)
            goto L1c
        L18:
            int r0 = com.apple.android.music.library3.Q0.r(r6, r5)
        L1c:
            java.lang.Object r5 = r5.get(r0)
            z1.u r5 = (p507z1.C7032u) r5
            z1.b r0 = r5.f86410a
            int r6 = r5.d(r6)
            A1.D r0 = r0.f86340d
            B1.d r0 = r0.j()
            int r1 = r0.i(r6)
            boolean r1 = r0.g(r1)
            r2 = -1
            if (r1 == 0) goto L51
            r0.a(r6)
            r1 = r6
        L3d:
            if (r1 == r2) goto L7a
            boolean r3 = r0.g(r1)
            if (r3 == 0) goto L4c
            boolean r3 = r0.c(r1)
            if (r3 != 0) goto L4c
            goto L7a
        L4c:
            int r1 = r0.i(r1)
            goto L3d
        L51:
            r0.a(r6)
            boolean r1 = r0.f(r6)
            if (r1 == 0) goto L6e
            boolean r1 = r0.d(r6)
            if (r1 == 0) goto L69
            boolean r1 = r0.b(r6)
            if (r1 == 0) goto L67
            goto L69
        L67:
            r1 = r6
            goto L7a
        L69:
            int r1 = r0.i(r6)
            goto L7a
        L6e:
            boolean r1 = r0.b(r6)
            if (r1 == 0) goto L79
            int r1 = r0.i(r6)
            goto L7a
        L79:
            r1 = r2
        L7a:
            if (r1 != r2) goto L7d
            r1 = r6
        L7d:
            int r3 = r0.h(r6)
            boolean r3 = r0.c(r3)
            if (r3 == 0) goto L9f
            r0.a(r6)
            r3 = r6
        L8b:
            if (r3 == r2) goto Lc9
            boolean r4 = r0.g(r3)
            if (r4 != 0) goto L9a
            boolean r4 = r0.c(r3)
            if (r4 == 0) goto L9a
            goto Lc9
        L9a:
            int r3 = r0.h(r3)
            goto L8b
        L9f:
            r0.a(r6)
            boolean r3 = r0.b(r6)
            if (r3 == 0) goto Lbd
            boolean r3 = r0.d(r6)
            if (r3 == 0) goto Lb7
            boolean r3 = r0.f(r6)
            if (r3 == 0) goto Lb5
            goto Lb7
        Lb5:
            r3 = r6
            goto Lc9
        Lb7:
            int r0 = r0.h(r6)
        Lbb:
            r3 = r0
            goto Lc9
        Lbd:
            boolean r3 = r0.f(r6)
            if (r3 == 0) goto Lc8
            int r0 = r0.h(r6)
            goto Lbb
        Lc8:
            r3 = r2
        Lc9:
            if (r3 != r2) goto Lcc
            goto Lcd
        Lcc:
            r6 = r3
        Lcd:
            long r0 = Nj.C1727u0.d(r1, r6)
            r6 = 0
            long r5 = r5.b(r0, r6)
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextLayoutResult(layoutInput="
            r0.<init>(r1)
            z1.P r1 = r3.f86313a
            r0.append(r1)
            java.lang.String r1 = ", multiParagraph="
            r0.append(r1)
            z1.s r1 = r3.f86314b
            r0.append(r1)
            java.lang.String r1 = ", size="
            r0.append(r1)
            long r1 = r3.f86315c
            java.lang.String r1 = O1.l.c(r1)
            r0.append(r1)
            java.lang.String r1 = ", firstBaseline="
            r0.append(r1)
            float r1 = r3.f86316d
            r0.append(r1)
            java.lang.String r1 = ", lastBaseline="
            r0.append(r1)
            float r1 = r3.f86317e
            r0.append(r1)
            java.lang.String r1 = ", placeholderRects="
            r0.append(r1)
            java.util.ArrayList r3 = r3.f86318f
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
