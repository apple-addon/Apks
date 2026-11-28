package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f86087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f86088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f86089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList<p506z0.C6953a> f86090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.HashMap<p506z0.C6953a, p506z0.C6954a0> f86091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.B<F.C> f86092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f86093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f86095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f86096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f86097k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f86098m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f86099n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f86100o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Ag.b f86101p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Ag.b f86102q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Ag.b f86103r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public F.B<F.H<java.lang.Object>> f86104s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f86105t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f86106u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f86107v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public F.A f86108x;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.util.List a(p506z0.o1 r24, int r25, p506z0.o1 r26, boolean r27, boolean r28, boolean r29) {
                r0 = r24
                r1 = r25
                r2 = r26
                int r3 = r24.u(r25)
                int r4 = r1 + r3
                int r5 = r24.f(r25)
                int r6 = r0.f(r4)
                int r7 = r6 - r5
                r8 = 1
                if (r1 < 0) goto L2b
                int[] r10 = r0.f86088b
                int r11 = r24.r(r25)
                int r11 = r11 * 5
                int r11 = r11 + r8
                r10 = r10[r11]
                r11 = 201326592(0xc000000, float:9.8607613E-32)
                r10 = r10 & r11
                if (r10 == 0) goto L2b
                r10 = r8
                goto L2c
            L2b:
                r10 = 0
            L2c:
                r2.w(r3)
                int r11 = r2.f86105t
                r2.x(r7, r11)
                int r11 = r0.f86093g
                if (r11 >= r4) goto L3b
                r0.B(r4)
            L3b:
                int r11 = r0.f86097k
                if (r11 >= r6) goto L42
                r0.C(r6, r4)
            L42:
                int[] r6 = r2.f86088b
                int r11 = r2.f86105t
                int[] r12 = r0.f86088b
                int r13 = r11 * 5
                int r14 = r1 * 5
                int r15 = r4 * 5
                p242la.C5335f0.f(r13, r14, r15, r12, r6)
                java.lang.Object[] r12 = r2.f86089c
                int r14 = r2.f86095i
                java.lang.Object[] r15 = r0.f86089c
                java.lang.System.arraycopy(r15, r5, r12, r14, r7)
                int r15 = r2.f86107v
                int r16 = r13 + 2
                r6[r16] = r15
                int r16 = r11 - r1
                r17 = r8
                int r8 = r11 + r3
                int r18 = r2.g(r11, r6)
                int r18 = r14 - r18
                int r9 = r2.f86098m
                r19 = r9
                int r9 = r2.l
                int r12 = r12.length
                r20 = r10
                r10 = r19
                r19 = r13
                r13 = r11
            L7a:
                if (r13 >= r8) goto Laf
                if (r13 == r11) goto L88
                int r21 = r13 * 5
                int r21 = r21 + 2
                r22 = r6[r21]
                int r22 = r22 + r16
                r6[r21] = r22
            L88:
                int r21 = r2.g(r13, r6)
                r22 = r6
                int r6 = r21 + r18
                if (r10 >= r13) goto L96
                r21 = r11
                r11 = 0
                goto L9a
            L96:
                r21 = r11
                int r11 = r2.f86097k
            L9a:
                int r6 = p506z0.o1.i(r6, r11, r9, r12)
                int r11 = r13 * 5
                int r11 = r11 + 4
                r22[r11] = r6
                if (r13 != r10) goto La8
                int r10 = r10 + 1
            La8:
                int r13 = r13 + 1
                r11 = r21
                r6 = r22
                goto L7a
            Laf:
                r22 = r6
                r2.f86098m = r10
                java.util.ArrayList<z0.a> r6 = r0.f86090d
                int r9 = r0.p()
                int r6 = p506z0.n1.b(r6, r1, r9)
                java.util.ArrayList<z0.a> r9 = r0.f86090d
                int r10 = r0.p()
                int r4 = p506z0.n1.b(r9, r4, r10)
                if (r6 >= r4) goto L100
                java.util.ArrayList<z0.a> r9 = r0.f86090d
                java.util.ArrayList r10 = new java.util.ArrayList
                int r11 = r4 - r6
                r10.<init>(r11)
                r11 = r6
            Ld3:
                if (r11 >= r4) goto Le7
                java.lang.Object r12 = r9.get(r11)
                z0.a r12 = (p506z0.C6953a) r12
                int r13 = r12.f85995a
                int r13 = r13 + r16
                r12.f85995a = r13
                r10.add(r12)
                int r11 = r11 + 1
                goto Ld3
            Le7:
                java.util.ArrayList<z0.a> r11 = r2.f86090d
                int r12 = r2.f86105t
                int r13 = r2.p()
                int r11 = p506z0.n1.b(r11, r12, r13)
                java.util.ArrayList<z0.a> r12 = r2.f86090d
                r12.addAll(r11, r10)
                java.util.List r4 = r9.subList(r6, r4)
                r4.clear()
                goto L102
            L100:
                bi.x r10 = p042bi.x.f36258a
            L102:
                r4 = r10
                java.util.Collection r4 = (java.util.Collection) r4
                boolean r6 = r4.isEmpty()
                if (r6 != 0) goto L131
                java.util.HashMap<z0.a, z0.a0> r6 = r0.f86091e
                java.util.HashMap<z0.a, z0.a0> r9 = r2.f86091e
                if (r6 == 0) goto L131
                if (r9 == 0) goto L131
                int r4 = r4.size()
                r11 = 0
            L118:
                if (r11 >= r4) goto L131
                java.lang.Object r12 = r10.get(r11)
                z0.a r12 = (p506z0.C6953a) r12
                java.lang.Object r13 = r6.get(r12)
                z0.a0 r13 = (p506z0.C6954a0) r13
                if (r13 == 0) goto L12e
                r6.remove(r12)
                r9.put(r12, r13)
            L12e:
                int r11 = r11 + 1
                goto L118
            L131:
                int r4 = r2.f86107v
                z0.a0 r6 = r2.Q(r15)
                if (r6 == 0) goto L19a
                int r4 = r4 + 1
                int r9 = r2.f86105t
                r12 = -1
            L13e:
                if (r4 >= r9) goto L14f
                int[] r12 = r2.f86088b
                int r13 = r4 * 5
                int r13 = r13 + 3
                r12 = r12[r13]
                int r12 = r12 + r4
                r23 = r12
                r12 = r4
                r4 = r23
                goto L13e
            L14f:
                java.util.ArrayList<java.lang.Object> r4 = r6.f85996a
                if (r4 != 0) goto L15a
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                r6.f85996a = r4
            L15a:
                if (r12 < 0) goto L18f
                z0.a r6 = r2.T(r12)
                if (r6 == 0) goto L18f
                int r12 = r4.size()
                r13 = 0
            L167:
                if (r13 >= r12) goto L18b
                java.lang.Object r11 = r4.get(r13)
                boolean r18 = kotlin.jvm.internal.l.c(r11, r6)
                if (r18 != 0) goto L187
                r18 = r10
                boolean r10 = r11 instanceof p506z0.C6954a0
                if (r10 == 0) goto L182
                z0.a0 r11 = (p506z0.C6954a0) r11
                boolean r10 = r11.a(r6)
                if (r10 == 0) goto L182
                goto L189
            L182:
                int r13 = r13 + 1
                r10 = r18
                goto L167
            L187:
                r18 = r10
            L189:
                r11 = r13
                goto L192
            L18b:
                r18 = r10
                r11 = -1
                goto L192
            L18f:
                r18 = r10
                r11 = 0
            L192:
                z0.a r6 = r2.b(r9)
                r4.add(r11, r6)
                goto L19c
            L19a:
                r18 = r10
            L19c:
                int[] r4 = r0.f86088b
                int r4 = r0.G(r1, r4)
                if (r29 != 0) goto L1a6
                r9 = 0
                goto L1df
            L1a6:
                if (r27 == 0) goto L1d6
                if (r4 < 0) goto L1ad
                r9 = r17
                goto L1ae
            L1ad:
                r9 = 0
            L1ae:
                if (r9 == 0) goto L1bc
                r0.R()
                int r3 = r0.f86105t
                int r4 = r4 - r3
                r0.a(r4)
                r0.R()
            L1bc:
                int r3 = r0.f86105t
                int r1 = r1 - r3
                r0.a(r1)
                boolean r1 = r0.J()
                if (r9 == 0) goto L1d4
                r0.O()
                r0.j()
                r0.O()
                r0.j()
            L1d4:
                r9 = r1
                goto L1df
            L1d6:
                boolean r9 = r0.K(r1, r3)
                int r1 = r1 + (-1)
                r0.L(r5, r7, r1)
            L1df:
                if (r9 == 0) goto L1e6
                java.lang.String r0 = "Unexpectedly removed anchors"
                p506z0.C7003v.a(r0)
            L1e6:
                int r0 = r2.f86100o
                int r13 = r19 + 1
                r1 = r22[r13]
                r3 = 1073741824(0x40000000, float:2.0)
                r3 = r3 & r1
                if (r3 == 0) goto L1f2
                goto L1f8
            L1f2:
                r3 = 67108863(0x3ffffff, float:1.5046327E-36)
                r1 = r1 & r3
                r17 = r1
            L1f8:
                int r0 = r0 + r17
                r2.f86100o = r0
                if (r28 == 0) goto L203
                r2.f86105t = r8
                int r14 = r14 + r7
                r2.f86095i = r14
            L203:
                if (r20 == 0) goto L208
                r2.W(r15)
            L208:
                return r18
        }
    }

    public o1(p506z0.l1 r4) {
            r3 = this;
            r3.<init>()
            r3.f86087a = r4
            int[] r0 = r4.f86067a
            r3.f86088b = r0
            java.lang.Object[] r1 = r4.f86069c
            r3.f86089c = r1
            java.util.ArrayList<z0.a> r2 = r4.f86075j
            r3.f86090d = r2
            java.util.HashMap<z0.a, z0.a0> r2 = r4.f86076k
            r3.f86091e = r2
            F.B<F.C> r2 = r4.l
            r3.f86092f = r2
            int r2 = r4.f86068b
            r3.f86093g = r2
            int r0 = r0.length
            int r0 = r0 / 5
            int r0 = r0 - r2
            r3.f86094h = r0
            int r4 = r4.f86070d
            r3.f86097k = r4
            int r0 = r1.length
            int r0 = r0 - r4
            r3.l = r0
            r3.f86098m = r2
            Ag.b r4 = new Ag.b
            r4.<init>()
            r3.f86101p = r4
            Ag.b r4 = new Ag.b
            r4.<init>()
            r3.f86102q = r4
            Ag.b r4 = new Ag.b
            r4.<init>()
            r3.f86103r = r4
            r3.f86106u = r2
            r4 = -1
            r3.f86107v = r4
            return
    }

    public static int i(int r0, int r1, int r2, int r3) {
            if (r0 <= r1) goto L7
            int r3 = r3 - r2
            int r3 = r3 - r0
            int r3 = r3 + 1
            int r0 = -r3
        L7:
            return r0
    }

    public static void z(p506z0.o1 r6) {
            int r0 = r6.f86107v
            int r1 = r6.r(r0)
            int[] r2 = r6.f86088b
            int r1 = r1 * 5
            int r1 = r1 + 1
            r3 = r2[r1]
            r4 = 134217728(0x8000000, float:3.85186E-34)
            r5 = r3 & r4
            if (r5 == 0) goto L15
            goto L21
        L15:
            r5 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
            r3 = r3 & r5
            r3 = r3 | r4
            r2[r1] = r3
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r3
            if (r1 == 0) goto L22
        L21:
            return
        L22:
            int r0 = r6.G(r0, r2)
            r6.W(r0)
            return
    }

    public final void A(p506z0.l1 r16, int r17) {
            r15 = this;
            r0 = r16
            int r1 = r15.f86099n
            if (r1 <= 0) goto L7
            goto Lc
        L7:
            java.lang.String r1 = "Check failed"
            p506z0.C7003v.a(r1)
        Lc:
            r7 = 0
            if (r17 != 0) goto L62
            int r1 = r15.f86105t
            if (r1 != 0) goto L62
            z0.l1 r1 = r15.f86087a
            int r1 = r1.f86068b
            if (r1 != 0) goto L62
            int[] r1 = r0.f86067a
            int r2 = r17 * 5
            int r2 = r2 + 3
            r2 = r1[r2]
            int r4 = r0.f86068b
            if (r2 != r4) goto L62
            int[] r2 = r15.f86088b
            java.lang.Object[] r5 = r15.f86089c
            java.util.ArrayList<z0.a> r6 = r15.f86090d
            java.util.HashMap<z0.a, z0.a0> r8 = r15.f86091e
            F.B<F.C> r9 = r15.f86092f
            java.lang.Object[] r10 = r0.f86069c
            int r11 = r0.f86070d
            java.util.HashMap<z0.a, z0.a0> r12 = r0.f86076k
            F.B<F.C> r13 = r0.l
            r15.f86088b = r1
            r15.f86089c = r10
            java.util.ArrayList<z0.a> r14 = r0.f86075j
            r15.f86090d = r14
            r15.f86093g = r4
            int r1 = r1.length
            int r1 = r1 / 5
            int r1 = r1 - r4
            r15.f86094h = r1
            r15.f86097k = r11
            int r1 = r10.length
            int r1 = r1 - r11
            r15.l = r1
            r15.f86098m = r4
            r15.f86091e = r12
            r15.f86092f = r13
            r0.f86067a = r2
            r0.f86068b = r7
            r0.f86069c = r5
            r0.f86070d = r7
            r0.f86075j = r6
            r0.f86076k = r8
            r0.l = r9
            return
        L62:
            z0.o1 r1 = r0.g()
            r4 = 1
            r5 = 1
            r6 = 0
            r3 = r15
            r2 = r17
            z0.o1.a.a(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L74
            r0 = 1
            r1.e(r0)
            return
        L74:
            r0 = move-exception
            r1.e(r7)
            throw r0
    }

    public final void B(int r9) {
            r8 = this;
            int r0 = r8.f86094h
            int r1 = r8.f86093g
            if (r1 == r9) goto Lad
            java.util.ArrayList<z0.a> r2 = r8.f86090d
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L5b
            int r2 = r8.f86094h
            int r3 = r8.o()
            int r3 = r3 - r2
            if (r1 >= r9) goto L39
            java.util.ArrayList<z0.a> r2 = r8.f86090d
            int r2 = p506z0.n1.b(r2, r1, r3)
        L1d:
            java.util.ArrayList<z0.a> r4 = r8.f86090d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList<z0.a> r4 = r8.f86090d
            java.lang.Object r4 = r4.get(r2)
            z0.a r4 = (p506z0.C6953a) r4
            int r5 = r4.f85995a
            if (r5 >= 0) goto L5b
            int r5 = r5 + r3
            if (r5 >= r9) goto L5b
            r4.f85995a = r5
            int r2 = r2 + 1
            goto L1d
        L39:
            java.util.ArrayList<z0.a> r2 = r8.f86090d
            int r2 = p506z0.n1.b(r2, r9, r3)
        L3f:
            java.util.ArrayList<z0.a> r4 = r8.f86090d
            int r4 = r4.size()
            if (r2 >= r4) goto L5b
            java.util.ArrayList<z0.a> r4 = r8.f86090d
            java.lang.Object r4 = r4.get(r2)
            z0.a r4 = (p506z0.C6953a) r4
            int r5 = r4.f85995a
            if (r5 < 0) goto L5b
            int r5 = r3 - r5
            int r5 = -r5
            r4.f85995a = r5
            int r2 = r2 + 1
            goto L3f
        L5b:
            if (r0 <= 0) goto L72
            int[] r2 = r8.f86088b
            int r3 = r9 * 5
            int r4 = r0 * 5
            int r5 = r1 * 5
            if (r9 >= r1) goto L6c
            int r4 = r4 + r3
            p242la.C5335f0.f(r4, r3, r5, r2, r2)
            goto L72
        L6c:
            int r6 = r5 + r4
            int r3 = r3 + r4
            p242la.C5335f0.f(r5, r6, r3, r2, r2)
        L72:
            if (r9 >= r1) goto L76
            int r1 = r9 + r0
        L76:
            int r2 = r8.o()
            if (r1 >= r2) goto L7d
            goto L82
        L7d:
            java.lang.String r3 = "Check failed"
            p506z0.C7003v.a(r3)
        L82:
            if (r1 >= r2) goto Lad
            int[] r3 = r8.f86088b
            int r4 = r1 * 5
            int r4 = r4 + 2
            r3 = r3[r4]
            r5 = -2
            if (r3 <= r5) goto L91
            r6 = r3
            goto L97
        L91:
            int r6 = r8.p()
            int r6 = r6 + r3
            int r6 = r6 - r5
        L97:
            if (r6 >= r9) goto L9a
            goto La1
        L9a:
            int r7 = r8.p()
            int r7 = r7 - r6
            int r7 = r7 - r5
            int r6 = -r7
        La1:
            if (r6 == r3) goto La7
            int[] r3 = r8.f86088b
            r3[r4] = r6
        La7:
            int r1 = r1 + 1
            if (r1 != r9) goto L82
            int r1 = r1 + r0
            goto L82
        Lad:
            r8.f86093g = r9
            return
    }

    public final void C(int r10, int r11) {
            r9 = this;
            int r0 = r9.l
            int r1 = r9.f86097k
            int r2 = r9.f86098m
            if (r1 == r10) goto L1b
            java.lang.Object[] r3 = r9.f86089c
            if (r10 >= r1) goto L13
            int r4 = r10 + r0
            int r1 = r1 - r10
            java.lang.System.arraycopy(r3, r10, r3, r4, r1)
            goto L1b
        L13:
            int r4 = r1 + r0
            int r5 = r10 + r0
            int r5 = r5 - r4
            java.lang.System.arraycopy(r3, r4, r3, r1, r5)
        L1b:
            r1 = 1
            int r11 = r11 + r1
            int r3 = r9.p()
            int r11 = java.lang.Math.min(r11, r3)
            if (r2 == r11) goto L8e
            java.lang.Object[] r3 = r9.f86089c
            int r3 = r3.length
            int r3 = r3 - r0
            r0 = 0
            if (r11 >= r2) goto L5e
            int r4 = r9.r(r11)
            int r2 = r9.r(r2)
            int r5 = r9.f86093g
        L38:
            if (r4 >= r2) goto L8c
            int[] r6 = r9.f86088b
            int r7 = r4 * 5
            int r7 = r7 + 4
            r6 = r6[r7]
            if (r6 < 0) goto L46
            r8 = r1
            goto L47
        L46:
            r8 = r0
        L47:
            if (r8 != 0) goto L4e
            java.lang.String r8 = "Unexpected anchor value, expected a positive anchor"
            p506z0.C7003v.a(r8)
        L4e:
            int[] r8 = r9.f86088b
            int r6 = r3 - r6
            int r6 = r6 + r1
            int r6 = -r6
            r8[r7] = r6
            int r4 = r4 + 1
            if (r4 != r5) goto L38
            int r6 = r9.f86094h
            int r4 = r4 + r6
            goto L38
        L5e:
            int r2 = r9.r(r2)
            int r4 = r9.r(r11)
        L66:
            if (r2 >= r4) goto L8c
            int[] r5 = r9.f86088b
            int r6 = r2 * 5
            int r6 = r6 + 4
            r5 = r5[r6]
            if (r5 >= 0) goto L74
            r7 = r1
            goto L75
        L74:
            r7 = r0
        L75:
            if (r7 != 0) goto L7c
            java.lang.String r7 = "Unexpected anchor value, expected a negative anchor"
            p506z0.C7003v.a(r7)
        L7c:
            int[] r7 = r9.f86088b
            int r5 = r5 + r3
            int r5 = r5 + r1
            r7[r6] = r5
            int r2 = r2 + 1
            int r5 = r9.f86093g
            if (r2 != r5) goto L66
            int r5 = r9.f86094h
            int r2 = r2 + r5
            goto L66
        L8c:
            r9.f86098m = r11
        L8e:
            r9.f86097k = r10
            return
    }

    public final java.util.List D(p506z0.C6953a r13, p506z0.o1 r14) {
            r12 = this;
            int r0 = r14.f86099n
            r1 = 1
            r2 = 0
            if (r0 <= 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = r2
        L9:
            java.lang.String r3 = "Check failed"
            if (r0 != 0) goto L10
            p506z0.C7003v.a(r3)
        L10:
            int r0 = r12.f86099n
            if (r0 != 0) goto L15
            goto L18
        L15:
            p506z0.C7003v.a(r3)
        L18:
            boolean r0 = r13.a()
            if (r0 != 0) goto L21
            p506z0.C7003v.a(r3)
        L21:
            int r13 = r12.c(r13)
            int r5 = r13 + 1
            int r13 = r12.f86105t
            if (r13 > r5) goto L30
            int r0 = r12.f86106u
            if (r5 >= r0) goto L30
            goto L33
        L30:
            p506z0.C7003v.a(r3)
        L33:
            int[] r0 = r12.f86088b
            int r0 = r12.G(r5, r0)
            int r10 = r12.u(r5)
            boolean r4 = r12.y(r5)
            if (r4 == 0) goto L45
            r11 = r1
            goto L4a
        L45:
            int r4 = r12.F(r5)
            r11 = r4
        L4a:
            r7 = 0
            r8 = 0
            r9 = 1
            r4 = r12
            r6 = r14
            java.util.List r12 = z0.o1.a.a(r4, r5, r6, r7, r8, r9)
            r4.W(r0)
            if (r11 <= 0) goto L59
            goto L5a
        L59:
            r1 = r2
        L5a:
            if (r0 < r13) goto L87
            int r14 = r4.r(r0)
            int[] r5 = r4.f86088b
            int r6 = r14 * 5
            int r7 = r6 + 3
            r8 = r5[r7]
            int r8 = r8 - r10
            r5[r7] = r8
            if (r1 == 0) goto L80
            int r6 = r6 + 1
            r6 = r5[r6]
            r7 = 1073741824(0x40000000, float:2.0)
            r7 = r7 & r6
            if (r7 == 0) goto L78
            r1 = r2
            goto L80
        L78:
            r7 = 67108863(0x3ffffff, float:1.5046327E-36)
            r6 = r6 & r7
            int r6 = r6 - r11
            p506z0.n1.d(r14, r6, r5)
        L80:
            int[] r14 = r4.f86088b
            int r0 = r4.G(r0, r14)
            goto L5a
        L87:
            if (r1 == 0) goto L96
            int r13 = r4.f86100o
            if (r13 < r11) goto L8e
            goto L91
        L8e:
            p506z0.C7003v.a(r3)
        L91:
            int r13 = r4.f86100o
            int r13 = r13 - r11
            r4.f86100o = r13
        L96:
            return r12
    }

    public final java.lang.Object E(int r4) {
            r3 = this;
            int r4 = r3.r(r4)
            int[] r0 = r3.f86088b
            int r1 = r4 * 5
            int r1 = r1 + 1
            r1 = r0[r1]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L1e
            java.lang.Object[] r1 = r3.f86089c
            int r4 = r3.g(r4, r0)
            int r3 = r3.h(r4)
            r3 = r1[r3]
            return r3
        L1e:
            r3 = 0
            return r3
    }

    public final int F(int r2) {
            r1 = this;
            int[] r0 = r1.f86088b
            int r1 = r1.r(r2)
            int r1 = r1 * 5
            int r1 = r1 + 1
            r1 = r0[r1]
            r2 = 67108863(0x3ffffff, float:1.5046327E-36)
            r1 = r1 & r2
            return r1
    }

    public final int G(int r1, int[] r2) {
            r0 = this;
            int r1 = r0.r(r1)
            int r1 = r1 * 5
            int r1 = r1 + 2
            r1 = r2[r1]
            r2 = -2
            if (r1 <= r2) goto Le
            return r1
        Le:
            int r0 = r0.p()
            int r0 = r0 + r1
            int r0 = r0 - r2
            return r0
    }

    public final java.lang.Object H(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f86099n
            r1 = 1
            if (r0 <= 0) goto La
            int r0 = r4.f86107v
            r4.x(r1, r0)
        La:
            java.lang.Object[] r0 = r4.f86089c
            int r2 = r4.f86095i
            int r3 = r2 + 1
            r4.f86095i = r3
            int r2 = r4.h(r2)
            r0 = r0[r2]
            int r2 = r4.f86095i
            int r3 = r4.f86096j
            if (r2 > r3) goto L1f
            goto L24
        L1f:
            java.lang.String r2 = "Writing to an invalid slot"
            p506z0.C7003v.a(r2)
        L24:
            java.lang.Object[] r2 = r4.f86089c
            int r3 = r4.f86095i
            int r3 = r3 - r1
            int r4 = r4.h(r3)
            r2[r4] = r5
            return r0
    }

    public final void I() {
            r9 = this;
            F.A r0 = r9.f86108x
            if (r0 == 0) goto L57
        L4:
            int r1 = r0.f3637b
            if (r1 == 0) goto L57
            int r1 = p506z0.L0.b(r0)
            int r2 = r9.r(r1)
            int r3 = r1 + 1
            int r4 = r9.u(r1)
            int r4 = r4 + r1
        L17:
            r5 = 1
            r6 = 0
            if (r3 >= r4) goto L33
            int[] r7 = r9.f86088b
            int r8 = r9.r(r3)
            int r8 = r8 * 5
            int r8 = r8 + r5
            r7 = r7[r8]
            r8 = 201326592(0xc000000, float:9.8607613E-32)
            r7 = r7 & r8
            if (r7 == 0) goto L2d
            r3 = r5
            goto L34
        L2d:
            int r5 = r9.u(r3)
            int r3 = r3 + r5
            goto L17
        L33:
            r3 = r6
        L34:
            int[] r4 = r9.f86088b
            int r2 = r2 * 5
            int r2 = r2 + r5
            r7 = r4[r2]
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            r8 = r8 & r7
            if (r8 == 0) goto L41
            goto L42
        L41:
            r5 = r6
        L42:
            if (r5 == r3) goto L4
            r5 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
            r5 = r5 & r7
            int r3 = r3 << 26
            r3 = r3 | r5
            r4[r2] = r3
            int r1 = r9.G(r1, r4)
            if (r1 < 0) goto L4
            p506z0.L0.a(r0, r1)
            goto L4
        L57:
            return
    }

    public final boolean J() {
            r7 = this;
            int r0 = r7.f86099n
            r1 = 0
            if (r0 != 0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = r1
        L8:
            if (r0 != 0) goto Lf
            java.lang.String r0 = "Cannot remove group while inserting"
            p506z0.C7003v.a(r0)
        Lf:
            int r0 = r7.f86105t
            int r2 = r7.f86095i
            int[] r3 = r7.f86088b
            int r4 = r7.r(r0)
            int r3 = r7.g(r4, r3)
            int r4 = r7.N()
            int r5 = r7.f86107v
            z0.a0 r5 = r7.Q(r5)
            if (r5 == 0) goto L32
            z0.a r6 = r7.T(r0)
            if (r6 == 0) goto L32
            r5.c(r6)
        L32:
            F.A r5 = r7.f86108x
            if (r5 == 0) goto L4d
        L36:
            int r6 = r5.f3637b
            if (r6 == 0) goto L4d
            if (r6 == 0) goto L46
            int[] r6 = r5.f3636a
            r6 = r6[r1]
            if (r6 < r0) goto L4d
            p506z0.L0.b(r5)
            goto L36
        L46:
            java.lang.String r7 = "IntList is empty."
            E.a.n(r7)
            r7 = 0
            throw r7
        L4d:
            int r1 = r7.f86105t
            int r1 = r1 - r0
            boolean r1 = r7.K(r0, r1)
            int r5 = r7.f86095i
            int r5 = r5 - r3
            int r6 = r0 + (-1)
            r7.L(r3, r5, r6)
            r7.f86105t = r0
            r7.f86095i = r2
            int r0 = r7.f86100o
            int r0 = r0 - r4
            r7.f86100o = r0
            return r1
    }

    public final boolean K(int r10, int r11) {
            r9 = this;
            r0 = 0
            if (r11 <= 0) goto L93
            java.util.ArrayList<z0.a> r1 = r9.f86090d
            r9.B(r10)
            boolean r1 = r1.isEmpty()
            r2 = 1
            if (r1 != 0) goto L61
            java.util.HashMap<z0.a, z0.a0> r1 = r9.f86091e
            int r3 = r9.f86094h
            int r4 = r10 + r11
            int r5 = r9.o()
            int r5 = r5 - r3
            java.util.ArrayList<z0.a> r3 = r9.f86090d
            int r3 = p506z0.n1.b(r3, r4, r5)
            java.util.ArrayList<z0.a> r5 = r9.f86090d
            int r5 = r5.size()
            if (r3 < r5) goto L2a
            int r3 = r3 + (-1)
        L2a:
            int r5 = r3 + 1
            r6 = r0
        L2d:
            if (r3 < 0) goto L53
            java.util.ArrayList<z0.a> r7 = r9.f86090d
            java.lang.Object r7 = r7.get(r3)
            z0.a r7 = (p506z0.C6953a) r7
            int r8 = r9.c(r7)
            if (r8 < r10) goto L53
            if (r8 >= r4) goto L50
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r7.f85995a = r5
            if (r1 == 0) goto L4b
            java.lang.Object r5 = r1.remove(r7)
            z0.a0 r5 = (p506z0.C6954a0) r5
        L4b:
            if (r6 != 0) goto L4f
            int r6 = r3 + 1
        L4f:
            r5 = r3
        L50:
            int r3 = r3 + (-1)
            goto L2d
        L53:
            if (r5 >= r6) goto L56
            r0 = r2
        L56:
            if (r0 == 0) goto L61
            java.util.ArrayList<z0.a> r1 = r9.f86090d
            java.util.List r1 = r1.subList(r5, r6)
            r1.clear()
        L61:
            r9.f86093g = r10
            int r1 = r9.f86094h
            int r1 = r1 + r11
            r9.f86094h = r1
            int r1 = r9.f86098m
            if (r1 <= r10) goto L73
            int r1 = r1 - r11
            int r10 = java.lang.Math.max(r10, r1)
            r9.f86098m = r10
        L73:
            int r10 = r9.f86106u
            int r1 = r9.f86093g
            if (r10 < r1) goto L7c
            int r10 = r10 - r11
            r9.f86106u = r10
        L7c:
            int r10 = r9.f86107v
            if (r10 < 0) goto L93
            int[] r11 = r9.f86088b
            int r1 = r9.r(r10)
            int r1 = r1 * 5
            int r1 = r1 + r2
            r11 = r11[r1]
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r11 = r11 & r1
            if (r11 == 0) goto L93
            r9.W(r10)
        L93:
            return r0
    }

    public final void L(int r3, int r4, int r5) {
            r2 = this;
            if (r4 <= 0) goto L1b
            int r0 = r2.l
            int r1 = r3 + r4
            r2.C(r1, r5)
            r2.f86097k = r3
            int r0 = r0 + r4
            r2.l = r0
            java.lang.Object[] r5 = r2.f86089c
            r0 = 0
            java.util.Arrays.fill(r5, r3, r1, r0)
            int r5 = r2.f86096j
            if (r5 < r3) goto L1b
            int r5 = r5 - r4
            r2.f86096j = r5
        L1b:
            return
    }

    public final java.lang.Object M(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            int r0 = r3.r(r4)
            int[] r1 = r3.f86088b
            int r0 = r3.P(r0, r1)
            int[] r1 = r3.f86088b
            int r2 = r4 + 1
            int r2 = r3.r(r2)
            int r1 = r3.g(r2, r1)
            int r2 = r0 + r5
            if (r2 < r0) goto L1d
            if (r2 >= r1) goto L1d
            goto L36
        L1d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Write to an invalid slot index "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " for group "
            r0.append(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            p506z0.C7003v.a(r4)
        L36:
            int r4 = r3.h(r2)
            java.lang.Object[] r3 = r3.f86089c
            r5 = r3[r4]
            r3[r4] = r6
            return r5
    }

    public final int N() {
            r3 = this;
            int r0 = r3.f86105t
            int r0 = r3.r(r0)
            int r1 = r3.f86105t
            int[] r2 = r3.f86088b
            int r2 = p506z0.n1.a(r0, r2)
            int r2 = r2 + r1
            r3.f86105t = r2
            int[] r1 = r3.f86088b
            int r2 = r3.r(r2)
            int r1 = r3.g(r2, r1)
            r3.f86095i = r1
            int[] r3 = r3.f86088b
            int r0 = r0 * 5
            r1 = 1
            int r0 = r0 + r1
            r3 = r3[r0]
            r0 = 1073741824(0x40000000, float:2.0)
            r0 = r0 & r3
            if (r0 == 0) goto L2b
            return r1
        L2b:
            r0 = 67108863(0x3ffffff, float:1.5046327E-36)
            r3 = r3 & r0
            return r3
    }

    public final void O() {
            r2 = this;
            int r0 = r2.f86106u
            r2.f86105t = r0
            int[] r1 = r2.f86088b
            int r0 = r2.r(r0)
            int r0 = r2.g(r0, r1)
            r2.f86095i = r0
            return
    }

    public final int P(int r2, int[] r3) {
            r1 = this;
            int r0 = r1.o()
            if (r2 < r0) goto Ld
            java.lang.Object[] r2 = r1.f86089c
            int r2 = r2.length
            int r1 = r1.l
            int r2 = r2 - r1
            return r2
        Ld:
            int r2 = p506z0.n1.c(r2, r3)
            int r3 = r1.l
            java.lang.Object[] r1 = r1.f86089c
            int r1 = r1.length
            if (r2 >= 0) goto L1d
            int r1 = r1 - r3
            int r1 = r1 + r2
            int r1 = r1 + 1
            return r1
        L1d:
            return r2
    }

    public final p506z0.C6954a0 Q(int r3) {
            r2 = this;
            java.util.HashMap<z0.a, z0.a0> r0 = r2.f86091e
            r1 = 0
            if (r0 == 0) goto L12
            z0.a r2 = r2.T(r3)
            if (r2 == 0) goto L12
            java.lang.Object r2 = r0.get(r2)
            z0.a0 r2 = (p506z0.C6954a0) r2
            return r2
        L12:
            return r1
    }

    public final void R() {
            r2 = this;
            int r0 = r2.f86099n
            if (r0 != 0) goto L5
            goto La
        L5:
            java.lang.String r0 = "Key must be supplied when inserting"
            p506z0.C7003v.a(r0)
        La:
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            r1 = 0
            r2.S(r1, r0, r0, r1)
            return
    }

    public final void S(int r12, java.lang.Object r13, java.lang.Object r14, boolean r15) {
            r11 = this;
            int r0 = r11.f86107v
            int r1 = r11.f86099n
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto La
            r1 = r3
            goto Lb
        La:
            r1 = r2
        Lb:
            Ag.b r4 = r11.f86103r
            int r5 = r11.f86100o
            r4.c(r5)
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 == 0) goto Lbd
            int r1 = r11.f86105t
            int[] r5 = r11.f86088b
            int r6 = r11.r(r1)
            int r5 = r11.g(r6, r5)
            r11.w(r3)
            r11.f86095i = r5
            r11.f86096j = r5
            int r6 = r11.r(r1)
            if (r13 == r4) goto L31
            r7 = r3
            goto L32
        L31:
            r7 = r2
        L32:
            if (r15 != 0) goto L38
            if (r14 == r4) goto L38
            r4 = r3
            goto L39
        L38:
            r4 = r2
        L39:
            int r8 = r11.l
            int r9 = r11.f86097k
            java.lang.Object[] r10 = r11.f86089c
            int r10 = r10.length
            int r5 = i(r5, r9, r8, r10)
            if (r5 < 0) goto L53
            int r8 = r11.f86098m
            if (r8 >= r1) goto L53
            java.lang.Object[] r8 = r11.f86089c
            int r8 = r8.length
            int r9 = r11.l
            int r8 = r8 - r9
            int r8 = r8 - r5
            int r8 = r8 + r3
            int r5 = -r8
        L53:
            int[] r3 = r11.f86088b
            int r8 = r11.f86107v
            int r6 = r6 * 5
            r3[r6] = r12
            int r12 = r6 + 1
            int r9 = r15 << 30
            int r10 = r7 << 29
            r9 = r9 | r10
            int r10 = r4 << 28
            r9 = r9 | r10
            r3[r12] = r9
            int r12 = r6 + 2
            r3[r12] = r8
            int r12 = r6 + 3
            r3[r12] = r2
            int r6 = r6 + 4
            r3[r6] = r5
            int r12 = r15 + r7
            int r12 = r12 + r4
            if (r12 <= 0) goto L96
            r11.x(r12, r1)
            java.lang.Object[] r12 = r11.f86089c
            int r3 = r11.f86095i
            if (r15 == 0) goto L86
            int r15 = r3 + 1
            r12[r3] = r14
            r3 = r15
        L86:
            if (r7 == 0) goto L8d
            int r15 = r3 + 1
            r12[r3] = r13
            r3 = r15
        L8d:
            if (r4 == 0) goto L94
            int r13 = r3 + 1
            r12[r3] = r14
            r3 = r13
        L94:
            r11.f86095i = r3
        L96:
            r11.f86100o = r2
            int r12 = r1 + 1
            r11.f86107v = r1
            r11.f86105t = r12
            if (r0 < 0) goto L118
            z0.a0 r13 = r11.Q(r0)
            if (r13 == 0) goto L118
            z0.a0 r13 = r13.b()
            z0.a r14 = r11.b(r1)
            java.util.ArrayList<java.lang.Object> r15 = r13.f85996a
            if (r15 != 0) goto Lb7
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
        Lb7:
            r13.f85996a = r15
            r15.add(r14)
            goto L118
        Lbd:
            Ag.b r12 = r11.f86101p
            r12.c(r0)
            int r12 = r11.o()
            int r13 = r11.f86094h
            int r12 = r12 - r13
            int r13 = r11.f86106u
            int r12 = r12 - r13
            Ag.b r13 = r11.f86102q
            r13.c(r12)
            int r12 = r11.f86105t
            int r13 = r11.r(r12)
            boolean r0 = kotlin.jvm.internal.l.c(r14, r4)
            if (r0 != 0) goto Le8
            if (r15 == 0) goto Le5
            int r15 = r11.f86105t
            r11.X(r15, r14)
            goto Le8
        Le5:
            r11.V(r14)
        Le8:
            int[] r14 = r11.f86088b
            int r14 = r11.P(r13, r14)
            r11.f86095i = r14
            int[] r14 = r11.f86088b
            int r15 = r11.f86105t
            int r15 = r15 + r3
            int r15 = r11.r(r15)
            int r14 = r11.g(r15, r14)
            r11.f86096j = r14
            int[] r14 = r11.f86088b
            int r13 = r13 * 5
            int r15 = r13 + 1
            r15 = r14[r15]
            r0 = 67108863(0x3ffffff, float:1.5046327E-36)
            r15 = r15 & r0
            r11.f86100o = r15
            r11.f86107v = r12
            int r15 = r12 + 1
            r11.f86105t = r15
            int r13 = r13 + 3
            r13 = r14[r13]
            int r12 = r12 + r13
        L118:
            r11.f86106u = r12
            return
    }

    public final p506z0.C6953a T(int r3) {
            r2 = this;
            r0 = 0
            if (r3 < 0) goto L1c
            int r1 = r2.p()
            if (r3 >= r1) goto L1c
            java.util.ArrayList<z0.a> r1 = r2.f86090d
            int r2 = r2.p()
            int r2 = p506z0.n1.e(r1, r3, r2)
            if (r2 < 0) goto L1c
            java.lang.Object r2 = r1.get(r2)
            z0.a r2 = (p506z0.C6953a) r2
            return r2
        L1c:
            return r0
    }

    public final void U(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f86099n
            if (r0 <= 0) goto L2c
            int r0 = r3.f86095i
            int r1 = r3.f86097k
            if (r0 == r1) goto L2c
            F.B<F.H<java.lang.Object>> r0 = r3.f86104s
            if (r0 != 0) goto L13
            F.B r0 = new F.B
            r0.<init>()
        L13:
            r3.f86104s = r0
            int r3 = r3.f86107v
            java.lang.Object r1 = r0.b(r3)
            if (r1 != 0) goto L26
            F.H r1 = new F.H
            r2 = 0
            r1.<init>(r2)
            r0.i(r3, r1)
        L26:
            F.H r1 = (F.H) r1
            r1.g(r4)
            return
        L2c:
            r3.H(r4)
            return
    }

    public final void V(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f86105t
            int r0 = r4.r(r0)
            int[] r1 = r4.f86088b
            int r2 = r0 * 5
            int r2 = r2 + 1
            r1 = r1[r2]
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r3
            if (r1 == 0) goto L14
            goto L19
        L14:
            java.lang.String r1 = "Updating the data of a group that was not created with a data slot"
            p506z0.C7003v.a(r1)
        L19:
            java.lang.Object[] r1 = r4.f86089c
            int[] r3 = r4.f86088b
            int r0 = r4.g(r0, r3)
            r2 = r3[r2]
            int r2 = r2 >> 29
            int r2 = java.lang.Integer.bitCount(r2)
            int r2 = r2 + r0
            int r4 = r4.h(r2)
            r1[r4] = r5
            return
    }

    public final void W(int r2) {
            r1 = this;
            if (r2 < 0) goto L10
            F.A r0 = r1.f86108x
            if (r0 != 0) goto Ld
            F.A r0 = new F.A
            r0.<init>()
            r1.f86108x = r0
        Ld:
            p506z0.L0.a(r0, r2)
        L10:
            return
    }

    public final void X(int r5, java.lang.Object r6) {
            r4 = this;
            int r0 = r4.r(r5)
            int[] r1 = r4.f86088b
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L2e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Updating the node of a group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            p506z0.C7003v.a(r5)
        L2e:
            java.lang.Object[] r5 = r4.f86089c
            int[] r1 = r4.f86088b
            int r0 = r4.g(r0, r1)
            int r4 = r4.h(r0)
            r5[r4] = r6
            return
    }

    public final void a(int r4) {
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 < 0) goto L6
            r2 = r1
            goto L7
        L6:
            r2 = r0
        L7:
            if (r2 != 0) goto Le
            java.lang.String r2 = "Cannot seek backwards"
            p506z0.C7003v.a(r2)
        Le:
            int r2 = r3.f86099n
            if (r2 > 0) goto L14
            r2 = r1
            goto L15
        L14:
            r2 = r0
        L15:
            if (r2 != 0) goto L1c
            java.lang.String r2 = "Cannot call seek() while inserting"
            p506z0.K0.b(r2)
        L1c:
            if (r4 != 0) goto L1f
            return
        L1f:
            int r2 = r3.f86105t
            int r2 = r2 + r4
            int r4 = r3.f86107v
            if (r2 < r4) goto L2b
            int r4 = r3.f86106u
            if (r2 > r4) goto L2b
            r0 = r1
        L2b:
            if (r0 != 0) goto L4f
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot seek outside the current group ("
            r4.<init>(r0)
            int r0 = r3.f86107v
            r4.append(r0)
            r0 = 45
            r4.append(r0)
            int r0 = r3.f86106u
            r4.append(r0)
            r0 = 41
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            p506z0.C7003v.a(r4)
        L4f:
            r3.f86105t = r2
            int[] r4 = r3.f86088b
            int r0 = r3.r(r2)
            int r4 = r3.g(r0, r4)
            r3.f86095i = r4
            r3.f86096j = r4
            return
    }

    public final p506z0.C6953a b(int r5) {
            r4 = this;
            java.util.ArrayList<z0.a> r0 = r4.f86090d
            int r1 = r4.p()
            int r1 = p506z0.n1.e(r0, r5, r1)
            if (r1 >= 0) goto L23
            z0.a r2 = new z0.a
            int r3 = r4.f86093g
            if (r5 > r3) goto L13
            goto L19
        L13:
            int r4 = r4.p()
            int r4 = r4 - r5
            int r5 = -r4
        L19:
            r2.<init>(r5)
            int r1 = r1 + 1
            int r4 = -r1
            r0.add(r4, r2)
            return r2
        L23:
            java.lang.Object r4 = r0.get(r1)
            z0.a r4 = (p506z0.C6953a) r4
            return r4
    }

    public final int c(p506z0.C6953a r1) {
            r0 = this;
            int r1 = r1.f85995a
            if (r1 >= 0) goto La
            int r0 = r0.p()
            int r0 = r0 + r1
            return r0
        La:
            return r1
    }

    public final void d() {
            r2 = this;
            int r0 = r2.f86099n
            int r1 = r0 + 1
            r2.f86099n = r1
            if (r0 != 0) goto L17
            int r0 = r2.o()
            int r1 = r2.f86094h
            int r0 = r0 - r1
            int r1 = r2.f86106u
            int r0 = r0 - r1
            Ag.b r2 = r2.f86102q
            r2.c(r0)
        L17:
            return
    }

    public final void e(boolean r8) {
            r7 = this;
            r0 = 1
            r7.w = r0
            if (r8 == 0) goto L2b
            Ag.b r8 = r7.f86101p
            int r8 = r8.f489a
            if (r8 != 0) goto L2b
            int r8 = r7.p()
            r7.B(r8)
            java.lang.Object[] r8 = r7.f86089c
            int r8 = r8.length
            int r0 = r7.l
            int r8 = r8 - r0
            int r0 = r7.f86093g
            r7.C(r8, r0)
            int r8 = r7.f86097k
            int r0 = r7.l
            int r0 = r0 + r8
            java.lang.Object[] r1 = r7.f86089c
            r2 = 0
            java.util.Arrays.fill(r1, r8, r0, r2)
            r7.I()
        L2b:
            int[] r8 = r7.f86088b
            int r0 = r7.f86093g
            java.lang.Object[] r1 = r7.f86089c
            int r2 = r7.f86097k
            java.util.ArrayList<z0.a> r3 = r7.f86090d
            java.util.HashMap<z0.a, z0.a0> r4 = r7.f86091e
            F.B<F.C> r5 = r7.f86092f
            z0.l1 r7 = r7.f86087a
            r7.getClass()
            boolean r6 = r7.f86073g
            if (r6 == 0) goto L43
            goto L48
        L43:
            java.lang.String r6 = "Unexpected writer close()"
            p506z0.K0.a(r6)
        L48:
            r6 = 0
            r7.f86073g = r6
            r7.f86067a = r8
            r7.f86068b = r0
            r7.f86069c = r1
            r7.f86070d = r2
            r7.f86075j = r3
            r7.f86076k = r4
            r7.l = r5
            return
    }

    public final int f(int r2) {
            r1 = this;
            int[] r0 = r1.f86088b
            int r2 = r1.r(r2)
            int r1 = r1.g(r2, r0)
            return r1
    }

    public final int g(int r2, int[] r3) {
            r1 = this;
            int r0 = r1.o()
            if (r2 < r0) goto Ld
            java.lang.Object[] r2 = r1.f86089c
            int r2 = r2.length
            int r1 = r1.l
            int r2 = r2 - r1
            return r2
        Ld:
            int r2 = r2 * 5
            int r2 = r2 + 4
            r2 = r3[r2]
            int r3 = r1.l
            java.lang.Object[] r1 = r1.f86089c
            int r1 = r1.length
            if (r2 >= 0) goto L1f
            int r1 = r1 - r3
            int r1 = r1 + r2
            int r1 = r1 + 1
            return r1
        L1f:
            return r2
    }

    public final int h(int r2) {
            r1 = this;
            int r0 = r1.l
            int r1 = r1.f86097k
            if (r2 >= r1) goto L8
            r1 = 0
            goto L9
        L8:
            r1 = 1
        L9:
            int r0 = r0 * r1
            int r0 = r0 + r2
            return r0
    }

    public final void j() {
            r14 = this;
            int r0 = r14.f86099n
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            int r3 = r14.f86105t
            int r4 = r14.f86106u
            int r5 = r14.f86107v
            int r6 = r14.r(r5)
            int r7 = r14.f86100o
            int r8 = r3 - r5
            int[] r9 = r14.f86088b
            int r10 = r6 * 5
            int r11 = r10 + 1
            r9 = r9[r11]
            r12 = 1073741824(0x40000000, float:2.0)
            r9 = r9 & r12
            if (r9 == 0) goto L26
            r9 = r2
            goto L27
        L26:
            r9 = r1
        L27:
            Ag.b r13 = r14.f86103r
            if (r0 == 0) goto L81
            F.B<F.H<java.lang.Object>> r0 = r14.f86104s
            if (r0 == 0) goto L4c
            java.lang.Object r3 = r0.b(r5)
            F.H r3 = (F.H) r3
            if (r3 == 0) goto L4c
            java.lang.Object[] r4 = r3.f3526a
            int r3 = r3.f3527b
            r11 = r1
        L3c:
            if (r11 >= r3) goto L46
            r12 = r4[r11]
            r14.H(r12)
            int r11 = r11 + 1
            goto L3c
        L46:
            java.lang.Object r0 = r0.g(r5)
            F.H r0 = (F.H) r0
        L4c:
            int[] r0 = r14.f86088b
            int r10 = r10 + 3
            r0[r10] = r8
            p506z0.n1.d(r6, r7, r0)
            int r0 = r13.b()
            if (r9 == 0) goto L5c
            r7 = r2
        L5c:
            int r0 = r0 + r7
            r14.f86100o = r0
            int[] r0 = r14.f86088b
            int r0 = r14.G(r5, r0)
            r14.f86107v = r0
            if (r0 >= 0) goto L6e
            int r0 = r14.p()
            goto L73
        L6e:
            int r0 = r0 + r2
            int r0 = r14.r(r0)
        L73:
            if (r0 >= 0) goto L76
            goto L7c
        L76:
            int[] r1 = r14.f86088b
            int r1 = r14.g(r0, r1)
        L7c:
            r14.f86095i = r1
            r14.f86096j = r1
            return
        L81:
            if (r3 != r4) goto L84
            goto L89
        L84:
            java.lang.String r0 = "Expected to be at the end of a group"
            p506z0.C7003v.a(r0)
        L89:
            int[] r0 = r14.f86088b
            int r10 = r10 + 3
            r3 = r0[r10]
            r4 = r0[r11]
            r11 = 67108863(0x3ffffff, float:1.5046327E-36)
            r4 = r4 & r11
            r0[r10] = r8
            p506z0.n1.d(r6, r7, r0)
            Ag.b r0 = r14.f86101p
            int r0 = r0.b()
            int r6 = r14.o()
            int r10 = r14.f86094h
            int r6 = r6 - r10
            Ag.b r10 = r14.f86102q
            int r10 = r10.b()
            int r6 = r6 - r10
            r14.f86106u = r6
            r14.f86107v = r0
            int[] r6 = r14.f86088b
            int r5 = r14.G(r5, r6)
            int r6 = r13.b()
            r14.f86100o = r6
            if (r5 != r0) goto Lc9
            if (r9 == 0) goto Lc3
            goto Lc5
        Lc3:
            int r1 = r7 - r4
        Lc5:
            int r6 = r6 + r1
            r14.f86100o = r6
            return
        Lc9:
            int r8 = r8 - r3
            if (r9 == 0) goto Lce
            r7 = r1
            goto Lcf
        Lce:
            int r7 = r7 - r4
        Lcf:
            if (r8 != 0) goto Ld3
            if (r7 == 0) goto L10a
        Ld3:
            if (r5 == 0) goto L10a
            if (r5 == r0) goto L10a
            if (r7 != 0) goto Ldb
            if (r8 == 0) goto L10a
        Ldb:
            int r3 = r14.r(r5)
            if (r8 == 0) goto Lec
            int[] r4 = r14.f86088b
            int r6 = r3 * 5
            int r6 = r6 + 3
            r9 = r4[r6]
            int r9 = r9 + r8
            r4[r6] = r9
        Lec:
            if (r7 == 0) goto Lfa
            int[] r4 = r14.f86088b
            int r6 = r3 * 5
            int r6 = r6 + r2
            r6 = r4[r6]
            r6 = r6 & r11
            int r6 = r6 + r7
            p506z0.n1.d(r3, r6, r4)
        Lfa:
            int[] r4 = r14.f86088b
            int r3 = r3 * 5
            int r3 = r3 + r2
            r3 = r4[r3]
            r3 = r3 & r12
            if (r3 == 0) goto L105
            r7 = r1
        L105:
            int r5 = r14.G(r5, r4)
            goto Ld3
        L10a:
            int r0 = r14.f86100o
            int r0 = r0 + r7
            r14.f86100o = r0
            return
    }

    public final void k() {
            r2 = this;
            int r0 = r2.f86099n
            if (r0 <= 0) goto L5
            goto La
        L5:
            java.lang.String r0 = "Unbalanced begin/end insert"
            p506z0.K0.b(r0)
        La:
            int r0 = r2.f86099n
            int r0 = r0 + (-1)
            r2.f86099n = r0
            if (r0 != 0) goto L32
            Ag.b r0 = r2.f86103r
            int r0 = r0.f489a
            Ag.b r1 = r2.f86101p
            int r1 = r1.f489a
            if (r0 != r1) goto L1d
            goto L22
        L1d:
            java.lang.String r0 = "startGroup/endGroup mismatch while inserting"
            p506z0.C7003v.a(r0)
        L22:
            int r0 = r2.o()
            int r1 = r2.f86094h
            int r0 = r0 - r1
            Ag.b r1 = r2.f86102q
            int r1 = r1.b()
            int r0 = r0 - r1
            r2.f86106u = r0
        L32:
            return
    }

    public final void l(int r5) {
            r4 = this;
            int r0 = r4.f86099n
            r1 = 0
            r2 = 1
            if (r0 > 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "Cannot call ensureStarted() while inserting"
            p506z0.C7003v.a(r0)
        L10:
            int r0 = r4.f86107v
            if (r0 == r5) goto L47
            if (r5 < r0) goto L1b
            int r3 = r4.f86106u
            if (r5 >= r3) goto L1b
            r1 = r2
        L1b:
            if (r1 != 0) goto L36
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Started group at "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = " must be a subgroup of the group at "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            p506z0.C7003v.a(r0)
        L36:
            int r0 = r4.f86105t
            int r1 = r4.f86095i
            int r2 = r4.f86096j
            r4.f86105t = r5
            r4.R()
            r4.f86105t = r0
            r4.f86095i = r1
            r4.f86096j = r2
        L47:
            return
    }

    public final void m(int r3, int r4, int r5) {
            r2 = this;
            int r0 = r2.f86093g
            if (r3 >= r0) goto L5
            goto Ld
        L5:
            int r0 = r2.p()
            int r0 = r0 - r3
            int r0 = r0 + 2
            int r3 = -r0
        Ld:
            if (r5 >= r4) goto L2f
            int[] r0 = r2.f86088b
            int r1 = r2.r(r5)
            int r1 = r1 * 5
            int r1 = r1 + 2
            r0[r1] = r3
            int[] r0 = r2.f86088b
            int r1 = r2.r(r5)
            int r1 = r1 * 5
            int r1 = r1 + 3
            r0 = r0[r1]
            int r0 = r0 + r5
            int r1 = r5 + 1
            r2.m(r5, r0, r1)
            r5 = r0
            goto Ld
        L2f:
            return
    }

    public final void n(int r21, p308oi.p<? super java.lang.Integer, java.lang.Object, kotlin.Unit> r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            int[] r3 = r0.f86088b
            int r3 = r0.G(r1, r3)
            int r4 = r0.p()
            int r5 = r20.u(r21)
            int r5 = r5 + r1
            r7 = r1
            r8 = 0
            r9 = 0
        L18:
            if (r7 >= r5) goto L141
            int r10 = r0.f(r7)
            int r11 = r7 + 1
            int r12 = r0.f(r11)
        L24:
            if (r10 >= r12) goto L91
            int r14 = r0.h(r10)
            java.lang.Object[] r15 = r0.f86089c
            r14 = r15[r14]
            boolean r15 = r14 instanceof p506z0.C6964d1
            if (r15 == 0) goto L83
            r15 = r14
            z0.d1 r15 = (p506z0.C6964d1) r15
            int r15 = r15.f86008b
            if (r15 < 0) goto L83
            int r14 = r0.u(r7)
            int r14 = r14 + r7
            r6 = r11
            r13 = 0
        L40:
            if (r6 >= r14) goto L66
            if (r13 >= r15) goto L66
            int r17 = r0.r(r6)
            r18 = r3
            int[] r3 = r0.f86088b
            int r17 = r17 * 5
            int r19 = r17 + 3
            r19 = r3[r19]
            int r6 = r19 + r6
            if (r6 >= r14) goto L63
            int r17 = r17 + 1
            r3 = r3[r17]
            r17 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r3 & r17
            if (r3 == 0) goto L61
            goto L63
        L61:
            int r13 = r13 + 1
        L63:
            r3 = r18
            goto L40
        L66:
            r18 = r3
            if (r8 != 0) goto L72
            int[] r3 = F.C1106n.f3649a
            F.C r8 = new F.C
            r3 = 0
            r8.<init>(r3)
        L72:
            if (r9 != 0) goto L79
            F.A r9 = new F.A
            r9.<init>()
        L79:
            r8.b(r6)
            r9.e(r6)
            r9.e(r10)
            goto L8c
        L83:
            r18 = r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            r2.invoke(r3, r14)
        L8c:
            int r10 = r10 + 1
            r3 = r18
            goto L24
        L91:
            r18 = r3
            if (r11 >= r4) goto L9c
            int[] r3 = r0.f86088b
            int r3 = r0.G(r11, r3)
            goto L9d
        L9c:
            r3 = -1
        L9d:
            if (r3 == r7) goto L136
            r6 = r18
        La1:
            if (r9 == 0) goto L121
            if (r8 == 0) goto L121
            boolean r10 = r8.e(r7)
            if (r10 == 0) goto L121
            int r10 = r9.f3637b
            int r12 = r10 / 2
            r14 = 0
            r15 = 0
        Lb1:
            if (r14 >= r12) goto Lef
            int r13 = r14 * 2
            r18 = r4
            int r4 = r9.b(r13)
            if (r4 != r7) goto Ld3
            int r13 = r13 + 1
            int r4 = r9.b(r13)
            java.lang.Object[] r13 = r0.f86089c
            int r19 = r0.h(r4)
            r13 = r13[r19]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2.invoke(r4, r13)
            goto Le8
        Ld3:
            if (r13 == r15) goto Le6
            int r2 = r15 + 1
            r9.i(r15, r4)
            int r15 = r15 + 2
            int r13 = r13 + 1
            int r4 = r9.b(r13)
            r9.i(r2, r4)
            goto Le8
        Le6:
            int r15 = r15 + 2
        Le8:
            int r14 = r14 + 1
            r2 = r22
            r4 = r18
            goto Lb1
        Lef:
            r18 = r4
            if (r15 == r10) goto L10e
            if (r15 < 0) goto L119
            int r2 = r9.f3637b
            if (r15 > r2) goto L119
            if (r10 < 0) goto L119
            if (r10 > r2) goto L119
            if (r10 < r15) goto L111
            if (r10 == r15) goto L10e
            if (r10 >= r2) goto L108
            int[] r4 = r9.f3636a
            p242la.C5335f0.f(r15, r10, r2, r4, r4)
        L108:
            int r2 = r9.f3637b
            int r10 = r10 - r15
            int r2 = r2 - r10
            r9.f3637b = r2
        L10e:
            r16 = 0
            goto L124
        L111:
            java.lang.String r0 = "The end index must be < start index"
            E.a.l(r0)
            r16 = 0
            throw r16
        L119:
            r16 = 0
            java.lang.String r0 = "Index must be between 0 and size"
            E.a.m(r0)
            throw r16
        L121:
            r18 = r4
            goto L10e
        L124:
            if (r7 == r1) goto L13a
            if (r6 == r3) goto L13a
            int[] r2 = r0.f86088b
            int r2 = r0.G(r6, r2)
            r7 = r6
            r4 = r18
            r6 = r2
            r2 = r22
            goto La1
        L136:
            r18 = r4
            r16 = 0
        L13a:
            r2 = r22
            r7 = r11
            r4 = r18
            goto L18
        L141:
            return
    }

    public final int o() {
            r0 = this;
            int[] r0 = r0.f86088b
            int r0 = r0.length
            int r0 = r0 / 5
            return r0
    }

    public final int p() {
            r1 = this;
            int r0 = r1.o()
            int r1 = r1.f86094h
            int r0 = r0 - r1
            return r0
    }

    public final java.lang.Object q(int r5) {
            r4 = this;
            int r5 = r4.r(r5)
            int[] r0 = r4.f86088b
            int r1 = r5 * 5
            int r1 = r1 + 1
            r2 = r0[r1]
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r2 = r2 & r3
            if (r2 == 0) goto L23
            java.lang.Object[] r2 = r4.f86089c
            int r4 = r4.g(r5, r0)
            r5 = r0[r1]
            int r5 = r5 >> 29
            int r5 = java.lang.Integer.bitCount(r5)
            int r5 = r5 + r4
            r4 = r2[r5]
            return r4
        L23:
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            return r4
    }

    public final int r(int r2) {
            r1 = this;
            int r0 = r1.f86094h
            int r1 = r1.f86093g
            if (r2 >= r1) goto L8
            r1 = 0
            goto L9
        L8:
            r1 = 1
        L9:
            int r0 = r0 * r1
            int r0 = r0 + r2
            return r0
    }

    public final int s(int r2) {
            r1 = this;
            int[] r0 = r1.f86088b
            int r1 = r1.r(r2)
            int r1 = r1 * 5
            r1 = r0[r1]
            return r1
    }

    public final java.lang.Object t(int r4) {
            r3 = this;
            int r4 = r3.r(r4)
            int[] r0 = r3.f86088b
            int r4 = r4 * 5
            int r1 = r4 + 1
            r1 = r0[r1]
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r1
            if (r2 == 0) goto L21
            java.lang.Object[] r3 = r3.f86089c
            int r4 = r4 + 4
            r4 = r0[r4]
            int r0 = r1 >> 30
            int r0 = java.lang.Integer.bitCount(r0)
            int r0 = r0 + r4
            r3 = r3[r0]
            return r3
        L21:
            r3 = 0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SlotWriter(current = "
            r0.<init>(r1)
            int r1 = r2.f86105t
            r0.append(r1)
            java.lang.String r1 = " end="
            r0.append(r1)
            int r1 = r2.f86106u
            r0.append(r1)
            java.lang.String r1 = " size = "
            r0.append(r1)
            int r1 = r2.p()
            r0.append(r1)
            java.lang.String r1 = " gap="
            r0.append(r1)
            int r1 = r2.f86093g
            r0.append(r1)
            r1 = 45
            r0.append(r1)
            int r1 = r2.f86093g
            int r2 = r2.f86094h
            int r1 = r1 + r2
            r0.append(r1)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final int u(int r2) {
            r1 = this;
            int[] r0 = r1.f86088b
            int r1 = r1.r(r2)
            int r1 = p506z0.n1.a(r1, r0)
            return r1
    }

    public final boolean v(int r6, int r7) {
            r5 = this;
            int r0 = r5.f86107v
            r1 = 0
            if (r7 != r0) goto L8
            int r5 = r5.f86106u
            goto L45
        L8:
            Ag.b r0 = r5.f86101p
            int r2 = r0.a(r1)
            if (r7 <= r2) goto L16
            int r5 = r5.u(r7)
        L14:
            int r5 = r5 + r7
            goto L45
        L16:
            java.io.Serializable r2 = r0.f490b
            int[] r2 = (int[]) r2
            int r3 = r2.length
            int r0 = r0.f489a
            int r0 = java.lang.Math.min(r3, r0)
            r3 = r1
        L22:
            if (r3 >= r0) goto L2c
            r4 = r2[r3]
            if (r4 != r7) goto L29
            goto L2d
        L29:
            int r3 = r3 + 1
            goto L22
        L2c:
            r3 = -1
        L2d:
            if (r3 >= 0) goto L34
            int r5 = r5.u(r7)
            goto L14
        L34:
            int r0 = r5.o()
            int r2 = r5.f86094h
            int r0 = r0 - r2
            Ag.b r5 = r5.f86102q
            java.io.Serializable r5 = r5.f490b
            int[] r5 = (int[]) r5
            r5 = r5[r3]
            int r5 = r0 - r5
        L45:
            if (r6 <= r7) goto L4b
            if (r6 >= r5) goto L4b
            r5 = 1
            return r5
        L4b:
            return r1
    }

    public final void w(int r12) {
            r11 = this;
            if (r12 <= 0) goto L78
            int r0 = r11.f86105t
            r11.B(r0)
            int r1 = r11.f86093g
            int r2 = r11.f86094h
            int[] r3 = r11.f86088b
            int r4 = r3.length
            int r4 = r4 / 5
            int r5 = r4 - r2
            r6 = 0
            if (r2 >= r12) goto L3c
            int r7 = r4 * 2
            int r8 = r5 + r12
            int r7 = java.lang.Math.max(r7, r8)
            r8 = 32
            int r7 = java.lang.Math.max(r7, r8)
            int r8 = r7 * 5
            int[] r8 = new int[r8]
            int r7 = r7 - r5
            int r2 = r2 + r1
            int r9 = r1 + r7
            int r10 = r1 * 5
            p242la.C5335f0.f(r6, r6, r10, r3, r8)
            int r9 = r9 * 5
            int r2 = r2 * 5
            int r4 = r4 * 5
            p242la.C5335f0.f(r9, r2, r4, r3, r8)
            r11.f86088b = r8
            r2 = r7
        L3c:
            int r3 = r11.f86106u
            if (r3 < r1) goto L43
            int r3 = r3 + r12
            r11.f86106u = r3
        L43:
            int r3 = r1 + r12
            r11.f86093g = r3
            int r2 = r2 - r12
            r11.f86094h = r2
            if (r5 <= 0) goto L52
            int r0 = r0 + r12
            int r0 = r11.f(r0)
            goto L53
        L52:
            r0 = r6
        L53:
            int r2 = r11.f86098m
            if (r2 >= r1) goto L58
            goto L5a
        L58:
            int r6 = r11.f86097k
        L5a:
            int r2 = r11.l
            java.lang.Object[] r4 = r11.f86089c
            int r4 = r4.length
            int r0 = i(r0, r6, r2, r4)
            r2 = r1
        L64:
            if (r2 >= r3) goto L71
            int[] r4 = r11.f86088b
            int r5 = r2 * 5
            int r5 = r5 + 4
            r4[r5] = r0
            int r2 = r2 + 1
            goto L64
        L71:
            int r0 = r11.f86098m
            if (r0 < r1) goto L78
            int r0 = r0 + r12
            r11.f86098m = r0
        L78:
            return
    }

    public final void x(int r10, int r11) {
            r9 = this;
            if (r10 <= 0) goto L47
            int r0 = r9.f86095i
            r9.C(r0, r11)
            int r11 = r9.f86097k
            int r0 = r9.l
            if (r0 >= r10) goto L3a
            java.lang.Object[] r1 = r9.f86089c
            int r2 = r1.length
            int r3 = r2 - r0
            int r4 = r2 * 2
            int r5 = r3 + r10
            int r4 = java.lang.Math.max(r4, r5)
            r5 = 32
            int r4 = java.lang.Math.max(r4, r5)
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r6 = 0
            r7 = r6
        L24:
            if (r7 >= r4) goto L2c
            r8 = 0
            r5[r7] = r8
            int r7 = r7 + 1
            goto L24
        L2c:
            int r4 = r4 - r3
            int r0 = r0 + r11
            int r3 = r11 + r4
            java.lang.System.arraycopy(r1, r6, r5, r6, r11)
            int r2 = r2 - r0
            java.lang.System.arraycopy(r1, r0, r5, r3, r2)
            r9.f86089c = r5
            r0 = r4
        L3a:
            int r1 = r9.f86096j
            if (r1 < r11) goto L41
            int r1 = r1 + r10
            r9.f86096j = r1
        L41:
            int r11 = r11 + r10
            r9.f86097k = r11
            int r0 = r0 - r10
            r9.l = r0
        L47:
            return
    }

    public final boolean y(int r2) {
            r1 = this;
            int[] r0 = r1.f86088b
            int r1 = r1.r(r2)
            int r1 = r1 * 5
            r2 = 1
            int r1 = r1 + r2
            r1 = r0[r1]
            r0 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r0
            if (r1 == 0) goto L12
            return r2
        L12:
            r1 = 0
            return r1
    }
}
