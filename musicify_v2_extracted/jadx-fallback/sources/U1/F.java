package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements p070d2.b.InterfaceC0658b, U1.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public U1.C f21760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p048c2.f f21761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Map<p252m1.Z, p252m1.y0> f21762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f21763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.LinkedHashMap f21764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U1.G f21765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f21766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f21767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f21768i;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21769a = null;

        static {
                c2.e$b[] r0 = c2.e.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                c2.e$b r1 = c2.e.b.FIXED     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                c2.e$b r1 = c2.e.b.WRAP_CONTENT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                c2.e$b r1 = c2.e.b.MATCH_CONSTRAINT     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                c2.e$b r1 = c2.e.b.MATCH_PARENT     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                U1.F.a.f21769a = r0
                return
        }
    }

    public F(O1.c r6) {
            r5 = this;
            r5.<init>()
            c2.f r0 = new c2.f
            r1 = 0
            r0.<init>(r1, r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.f36557v0 = r2
            d2.b r2 = new d2.b
            r2.<init>(r0)
            r0.f36490w0 = r2
            d2.e r2 = new d2.e
            r2.<init>(r0)
            r0.f36491x0 = r2
            r2 = 0
            r0.f36493z0 = r2
            r0.f36473A0 = r1
            V1.d r3 = new V1.d
            r3.<init>()
            r0.f36474B0 = r3
            r0.f36477E0 = r1
            r0.f36478F0 = r1
            r3 = 4
            c2.c[] r4 = new p048c2.c[r3]
            r0.f36479G0 = r4
            c2.c[] r3 = new p048c2.c[r3]
            r0.f36480H0 = r3
            r3 = 257(0x101, float:3.6E-43)
            r0.f36481I0 = r3
            r0.f36482J0 = r1
            r0.f36483K0 = r1
            r0.f36484L0 = r2
            r0.f36485M0 = r2
            r0.f36486N0 = r2
            r0.f36487O0 = r2
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r0.f36488P0 = r1
            d2.b$a r1 = new d2.b$a
            r1.<init>()
            r0.f36489Q0 = r1
            r0.f36493z0 = r5
            d2.e r1 = r0.f36491x0
            r1.f56531f = r5
            r5.f21761b = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.f21762c = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.f21763d = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r5.f21764e = r0
            U1.G r0 = new U1.G
            r0.<init>(r6)
            r5.f21765f = r0
            r6 = 2
            int[] r0 = new int[r6]
            r5.f21766g = r0
            int[] r6 = new int[r6]
            r5.f21767h = r6
            r6 = 2143289344(0x7fc00000, float:NaN)
            r5.f21768i = r6
            return
    }

    public static void d(c2.e.b r5, int r6, int r7, int r8, boolean r9, boolean r10, int r11, int[] r12) {
            int[] r0 = U1.F.a.f21769a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L58
            r3 = 2
            if (r0 == r3) goto L53
            r4 = 3
            if (r0 == r4) goto L35
            r6 = 4
            if (r0 != r6) goto L1a
            r12[r1] = r11
            r12[r2] = r11
            return
        L1a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            java.lang.String r5 = " is not supported"
            r7.append(r5)
            java.lang.String r5 = r7.toString()
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L35:
            if (r10 != 0) goto L44
            if (r8 == r2) goto L3b
            if (r8 != r3) goto L42
        L3b:
            if (r8 == r3) goto L44
            if (r7 != r2) goto L44
            if (r9 == 0) goto L42
            goto L44
        L42:
            r5 = r1
            goto L45
        L44:
            r5 = r2
        L45:
            if (r5 == 0) goto L49
            r7 = r6
            goto L4a
        L49:
            r7 = r1
        L4a:
            r12[r1] = r7
            if (r5 == 0) goto L4f
            goto L50
        L4f:
            r6 = r11
        L50:
            r12[r2] = r6
            return
        L53:
            r12[r1] = r1
            r12[r2] = r11
            return
        L58:
            r12[r1] = r6
            r12[r2] = r6
            return
    }

    @Override // p070d2.b.InterfaceC0658b
    public final void a() {
            r0 = this;
            return
    }

    @Override // p070d2.b.InterfaceC0658b
    public final void b(p048c2.e r28, d2.b.a r29) {
            r27 = this;
            r0 = r27
            r1 = r28
            r2 = r29
            java.lang.String r3 = r1.f36447k
            java.util.LinkedHashMap r4 = r0.f21763d
            java.lang.Object r5 = r4.get(r3)
            java.lang.Integer[] r5 = (java.lang.Integer[]) r5
            c2.e$b r6 = r2.f56515a
            int r7 = r2.f56517c
            int r8 = r1.f36462s
            int r9 = r2.f56524j
            r14 = 0
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            r10 = 1
            if (r5 == 0) goto L27
            r11 = r5[r10]
            int r11 = r11.intValue()
            goto L28
        L27:
            r11 = r14
        L28:
            int r12 = r1.p()
            if (r11 != r12) goto L30
            r11 = r10
            goto L32
        L30:
            r11 = r10
            r10 = r14
        L32:
            boolean r12 = r1.F()
            U1.G r13 = r0.f21765f
            r17 = r12
            long r11 = r13.l
            int r12 = O1.a.h(r11)
            r11 = r13
            int[] r13 = r0.f21766g
            r18 = r14
            r16 = 1
            r14 = r11
            r11 = r17
            d(r6, r7, r8, r9, r10, r11, r12, r13)
            c2.e$b r6 = r2.f56516b
            int r7 = r2.f56518d
            int r8 = r1.f36464t
            int r9 = r2.f56524j
            if (r5 == 0) goto L5e
            r5 = r5[r18]
            int r5 = r5.intValue()
            goto L60
        L5e:
            r5 = r18
        L60:
            int r10 = r1.v()
            if (r5 != r10) goto L69
            r23 = r16
            goto L6b
        L69:
            r23 = r18
        L6b:
            boolean r24 = r1.G()
            long r10 = r14.l
            int r25 = O1.a.g(r10)
            int[] r5 = r0.f21767h
            r26 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            d(r19, r20, r21, r22, r23, r24, r25, r26)
            int[] r5 = r0.f21766g
            r6 = r5[r18]
            r5 = r5[r16]
            int[] r7 = r0.f21767h
            r8 = r7[r18]
            r7 = r7[r16]
            long r5 = O1.b.a(r6, r5, r8, r7)
            int r7 = r2.f56524j
            r8 = 2
            r11 = r16
            if (r7 == r11) goto Laf
            if (r7 == r8) goto Laf
            c2.e$b r7 = r2.f56515a
            c2.e$b r9 = c2.e.b.MATCH_CONSTRAINT
            if (r7 != r9) goto Laf
            int r7 = r1.f36462s
            if (r7 != 0) goto Laf
            c2.e$b r7 = r2.f56516b
            if (r7 != r9) goto Laf
            int r7 = r1.f36464t
            if (r7 == 0) goto L13b
        Laf:
            long r9 = r0.c(r1, r5)
            r7 = r18
            r1.f36439g = r7
            r7 = 32
            long r11 = r9 >> r7
            int r7 = (int) r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r7)
            int r12 = r1.f36468v
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r17 = 0
            if (r12 <= 0) goto Lcb
            goto Lcd
        Lcb:
            r13 = r17
        Lcd:
            int r12 = r1.w
            java.lang.Integer r19 = java.lang.Integer.valueOf(r12)
            if (r12 <= 0) goto Ld8
            r12 = r19
            goto Lda
        Ld8:
            r12 = r17
        Lda:
            java.lang.Comparable r11 = p425ui.j.l(r11, r13, r12)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r12
            int r9 = (int) r9
            java.lang.Integer r10 = java.lang.Integer.valueOf(r9)
            int r12 = r1.f36470y
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            if (r12 <= 0) goto Lf8
            goto Lfa
        Lf8:
            r13 = r17
        Lfa:
            int r12 = r1.f36471z
            java.lang.Integer r19 = java.lang.Integer.valueOf(r12)
            if (r12 <= 0) goto L105
            r12 = r19
            goto L107
        L105:
            r12 = r17
        L107:
            java.lang.Comparable r10 = p425ui.j.l(r10, r13, r12)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r11 == r7) goto L121
            int r7 = O1.a.i(r5)
            int r5 = O1.a.g(r5)
            long r5 = O1.b.a(r11, r11, r7, r5)
            r7 = 1
            goto L122
        L121:
            r7 = 0
        L122:
            if (r10 == r9) goto L132
            int r7 = O1.a.j(r5)
            int r5 = O1.a.h(r5)
            long r5 = O1.b.a(r7, r5, r10, r10)
            r10 = 1
            goto L133
        L132:
            r10 = r7
        L133:
            if (r10 == 0) goto L13b
            r0.c(r1, r5)
            r7 = 0
            r1.f36439g = r7
        L13b:
            java.util.Map<m1.Z, m1.y0> r0 = r0.f21762c
            java.lang.Object r5 = r1.f36444i0
            java.lang.Object r0 = r0.get(r5)
            m1.y0 r0 = (p252m1.y0) r0
            if (r0 == 0) goto L14a
            int r5 = r0.f65019a
            goto L14e
        L14a:
            int r5 = r1.v()
        L14e:
            r2.f56519e = r5
            if (r0 == 0) goto L155
            int r5 = r0.f65020b
            goto L159
        L155:
            int r5 = r1.p()
        L159:
            r2.f56520f = r5
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L19a
            boolean r6 = r14.f27604j
            java.util.ArrayList<c2.e> r7 = r14.f27603i
            if (r6 == 0) goto L18d
            r7.clear()
            java.util.ArrayList<java.lang.Object> r6 = r14.f27602h
            java.util.Iterator r6 = r6.iterator()
        L16e:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L18a
            java.lang.Object r9 = r6.next()
            java.util.HashMap<java.lang.Object, Z1.e> r10 = r14.f27597c
            java.lang.Object r9 = r10.get(r9)
            Z1.e r9 = (Z1.e) r9
            c2.e r9 = r9.b()
            if (r9 == 0) goto L16e
            r7.add(r9)
            goto L16e
        L18a:
            r9 = 0
            r14.f27604j = r9
        L18d:
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L19a
            m1.o r1 = p252m1.C5435b.f64951a
            int r0 = r0.h(r1)
            goto L19b
        L19a:
            r0 = r5
        L19b:
            if (r0 == r5) goto L19f
            r10 = 1
            goto L1a0
        L19f:
            r10 = 0
        L1a0:
            r2.f56522h = r10
            r2.f56521g = r0
            java.lang.Object r0 = r4.get(r3)
            if (r0 != 0) goto L1bf
            r0 = 3
            java.lang.Integer[] r0 = new java.lang.Integer[r0]
            r18 = 0
            r0[r18] = r15
            r16 = 1
            r0[r16] = r15
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r0[r8] = r1
            r4.put(r3, r0)
            goto L1c1
        L1bf:
            r18 = 0
        L1c1:
            java.lang.Integer[] r0 = (java.lang.Integer[]) r0
            int r1 = r2.f56519e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r18] = r1
            int r1 = r2.f56520f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r16 = 1
            r0[r16] = r1
            int r1 = r2.f56521g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0[r8] = r1
            int r0 = r2.f56519e
            int r1 = r2.f56517c
            if (r0 != r1) goto L1ed
            int r0 = r2.f56520f
            int r1 = r2.f56518d
            if (r0 == r1) goto L1ea
            goto L1ed
        L1ea:
            r14 = r18
            goto L1ef
        L1ed:
            r14 = r16
        L1ef:
            r2.f56523i = r14
            return
    }

    public final long c(p048c2.e r5, long r6) {
            r4 = this;
            java.lang.Object r0 = r5.f36444i0
            boolean r1 = r5 instanceof p048c2.m
            r2 = 0
            if (r1 == 0) goto L41
            boolean r4 = O1.a.f(r6)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L13
            r4 = r1
            goto L1c
        L13:
            boolean r4 = O1.a.d(r6)
            if (r4 == 0) goto L1b
            r4 = r0
            goto L1c
        L1b:
            r4 = r2
        L1c:
            boolean r3 = O1.a.e(r6)
            if (r3 == 0) goto L24
            r2 = r1
            goto L2b
        L24:
            boolean r1 = O1.a.c(r6)
            if (r1 == 0) goto L2b
            r2 = r0
        L2b:
            c2.m r5 = (p048c2.m) r5
            int r0 = O1.a.h(r6)
            int r6 = O1.a.g(r6)
            r5.a0(r4, r0, r2, r6)
            int r4 = r5.f36550E0
            int r5 = r5.f36551F0
            long r4 = F.C1100h.a(r4, r5)
            return r4
        L41:
            boolean r5 = r0 instanceof p252m1.Z
            if (r5 == 0) goto L5a
            r5 = r0
            m1.Z r5 = (p252m1.Z) r5
            m1.y0 r5 = r5.z(r6)
            java.util.Map<m1.Z, m1.y0> r4 = r4.f21762c
            r4.put(r0, r5)
            int r4 = r5.f65019a
            int r5 = r5.f65020b
            long r4 = F.C1100h.a(r4, r5)
            return r4
        L5a:
            long r4 = F.C1100h.a(r2, r2)
            return r4
    }

    public final void e(m1.y0.a r13, java.util.List<? extends p252m1.Z> r14, java.util.Map<p252m1.Z, p252m1.y0> r15) {
            r12 = this;
            r12.f21762c = r15
            java.util.LinkedHashMap r15 = r12.f21764e
            boolean r0 = r15.isEmpty()
            c2.f r1 = r12.f21761b
            r2 = 0
            if (r0 == 0) goto L5c
            java.util.ArrayList<c2.e> r0 = r1.f36557v0
            int r3 = r0.size()
            r4 = r2
        L14:
            if (r4 >= r3) goto L5c
            java.lang.Object r5 = r0.get(r4)
            c2.e r5 = (p048c2.e) r5
            java.lang.Object r6 = r5.f36444i0
            boolean r7 = r6 instanceof p252m1.Z
            if (r7 == 0) goto L59
            Z1.g r7 = new Z1.g
            Z1.g r5 = r5.f36445j
            c2.e r8 = r5.f27605a
            if (r8 == 0) goto L4d
            int r9 = r8.w()
            r5.f27606b = r9
            int r9 = r8.x()
            r5.f27607c = r9
            int r9 = r8.w()
            int r10 = r8.f36424X
            int r9 = r9 + r10
            r5.f27608d = r9
            int r9 = r8.x()
            int r10 = r8.f36425Y
            int r9 = r9 + r10
            r5.f27609e = r9
            Z1.g r8 = r8.f36445j
            r5.c(r8)
        L4d:
            r7.<init>(r5)
            m1.Z r6 = (p252m1.Z) r6
            java.lang.String r5 = Gj.C1149a.n(r6)
            r15.put(r5, r7)
        L59:
            int r4 = r4 + 1
            goto L14
        L5c:
            int r0 = r14.size()
            r3 = r2
        L61:
            if (r3 >= r0) goto L111
            java.lang.Object r4 = r14.get(r3)
            m1.Z r4 = (p252m1.Z) r4
            java.lang.String r5 = Gj.C1149a.n(r4)
            java.lang.Object r5 = r15.get(r5)
            Z1.g r5 = (Z1.g) r5
            if (r5 != 0) goto L78
        L75:
            r6 = r13
            goto L10c
        L78:
            java.util.Map<m1.Z, m1.y0> r6 = r12.f21762c
            java.lang.Object r4 = r6.get(r4)
            r7 = r4
            m1.y0 r7 = (p252m1.y0) r7
            if (r7 != 0) goto L84
            goto L75
        L84:
            int r4 = r5.f27620q
            r6 = 8
            if (r4 != r6) goto L8b
            goto L75
        L8b:
            float r4 = r5.f27612h
            boolean r4 = java.lang.Float.isNaN(r4)
            r8 = 0
            if (r4 == 0) goto Lec
            float r4 = r5.f27613i
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.f27614j
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.f27615k
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.l
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.f27616m
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.f27617n
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.f27618o
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            float r4 = r5.f27619p
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto Lec
            int r4 = r5.f27606b
            int r6 = (int) r8
            int r4 = r4 - r6
            int r5 = r5.f27607c
            int r5 = r5 - r6
            long r8 = (long) r4
            r4 = 32
            long r8 = r8 << r4
            long r4 = (long) r5
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r10
            long r4 = r4 | r8
            m1.y0.a.j(r13, r7, r4)
            goto L75
        Lec:
            U1.k r11 = new U1.k
            r11.<init>(r5)
            int r4 = r5.f27606b
            int r6 = (int) r8
            int r8 = r4 - r6
            int r4 = r5.f27607c
            int r9 = r4 - r6
            float r4 = r5.f27616m
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L106
            r4 = 0
        L103:
            r6 = r13
            r10 = r4
            goto L109
        L106:
            float r4 = r5.f27616m
            goto L103
        L109:
            r6.o(r7, r8, r9, r10, r11)
        L10c:
            int r3 = r3 + 1
            r13 = r6
            goto L61
        L111:
            U1.B r13 = U1.B.BOUNDS
            if (r13 != 0) goto L38d
            java.lang.String r13 = "{   root: {interpolated: { left:  0,  top:  0,"
            java.lang.StringBuilder r13 = G3.f.c(r13)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "  right:   "
            r14.<init>(r0)
            int r0 = r1.v()
            r14.append(r0)
            java.lang.String r0 = " ,"
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.append(r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r3 = "  bottom:  "
            r14.<init>(r3)
            int r3 = r1.p()
            r14.append(r3)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            r13.append(r14)
            java.lang.String r14 = " } }"
            r13.append(r14)
            java.util.ArrayList<c2.e> r14 = r1.f36557v0
            java.util.Iterator r14 = r14.iterator()
        L158:
            boolean r0 = r14.hasNext()
            java.lang.String r1 = " }"
            if (r0 == 0) goto L383
            java.lang.Object r0 = r14.next()
            c2.e r0 = (p048c2.e) r0
            java.lang.Object r3 = r0.f36444i0
            boolean r4 = r3 instanceof p252m1.Z
            java.lang.String r5 = "}, "
            java.lang.String r6 = ": {"
            java.lang.String r7 = " "
            if (r4 != 0) goto L1eb
            boolean r3 = r0 instanceof p048c2.h
            if (r3 == 0) goto L158
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            java.lang.String r4 = r0.f36447k
            r3.append(r4)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r13.append(r3)
            c2.h r0 = (p048c2.h) r0
            int r3 = r0.f36541z0
            if (r3 != 0) goto L196
            java.lang.String r3 = " type: 'hGuideline', "
            r13.append(r3)
            goto L19b
        L196:
            java.lang.String r3 = " type: 'vGuideline', "
            r13.append(r3)
        L19b:
            java.lang.String r3 = " interpolated: "
            r13.append(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = " { left: "
            r3.<init>(r4)
            int r4 = r0.w()
            r3.append(r4)
            java.lang.String r4 = ", top: "
            r3.append(r4)
            int r4 = r0.x()
            r3.append(r4)
            java.lang.String r4 = ", right: "
            r3.append(r4)
            int r4 = r0.w()
            int r6 = r0.v()
            int r6 = r6 + r4
            r3.append(r6)
            java.lang.String r4 = ", bottom: "
            r3.append(r4)
            int r4 = r0.x()
            int r0 = r0.p()
            int r0 = r0 + r4
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            r13.append(r0)
            r13.append(r5)
            goto L158
        L1eb:
            java.lang.String r1 = r0.f36447k
            r4 = 0
            if (r1 != 0) goto L207
            r1 = r3
            m1.Z r1 = (p252m1.Z) r1
            java.lang.Object r8 = p252m1.D.a(r1)
            if (r8 != 0) goto L1fd
            java.lang.String r8 = Ei.k0.h(r1)
        L1fd:
            if (r8 == 0) goto L204
            java.lang.String r1 = r8.toString()
            goto L205
        L204:
            r1 = r4
        L205:
            r0.f36447k = r1
        L207:
            m1.Z r3 = (p252m1.Z) r3
            java.lang.String r1 = Gj.C1149a.n(r3)
            java.lang.Object r1 = r15.get(r1)
            Z1.g r1 = (Z1.g) r1
            if (r1 == 0) goto L21c
            c2.e r1 = r1.f27605a
            if (r1 == 0) goto L21c
            Z1.g r1 = r1.f36445j
            goto L21d
        L21c:
            r1 = r4
        L21d:
            if (r1 != 0) goto L221
            goto L158
        L221:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r7)
            java.lang.String r0 = r0.f36447k
            r3.append(r0)
            r3.append(r6)
            java.lang.String r0 = r3.toString()
            r13.append(r0)
            java.lang.String r0 = " interpolated : "
            r13.append(r0)
            java.lang.String r0 = "{\n"
            r13.append(r0)
            java.lang.String r0 = "left"
            int r3 = r1.f27606b
            Z1.g.b(r3, r0, r13)
            java.lang.String r0 = "top"
            int r3 = r1.f27607c
            Z1.g.b(r3, r0, r13)
            java.lang.String r0 = "right"
            int r3 = r1.f27608d
            Z1.g.b(r3, r0, r13)
            java.lang.String r0 = "bottom"
            int r3 = r1.f27609e
            Z1.g.b(r3, r0, r13)
            java.lang.String r0 = "pivotX"
            float r3 = r1.f27610f
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "pivotY"
            float r3 = r1.f27611g
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "rotationX"
            float r3 = r1.f27612h
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "rotationY"
            float r3 = r1.f27613i
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "rotationZ"
            float r3 = r1.f27614j
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "translationX"
            float r3 = r1.f27615k
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "translationY"
            float r3 = r1.l
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "translationZ"
            float r3 = r1.f27616m
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "scaleX"
            float r3 = r1.f27617n
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "scaleY"
            float r3 = r1.f27618o
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "alpha"
            float r3 = r1.f27619p
            Z1.g.a(r3, r0, r13)
            java.lang.String r0 = "visibility"
            int r3 = r1.f27620q
            Z1.g.b(r3, r0, r13)
            java.lang.String r0 = "interpolatedPos"
            r3 = 2143289344(0x7fc00000, float:NaN)
            Z1.g.a(r3, r0, r13)
            c2.e r0 = r1.f27605a
            if (r0 == 0) goto L30d
            c2.d$a[] r6 = c2.d.a.values()
            int r7 = r6.length
            r8 = r2
        L2c0:
            if (r8 >= r7) goto L30d
            r9 = r6[r8]
            c2.d r10 = r0.n(r9)
            if (r10 == 0) goto L30a
            c2.d r11 = r10.f36397f
            if (r11 != 0) goto L2cf
            goto L30a
        L2cf:
            java.lang.String r11 = "Anchor"
            r13.append(r11)
            java.lang.String r9 = r9.name()
            r13.append(r9)
            java.lang.String r9 = ": ['"
            r13.append(r9)
            c2.d r9 = r10.f36397f
            c2.e r9 = r9.f36395d
            java.lang.String r9 = r9.f36447k
            if (r9 != 0) goto L2ea
            java.lang.String r9 = "#PARENT"
        L2ea:
            r13.append(r9)
            java.lang.String r9 = "', '"
            r13.append(r9)
            c2.d r11 = r10.f36397f
            c2.d$a r11 = r11.f36396e
            java.lang.String r11 = r11.name()
            r13.append(r11)
            r13.append(r9)
            int r9 = r10.f36398g
            r13.append(r9)
            java.lang.String r9 = "'],\n"
            r13.append(r9)
        L30a:
            int r8 = r8 + 1
            goto L2c0
        L30d:
            java.lang.String r0 = "phone_orientation"
            Z1.g.a(r3, r0, r13)
            Z1.g.a(r3, r0, r13)
            java.util.HashMap<java.lang.String, W1.a> r0 = r1.f27621r
            int r1 = r0.size()
            java.lang.String r3 = "}\n"
            if (r1 == 0) goto L37b
            java.lang.String r1 = "custom : {\n"
            r13.append(r1)
            java.util.Set r1 = r0.keySet()
            java.util.Iterator r1 = r1.iterator()
        L32c:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L378
            java.lang.Object r6 = r1.next()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r0.get(r6)
            W1.a r7 = (W1.a) r7
            r13.append(r6)
            java.lang.String r6 = ": "
            r13.append(r6)
            int r6 = r7.f24730b
            java.lang.String r8 = ",\n"
            java.lang.String r9 = "',\n"
            java.lang.String r10 = "'"
            switch(r6) {
                case 900: goto L36f;
                case 901: goto L366;
                case 902: goto L356;
                case 903: goto L352;
                default: goto L351;
            }
        L351:
            goto L32c
        L352:
            T1.a.a(r13, r10, r4, r9)
            goto L32c
        L356:
            r13.append(r10)
            int r6 = r7.f24731c
            java.lang.String r6 = W1.a.a(r6)
            r13.append(r6)
            r13.append(r9)
            goto L32c
        L366:
            float r6 = r7.f24732d
            r13.append(r6)
            r13.append(r8)
            goto L32c
        L36f:
            int r6 = r7.f24731c
            r13.append(r6)
            r13.append(r8)
            goto L32c
        L378:
            r13.append(r3)
        L37b:
            r13.append(r3)
            r13.append(r5)
            goto L158
        L383:
            r13.append(r1)
            U1.C r12 = r12.f21760a
            if (r12 == 0) goto L38d
            r12.a()
        L38d:
            return
    }

    public final long f(long r19, O1.n r21, U1.p r22, java.util.List r23, java.util.LinkedHashMap r24) {
            r18 = this;
            r0 = r18
            r1 = r23
            r2 = r24
            r0.f21762c = r2
            boolean r2 = r1.isEmpty()
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r2 == 0) goto L24
            int r0 = O1.a.j(r19)
            int r1 = O1.a.i(r19)
            long r6 = (long) r0
            long r5 = r6 << r5
            long r0 = (long) r1
            long r0 = r0 & r3
            long r0 = r0 | r5
            return r0
        L24:
            boolean r2 = O1.a.f(r19)
            java.lang.String r6 = Z1.c.f27581i
            if (r2 == 0) goto L35
            int r2 = O1.a.h(r19)
            Z1.c r2 = Z1.c.b(r2)
            goto L42
        L35:
            Z1.c r2 = new Z1.c
            r2.<init>(r6)
            int r7 = O1.a.j(r19)
            if (r7 < 0) goto L42
            r2.f27585a = r7
        L42:
            U1.G r7 = r0.f21765f
            Z1.a r8 = r7.f27600f
            r8.f27544e0 = r2
            boolean r2 = O1.a.e(r19)
            if (r2 == 0) goto L57
            int r2 = O1.a.g(r19)
            Z1.c r2 = Z1.c.b(r2)
            goto L64
        L57:
            Z1.c r2 = new Z1.c
            r2.<init>(r6)
            int r6 = O1.a.i(r19)
            if (r6 < 0) goto L64
            r2.f27585a = r6
        L64:
            Z1.a r6 = r7.f27600f
            r6.f27546f0 = r2
            Z1.c r2 = r6.f27544e0
            c2.f r8 = r0.f21761b
            r9 = 0
            r2.a(r8, r9)
            Z1.c r2 = r6.f27546f0
            r10 = 1
            r2.a(r8, r10)
            r11 = r19
            r7.l = r11
            O1.n r2 = O1.n.Rtl
            r13 = r21
            if (r13 != r2) goto L82
            r2 = r10
            goto L83
        L82:
            r2 = r9
        L83:
            r2 = r2 ^ r10
            r7.f27596b = r2
            java.util.Map<m1.Z, m1.y0> r2 = r0.f21762c
            r2.clear()
            java.util.LinkedHashMap r2 = r0.f21763d
            r2.clear()
            java.util.LinkedHashMap r2 = r0.f21764e
            r2.clear()
            boolean r2 = r22.a(r23)
            if (r2 == 0) goto L292
            java.util.HashMap<java.lang.Object, Z1.e> r2 = r7.f27597c
            java.util.Set r13 = r2.keySet()
            java.util.Iterator r13 = r13.iterator()
        La5:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto Lbd
            java.lang.Object r14 = r13.next()
            java.lang.Object r14 = r2.get(r14)
            Z1.e r14 = (Z1.e) r14
            c2.e r14 = r14.b()
            r14.H()
            goto La5
        Lbd:
            r2.clear()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            r2.put(r13, r6)
            java.util.HashMap<java.lang.Object, Z1.d> r2 = r7.f27598d
            r2.clear()
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r2 = r7.f27599e
            r2.clear()
            java.util.ArrayList<java.lang.Object> r2 = r7.f27602h
            r2.clear()
            r7.f27604j = r10
            r2 = r22
            r2.b(r7, r1)
            U1.l.a(r7, r1)
            java.util.ArrayList<c2.e> r1 = r8.f36557v0
            r1.clear()
            Z1.c r1 = r6.f27544e0
            r1.a(r8, r9)
            Z1.c r1 = r6.f27546f0
            r1.a(r8, r10)
            java.util.HashMap<java.lang.Object, Z1.d> r1 = r7.f27598d
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        Lf9:
            boolean r10 = r2.hasNext()
            java.util.HashMap<java.lang.Object, Z1.e> r13 = r7.f27597c
            if (r10 == 0) goto L121
            java.lang.Object r10 = r2.next()
            java.lang.Object r14 = r1.get(r10)
            Z1.d r14 = (Z1.d) r14
            c2.j r14 = r14.s()
            if (r14 == 0) goto Lf9
            java.lang.Object r13 = r13.get(r10)
            Z1.e r13 = (Z1.e) r13
            if (r13 != 0) goto L11d
            Z1.a r13 = r7.b(r10)
        L11d:
            r13.a(r14)
            goto Lf9
        L121:
            java.util.Set r2 = r13.keySet()
            java.util.Iterator r2 = r2.iterator()
        L129:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto L15f
            java.lang.Object r10 = r2.next()
            java.lang.Object r14 = r13.get(r10)
            Z1.e r14 = (Z1.e) r14
            if (r14 == r6) goto L129
            a2.e r15 = r14.c()
            boolean r15 = r15 instanceof Z1.d
            if (r15 == 0) goto L129
            a2.e r14 = r14.c()
            Z1.d r14 = (Z1.d) r14
            c2.j r14 = r14.s()
            if (r14 == 0) goto L129
            java.lang.Object r15 = r13.get(r10)
            Z1.e r15 = (Z1.e) r15
            if (r15 != 0) goto L15b
            Z1.a r15 = r7.b(r10)
        L15b:
            r15.a(r14)
            goto L129
        L15f:
            java.util.Set r2 = r13.keySet()
            java.util.Iterator r2 = r2.iterator()
        L167:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L19d
            java.lang.Object r7 = r2.next()
            java.lang.Object r7 = r13.get(r7)
            Z1.e r7 = (Z1.e) r7
            if (r7 == r6) goto L199
            c2.e r10 = r7.b()
            java.lang.Object r14 = r7.getKey()
            java.lang.String r14 = r14.toString()
            r10.f36449l0 = r14
            r14 = 0
            r10.f36423W = r14
            a2.e r14 = r7.c()
            boolean r14 = r14 instanceof a2.h
            if (r14 == 0) goto L195
            r7.apply()
        L195:
            r8.a(r10)
            goto L167
        L199:
            r7.a(r8)
            goto L167
        L19d:
            java.util.Set r2 = r1.keySet()
            java.util.Iterator r2 = r2.iterator()
        L1a5:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto L1e5
            java.lang.Object r7 = r2.next()
            java.lang.Object r7 = r1.get(r7)
            Z1.d r7 = (Z1.d) r7
            c2.j r10 = r7.s()
            if (r10 == 0) goto L1e1
            java.util.ArrayList<java.lang.Object> r10 = r7.f27594m0
            java.util.Iterator r10 = r10.iterator()
        L1c1:
            boolean r14 = r10.hasNext()
            if (r14 == 0) goto L1dd
            java.lang.Object r14 = r10.next()
            java.lang.Object r14 = r13.get(r14)
            Z1.e r14 = (Z1.e) r14
            c2.j r15 = r7.s()
            c2.e r14 = r14.b()
            r15.a(r14)
            goto L1c1
        L1dd:
            r7.apply()
            goto L1a5
        L1e1:
            r7.apply()
            goto L1a5
        L1e5:
            java.util.Set r1 = r13.keySet()
            java.util.Iterator r1 = r1.iterator()
        L1ed:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L266
            java.lang.Object r2 = r1.next()
            java.lang.Object r2 = r13.get(r2)
            Z1.e r2 = (Z1.e) r2
            if (r2 == r6) goto L261
            a2.e r7 = r2.c()
            boolean r7 = r7 instanceof Z1.d
            if (r7 == 0) goto L261
            a2.e r7 = r2.c()
            Z1.d r7 = (Z1.d) r7
            c2.j r10 = r7.s()
            if (r10 == 0) goto L261
            java.util.ArrayList<java.lang.Object> r7 = r7.f27594m0
            java.util.Iterator r7 = r7.iterator()
        L219:
            boolean r14 = r7.hasNext()
            if (r14 == 0) goto L25b
            java.lang.Object r14 = r7.next()
            java.lang.Object r15 = r13.get(r14)
            Z1.e r15 = (Z1.e) r15
            if (r15 == 0) goto L235
            c2.e r14 = r15.b()
            r10.a(r14)
        L232:
            r16 = r3
            goto L258
        L235:
            boolean r15 = r14 instanceof Z1.e
            if (r15 == 0) goto L243
            Z1.e r14 = (Z1.e) r14
            c2.e r14 = r14.b()
            r10.a(r14)
            goto L232
        L243:
            java.io.PrintStream r15 = java.lang.System.out
            r16 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "couldn't find reference for "
            r3.<init>(r4)
            r3.append(r14)
            java.lang.String r3 = r3.toString()
            r15.println(r3)
        L258:
            r3 = r16
            goto L219
        L25b:
            r16 = r3
            r2.apply()
            goto L263
        L261:
            r16 = r3
        L263:
            r3 = r16
            goto L1ed
        L266:
            r16 = r3
            java.util.Set r1 = r13.keySet()
            java.util.Iterator r1 = r1.iterator()
        L270:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L297
            java.lang.Object r2 = r1.next()
            java.lang.Object r3 = r13.get(r2)
            Z1.e r3 = (Z1.e) r3
            r3.apply()
            c2.e r3 = r3.b()
            if (r3 == 0) goto L270
            if (r2 == 0) goto L270
            java.lang.String r2 = r2.toString()
            r3.f36447k = r2
            goto L270
        L292:
            r16 = r3
            U1.l.a(r7, r1)
        L297:
            int r1 = O1.a.h(r11)
            r8.W(r1)
            int r1 = O1.a.g(r11)
            r8.R(r1)
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f21768i = r1
            U1.C r1 = r0.f21760a
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L2c7
            kotlin.jvm.internal.l.d(r1)
            int r1 = r8.v()
            if (r1 >= 0) goto L2c2
            int r1 = r8.v()
            float r1 = (float) r1
            float r3 = (float) r9
            float r1 = r1 / r3
            r0.f21768i = r1
            goto L2c4
        L2c2:
            r0.f21768i = r2
        L2c4:
            r8.W(r9)
        L2c7:
            U1.C r1 = r0.f21760a
            if (r1 == 0) goto L2f1
            kotlin.jvm.internal.l.d(r1)
            float r1 = r0.f21768i
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L2d8
            r0.f21768i = r2
        L2d8:
            int r1 = r8.p()
            if (r1 >= 0) goto L2e6
            int r1 = r8.p()
            float r1 = (float) r1
            float r2 = (float) r9
            float r2 = r1 / r2
        L2e6:
            float r1 = r0.f21768i
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r1 >= 0) goto L2ee
            r0.f21768i = r2
        L2ee:
            r8.R(r9)
        L2f1:
            d2.b r0 = r8.f36490w0
            r0.c(r8)
            r0 = 257(0x101, float:3.6E-43)
            r8.f36481I0 = r0
            r0 = 512(0x200, float:7.17E-43)
            boolean r0 = r8.f0(r0)
            V1.d.f23333q = r0
            int r9 = r8.f36481I0
            r12 = 0
            r13 = 0
            r10 = 0
            r11 = 0
            r14 = 0
            r15 = 0
            r8.d0(r9, r10, r11, r12, r13, r14, r15)
            int r0 = r8.v()
            int r1 = r8.p()
            long r2 = (long) r0
            long r2 = r2 << r5
            long r0 = (long) r1
            long r0 = r0 & r16
            long r0 = r0 | r2
            return r0
    }
}
