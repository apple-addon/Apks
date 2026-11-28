package xk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wk.C6719i f84141a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final wk.C6719i f84142b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final wk.C6719i f84143c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wk.C6719i f84144d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wk.C6719i f84145e = null;

    static {
            wk.i r0 = wk.C6719i.f82416d
            java.lang.String r0 = "/"
            wk.i r0 = wk.C6719i.a.c(r0)
            xk.c.f84141a = r0
            java.lang.String r0 = "\\"
            wk.i r0 = wk.C6719i.a.c(r0)
            xk.c.f84142b = r0
            java.lang.String r0 = "/\\"
            wk.i r0 = wk.C6719i.a.c(r0)
            xk.c.f84143c = r0
            java.lang.String r0 = "."
            wk.i r0 = wk.C6719i.a.c(r0)
            xk.c.f84144d = r0
            java.lang.String r0 = ".."
            wk.i r0 = wk.C6719i.a.c(r0)
            xk.c.f84145e = r0
            return
    }

    public static final int a(wk.z r6) {
            wk.i r0 = r6.f82456a
            int r0 = r0.n()
            r1 = -1
            if (r0 != 0) goto La
            goto L6e
        La:
            wk.i r6 = r6.f82456a
            r0 = 0
            byte r2 = r6.s(r0)
            r3 = 47
            r4 = 1
            if (r2 != r3) goto L17
            goto L41
        L17:
            byte r2 = r6.s(r0)
            r3 = 92
            r5 = 2
            if (r2 != r3) goto L42
            int r0 = r6.n()
            if (r0 <= r5) goto L41
            byte r0 = r6.s(r4)
            if (r0 != r3) goto L41
            wk.i r0 = xk.c.f84142b
            java.lang.String r2 = "other"
            kotlin.jvm.internal.l.g(r0, r2)
            byte[] r0 = r0.f82417a
            int r0 = r6.p(r5, r0)
            if (r0 != r1) goto L40
            int r6 = r6.n()
            return r6
        L40:
            return r0
        L41:
            return r4
        L42:
            int r2 = r6.n()
            if (r2 <= r5) goto L6e
            byte r2 = r6.s(r4)
            r4 = 58
            if (r2 != r4) goto L6e
            byte r2 = r6.s(r5)
            if (r2 != r3) goto L6e
            byte r6 = r6.s(r0)
            char r6 = (char) r6
            r0 = 97
            if (r0 > r6) goto L64
            r0 = 123(0x7b, float:1.72E-43)
            if (r6 >= r0) goto L64
            goto L6c
        L64:
            r0 = 65
            if (r0 > r6) goto L6e
            r0 = 91
            if (r6 >= r0) goto L6e
        L6c:
            r6 = 3
            return r6
        L6e:
            return r1
    }

    public static final wk.z b(wk.z r6, wk.z r7, boolean r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "child"
            kotlin.jvm.internal.l.g(r7, r0)
            int r0 = a(r7)
            r1 = -1
            if (r0 == r1) goto L12
            goto L18
        L12:
            java.lang.Character r0 = r7.q()
            if (r0 == 0) goto L19
        L18:
            return r7
        L19:
            wk.i r0 = c(r6)
            if (r0 != 0) goto L2b
            wk.i r0 = c(r7)
            if (r0 != 0) goto L2b
            java.lang.String r0 = wk.z.f82455b
            wk.i r0 = f(r0)
        L2b:
            wk.f r1 = new wk.f
            r1.<init>()
            wk.i r6 = r6.f82456a
            r1.e0(r6)
            long r2 = r1.f82414b
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L40
            r1.e0(r0)
        L40:
            wk.i r6 = r7.f82456a
            r1.e0(r6)
            wk.z r6 = d(r1, r8)
            return r6
    }

    public static final wk.C6719i c(wk.z r3) {
            wk.i r0 = r3.f82456a
            wk.i r1 = xk.c.f84141a
            int r0 = wk.C6719i.q(r0, r1)
            r2 = -1
            if (r0 == r2) goto Lc
            return r1
        Lc:
            wk.i r0 = xk.c.f84142b
            wk.i r3 = r3.f82456a
            int r3 = wk.C6719i.q(r3, r0)
            if (r3 == r2) goto L17
            return r0
        L17:
            r3 = 0
            return r3
    }

    public static final wk.z d(wk.C6716f r17, boolean r18) {
            r0 = r17
            wk.f r1 = new wk.f
            r1.<init>()
            r2 = 0
            r4 = 0
        L9:
            wk.i r5 = xk.c.f84141a
            boolean r5 = r0.k(r5)
            if (r5 != 0) goto L13d
            wk.i r5 = xk.c.f84142b
            boolean r6 = r0.k(r5)
            if (r6 == 0) goto L1b
            goto L13d
        L1b:
            r6 = 2
            r7 = 1
            if (r4 < r6) goto L27
            boolean r6 = kotlin.jvm.internal.l.c(r2, r5)
            if (r6 == 0) goto L27
            r6 = r7
            goto L28
        L27:
            r6 = 0
        L28:
            wk.i r8 = xk.c.f84143c
            r9 = 0
            r11 = -1
            if (r6 == 0) goto L3a
            kotlin.jvm.internal.l.d(r2)
            r1.e0(r2)
            r1.e0(r2)
            goto L42
        L3a:
            if (r4 <= 0) goto L44
            kotlin.jvm.internal.l.d(r2)
            r1.e0(r2)
        L42:
            r15 = r11
            goto L9d
        L44:
            long r13 = r0.j(r8)
            if (r2 != 0) goto L5d
            int r2 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r2 != 0) goto L55
            java.lang.String r2 = wk.z.f82455b
            wk.i r2 = f(r2)
            goto L5d
        L55:
            byte r2 = r0.i(r13)
            wk.i r2 = e(r2)
        L5d:
            boolean r4 = kotlin.jvm.internal.l.c(r2, r5)
            if (r4 != 0) goto L64
            goto L42
        L64:
            long r4 = r0.f82414b
            r15 = r4
            r3 = 2
            int r5 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r5 >= 0) goto L6e
            goto L42
        L6e:
            r15 = r11
            r11 = 1
            byte r5 = r0.i(r11)
            r11 = 58
            if (r5 == r11) goto L7a
            goto L9d
        L7a:
            byte r5 = r0.i(r9)
            char r5 = (char) r5
            r11 = 97
            if (r11 > r5) goto L88
            r11 = 123(0x7b, float:1.72E-43)
            if (r5 >= r11) goto L88
            goto L90
        L88:
            r11 = 65
            if (r11 > r5) goto L9d
            r11 = 91
            if (r5 >= r11) goto L9d
        L90:
            int r5 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r5 != 0) goto L9a
            r3 = 3
            r1.a0(r0, r3)
            goto L9d
        L9a:
            r1.a0(r0, r3)
        L9d:
            long r3 = r1.f82414b
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 <= 0) goto La5
            r3 = r7
            goto La6
        La5:
            r3 = 0
        La6:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
        Lab:
            boolean r5 = r0.h()
            wk.i r11 = xk.c.f84144d
            if (r5 != 0) goto L110
            long r12 = r0.j(r8)
            int r5 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r5 != 0) goto Lc2
            long r12 = r0.f82414b
            wk.i r5 = r0.o(r12)
            goto Lc9
        Lc2:
            wk.i r5 = r0.o(r12)
            r0.m()
        Lc9:
            wk.i r12 = xk.c.f84145e
            boolean r13 = kotlin.jvm.internal.l.c(r5, r12)
            if (r13 == 0) goto Lfe
            if (r3 == 0) goto Ld9
            boolean r11 = r4.isEmpty()
            if (r11 != 0) goto Lab
        Ld9:
            if (r18 == 0) goto Lfa
            if (r3 != 0) goto Lee
            boolean r11 = r4.isEmpty()
            if (r11 != 0) goto Lfa
            java.lang.Object r11 = p042bi.v.l0(r4)
            boolean r11 = kotlin.jvm.internal.l.c(r11, r12)
            if (r11 == 0) goto Lee
            goto Lfa
        Lee:
            if (r6 == 0) goto Lf6
            int r5 = r4.size()
            if (r5 == r7) goto Lab
        Lf6:
            p042bi.s.N(r4)
            goto Lab
        Lfa:
            r4.add(r5)
            goto Lab
        Lfe:
            boolean r11 = kotlin.jvm.internal.l.c(r5, r11)
            if (r11 != 0) goto Lab
            wk.i r11 = wk.C6719i.f82416d
            boolean r11 = kotlin.jvm.internal.l.c(r5, r11)
            if (r11 != 0) goto Lab
            r4.add(r5)
            goto Lab
        L110:
            int r0 = r4.size()
            r3 = 0
        L115:
            if (r3 >= r0) goto L128
            if (r3 <= 0) goto L11c
            r1.e0(r2)
        L11c:
            java.lang.Object r5 = r4.get(r3)
            wk.i r5 = (wk.C6719i) r5
            r1.e0(r5)
            int r3 = r3 + 1
            goto L115
        L128:
            long r2 = r1.f82414b
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 != 0) goto L131
            r1.e0(r11)
        L131:
            wk.z r0 = new wk.z
            long r2 = r1.f82414b
            wk.i r1 = r1.o(r2)
            r0.<init>(r1)
            return r0
        L13d:
            byte r3 = r0.m()
            if (r2 != 0) goto L147
            wk.i r2 = e(r3)
        L147:
            int r4 = r4 + 1
            goto L9
    }

    public static final wk.C6719i e(byte r2) {
            r0 = 47
            if (r2 == r0) goto L17
            r0 = 92
            if (r2 != r0) goto Lb
            wk.i r2 = xk.c.f84142b
            return r2
        Lb:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "not a directory separator: "
            java.lang.String r2 = F9.c.a(r2, r1)
            r0.<init>(r2)
            throw r0
        L17:
            wk.i r2 = xk.c.f84141a
            return r2
    }

    public static final wk.C6719i f(java.lang.String r2) {
            java.lang.String r0 = "/"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto Lb
            wk.i r2 = xk.c.f84141a
            return r2
        Lb:
            java.lang.String r0 = "\\"
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L16
            wk.i r2 = xk.c.f84142b
            return r2
        L16:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "not a directory separator: "
            java.lang.String r2 = A.b.e(r1, r2)
            r0.<init>(r2)
            throw r0
    }
}
