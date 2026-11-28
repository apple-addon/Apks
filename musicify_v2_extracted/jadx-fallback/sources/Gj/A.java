package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class A extends Gj.w {
    public static boolean F(java.lang.CharSequence r8, java.lang.CharSequence r9, boolean r10) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r9, r0)
            boolean r0 = r9 instanceof java.lang.String
            r1 = 0
            if (r0 == 0) goto L19
            java.lang.String r9 = (java.lang.String) r9
            r0 = 2
            int r8 = O(r8, r9, r1, r10, r0)
            if (r8 < 0) goto L2a
            goto L28
        L19:
            int r5 = r8.length()
            r7 = 0
            r4 = 0
            r2 = r8
            r3 = r9
            r6 = r10
            int r8 = M(r2, r3, r4, r5, r6, r7)
            if (r8 < 0) goto L2a
        L28:
            r8 = 1
            return r8
        L2a:
            return r1
    }

    public static boolean G(java.lang.CharSequence r2, char r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 2
            r1 = 0
            int r2 = N(r2, r3, r1, r0)
            if (r2 < 0) goto Lf
            r2 = 1
            return r2
        Lf:
            return r1
    }

    public static boolean H(java.lang.CharSequence r8, java.lang.String r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r8, r0)
            boolean r0 = r8 instanceof java.lang.String
            if (r0 == 0) goto L11
            java.lang.String r8 = (java.lang.String) r8
            r0 = 0
            boolean r8 = Gj.w.x(r8, r9, r0)
            return r8
        L11:
            int r0 = r8.length()
            int r1 = r9.length()
            int r3 = r0 - r1
            r5 = 0
            int r6 = r9.length()
            r7 = 0
            r2 = r8
            r4 = r9
            boolean r8 = U(r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static boolean I(java.lang.String r2, char r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length()
            r1 = 0
            if (r0 <= 0) goto L1c
            int r0 = K(r2)
            char r2 = r2.charAt(r0)
            boolean r2 = Gj.C1149a.l(r2, r3, r1)
            if (r2 == 0) goto L1c
            r2 = 1
            return r2
        L1c:
            return r1
    }

    public static p425ui.f J(java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            ui.f r0 = new ui.f
            int r3 = r3.length()
            r1 = 1
            int r3 = r3 - r1
            r2 = 0
            r0.<init>(r2, r3, r1)
            return r0
    }

    public static int K(java.lang.CharSequence r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int r1 = r1.length()
            int r1 = r1 + (-1)
            return r1
    }

    public static int L(java.lang.CharSequence r6, java.lang.String r7, int r8, boolean r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "string"
            kotlin.jvm.internal.l.g(r7, r0)
            if (r9 != 0) goto L18
            boolean r0 = r6 instanceof java.lang.String
            if (r0 != 0) goto L11
            goto L18
        L11:
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.indexOf(r7, r8)
            return r6
        L18:
            int r3 = r6.length()
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r9
            int r6 = M(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static final int M(java.lang.CharSequence r10, java.lang.CharSequence r11, int r12, int r13, boolean r14, boolean r15) {
            r0 = -1
            r1 = 0
            if (r15 != 0) goto L15
            ui.f r15 = new ui.f
            if (r12 >= 0) goto L9
            r12 = r1
        L9:
            int r1 = r10.length()
            if (r13 <= r1) goto L10
            r13 = r1
        L10:
            r1 = 1
            r15.<init>(r12, r13, r1)
            goto L24
        L15:
            int r15 = K(r10)
            if (r12 <= r15) goto L1c
            r12 = r15
        L1c:
            if (r13 >= 0) goto L1f
            r13 = r1
        L1f:
            ui.d r15 = new ui.d
            r15.<init>(r12, r13, r0)
        L24:
            boolean r12 = r10 instanceof java.lang.String
            int r13 = r15.f76978c
            int r1 = r15.f76977b
            int r15 = r15.f76976a
            if (r12 == 0) goto L53
            boolean r12 = r11 instanceof java.lang.String
            if (r12 == 0) goto L53
            if (r13 <= 0) goto L36
            if (r15 <= r1) goto L3a
        L36:
            if (r13 >= 0) goto L73
            if (r1 > r15) goto L73
        L3a:
            r3 = r15
        L3b:
            r5 = r11
            java.lang.String r5 = (java.lang.String) r5
            r6 = r10
            java.lang.String r6 = (java.lang.String) r6
            int r4 = r5.length()
            r2 = 0
            r7 = r14
            boolean r12 = Gj.w.z(r2, r3, r4, r5, r6, r7)
            if (r12 == 0) goto L4e
            return r3
        L4e:
            if (r3 == r1) goto L73
            int r3 = r3 + r13
            r14 = r7
            goto L3b
        L53:
            r7 = r14
            if (r13 <= 0) goto L58
            if (r15 <= r1) goto L5c
        L58:
            if (r13 >= 0) goto L73
            if (r1 > r15) goto L73
        L5c:
            int r8 = r11.length()
            r5 = 0
            r6 = r10
            r4 = r11
            r9 = r7
            r7 = r15
            boolean r10 = U(r4, r5, r6, r7, r8, r9)
            r7 = r9
            if (r10 == 0) goto L6d
            return r15
        L6d:
            if (r15 == r1) goto L73
            int r15 = r15 + r13
            r11 = r4
            r10 = r6
            goto L5c
        L73:
            return r0
    }

    public static int N(java.lang.CharSequence r1, char r2, int r3, int r4) {
            r4 = r4 & 2
            r0 = 0
            if (r4 == 0) goto L6
            r3 = r0
        L6:
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.l.g(r1, r4)
            boolean r4 = r1 instanceof java.lang.String
            if (r4 != 0) goto L19
            r4 = 1
            char[] r4 = new char[r4]
            r4[r0] = r2
            int r1 = P(r1, r4, r3, r0)
            return r1
        L19:
            java.lang.String r1 = (java.lang.String) r1
            int r1 = r1.indexOf(r2, r3)
            return r1
    }

    public static /* synthetic */ int O(java.lang.CharSequence r2, java.lang.String r3, int r4, boolean r5, int r6) {
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Lb
            r5 = r1
        Lb:
            int r2 = L(r2, r3, r4, r5)
            return r2
    }

    public static final int P(java.lang.CharSequence r6, char[] r7, int r8, boolean r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r9 != 0) goto L1a
            int r0 = r7.length
            r1 = 1
            if (r0 != r1) goto L1a
            boolean r0 = r6 instanceof java.lang.String
            if (r0 == 0) goto L1a
            char r7 = p042bi.n.e0(r7)
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.indexOf(r7, r8)
            return r6
        L1a:
            r0 = 0
            if (r8 >= 0) goto L1e
            r8 = r0
        L1e:
            int r1 = K(r6)
            if (r8 > r1) goto L3d
        L24:
            char r2 = r6.charAt(r8)
            int r3 = r7.length
            r4 = r0
        L2a:
            if (r4 >= r3) goto L38
            char r5 = r7[r4]
            boolean r5 = Gj.C1149a.l(r5, r2, r9)
            if (r5 == 0) goto L35
            return r8
        L35:
            int r4 = r4 + 1
            goto L2a
        L38:
            if (r8 == r1) goto L3d
            int r8 = r8 + 1
            goto L24
        L3d:
            r6 = -1
            return r6
    }

    public static boolean Q(java.lang.CharSequence r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1 = r0
        L7:
            int r2 = r3.length()
            if (r1 >= r2) goto L1b
            char r2 = r3.charAt(r1)
            boolean r2 = Gj.C1149a.q(r2)
            if (r2 != 0) goto L18
            return r0
        L18:
            int r1 = r1 + 1
            goto L7
        L1b:
            r3 = 1
            return r3
    }

    public static int R(java.lang.CharSequence r3, char r4, int r5, int r6) {
            r0 = -1
            r1 = 0
            r6 = r6 & 2
            if (r6 == 0) goto La
            int r5 = K(r3)
        La:
            java.lang.String r6 = "<this>"
            kotlin.jvm.internal.l.g(r3, r6)
            boolean r6 = r3 instanceof java.lang.String
            if (r6 != 0) goto L40
            r6 = 1
            char[] r6 = new char[r6]
            r6[r1] = r4
            boolean r4 = r3 instanceof java.lang.String
            if (r4 == 0) goto L27
            char r4 = p042bi.n.e0(r6)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.lastIndexOf(r4, r5)
            return r3
        L27:
            int r4 = K(r3)
            if (r5 <= r4) goto L2e
            r5 = r4
        L2e:
            if (r0 >= r5) goto L3f
            char r4 = r3.charAt(r5)
            char r2 = r6[r1]
            boolean r4 = Gj.C1149a.l(r2, r4, r1)
            if (r4 == 0) goto L3d
            return r5
        L3d:
            int r5 = r5 + r0
            goto L2e
        L3f:
            return r0
        L40:
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.lastIndexOf(r4, r5)
            return r3
    }

    public static int S(java.lang.CharSequence r6, java.lang.String r7, int r8, int r9) {
            r9 = r9 & 2
            if (r9 == 0) goto L8
            int r8 = K(r6)
        L8:
            r2 = r8
            java.lang.String r8 = "<this>"
            kotlin.jvm.internal.l.g(r6, r8)
            java.lang.String r8 = "string"
            kotlin.jvm.internal.l.g(r7, r8)
            boolean r8 = r6 instanceof java.lang.String
            if (r8 != 0) goto L21
            r3 = 0
            r5 = 1
            r4 = 0
            r0 = r6
            r1 = r7
            int r6 = M(r0, r1, r2, r3, r4, r5)
            return r6
        L21:
            r0 = r6
            r1 = r7
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.lastIndexOf(r1, r2)
            return r6
    }

    public static java.lang.String T(java.lang.String r2, int r3, char r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 < 0) goto L35
            int r0 = r2.length()
            if (r3 > r0) goto L17
            r3 = 0
            int r4 = r2.length()
            java.lang.CharSequence r2 = r2.subSequence(r3, r4)
            goto L30
        L17:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            int r1 = r2.length()
            int r3 = r3 - r1
            r1 = 1
            if (r1 > r3) goto L2c
        L24:
            r0.append(r4)
            if (r1 == r3) goto L2c
            int r1 = r1 + 1
            goto L24
        L2c:
            r0.append(r2)
            r2 = r0
        L30:
            java.lang.String r2 = r2.toString()
            return r2
        L35:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "Desired length "
            java.lang.String r0 = " is less than zero."
            java.lang.String r3 = J3.C1358q.d(r3, r4, r0)
            r2.<init>(r3)
            throw r2
    }

    public static final boolean U(java.lang.CharSequence r4, int r5, java.lang.CharSequence r6, int r7, int r8, boolean r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 0
            if (r7 < 0) goto L39
            if (r5 < 0) goto L39
            int r1 = r4.length()
            int r1 = r1 - r8
            if (r5 > r1) goto L39
            int r1 = r6.length()
            int r1 = r1 - r8
            if (r7 <= r1) goto L1e
            goto L39
        L1e:
            r1 = r0
        L1f:
            if (r1 >= r8) goto L37
            int r2 = r5 + r1
            char r2 = r4.charAt(r2)
            int r3 = r7 + r1
            char r3 = r6.charAt(r3)
            boolean r2 = Gj.C1149a.l(r2, r3, r9)
            if (r2 != 0) goto L34
            return r0
        L34:
            int r1 = r1 + 1
            goto L1f
        L37:
            r4 = 1
            return r4
        L39:
            return r0
    }

    public static java.lang.String V(java.lang.String r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            boolean r0 = Gj.w.E(r1, r2, r0)
            if (r0 == 0) goto L1e
            int r2 = r2.length()
            java.lang.String r1 = r1.substring(r2)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
        L1e:
            return r1
    }

    public static java.lang.String W(java.lang.String r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            boolean r0 = H(r1, r2)
            if (r0 == 0) goto L1e
            int r0 = r1.length()
            int r2 = r2.length()
            int r0 = r0 - r2
            r2 = 0
            java.lang.String r1 = r1.substring(r2, r0)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.l.f(r1, r2)
        L1e:
            return r1
    }

    public static java.lang.StringBuilder X(java.lang.CharSequence r2, int r3, int r4, java.lang.CharSequence r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "replacement"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r4 < r3) goto L20
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            r0.append(r2, r1, r3)
            r0.append(r5)
            int r3 = r2.length()
            r0.append(r2, r4, r3)
            return r0
        L20:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "End index ("
            java.lang.String r0 = ") is less than start index ("
            java.lang.String r1 = ")."
            java.lang.String r3 = B3.b.a(r5, r4, r0, r3, r1)
            r2.<init>(r3)
            throw r2
    }

    public static final void Y(int r1) {
            if (r1 < 0) goto L3
            return
        L3:
            java.lang.String r0 = "Limit must be non-negative, but was "
            java.lang.String r1 = F9.c.a(r1, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static final java.util.List Z(java.lang.String r8, java.lang.CharSequence r9, int r10) {
            Y(r10)
            r0 = 0
            int r1 = L(r9, r8, r0, r0)
            r2 = -1
            if (r1 == r2) goto L52
            r3 = 1
            if (r10 != r3) goto Lf
            goto L52
        Lf:
            if (r10 <= 0) goto L13
            r4 = r3
            goto L14
        L13:
            r4 = r0
        L14:
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            if (r4 == 0) goto L1e
            if (r10 <= r6) goto L1d
            goto L1e
        L1d:
            r6 = r10
        L1e:
            r5.<init>(r6)
            r6 = r0
        L22:
            java.lang.CharSequence r6 = r9.subSequence(r6, r1)
            java.lang.String r6 = r6.toString()
            r5.add(r6)
            int r6 = r8.length()
            int r6 = r6 + r1
            if (r4 == 0) goto L3c
            int r1 = r5.size()
            int r7 = r10 + (-1)
            if (r1 == r7) goto L42
        L3c:
            int r1 = L(r9, r8, r6, r0)
            if (r1 != r2) goto L22
        L42:
            int r8 = r9.length()
            java.lang.CharSequence r8 = r9.subSequence(r6, r8)
            java.lang.String r8 = r8.toString()
            r5.add(r8)
            return r5
        L52:
            java.lang.String r8 = r9.toString()
            java.util.List r8 = Bd.c.l(r8)
            return r8
    }

    public static java.util.List a0(java.lang.CharSequence r3, java.lang.String[] r4, int r5) {
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L7
            r5 = r0
            goto L8
        L7:
            r5 = 2
        L8:
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r3, r1)
            int r1 = r4.length
            r2 = 1
            if (r1 != r2) goto L1f
            r0 = r4[r0]
            int r1 = r0.length()
            if (r1 != 0) goto L1a
            goto L1f
        L1a:
            java.util.List r3 = Z(r0, r3, r5)
            return r3
        L1f:
            Y(r5)
            java.util.List r4 = p242la.C5335f0.d(r4)
            Gj.c r0 = new Gj.c
            Gj.y r1 = new Gj.y
            r1.<init>(r4)
            r0.<init>(r3, r5, r1)
            Fj.r r4 = new Fj.r
            r4.<init>(r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r1 = 10
            int r4 = p042bi.p.A(r4, r1)
            r5.<init>(r4)
            java.util.Iterator r4 = r0.iterator()
        L44:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r4.next()
            ui.f r0 = (p425ui.f) r0
            java.lang.String r1 = "range"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = r0.f76977b
            int r1 = r1 + r2
            int r0 = r0.f76976a
            java.lang.CharSequence r0 = r3.subSequence(r0, r1)
            java.lang.String r0 = r0.toString()
            r5.add(r0)
            goto L44
        L66:
            return r5
    }

    public static java.util.List b0(java.lang.String r4, char[] r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int r0 = r5.length
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L15
            char r5 = r5[r2]
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.util.List r4 = Z(r5, r4, r2)
            return r4
        L15:
            Y(r2)
            Gj.c r0 = new Gj.c
            Gj.x r3 = new Gj.x
            r3.<init>(r5)
            r0.<init>(r4, r2, r3)
            Fj.r r5 = new Fj.r
            r5.<init>(r0)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r5 = p042bi.p.A(r5, r3)
            r2.<init>(r5)
            java.util.Iterator r5 = r0.iterator()
        L36:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r5.next()
            ui.f r0 = (p425ui.f) r0
            java.lang.String r3 = "range"
            kotlin.jvm.internal.l.g(r0, r3)
            int r3 = r0.f76977b
            int r3 = r3 + r1
            int r0 = r0.f76976a
            java.lang.CharSequence r0 = r4.subSequence(r0, r3)
            java.lang.String r0 = r0.toString()
            r2.add(r0)
            goto L36
        L58:
            return r2
    }

    public static boolean c0(java.lang.String r2, char r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            int r0 = r2.length()
            r1 = 0
            if (r0 <= 0) goto L18
            char r2 = r2.charAt(r1)
            boolean r2 = Gj.C1149a.l(r2, r3, r1)
            if (r2 == 0) goto L18
            r2 = 1
            return r2
        L18:
            return r1
    }

    public static java.lang.String d0(char r2, java.lang.String r3, java.lang.String r4) {
            r0 = 6
            r1 = 0
            int r2 = N(r3, r2, r1, r0)
            r0 = -1
            if (r2 != r0) goto La
            return r4
        La:
            int r2 = r2 + 1
            int r4 = r3.length()
            java.lang.String r2 = r3.substring(r2, r4)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.String e0(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "delimiter"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 6
            r1 = 0
            int r0 = O(r2, r3, r1, r1, r0)
            r1 = -1
            if (r0 != r1) goto Lf
            return r2
        Lf:
            int r3 = r3.length()
            int r3 = r3 + r0
            int r0 = r2.length()
            java.lang.String r2 = r2.substring(r3, r0)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.String f0(char r2, java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "missingDelimiterValue"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 6
            r1 = 0
            int r2 = R(r3, r2, r1, r0)
            r0 = -1
            if (r2 != r0) goto L14
            return r4
        L14:
            int r2 = r2 + 1
            int r4 = r3.length()
            java.lang.String r2 = r3.substring(r2, r4)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.String g0(java.lang.String r2, java.lang.String r3) {
            r0 = 0
            r1 = 6
            int r0 = S(r2, r3, r0, r1)
            r1 = -1
            if (r0 != r1) goto La
            return r2
        La:
            int r3 = r3.length()
            int r3 = r3 + r0
            int r0 = r2.length()
            java.lang.String r2 = r2.substring(r3, r0)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.String h0(java.lang.String r2, char r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "missingDelimiterValue"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 6
            r1 = 0
            int r3 = N(r2, r3, r1, r0)
            r0 = -1
            if (r3 != r0) goto L14
            return r2
        L14:
            java.lang.String r2 = r2.substring(r1, r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.String i0(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "missingDelimiterValue"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 6
            r1 = 0
            int r3 = O(r2, r3, r1, r1, r0)
            r0 = -1
            if (r3 != r0) goto L14
            return r2
        L14:
            java.lang.String r2 = r2.substring(r1, r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.String j0(java.lang.String r2, char r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "missingDelimiterValue"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 6
            r1 = 0
            int r3 = R(r2, r3, r1, r0)
            r0 = -1
            if (r3 != r0) goto L14
            return r2
        L14:
            java.lang.String r2 = r2.substring(r1, r3)
            java.lang.String r3 = "substring(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            return r2
    }

    public static java.lang.CharSequence k0(java.lang.CharSequence r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            int r0 = r5.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        Ld:
            if (r2 > r0) goto L2b
            if (r3 != 0) goto L13
            r4 = r2
            goto L14
        L13:
            r4 = r0
        L14:
            char r4 = r5.charAt(r4)
            boolean r4 = Gj.C1149a.q(r4)
            if (r3 != 0) goto L25
            if (r4 != 0) goto L22
            r3 = r1
            goto Ld
        L22:
            int r2 = r2 + 1
            goto Ld
        L25:
            if (r4 != 0) goto L28
            goto L2b
        L28:
            int r0 = r0 + (-1)
            goto Ld
        L2b:
            int r0 = r0 + r1
            java.lang.CharSequence r5 = r5.subSequence(r2, r0)
            return r5
    }

    public static java.lang.String l0(java.lang.String r8, char... r9) {
            int r0 = r8.length()
            r1 = -1
            int r0 = r0 + r1
            if (r0 < 0) goto L2a
        L8:
            int r2 = r0 + (-1)
            char r3 = r8.charAt(r0)
            int r4 = r9.length
            r5 = 0
            r6 = r5
        L11:
            if (r6 >= r4) goto L1b
            char r7 = r9[r6]
            if (r3 != r7) goto L18
            goto L1c
        L18:
            int r6 = r6 + 1
            goto L11
        L1b:
            r6 = r1
        L1c:
            if (r6 < 0) goto L23
            if (r2 >= 0) goto L21
            goto L2a
        L21:
            r0 = r2
            goto L8
        L23:
            int r0 = r0 + 1
            java.lang.CharSequence r8 = r8.subSequence(r5, r0)
            goto L2c
        L2a:
            java.lang.String r8 = ""
        L2c:
            java.lang.String r8 = r8.toString()
            return r8
    }
}
