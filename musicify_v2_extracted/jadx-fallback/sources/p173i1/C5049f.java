package p173i1;

/* JADX INFO: renamed from: i1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5049f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.A f59482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f59483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f59485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f59486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final F.H<O0.i.c> f59487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p173i1.C5057n f59488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F.E<F.H<p173i1.C5056m>> f59489h;

    /* JADX INFO: renamed from: i1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p173i1.C5049f f59490a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ O0.i.c f59491b;

        public a(p173i1.C5049f r1, O0.i.c r2) {
                r0 = this;
                r0.f59490a = r1
                r0.f59491b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                i1.f r0 = r1.f59490a
                O0.i$c r1 = r1.f59491b
                r0.d(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C5049f(p252m1.A r2) {
            r1 = this;
            r1.<init>()
            r1.f59482a = r2
            F.H r2 = new F.H
            r0 = 0
            r2.<init>(r0)
            r1.f59487f = r2
            i1.n r2 = new i1.n
            r2.<init>()
            r1.f59488g = r2
            F.E r2 = new F.E
            r0 = 10
            r2.<init>(r0)
            r1.f59489h = r2
            return
    }

    public final void a(long r19, java.util.List<? extends O0.i.c> r21, boolean r22) {
            r18 = this;
            r0 = r18
            r1 = r19
            r3 = r21
            i1.n r4 = r0.f59488g
            r5 = r3
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r6 = 1
            r10 = r4
            r9 = r6
            r8 = 0
        L13:
            F.E<F.H<i1.m>> r11 = r0.f59489h
            if (r8 >= r5) goto L97
            java.lang.Object r12 = r3.get(r8)
            O0.i$c r12 = (O0.i.c) r12
            boolean r13 = r12.f14366H
            if (r13 == 0) goto L93
            i1.f$a r13 = new i1.f$a
            r13.<init>(r0, r12)
            r12.f14378y = r13
            if (r9 == 0) goto L6d
            B0.c<i1.m> r14 = r10.f59516a
            T[] r15 = r14.f755a
            int r14 = r14.f757c
            r7 = 0
        L31:
            if (r7 >= r14) goto L45
            r16 = r15[r7]
            r13 = r16
            i1.m r13 = (p173i1.C5056m) r13
            O0.i$c r13 = r13.f59508c
            boolean r13 = kotlin.jvm.internal.l.c(r13, r12)
            if (r13 == 0) goto L42
            goto L47
        L42:
            int r7 = r7 + 1
            goto L31
        L45:
            r16 = 0
        L47:
            r7 = r16
            i1.m r7 = (p173i1.C5056m) r7
            if (r7 == 0) goto L6c
            r7.f59514i = r6
            j1.c r10 = r7.f59509d
            r10.a(r1)
            if (r22 == 0) goto L6a
            java.lang.Object r10 = r11.b(r1)
            if (r10 != 0) goto L65
            F.H r10 = new F.H
            r12 = 0
            r10.<init>(r12)
            r11.g(r1, r10)
        L65:
            F.H r10 = (F.H) r10
            r10.g(r7)
        L6a:
            r10 = r7
            goto L93
        L6c:
            r9 = 0
        L6d:
            i1.m r7 = new i1.m
            r7.<init>(r12)
            j1.c r12 = r7.f59509d
            r12.a(r1)
            if (r22 == 0) goto L8d
            java.lang.Object r12 = r11.b(r1)
            if (r12 != 0) goto L88
            F.H r12 = new F.H
            r13 = 0
            r12.<init>(r13)
            r11.g(r1, r12)
        L88:
            F.H r12 = (F.H) r12
            r12.g(r7)
        L8d:
            B0.c<i1.m> r10 = r10.f59516a
            r10.e(r7)
            goto L6a
        L93:
            int r8 = r8 + 1
            goto L13
        L97:
            if (r22 == 0) goto L10a
            long[] r0 = r11.f3664b
            java.lang.Object[] r1 = r11.f3665c
            long[] r2 = r11.f3663a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L10a
            r5 = 0
        La5:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r12
            int r8 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r8 == 0) goto L101
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = 0
        Lbf:
            if (r10 >= r8) goto Lfb
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r6
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto Lee
            int r12 = r5 << 3
            int r12 = r12 + r10
            r13 = r0[r12]
            r12 = r1[r12]
            F.H r12 = (F.H) r12
            B0.c<i1.m> r15 = r4.f59516a
            r18 = r9
            T[] r9 = r15.f755a
            int r15 = r15.f757c
            r16 = r0
            r0 = 0
        Lde:
            if (r0 >= r15) goto Lf2
            r17 = r9[r0]
            r19 = r0
            r0 = r17
            i1.m r0 = (p173i1.C5056m) r0
            r0.f(r13, r12)
            int r0 = r19 + 1
            goto Lde
        Lee:
            r16 = r0
            r18 = r9
        Lf2:
            long r6 = r6 >> r18
            int r10 = r10 + 1
            r9 = r18
            r0 = r16
            goto Lbf
        Lfb:
            r16 = r0
            r0 = r9
            if (r8 != r0) goto L10a
            goto L103
        L101:
            r16 = r0
        L103:
            if (r5 == r3) goto L10a
            int r5 = r5 + 1
            r0 = r16
            goto La5
        L10a:
            r11.c()
            return
    }

    public final boolean b(p173i1.C5053j r10, boolean r11) {
            r9 = this;
            i1.n r0 = r9.f59488g
            F.u<i1.x> r1 = r10.f59497a
            m1.A r2 = r9.f59482a
            boolean r1 = r0.a(r1, r2, r10, r11)
            r2 = 0
            if (r1 != 0) goto Le
            return r2
        Le:
            r1 = 1
            r9.f59483b = r1
            B0.c<i1.m> r3 = r0.f59516a
            T[] r4 = r3.f755a
            int r5 = r3.f757c
            r6 = r2
            r7 = r6
        L19:
            if (r6 >= r5) goto L2e
            r8 = r4[r6]
            i1.m r8 = (p173i1.C5056m) r8
            boolean r8 = r8.e(r10, r11)
            if (r8 != 0) goto L2a
            if (r7 == 0) goto L28
            goto L2a
        L28:
            r7 = r2
            goto L2b
        L2a:
            r7 = r1
        L2b:
            int r6 = r6 + 1
            goto L19
        L2e:
            T[] r11 = r3.f755a
            int r3 = r3.f757c
            r4 = r2
            r5 = r4
        L34:
            if (r4 >= r3) goto L49
            r6 = r11[r4]
            i1.m r6 = (p173i1.C5056m) r6
            boolean r6 = r6.d(r10)
            if (r6 != 0) goto L45
            if (r5 == 0) goto L43
            goto L45
        L43:
            r5 = r2
            goto L46
        L45:
            r5 = r1
        L46:
            int r4 = r4 + 1
            goto L34
        L49:
            r0.b(r10)
            if (r5 != 0) goto L52
            if (r7 == 0) goto L51
            goto L52
        L51:
            r1 = r2
        L52:
            r9.f59483b = r2
            boolean r10 = r9.f59486e
            if (r10 == 0) goto L70
            r9.f59486e = r2
            F.H<O0.i$c> r10 = r9.f59487f
            int r11 = r10.f3527b
            r3 = r2
        L5f:
            if (r3 >= r11) goto L6d
            java.lang.Object r4 = r10.b(r3)
            O0.i$c r4 = (O0.i.c) r4
            r9.d(r4)
            int r3 = r3 + 1
            goto L5f
        L6d:
            r10.j()
        L70:
            boolean r10 = r9.f59484c
            if (r10 == 0) goto L79
            r9.f59484c = r2
            r9.c()
        L79:
            boolean r10 = r9.f59485d
            if (r10 == 0) goto L84
            r9.f59485d = r2
            B0.c<i1.m> r9 = r0.f59516a
            r9.o()
        L84:
            return r1
    }

    public final void c() {
            r6 = this;
            boolean r0 = r6.f59483b
            r1 = 1
            if (r0 == 0) goto L8
            r6.f59484c = r1
            return
        L8:
            i1.n r0 = r6.f59488g
            B0.c<i1.m> r2 = r0.f59516a
            T[] r3 = r2.f755a
            int r2 = r2.f757c
            r4 = 0
        L11:
            if (r4 >= r2) goto L1d
            r5 = r3[r4]
            i1.m r5 = (p173i1.C5056m) r5
            r5.c()
            int r4 = r4 + 1
            goto L11
        L1d:
            boolean r2 = r6.f59485d
            if (r2 == 0) goto L24
            r6.f59485d = r1
            return
        L24:
            B0.c<i1.m> r6 = r0.f59516a
            r6.o()
            return
    }

    public final void d(O0.i.c r6) {
            r5 = this;
            boolean r0 = r5.f59483b
            r1 = 1
            if (r0 == 0) goto Ld
            r5.f59486e = r1
            F.H<O0.i$c> r5 = r5.f59487f
            r5.g(r6)
            return
        Ld:
            i1.n r5 = r5.f59488g
            F.H<i1.n> r0 = r5.f59517b
            r0.j()
            r0.g(r5)
        L17:
            boolean r5 = r0.e()
            if (r5 == 0) goto L4a
            int r5 = r0.f3527b
            int r5 = r5 - r1
            java.lang.Object r5 = r0.l(r5)
            i1.n r5 = (p173i1.C5057n) r5
            r2 = 0
        L27:
            B0.c<i1.m> r3 = r5.f59516a
            int r4 = r3.f757c
            if (r2 >= r4) goto L17
            T[] r3 = r3.f755a
            r3 = r3[r2]
            i1.m r3 = (p173i1.C5056m) r3
            O0.i$c r4 = r3.f59508c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r6)
            if (r4 == 0) goto L44
            B0.c<i1.m> r4 = r5.f59516a
            r4.s(r3)
            r3.c()
            goto L27
        L44:
            r0.g(r3)
            int r2 = r2 + 1
            goto L27
        L4a:
            return
    }
}
