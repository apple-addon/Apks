package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d2.b.a f56546a = null;

    static {
            d2.b$a r0 = new d2.b$a
            r0.<init>()
            p070d2.h.f56546a = r0
            return
    }

    public static boolean a(p048c2.e r8) {
            c2.e$b[] r0 = r8.f36422V
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r0 = r0[r3]
            c2.e r4 = r8.f36423W
            if (r4 == 0) goto Lf
            c2.f r4 = (p048c2.f) r4
            goto L10
        Lf:
            r4 = 0
        L10:
            if (r4 == 0) goto L18
            c2.e$b[] r5 = r4.f36422V
            r5 = r5[r1]
            c2.e$b r6 = c2.e.b.FIXED
        L18:
            if (r4 == 0) goto L20
            c2.e$b[] r4 = r4.f36422V
            r4 = r4[r3]
            c2.e$b r5 = c2.e.b.FIXED
        L20:
            c2.e$b r4 = c2.e.b.FIXED
            r5 = 0
            if (r2 == r4) goto L56
            boolean r6 = r8.F()
            if (r6 != 0) goto L56
            c2.e$b r6 = c2.e.b.WRAP_CONTENT
            if (r2 == r6) goto L56
            c2.e$b r6 = c2.e.b.MATCH_CONSTRAINT
            if (r2 != r6) goto L43
            int r7 = r8.f36462s
            if (r7 != 0) goto L43
            float r7 = r8.f36426Z
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 != 0) goto L43
            boolean r7 = r8.y(r1)
            if (r7 != 0) goto L56
        L43:
            if (r2 != r6) goto L54
            int r2 = r8.f36462s
            if (r2 != r3) goto L54
            int r2 = r8.v()
            boolean r2 = r8.z(r1, r2)
            if (r2 == 0) goto L54
            goto L56
        L54:
            r2 = r1
            goto L57
        L56:
            r2 = r3
        L57:
            if (r0 == r4) goto L8a
            boolean r4 = r8.G()
            if (r4 != 0) goto L8a
            c2.e$b r4 = c2.e.b.WRAP_CONTENT
            if (r0 == r4) goto L8a
            c2.e$b r4 = c2.e.b.MATCH_CONSTRAINT
            if (r0 != r4) goto L77
            int r6 = r8.f36464t
            if (r6 != 0) goto L77
            float r6 = r8.f36426Z
            int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r6 != 0) goto L77
            boolean r6 = r8.y(r3)
            if (r6 != 0) goto L8a
        L77:
            if (r0 != r4) goto L88
            int r0 = r8.f36464t
            if (r0 != r3) goto L88
            int r0 = r8.p()
            boolean r0 = r8.z(r3, r0)
            if (r0 == 0) goto L88
            goto L8a
        L88:
            r0 = r1
            goto L8b
        L8a:
            r0 = r3
        L8b:
            float r8 = r8.f36426Z
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 <= 0) goto L96
            if (r2 != 0) goto L9a
            if (r0 == 0) goto L96
            goto L9a
        L96:
            if (r2 == 0) goto L9b
            if (r0 == 0) goto L9b
        L9a:
            return r3
        L9b:
            return r1
    }

    public static void b(int r19, p048c2.e r20, p070d2.b.InterfaceC0658b r21, boolean r22) {
            r0 = r20
            r1 = r21
            r2 = r22
            boolean r3 = r0.f36452n
            if (r3 == 0) goto Lc
            goto L118
        Lc:
            boolean r3 = r0 instanceof p048c2.f
            if (r3 != 0) goto L24
            boolean r3 = r0.E()
            if (r3 == 0) goto L24
            boolean r3 = a(r0)
            if (r3 == 0) goto L24
            d2.b$a r3 = new d2.b$a
            r3.<init>()
            p048c2.f.e0(r0, r1, r3)
        L24:
            c2.d$a r3 = c2.d.a.LEFT
            c2.d r3 = r0.n(r3)
            c2.d$a r4 = c2.d.a.RIGHT
            c2.d r4 = r0.n(r4)
            int r5 = r3.d()
            int r6 = r4.d()
            java.util.HashSet<c2.d> r7 = r3.f36392a
            if (r7 == 0) goto L10e
            boolean r3 = r3.f36394c
            if (r3 == 0) goto L10e
            java.util.Iterator r3 = r7.iterator()
        L44:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto L10e
            java.lang.Object r7 = r3.next()
            c2.d r7 = (p048c2.d) r7
            c2.e r12 = r7.f36395d
            int r13 = r19 + 1
            boolean r14 = a(r12)
            boolean r15 = r12.E()
            if (r15 == 0) goto L68
            if (r14 == 0) goto L68
            d2.b$a r15 = new d2.b$a
            r15.<init>()
            p048c2.f.e0(r12, r1, r15)
        L68:
            c2.d r15 = r12.f36411K
            r16 = 0
            c2.d r9 = r12.f36413M
            r17 = 0
            if (r7 != r15) goto L7a
            c2.d r10 = r9.f36397f
            if (r10 == 0) goto L7a
            boolean r10 = r10.f36394c
            if (r10 != 0) goto L84
        L7a:
            if (r7 != r9) goto L88
            c2.d r10 = r15.f36397f
            if (r10 == 0) goto L88
            boolean r10 = r10.f36394c
            if (r10 == 0) goto L88
        L84:
            r10 = 1
        L85:
            r18 = 1
            goto L8b
        L88:
            r10 = r16
            goto L85
        L8b:
            c2.e$b[] r8 = r12.f36422V
            r8 = r8[r16]
            c2.e$b r11 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r11) goto Lc7
            if (r14 == 0) goto L96
            goto Lc7
        L96:
            if (r8 != r11) goto L44
            int r7 = r12.w
            if (r7 < 0) goto L44
            int r7 = r12.f36468v
            if (r7 < 0) goto L44
            int r7 = r12.f36446j0
            r8 = 8
            if (r7 == r8) goto Lb0
            int r7 = r12.f36462s
            if (r7 != 0) goto L44
            float r7 = r12.f36426Z
            int r7 = (r7 > r17 ? 1 : (r7 == r17 ? 0 : -1))
            if (r7 != 0) goto L44
        Lb0:
            boolean r7 = r12.C()
            if (r7 != 0) goto L44
            boolean r7 = r12.f36408H
            if (r7 != 0) goto L44
            if (r10 == 0) goto L44
            boolean r7 = r12.C()
            if (r7 != 0) goto L44
            d(r13, r0, r1, r12, r2)
            goto L44
        Lc7:
            boolean r8 = r12.E()
            if (r8 == 0) goto Lcf
            goto L44
        Lcf:
            if (r7 != r15) goto Le7
            c2.d r8 = r9.f36397f
            if (r8 != 0) goto Le7
            int r7 = r15.e()
            int r7 = r7 + r5
            int r8 = r12.v()
            int r8 = r8 + r7
            r12.P(r7, r8)
            b(r13, r12, r1, r2)
            goto L44
        Le7:
            if (r7 != r9) goto L101
            c2.d r7 = r15.f36397f
            if (r7 != 0) goto L101
            int r7 = r9.e()
            int r7 = r5 - r7
            int r8 = r12.v()
            int r8 = r7 - r8
            r12.P(r8, r7)
            b(r13, r12, r1, r2)
            goto L44
        L101:
            if (r10 == 0) goto L44
            boolean r7 = r12.C()
            if (r7 != 0) goto L44
            c(r13, r12, r1, r2)
            goto L44
        L10e:
            r16 = 0
            r17 = 0
            r18 = 1
            boolean r3 = r0 instanceof p048c2.h
            if (r3 == 0) goto L119
        L118:
            return
        L119:
            java.util.HashSet<c2.d> r3 = r4.f36392a
            if (r3 == 0) goto L1ee
            boolean r4 = r4.f36394c
            if (r4 == 0) goto L1ee
            java.util.Iterator r3 = r3.iterator()
        L125:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L1ee
            java.lang.Object r4 = r3.next()
            c2.d r4 = (p048c2.d) r4
            c2.e r5 = r4.f36395d
            int r8 = r19 + 1
            boolean r7 = a(r5)
            boolean r9 = r5.E()
            if (r9 == 0) goto L149
            if (r7 == 0) goto L149
            d2.b$a r9 = new d2.b$a
            r9.<init>()
            p048c2.f.e0(r5, r1, r9)
        L149:
            c2.d r9 = r5.f36411K
            c2.d r10 = r5.f36413M
            if (r4 != r9) goto L157
            c2.d r11 = r10.f36397f
            if (r11 == 0) goto L157
            boolean r11 = r11.f36394c
            if (r11 != 0) goto L161
        L157:
            if (r4 != r10) goto L164
            c2.d r11 = r9.f36397f
            if (r11 == 0) goto L164
            boolean r11 = r11.f36394c
            if (r11 == 0) goto L164
        L161:
            r11 = r18
            goto L166
        L164:
            r11 = r16
        L166:
            c2.e$b[] r12 = r5.f36422V
            r12 = r12[r16]
            c2.e$b r13 = c2.e.b.MATCH_CONSTRAINT
            if (r12 != r13) goto L170
            if (r7 == 0) goto L173
        L170:
            r7 = 8
            goto L1a7
        L173:
            if (r12 != r13) goto L1a3
            int r4 = r5.w
            if (r4 < 0) goto L1a3
            int r4 = r5.f36468v
            if (r4 < 0) goto L1a3
            int r4 = r5.f36446j0
            r7 = 8
            if (r4 == r7) goto L18d
            int r4 = r5.f36462s
            if (r4 != 0) goto L125
            float r4 = r5.f36426Z
            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r4 != 0) goto L125
        L18d:
            boolean r4 = r5.C()
            if (r4 != 0) goto L125
            boolean r4 = r5.f36408H
            if (r4 != 0) goto L125
            if (r11 == 0) goto L125
            boolean r4 = r5.C()
            if (r4 != 0) goto L125
            d(r8, r0, r1, r5, r2)
            goto L125
        L1a3:
            r7 = 8
            goto L125
        L1a7:
            boolean r12 = r5.E()
            if (r12 == 0) goto L1af
            goto L125
        L1af:
            if (r4 != r9) goto L1c7
            c2.d r12 = r10.f36397f
            if (r12 != 0) goto L1c7
            int r4 = r9.e()
            int r4 = r4 + r6
            int r9 = r5.v()
            int r9 = r9 + r4
            r5.P(r4, r9)
            b(r8, r5, r1, r2)
            goto L125
        L1c7:
            if (r4 != r10) goto L1e1
            c2.d r4 = r9.f36397f
            if (r4 != 0) goto L1e1
            int r4 = r10.e()
            int r4 = r6 - r4
            int r9 = r5.v()
            int r9 = r4 - r9
            r5.P(r9, r4)
            b(r8, r5, r1, r2)
            goto L125
        L1e1:
            if (r11 == 0) goto L125
            boolean r4 = r5.C()
            if (r4 != 0) goto L125
            c(r8, r5, r1, r2)
            goto L125
        L1ee:
            r1 = r18
            r0.f36452n = r1
            return
    }

    public static void c(int r6, p048c2.e r7, p070d2.b.InterfaceC0658b r8, boolean r9) {
            float r0 = r7.f36440g0
            c2.d r1 = r7.f36411K
            c2.d r2 = r1.f36397f
            int r2 = r2.d()
            c2.d r3 = r7.f36413M
            c2.d r4 = r3.f36397f
            int r4 = r4.d()
            int r1 = r1.e()
            int r1 = r1 + r2
            int r3 = r3.e()
            int r3 = r4 - r3
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r2 != r4) goto L23
            r0 = r5
            goto L25
        L23:
            r2 = r1
            r4 = r3
        L25:
            int r1 = r7.v()
            int r3 = r4 - r2
            int r3 = r3 - r1
            if (r2 <= r4) goto L31
            int r3 = r2 - r4
            int r3 = r3 - r1
        L31:
            if (r3 <= 0) goto L38
            float r3 = (float) r3
            float r0 = r0 * r3
            float r0 = r0 + r5
        L36:
            int r0 = (int) r0
            goto L3b
        L38:
            float r3 = (float) r3
            float r0 = r0 * r3
            goto L36
        L3b:
            int r0 = r0 + r2
            int r3 = r0 + r1
            if (r2 <= r4) goto L42
            int r3 = r0 - r1
        L42:
            r7.P(r0, r3)
            int r6 = r6 + 1
            b(r6, r7, r8, r9)
            return
    }

    public static void d(int r7, p048c2.e r8, p070d2.b.InterfaceC0658b r9, p048c2.e r10, boolean r11) {
            float r0 = r10.f36440g0
            c2.d r1 = r10.f36411K
            c2.d r2 = r1.f36397f
            int r2 = r2.d()
            int r1 = r1.e()
            int r1 = r1 + r2
            c2.d r2 = r10.f36413M
            c2.d r3 = r2.f36397f
            int r3 = r3.d()
            int r2 = r2.e()
            int r3 = r3 - r2
            if (r3 < r1) goto L67
            int r2 = r10.v()
            int r4 = r10.f36446j0
            r5 = 8
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r4 == r5) goto L57
            int r4 = r10.f36462s
            r5 = 2
            if (r4 != r5) goto L45
            boolean r2 = r8 instanceof p048c2.f
            if (r2 == 0) goto L38
            int r8 = r8.v()
            goto L3e
        L38:
            c2.e r8 = r8.f36423W
            int r8 = r8.v()
        L3e:
            float r2 = r10.f36440g0
            float r2 = r2 * r6
            float r8 = (float) r8
            float r2 = r2 * r8
            int r2 = (int) r2
            goto L49
        L45:
            if (r4 != 0) goto L49
            int r2 = r3 - r1
        L49:
            int r8 = r10.f36468v
            int r2 = java.lang.Math.max(r8, r2)
            int r8 = r10.w
            if (r8 <= 0) goto L57
            int r2 = java.lang.Math.min(r8, r2)
        L57:
            int r3 = r3 - r1
            int r3 = r3 - r2
            float r8 = (float) r3
            float r0 = r0 * r8
            float r0 = r0 + r6
            int r8 = (int) r0
            int r1 = r1 + r8
            int r2 = r2 + r1
            r10.P(r1, r2)
            int r7 = r7 + 1
            b(r7, r10, r9, r11)
        L67:
            return
    }

    public static void e(int r6, p048c2.e r7, p070d2.b.InterfaceC0658b r8) {
            float r0 = r7.f36442h0
            c2.d r1 = r7.f36412L
            c2.d r2 = r1.f36397f
            int r2 = r2.d()
            c2.d r3 = r7.f36414N
            c2.d r4 = r3.f36397f
            int r4 = r4.d()
            int r1 = r1.e()
            int r1 = r1 + r2
            int r3 = r3.e()
            int r3 = r4 - r3
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r2 != r4) goto L23
            r0 = r5
            goto L25
        L23:
            r2 = r1
            r4 = r3
        L25:
            int r1 = r7.p()
            int r3 = r4 - r2
            int r3 = r3 - r1
            if (r2 <= r4) goto L31
            int r3 = r2 - r4
            int r3 = r3 - r1
        L31:
            if (r3 <= 0) goto L38
            float r3 = (float) r3
            float r0 = r0 * r3
            float r0 = r0 + r5
        L36:
            int r0 = (int) r0
            goto L3b
        L38:
            float r3 = (float) r3
            float r0 = r0 * r3
            goto L36
        L3b:
            int r3 = r2 + r0
            int r5 = r3 + r1
            if (r2 <= r4) goto L45
            int r3 = r2 - r0
            int r5 = r3 - r1
        L45:
            r7.Q(r3, r5)
            int r6 = r6 + 1
            g(r6, r7, r8)
            return
    }

    public static void f(int r7, p048c2.e r8, p070d2.b.InterfaceC0658b r9, p048c2.e r10) {
            float r0 = r10.f36442h0
            c2.d r1 = r10.f36412L
            c2.d r2 = r1.f36397f
            int r2 = r2.d()
            int r1 = r1.e()
            int r1 = r1 + r2
            c2.d r2 = r10.f36414N
            c2.d r3 = r2.f36397f
            int r3 = r3.d()
            int r2 = r2.e()
            int r3 = r3 - r2
            if (r3 < r1) goto L66
            int r2 = r10.p()
            int r4 = r10.f36446j0
            r5 = 8
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r4 == r5) goto L56
            int r4 = r10.f36464t
            r5 = 2
            if (r4 != r5) goto L44
            boolean r2 = r8 instanceof p048c2.f
            if (r2 == 0) goto L38
            int r8 = r8.p()
            goto L3e
        L38:
            c2.e r8 = r8.f36423W
            int r8 = r8.p()
        L3e:
            float r2 = r0 * r6
            float r8 = (float) r8
            float r2 = r2 * r8
            int r2 = (int) r2
            goto L48
        L44:
            if (r4 != 0) goto L48
            int r2 = r3 - r1
        L48:
            int r8 = r10.f36470y
            int r2 = java.lang.Math.max(r8, r2)
            int r8 = r10.f36471z
            if (r8 <= 0) goto L56
            int r2 = java.lang.Math.min(r8, r2)
        L56:
            int r3 = r3 - r1
            int r3 = r3 - r2
            float r8 = (float) r3
            float r0 = r0 * r8
            float r0 = r0 + r6
            int r8 = (int) r0
            int r1 = r1 + r8
            int r2 = r2 + r1
            r10.Q(r1, r2)
            int r7 = r7 + 1
            g(r7, r10, r9)
        L66:
            return
    }

    public static void g(int r18, p048c2.e r19, p070d2.b.InterfaceC0658b r20) {
            r0 = r19
            r1 = r20
            boolean r2 = r0.f36454o
            if (r2 == 0) goto La
            goto L110
        La:
            boolean r2 = r0 instanceof p048c2.f
            if (r2 != 0) goto L22
            boolean r2 = r0.E()
            if (r2 == 0) goto L22
            boolean r2 = a(r0)
            if (r2 == 0) goto L22
            d2.b$a r2 = new d2.b$a
            r2.<init>()
            p048c2.f.e0(r0, r1, r2)
        L22:
            c2.d$a r2 = c2.d.a.TOP
            c2.d r2 = r0.n(r2)
            c2.d$a r3 = c2.d.a.BOTTOM
            c2.d r3 = r0.n(r3)
            int r4 = r2.d()
            int r5 = r3.d()
            java.util.HashSet<c2.d> r6 = r2.f36392a
            r7 = 1
            r10 = 8
            if (r6 == 0) goto L108
            boolean r2 = r2.f36394c
            if (r2 == 0) goto L108
            java.util.Iterator r2 = r6.iterator()
        L45:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L108
            java.lang.Object r6 = r2.next()
            c2.d r6 = (p048c2.d) r6
            c2.e r11 = r6.f36395d
            int r12 = r18 + 1
            boolean r13 = a(r11)
            boolean r14 = r11.E()
            if (r14 == 0) goto L69
            if (r13 == 0) goto L69
            d2.b$a r14 = new d2.b$a
            r14.<init>()
            p048c2.f.e0(r11, r1, r14)
        L69:
            c2.d r14 = r11.f36412L
            c2.d r15 = r11.f36414N
            if (r6 != r14) goto L77
            c2.d r8 = r15.f36397f
            if (r8 == 0) goto L77
            boolean r8 = r8.f36394c
            if (r8 != 0) goto L81
        L77:
            if (r6 != r15) goto L85
            c2.d r8 = r14.f36397f
            if (r8 == 0) goto L85
            boolean r8 = r8.f36394c
            if (r8 == 0) goto L85
        L81:
            r8 = r7
        L82:
            r16 = 0
            goto L87
        L85:
            r8 = 0
            goto L82
        L87:
            c2.e$b[] r9 = r11.f36422V
            r9 = r9[r7]
            r17 = r7
            c2.e$b r7 = c2.e.b.MATCH_CONSTRAINT
            if (r9 != r7) goto Lc2
            if (r13 == 0) goto L94
            goto Lc2
        L94:
            if (r9 != r7) goto Lc8
            int r6 = r11.f36471z
            if (r6 < 0) goto Lc8
            int r6 = r11.f36470y
            if (r6 < 0) goto Lc8
            int r6 = r11.f36446j0
            if (r6 == r10) goto Lac
            int r6 = r11.f36464t
            if (r6 != 0) goto Lc8
            float r6 = r11.f36426Z
            int r6 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r6 != 0) goto Lc8
        Lac:
            boolean r6 = r11.D()
            if (r6 != 0) goto Lc8
            boolean r6 = r11.f36408H
            if (r6 != 0) goto Lc8
            if (r8 == 0) goto Lc8
            boolean r6 = r11.D()
            if (r6 != 0) goto Lc8
            f(r12, r0, r1, r11)
            goto Lc8
        Lc2:
            boolean r7 = r11.E()
            if (r7 == 0) goto Lcc
        Lc8:
            r7 = r17
            goto L45
        Lcc:
            if (r6 != r14) goto Le3
            c2.d r7 = r15.f36397f
            if (r7 != 0) goto Le3
            int r6 = r14.e()
            int r6 = r6 + r4
            int r7 = r11.p()
            int r7 = r7 + r6
            r11.Q(r6, r7)
            g(r12, r11, r1)
            goto Lc8
        Le3:
            if (r6 != r15) goto Lfc
            c2.d r6 = r14.f36397f
            if (r6 != 0) goto Lfc
            int r6 = r15.e()
            int r6 = r4 - r6
            int r7 = r11.p()
            int r7 = r6 - r7
            r11.Q(r7, r6)
            g(r12, r11, r1)
            goto Lc8
        Lfc:
            if (r8 == 0) goto Lc8
            boolean r6 = r11.D()
            if (r6 != 0) goto Lc8
            e(r12, r11, r1)
            goto Lc8
        L108:
            r17 = r7
            r16 = 0
            boolean r2 = r0 instanceof p048c2.h
            if (r2 == 0) goto L111
        L110:
            return
        L111:
            java.util.HashSet<c2.d> r2 = r3.f36392a
            if (r2 == 0) goto L1dc
            boolean r3 = r3.f36394c
            if (r3 == 0) goto L1dc
            java.util.Iterator r2 = r2.iterator()
        L11d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L1dc
            java.lang.Object r3 = r2.next()
            c2.d r3 = (p048c2.d) r3
            c2.e r4 = r3.f36395d
            int r6 = r18 + 1
            boolean r7 = a(r4)
            boolean r8 = r4.E()
            if (r8 == 0) goto L141
            if (r7 == 0) goto L141
            d2.b$a r8 = new d2.b$a
            r8.<init>()
            p048c2.f.e0(r4, r1, r8)
        L141:
            c2.d r8 = r4.f36412L
            c2.d r9 = r4.f36414N
            if (r3 != r8) goto L14f
            c2.d r11 = r9.f36397f
            if (r11 == 0) goto L14f
            boolean r11 = r11.f36394c
            if (r11 != 0) goto L159
        L14f:
            if (r3 != r9) goto L15c
            c2.d r11 = r8.f36397f
            if (r11 == 0) goto L15c
            boolean r11 = r11.f36394c
            if (r11 == 0) goto L15c
        L159:
            r11 = r17
            goto L15d
        L15c:
            r11 = 0
        L15d:
            c2.e$b[] r12 = r4.f36422V
            r12 = r12[r17]
            c2.e$b r13 = c2.e.b.MATCH_CONSTRAINT
            if (r12 != r13) goto L196
            if (r7 == 0) goto L168
            goto L196
        L168:
            if (r12 != r13) goto L11d
            int r3 = r4.f36471z
            if (r3 < 0) goto L11d
            int r3 = r4.f36470y
            if (r3 < 0) goto L11d
            int r3 = r4.f36446j0
            if (r3 == r10) goto L180
            int r3 = r4.f36464t
            if (r3 != 0) goto L11d
            float r3 = r4.f36426Z
            int r3 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r3 != 0) goto L11d
        L180:
            boolean r3 = r4.D()
            if (r3 != 0) goto L11d
            boolean r3 = r4.f36408H
            if (r3 != 0) goto L11d
            if (r11 == 0) goto L11d
            boolean r3 = r4.D()
            if (r3 != 0) goto L11d
            f(r6, r0, r1, r4)
            goto L11d
        L196:
            boolean r7 = r4.E()
            if (r7 == 0) goto L19d
            goto L11d
        L19d:
            if (r3 != r8) goto L1b5
            c2.d r7 = r9.f36397f
            if (r7 != 0) goto L1b5
            int r3 = r8.e()
            int r3 = r3 + r5
            int r7 = r4.p()
            int r7 = r7 + r3
            r4.Q(r3, r7)
            g(r6, r4, r1)
            goto L11d
        L1b5:
            if (r3 != r9) goto L1cf
            c2.d r3 = r8.f36397f
            if (r3 != 0) goto L1cf
            int r3 = r9.e()
            int r3 = r5 - r3
            int r7 = r4.p()
            int r7 = r3 - r7
            r4.Q(r7, r3)
            g(r6, r4, r1)
            goto L11d
        L1cf:
            if (r11 == 0) goto L11d
            boolean r3 = r4.D()
            if (r3 != 0) goto L11d
            e(r6, r4, r1)
            goto L11d
        L1dc:
            c2.d$a r2 = c2.d.a.BASELINE
            c2.d r2 = r0.n(r2)
            java.util.HashSet<c2.d> r3 = r2.f36392a
            if (r3 == 0) goto L25d
            boolean r3 = r2.f36394c
            if (r3 == 0) goto L25d
            int r3 = r2.d()
            java.util.HashSet<c2.d> r2 = r2.f36392a
            java.util.Iterator r2 = r2.iterator()
        L1f4:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L25d
            java.lang.Object r4 = r2.next()
            c2.d r4 = (p048c2.d) r4
            c2.e r5 = r4.f36395d
            int r7 = r18 + 1
            boolean r6 = a(r5)
            boolean r8 = r5.E()
            if (r8 == 0) goto L218
            if (r6 == 0) goto L218
            d2.b$a r8 = new d2.b$a
            r8.<init>()
            p048c2.f.e0(r5, r1, r8)
        L218:
            c2.e$b[] r8 = r5.f36422V
            r8 = r8[r17]
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            if (r8 != r9) goto L226
            if (r6 == 0) goto L223
            goto L226
        L223:
            r4 = r17
            goto L25a
        L226:
            boolean r6 = r5.E()
            if (r6 == 0) goto L22d
            goto L1f4
        L22d:
            c2.d r6 = r5.f36415O
            if (r4 != r6) goto L223
            int r4 = r4.e()
            int r4 = r4 + r3
            boolean r8 = r5.f36406F
            if (r8 != 0) goto L23d
            r4 = r17
            goto L257
        L23d:
            int r8 = r5.f36434d0
            int r8 = r4 - r8
            int r9 = r5.f36425Y
            int r9 = r9 + r8
            r5.f36432c0 = r8
            c2.d r10 = r5.f36412L
            r10.l(r8)
            c2.d r8 = r5.f36414N
            r8.l(r9)
            r6.l(r4)
            r4 = r17
            r5.f36450m = r4
        L257:
            g(r7, r5, r1)
        L25a:
            r17 = r4
            goto L1f4
        L25d:
            r4 = r17
            r0.f36454o = r4
            return
    }
}
