package O;

/* JADX INFO: renamed from: O.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1767o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O.m1 f14145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O.C1770q f14146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.Z0 f14147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public O1.c f14148d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pj.c f14149e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f14150f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Nj.J0 f14151g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final O.A0 f14152h;

    /* JADX INFO: renamed from: O.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f14153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f14154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f14155c;

        public a(long r1, long r3, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f14153a = r1
                r0.f14154b = r3
                r0.f14155c = r5
                return
        }

        public final O.C1767o0.a a(O.C1767o0.a r8) {
                r7 = this;
                O.o0$a r0 = new O.o0$a
                long r1 = r8.f14153a
                long r3 = r7.f14153a
                long r1 = U0.c.f(r3, r1)
                long r3 = r7.f14154b
                long r5 = r8.f14154b
                long r3 = java.lang.Math.max(r3, r5)
                boolean r5 = r7.f14155c
                r0.<init>(r1, r3, r5)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                if (r4 != r5) goto L3
                goto L26
            L3:
                boolean r0 = r5 instanceof O.C1767o0.a
                if (r0 != 0) goto L8
                goto L24
            L8:
                O.o0$a r5 = (O.C1767o0.a) r5
                long r0 = r5.f14153a
                long r2 = r4.f14153a
                boolean r0 = U0.c.b(r2, r0)
                if (r0 != 0) goto L15
                goto L24
            L15:
                long r0 = r4.f14154b
                long r2 = r5.f14154b
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L1e
                goto L24
            L1e:
                boolean r4 = r4.f14155c
                boolean r5 = r5.f14155c
                if (r4 == r5) goto L26
            L24:
                r4 = 0
                return r4
            L26:
                r4 = 1
                return r4
        }

        public final int hashCode() {
                r4 = this;
                long r0 = r4.f14153a
                int r0 = java.lang.Long.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                long r2 = r4.f14154b
                int r0 = F9.h.b(r0, r1, r2)
                boolean r4 = r4.f14155c
                int r4 = java.lang.Boolean.hashCode(r4)
                int r4 = r4 + r0
                return r4
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MouseWheelScrollDelta(value="
                r0.<init>(r1)
                long r1 = r3.f14153a
                java.lang.String r1 = U0.c.h(r1)
                r0.append(r1)
                java.lang.String r1 = ", timeMillis="
                r0.append(r1)
                long r1 = r3.f14154b
                r0.append(r1)
                java.lang.String r1 = ", shouldApplyImmediately="
                r0.append(r1)
                boolean r3 = r3.f14155c
                r1 = 41
                java.lang.String r3 = I8.a.a(r0, r3, r1)
                return r3
        }
    }

    public C1767o0(O.m1 r1, O.C1770q r2, O.Z0 r3, O1.c r4) {
            r0 = this;
            r0.<init>()
            r0.f14145a = r1
            r0.f14146b = r2
            r0.f14147c = r3
            r0.f14148d = r4
            r1 = 6
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            Pj.c r1 = Pj.k.a(r2, r1, r3)
            r0.f14149e = r1
            O.A0 r1 = new O.A0
            r1.<init>()
            j1.d r2 = new j1.d
            r2.<init>()
            r1.f13692a = r2
            j1.d r2 = new j1.d
            r2.<init>()
            r1.f13693b = r2
            r0.f14152h = r1
            return
    }

    public static final java.lang.Object a(O.C1767o0 r16, O.m1 r17, O.C1767o0.a r18, float r19, float r20, p150gi.c r21) {
            r5 = r16
            r7 = r17
            r0 = r18
            r1 = r21
            r5.getClass()
            boolean r2 = r1 instanceof O.C1772r0
            if (r2 == 0) goto L1f
            r2 = r1
            O.r0 r2 = (O.C1772r0) r2
            int r3 = r2.f14226f
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r3 & r4
            if (r6 == 0) goto L1f
            int r3 = r3 - r4
            r2.f14226f = r3
        L1d:
            r9 = r2
            goto L25
        L1f:
            O.r0 r2 = new O.r0
            r2.<init>(r5, r1)
            goto L1d
        L25:
            java.lang.Object r1 = r9.f14224d
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r9.f14226f
            r11 = 0
            r12 = 2
            r13 = 1
            if (r2 == 0) goto L4b
            if (r2 == r13) goto L41
            if (r2 != r12) goto L39
            p020ai.r.b(r1)
            goto L125
        L39:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L41:
            float r0 = r9.f14223c
            kotlin.jvm.internal.C r2 = r9.f14222b
            O.m1 r3 = r9.f14221a
            p020ai.r.b(r1)
            goto Lb1
        L4b:
            kotlin.jvm.internal.F r3 = J3.C1367y.a(r1)
            r3.f62969a = r0
            r5.f(r0)
            Pj.c r0 = r5.f14149e
            O.o0$a r0 = e(r0)
            if (r0 == 0) goto L69
            r5.f(r0)
            T r1 = r3.f62969a
            O.o0$a r1 = (O.C1767o0.a) r1
            O.o0$a r0 = r1.a(r0)
            r3.f62969a = r0
        L69:
            kotlin.jvm.internal.C r1 = new kotlin.jvm.internal.C
            r1.<init>()
            T r0 = r3.f62969a
            O.o0$a r0 = (O.C1767o0.a) r0
            long r14 = r0.f14153a
            long r14 = r7.e(r14)
            float r0 = r7.g(r14)
            r1.f62966a = r0
            boolean r0 = O.C1763m0.a(r0)
            if (r0 == 0) goto L87
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L87:
            kotlin.jvm.internal.F r2 = new kotlin.jvm.internal.F
            r2.<init>()
            r0 = 30
            I.n r0 = Gj.p.b(r11, r11, r0)
            r2.f62969a = r0
            O.t0 r0 = new O.t0
            r8 = 0
            r4 = r19
            r6 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f14221a = r7
            r9.f14222b = r1
            r9.f14223c = r6
            r9.f14226f = r13
            java.lang.Object r0 = r5.g(r7, r0, r9)
            if (r0 != r10) goto Lae
            goto L124
        Lae:
            r2 = r1
            r0 = r6
            r3 = r7
        Lb1:
            O.A0 r1 = r5.f14152h
            java.lang.Object r4 = r1.f13692a
            j1.d r4 = (p193j1.d) r4
            r6 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r4 = r4.b(r6)
            java.lang.Object r1 = r1.f13693b
            j1.d r1 = (p193j1.d) r1
            float r1 = r1.b(r6)
            long r6 = Ji.e.b(r4, r1)
            r13 = 0
            int r1 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r1 != 0) goto L104
            float r1 = r2.f62966a
            float r1 = java.lang.Math.abs(r1)
            r4 = 100
            float r4 = (float) r4
            float r1 = r1 / r4
            float r0 = java.lang.Math.min(r1, r0)
            float r1 = r2.f62966a
            float r1 = java.lang.Math.signum(r1)
            float r1 = r3.d(r1)
            float r1 = r1 * r0
            r0 = 1000(0x3e8, float:1.401E-42)
            float r0 = (float) r0
            float r1 = r1 * r0
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 != 0) goto Lf3
            r6 = r13
            goto L104
        Lf3:
            O.D0 r0 = r3.f14093d
            O.D0 r2 = O.D0.Horizontal
            if (r0 != r2) goto Lff
            long r0 = Ji.e.b(r1, r11)
        Lfd:
            r6 = r0
            goto L104
        Lff:
            long r0 = Ji.e.b(r11, r1)
            goto Lfd
        L104:
            r0 = 0
            r9.f14221a = r0
            r9.f14222b = r0
            r9.f14226f = r12
            O.Z0 r1 = r5.f14147c
            java.lang.Object r1 = r1.f62973a
            O.a1 r1 = (O.C1738a1) r1
            h1.b r2 = r1.f13933m0
            Nj.G r2 = r2.c()
            O.b1 r3 = new O.b1
            r3.<init>(r1, r6, r0)
            r1 = 3
            Nj.C1699g.c(r2, r0, r0, r3, r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            if (r0 != r10) goto L125
        L124:
            return r10
        L125:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final java.lang.Object b(O.C1767o0 r14, kotlin.jvm.internal.F r15, kotlin.jvm.internal.C r16, O.m1 r17, kotlin.jvm.internal.F r18, long r19, p150gi.c r21) {
            r0 = r19
            r2 = r21
            boolean r3 = r2 instanceof O.C1778u0
            if (r3 == 0) goto L17
            r3 = r2
            O.u0 r3 = (O.C1778u0) r3
            int r4 = r3.f14267g
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.f14267g = r4
            goto L1c
        L17:
            O.u0 r3 = new O.u0
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.f14266f
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            int r5 = r3.f14267g
            r6 = 1
            if (r5 == 0) goto L40
            if (r5 != r6) goto L38
            kotlin.jvm.internal.F r14 = r3.f14265e
            O.m1 r0 = r3.f14264d
            kotlin.jvm.internal.C r1 = r3.f14263c
            kotlin.jvm.internal.F r4 = r3.f14262b
            O.o0 r3 = r3.f14261a
            p020ai.r.b(r2)
            r9 = r14
            r8 = r0
            r14 = r3
            goto L6d
        L38:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L40:
            p020ai.r.b(r2)
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 >= 0) goto L4c
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            return r14
        L4c:
            O.v0 r2 = new O.v0
            r5 = 0
            r2.<init>(r14, r5)
            r3.f14261a = r14
            r3.f14262b = r15
            r7 = r16
            r3.f14263c = r7
            r8 = r17
            r3.f14264d = r8
            r9 = r18
            r3.f14265e = r9
            r3.f14267g = r6
            java.lang.Object r2 = Nj.S0.d(r0, r2, r3)
            if (r2 != r4) goto L6b
            return r4
        L6b:
            r4 = r15
            r1 = r7
        L6d:
            O.o0$a r2 = (O.C1767o0.a) r2
            if (r2 == 0) goto La8
            T r0 = r4.f62969a
            O.o0$a r0 = (O.C1767o0.a) r0
            boolean r0 = r0.f14155c
            O.o0$a r3 = new O.o0$a
            long r10 = r2.f14153a
            long r12 = r2.f14154b
            r20 = r0
            r15 = r3
            r16 = r10
            r18 = r12
            r15.<init>(r16, r18, r20)
            r0 = r15
            r4.f62969a = r0
            long r3 = r8.e(r10)
            float r0 = r8.i(r3)
            r1.f62966a = r0
            r0 = 30
            r3 = 0
            I.n r0 = Gj.p.b(r3, r3, r0)
            r9.f62969a = r0
            r14.f(r2)
            float r14 = r1.f62966a
            boolean r14 = O.C1763m0.a(r14)
            r14 = r14 ^ r6
            goto La9
        La8:
            r14 = 0
        La9:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            return r14
    }

    public static O.C1767o0.a e(Pj.c r2) {
            I.x0 r0 = new I.x0
            r1 = 1
            r0.<init>(r2, r1)
            O.x0 r2 = new O.x0
            r1 = 0
            r2.<init>(r0, r1)
            Fj.j r2 = com.apple.android.music.library3.librarypin.q.l(r2)
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r2.next()
            O.o0$a r0 = (O.C1767o0.a) r0
            if (r1 != 0) goto L20
        L1e:
            r1 = r0
            goto L10
        L20:
            O.o0$a r0 = r1.a(r0)
            goto L1e
        L25:
            return r1
    }

    public final float c(O.B0 r3, float r4) {
            r2 = this;
            O.m1 r2 = r2.f14145a
            float r4 = r2.d(r4)
            long r0 = r2.h(r4)
            long r3 = r3.a(r0)
            long r3 = r2.e(r3)
            float r2 = r2.g(r3)
            return r2
    }

    public final boolean d(p173i1.C5058o r11, long r12) {
            r10 = this;
            O.q r12 = r10.f14146b
            android.view.ViewConfiguration r12 = r12.f14177a
            float r13 = r12.getScaledVerticalScrollFactor()
            float r13 = -r13
            float r12 = r12.getScaledHorizontalScrollFactor()
            float r12 = -r12
            java.lang.Object r0 = r11.f59518a
            U0.c r1 = new U0.c
            r2 = 0
            r1.<init>(r2)
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r3 = 0
            r4 = r3
        L20:
            long r5 = r1.f21743a
            if (r4 >= r2) goto L38
            java.lang.Object r1 = r0.get(r4)
            i1.x r1 = (p173i1.x) r1
            long r7 = r1.f59540j
            long r5 = U0.c.f(r5, r7)
            U0.c r1 = new U0.c
            r1.<init>(r5)
            int r4 = r4 + 1
            goto L20
        L38:
            r0 = 32
            long r1 = r5 >> r0
            int r1 = (int) r1
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 * r12
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r7
            int r12 = (int) r4
            float r12 = java.lang.Float.intBitsToFloat(r12)
            float r12 = r12 * r13
            int r13 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r13
            int r12 = java.lang.Float.floatToRawIntBits(r12)
            long r12 = (long) r12
            long r0 = r1 << r0
            long r12 = r12 & r7
            long r5 = r0 | r12
            O.m1 r12 = r10.f14145a
            long r0 = r12.e(r5)
            float r13 = r12.i(r0)
            r0 = 0
            int r1 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r1 != 0) goto L6e
            goto L7f
        L6e:
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r13 <= 0) goto L79
            O.e1 r12 = r12.f14090a
            boolean r3 = r12.d()
            goto L7f
        L79:
            O.e1 r12 = r12.f14090a
            boolean r3 = r12.c()
        L7f:
            if (r3 == 0) goto L9c
            Pj.c r10 = r10.f14149e
            O.o0$a r4 = new O.o0$a
            java.lang.Object r11 = r11.f59518a
            java.lang.Object r11 = p042bi.v.b0(r11)
            i1.x r11 = (p173i1.x) r11
            long r7 = r11.f59532b
            r9 = 0
            r4.<init>(r5, r7, r9)
            java.lang.Object r10 = r10.e(r4)
            boolean r10 = r10 instanceof Pj.l.b
            r10 = r10 ^ 1
            return r10
        L9c:
            boolean r10 = r10.f14150f
            return r10
    }

    public final void f(O.C1767o0.a r8) {
            r7 = this;
            long r0 = r8.f14154b
            O.A0 r7 = r7.f14152h
            r7.getClass()
            r2 = 32
            long r3 = r8.f14153a
            long r5 = r3 >> r2
            int r8 = (int) r5
            float r8 = java.lang.Float.intBitsToFloat(r8)
            java.lang.Object r2 = r7.f13692a
            j1.d r2 = (p193j1.d) r2
            r2.a(r0, r8)
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r3 & r5
            int r8 = (int) r2
            float r8 = java.lang.Float.intBitsToFloat(r8)
            java.lang.Object r7 = r7.f13693b
            j1.d r7 = (p193j1.d) r7
            r7.a(r0, r8)
            return
    }

    public final java.lang.Object g(O.m1 r5, O.C1776t0 r6, p150gi.c r7) {
            r4 = this;
            boolean r0 = r7 instanceof O.C1786y0
            if (r0 == 0) goto L13
            r0 = r7
            O.y0 r0 = (O.C1786y0) r0
            int r1 = r0.f14321c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f14321c = r1
            goto L18
        L13:
            O.y0 r0 = new O.y0
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f14319a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f14321c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r7)
            goto L4c
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r7)
            r4.f14150f = r3
            O.z0 r7 = new O.z0
            r2 = 0
            r7.<init>(r5, r6, r2)
            r0.f14321c = r3
            Nj.K0 r5 = new Nj.K0
            ei.e r6 = r0.getContext()
            r5.<init>(r0, r6)
            java.lang.Object r5 = H1.a.l(r5, r3, r5, r7)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            r5 = 0
            r4.f14150f = r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
