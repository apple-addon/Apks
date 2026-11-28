package Q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements androidx.lifecycle.InterfaceC2910h, android.view.View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f15584H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final J4.RunnableC1379c f15585L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f15586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.ui.platform.a.d f15587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q0.f f15588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f15589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f15590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Q0.a.EnumC0163a f15591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Pj.c f15593h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final android.os.Handler f15594j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public F.B f15595k;
    public long l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final F.B<p312p1.X0> f15596x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p312p1.X0 f15597y;

    /* JADX INFO: renamed from: Q0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0163a extends java.lang.Enum<Q0.a.EnumC0163a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ Q0.a.EnumC0163a[] $VALUES = null;
        public static final Q0.a.EnumC0163a SHOW_ORIGINAL = null;
        public static final Q0.a.EnumC0163a SHOW_TRANSLATED = null;

        static {
                Q0.a$a r0 = new Q0.a$a
                java.lang.String r1 = "SHOW_ORIGINAL"
                r2 = 0
                r0.<init>(r1, r2)
                Q0.a.EnumC0163a.SHOW_ORIGINAL = r0
                Q0.a$a r1 = new Q0.a$a
                java.lang.String r2 = "SHOW_TRANSLATED"
                r3 = 1
                r1.<init>(r2, r3)
                Q0.a.EnumC0163a.SHOW_TRANSLATED = r1
                Q0.a$a[] r0 = new Q0.a.EnumC0163a[]{r0, r1}
                Q0.a.EnumC0163a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                Q0.a.EnumC0163a.$ENTRIES = r0
                return
        }

        public EnumC0163a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static Q0.a.EnumC0163a valueOf(java.lang.String r1) {
                java.lang.Class<Q0.a$a> r0 = Q0.a.EnumC0163a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                Q0.a$a r1 = (Q0.a.EnumC0163a) r1
                return r1
        }

        public static Q0.a.EnumC0163a[] values() {
                Q0.a$a[] r0 = Q0.a.EnumC0163a.$VALUES
                java.lang.Object r0 = r0.clone()
                Q0.a$a[] r0 = (Q0.a.EnumC0163a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static void a(Q0.a r6, android.util.LongSparseArray r7) {
                int r0 = r7.size()
                r1 = 0
            L5:
                if (r1 >= r0) goto L56
                long r2 = r7.keyAt(r1)
                java.lang.Object r4 = r7.get(r2)
                android.view.translation.ViewTranslationResponse r4 = J3.N.c(r4)
                if (r4 == 0) goto L53
                android.view.translation.TranslationResponseValue r4 = J3.O.b(r4)
                if (r4 == 0) goto L53
                java.lang.CharSequence r4 = J3.P.b(r4)
                if (r4 == 0) goto L53
                F.k r5 = r6.d()
                int r2 = (int) r2
                java.lang.Object r2 = r5.b(r2)
                w1.A r2 = (p447w1.A) r2
                if (r2 == 0) goto L53
                w1.y r2 = r2.f80043a
                if (r2 == 0) goto L53
                w1.K<w1.a<oi.l<z1.c, java.lang.Boolean>>> r3 = p447w1.C6561p.l
                w1.q r2 = r2.f80189d
                java.lang.Object r2 = p447w1.r.a(r2, r3)
                w1.a r2 = (p447w1.C6546a) r2
                if (r2 == 0) goto L53
                T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
                oi.l r2 = (p308oi.l) r2
                if (r2 == 0) goto L53
                z1.c r3 = new z1.c
                java.lang.String r4 = r4.toString()
                r3.<init>(r4)
                java.lang.Object r2 = r2.invoke(r3)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
            L53:
                int r1 = r1 + 1
                goto L5
            L56:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15598a = null;

        static {
                Q0.e[] r0 = Q0.e.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Q0.e r1 = Q0.e.VIEW_APPEAR     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Q0.e r1 = Q0.e.VIEW_DISAPPEAR     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Q0.a.c.f15598a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.l<p447w1.y, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Q0.a.d f15599a = null;

        static {
                Q0.a$d r0 = new Q0.a$d
                r1 = 1
                r0.<init>(r1)
                Q0.a.d.f15599a = r0
                return
        }

        @Override // p308oi.l
        public final java.lang.Boolean invoke(p447w1.y r1) {
                r0 = this;
                w1.y r1 = (p447w1.y) r1
                w1.q r0 = r1.k()
                w1.K<kotlin.Unit> r1 = p447w1.D.f80050A
                F.K<w1.K<?>, java.lang.Object> r0 = r0.f80178a
                boolean r0 = r0.b(r1)
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Integer, p447w1.y, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p312p1.X0 f15600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Q0.a f15601b;

        public e(p312p1.X0 r1, Q0.a r2) {
                r0 = this;
                r0.f15600a = r1
                r0.f15601b = r2
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(java.lang.Integer r3, p447w1.y r4) {
                r2 = this;
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                w1.y r4 = (p447w1.y) r4
                p1.X0 r0 = r2.f15600a
                F.C r0 = r0.f67871b
                int r1 = r4.f80192g
                boolean r0 = r0.a(r1)
                if (r0 != 0) goto L20
                Q0.a r2 = r2.f15601b
                r2.h(r3, r4)
                Pj.c r2 = r2.f15593h
                kotlin.Unit r3 = kotlin.Unit.f62964a
                r2.e(r3)
            L20:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.p<java.lang.Integer, p447w1.y, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q0.a f15602a;

        public f(Q0.a r1) {
                r0 = this;
                r0.f15602a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(java.lang.Integer r1, p447w1.y r2) {
                r0 = this;
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                w1.y r2 = (p447w1.y) r2
                Q0.a r0 = r0.f15602a
                r0.h(r1, r2)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public a(androidx.compose.ui.platform.a r3, androidx.compose.ui.platform.a.d r4) {
            r2 = this;
            r2.<init>()
            r2.f15586a = r3
            r2.f15587b = r4
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r2.f15589d = r4
            r0 = 100
            r2.f15590e = r0
            Q0.a$a r4 = Q0.a.EnumC0163a.SHOW_ORIGINAL
            r2.f15591f = r4
            r4 = 1
            r2.f15592g = r4
            r0 = 0
            r1 = 6
            Pj.c r4 = Pj.k.a(r4, r1, r0)
            r2.f15593h = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0)
            r2.f15594j = r4
            F.B r4 = F.C1104l.f3644a
            java.lang.String r0 = "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>"
            kotlin.jvm.internal.l.e(r4, r0)
            r2.f15595k = r4
            F.B r1 = new F.B
            r1.<init>()
            r2.f15596x = r1
            p1.X0 r1 = new p1.X0
            w1.B r3 = r3.getSemanticsOwner()
            w1.y r3 = r3.a()
            kotlin.jvm.internal.l.e(r4, r0)
            r1.<init>(r3, r4)
            r2.f15597y = r1
            J4.c r3 = new J4.c
            r4 = 2
            r3.<init>(r2, r4)
            r2.f15585L = r3
            return
    }

    public final java.lang.Object a(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof Q0.c
            if (r0 == 0) goto L13
            r0 = r8
            Q0.c r0 = (Q0.c) r0
            int r1 = r0.f15606d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15606d = r1
            goto L18
        L13:
            Q0.c r0 = new Q0.c
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f15604b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f15606d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Pj.j r2 = r0.f15603a
            p020ai.r.b(r8)
            goto L47
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            Pj.j r2 = r0.f15603a
            p020ai.r.b(r8)
            goto L52
        L3a:
            p020ai.r.b(r8)
            Pj.c r8 = r7.f15593h
            r8.getClass()
            Pj.c$a r2 = new Pj.c$a
            r2.<init>(r8)
        L47:
            r0.f15603a = r2
            r0.f15606d = r4
            java.lang.Object r8 = r2.a(r0)
            if (r8 != r1) goto L52
            goto L7f
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            r2.next()
            boolean r8 = r7.e()
            if (r8 == 0) goto L66
            r7.f()
        L66:
            boolean r8 = r7.f15584H
            if (r8 != 0) goto L73
            r7.f15584H = r4
            android.os.Handler r8 = r7.f15594j
            J4.c r5 = r7.f15585L
            r8.post(r5)
        L73:
            r0.f15603a = r2
            r0.f15606d = r3
            long r5 = r7.f15590e
            java.lang.Object r8 = Nj.S.b(r5, r0)
            if (r8 != r1) goto L47
        L7f:
            return r1
        L80:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }

    public final void b(F.AbstractC1103k<p447w1.A> r36) {
            r35 = this;
            r0 = r35
            r1 = r36
            int[] r2 = r1.f3640b
            long[] r3 = r1.f3639a
            int r4 = r3.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L1fa
            r6 = 0
        Le:
            r7 = r3[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r12
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 == 0) goto L1ea
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r14 = 0
        L28:
            if (r14 >= r9) goto L1e2
            r15 = 255(0xff, double:1.26E-321)
            long r17 = r7 & r15
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L1c4
            int r17 = r6 << 3
            int r17 = r17 + r14
            r5 = r2[r17]
            r17 = r11
            F.B<p1.X0> r11 = r0.f15596x
            java.lang.Object r11 = r11.b(r5)
            p1.X0 r11 = (p312p1.X0) r11
            java.lang.Object r5 = r1.b(r5)
            w1.A r5 = (p447w1.A) r5
            r21 = 0
            if (r5 == 0) goto L51
            w1.y r5 = r5.f80043a
            goto L53
        L51:
            r5 = r21
        L53:
            if (r5 == 0) goto L1bd
            r22 = r12
            w1.q r12 = r5.f80189d
            java.lang.String r13 = "Invalid content capture ID"
            int r5 = r5.f80192g
            r24 = r15
            F.K<w1.K<?>, java.lang.Object> r15 = r12.f80178a
            if (r11 != 0) goto L103
            java.lang.Object[] r11 = r15.f3548b
            long[] r15 = r15.f3547a
            r16 = r10
            int r10 = r15.length
            int r10 = r10 + (-2)
            r26 = r2
            r27 = r3
            if (r10 < 0) goto Lfd
            r1 = 0
        L73:
            r2 = r15[r1]
            r28 = r7
            long r7 = ~r2
            long r7 = r7 << r17
            long r7 = r7 & r2
            long r7 = r7 & r22
            int r7 = (r7 > r22 ? 1 : (r7 == r22 ? 0 : -1))
            if (r7 == 0) goto Leb
            int r7 = r1 - r10
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = 0
        L89:
            if (r8 >= r7) goto Le2
            long r30 = r2 & r24
            int r30 = (r30 > r19 ? 1 : (r30 == r19 ? 0 : -1))
            if (r30 >= 0) goto Ld3
            int r30 = r1 << 3
            int r30 = r30 + r8
            r30 = r11[r30]
            r31 = r2
            r2 = r30
            w1.K r2 = (p447w1.K) r2
            w1.K<java.util.List<z1.c>> r3 = p447w1.D.f80051B
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto Ld5
            java.lang.Object r2 = p447w1.r.a(r12, r3)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto Lb4
            java.lang.Object r2 = p042bi.v.d0(r2)
            z1.c r2 = (p507z1.C7015c) r2
            goto Lb6
        Lb4:
            r2 = r21
        Lb6:
            java.lang.String r2 = java.lang.String.valueOf(r2)
            Q0.f r3 = r0.f15588c
            if (r3 != 0) goto Lbf
            goto Ld5
        Lbf:
            r33 = r13
            r30 = r14
            long r13 = (long) r5
            android.view.autofill.AutofillId r13 = r3.e(r13)
            if (r13 == 0) goto Lce
            r3.c(r13, r2)
            goto Ld9
        Lce:
            ai.h r0 = J3.C1336f.a(r33)
            throw r0
        Ld3:
            r31 = r2
        Ld5:
            r33 = r13
            r30 = r14
        Ld9:
            long r2 = r31 >> r16
            int r8 = r8 + 1
            r14 = r30
            r13 = r33
            goto L89
        Le2:
            r33 = r13
            r30 = r14
            r2 = r16
            if (r7 != r2) goto L1ba
            goto Lef
        Leb:
            r33 = r13
            r30 = r14
        Lef:
            if (r1 == r10) goto L1ba
            int r1 = r1 + 1
            r7 = r28
            r14 = r30
            r13 = r33
            r16 = 8
            goto L73
        Lfd:
            r28 = r7
            r30 = r14
            goto L1ba
        L103:
            r26 = r2
            r27 = r3
            r28 = r7
            r33 = r13
            r30 = r14
            java.lang.Object[] r1 = r15.f3548b
            long[] r2 = r15.f3547a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L1ba
            r7 = 0
        L117:
            r13 = r2[r7]
            r8 = r1
            r10 = r2
            long r1 = ~r13
            long r1 = r1 << r17
            long r1 = r1 & r13
            long r1 = r1 & r22
            int r1 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r1 == 0) goto L1ab
            int r1 = r7 - r3
            int r1 = ~r1
            int r1 = r1 >>> 31
            r16 = 8
            int r1 = 8 - r1
            r2 = 0
        L12f:
            if (r2 >= r1) goto L1a2
            long r31 = r13 & r24
            int r15 = (r31 > r19 ? 1 : (r31 == r19 ? 0 : -1))
            if (r15 >= 0) goto L192
            int r15 = r7 << 3
            int r15 = r15 + r2
            r15 = r8[r15]
            w1.K r15 = (p447w1.K) r15
            r31 = r2
            w1.K<java.util.List<z1.c>> r2 = p447w1.D.f80051B
            boolean r15 = kotlin.jvm.internal.l.c(r15, r2)
            if (r15 == 0) goto L194
            w1.q r15 = r11.f67870a
            java.lang.Object r15 = p447w1.r.a(r15, r2)
            java.util.List r15 = (java.util.List) r15
            if (r15 == 0) goto L159
            java.lang.Object r15 = p042bi.v.d0(r15)
            z1.c r15 = (p507z1.C7015c) r15
            goto L15b
        L159:
            r15 = r21
        L15b:
            java.lang.Object r2 = p447w1.r.a(r12, r2)
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L16a
            java.lang.Object r2 = p042bi.v.d0(r2)
            z1.c r2 = (p507z1.C7015c) r2
            goto L16c
        L16a:
            r2 = r21
        L16c:
            boolean r15 = kotlin.jvm.internal.l.c(r15, r2)
            if (r15 != 0) goto L194
            java.lang.String r2 = java.lang.String.valueOf(r2)
            Q0.f r15 = r0.f15588c
            if (r15 != 0) goto L17b
            goto L194
        L17b:
            r34 = r10
            r32 = r11
            long r10 = (long) r5
            android.view.autofill.AutofillId r10 = r15.e(r10)
            if (r10 == 0) goto L18a
            r15.c(r10, r2)
            goto L18f
        L18a:
            ai.h r0 = J3.C1336f.a(r33)
            throw r0
        L18f:
            r2 = 8
            goto L199
        L192:
            r31 = r2
        L194:
            r34 = r10
            r32 = r11
            goto L18f
        L199:
            long r13 = r13 >> r2
            int r10 = r31 + 1
            r2 = r10
            r11 = r32
            r10 = r34
            goto L12f
        L1a2:
            r34 = r10
            r32 = r11
            r2 = 8
            if (r1 != r2) goto L1ba
            goto L1af
        L1ab:
            r34 = r10
            r32 = r11
        L1af:
            if (r7 == r3) goto L1ba
            int r7 = r7 + 1
            r1 = r8
            r11 = r32
            r2 = r34
            goto L117
        L1ba:
            r2 = 8
            goto L1d1
        L1bd:
            java.lang.String r0 = "no value for specified key"
            ai.h r0 = J3.C1336f.a(r0)
            throw r0
        L1c4:
            r26 = r2
            r27 = r3
            r28 = r7
            r17 = r11
            r22 = r12
            r30 = r14
            r2 = r10
        L1d1:
            long r7 = r28 >> r2
            int r14 = r30 + 1
            r1 = r36
            r10 = r2
            r11 = r17
            r12 = r22
            r2 = r26
            r3 = r27
            goto L28
        L1e2:
            r26 = r2
            r27 = r3
            r2 = r10
            if (r9 != r2) goto L1fa
            goto L1ee
        L1ea:
            r26 = r2
            r27 = r3
        L1ee:
            if (r6 == r4) goto L1fa
            int r6 = r6 + 1
            r1 = r36
            r2 = r26
            r3 = r27
            goto Le
        L1fa:
            return
    }

    public final void c(p447w1.y r7, p308oi.p<? super java.lang.Integer, ? super p447w1.y, kotlin.Unit> r8) {
            r6 = this;
            r7.getClass()
            r0 = 4
            java.util.List r7 = p447w1.y.j(r0, r7)
            r0 = r7
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L11:
            if (r1 >= r0) goto L32
            java.lang.Object r3 = r7.get(r1)
            r4 = r3
            w1.y r4 = (p447w1.y) r4
            F.k r5 = r6.d()
            int r4 = r4.f80192g
            boolean r4 = r5.a(r4)
            if (r4 == 0) goto L2f
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            r8.invoke(r4, r3)
            int r2 = r2 + 1
        L2f:
            int r1 = r1 + 1
            goto L11
        L32:
            return
    }

    public final F.AbstractC1103k<p447w1.A> d() {
            r2 = this;
            boolean r0 = r2.f15592g
            if (r0 == 0) goto L1b
            r0 = 0
            r2.f15592g = r0
            androidx.compose.ui.platform.a r0 = r2.f15586a
            w1.B r0 = r0.getSemanticsOwner()
            Q0.a$d r1 = Q0.a.d.f15599a
            F.B r0 = p447w1.C.a(r0, r1)
            r2.f15595k = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.l = r0
        L1b:
            F.B r2 = r2.f15595k
            return r2
    }

    public final boolean e() {
            r0 = this;
            Q0.f r0 = r0.f15588c
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void f() {
            r6 = this;
            Q0.f r0 = r6.f15588c
            if (r0 != 0) goto L5
            goto L4f
        L5:
            java.util.ArrayList r6 = r6.f15589d
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L4f
            int r1 = r6.size()
            r2 = 0
        L12:
            if (r2 >= r1) goto L49
            java.lang.Object r3 = r6.get(r2)
            Q0.d r3 = (Q0.d) r3
            Q0.e r4 = r3.f15609c
            int[] r5 = Q0.a.c.f15598a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            r5 = 1
            if (r4 == r5) goto L3d
            r5 = 2
            if (r4 != r5) goto L37
            int r3 = r3.f15607a
            long r3 = (long) r3
            android.view.autofill.AutofillId r3 = r0.e(r3)
            if (r3 == 0) goto L46
            r0.b(r3)
            goto L46
        L37:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        L3d:
            s1.b r3 = r3.f15610d
            if (r3 == 0) goto L46
            android.view.ViewStructure r3 = r3.f75174a
            r0.d(r3)
        L46:
            int r2 = r2 + 1
            goto L12
        L49:
            r0.flush()
            r6.clear()
        L4f:
            return
    }

    public final void g(p447w1.y r6, p312p1.X0 r7) {
            r5 = this;
            Q0.a$e r0 = new Q0.a$e
            r0.<init>(r7, r5)
            r5.c(r6, r0)
            r7 = 4
            java.util.List r6 = p447w1.y.j(r7, r6)
            r7 = r6
            java.util.Collection r7 = (java.util.Collection) r7
            int r7 = r7.size()
            r0 = 0
        L15:
            if (r0 >= r7) goto L49
            java.lang.Object r1 = r6.get(r0)
            w1.y r1 = (p447w1.y) r1
            F.k r2 = r5.d()
            int r3 = r1.f80192g
            boolean r2 = r2.a(r3)
            if (r2 == 0) goto L46
            F.B<p1.X0> r2 = r5.f15596x
            int r3 = r1.f80192g
            boolean r4 = r2.a(r3)
            if (r4 == 0) goto L46
            java.lang.Object r2 = r2.b(r3)
            if (r2 == 0) goto L3f
            p1.X0 r2 = (p312p1.X0) r2
            r5.g(r1, r2)
            goto L46
        L3f:
            java.lang.String r5 = "node not present in pruned tree before this change"
            ai.h r5 = J3.C1336f.a(r5)
            throw r5
        L46:
            int r0 = r0 + 1
            goto L15
        L49:
            return
    }

    public final void h(int r21, p447w1.y r22) {
            r20 = this;
            r0 = r20
            r1 = r22
            boolean r2 = r0.e()
            if (r2 != 0) goto Lb
            return
        Lb:
            w1.q r2 = r1.f80189d
            w1.K<java.lang.Boolean> r3 = p447w1.D.f80053D
            java.lang.Object r3 = p447w1.r.a(r2, r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            Q0.a$a r4 = r0.f15591f
            Q0.a$a r5 = Q0.a.EnumC0163a.SHOW_ORIGINAL
            if (r4 != r5) goto L3c
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.l.c(r3, r4)
            if (r4 == 0) goto L3c
            w1.K<w1.a<oi.l<java.lang.Boolean, java.lang.Boolean>>> r3 = p447w1.C6561p.f80164m
            java.lang.Object r2 = p447w1.r.a(r2, r3)
            w1.a r2 = (p447w1.C6546a) r2
            if (r2 == 0) goto L62
            T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
            oi.l r2 = (p308oi.l) r2
            if (r2 == 0) goto L62
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            goto L62
        L3c:
            Q0.a$a r4 = r0.f15591f
            Q0.a$a r5 = Q0.a.EnumC0163a.SHOW_TRANSLATED
            if (r4 != r5) goto L62
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L62
            w1.K<w1.a<oi.l<java.lang.Boolean, java.lang.Boolean>>> r3 = p447w1.C6561p.f80164m
            java.lang.Object r2 = p447w1.r.a(r2, r3)
            w1.a r2 = (p447w1.C6546a) r2
            if (r2 == 0) goto L62
            T extends ai.f<? extends java.lang.Boolean> r2 = r2.f80128b
            oi.l r2 = (p308oi.l) r2
            if (r2 == 0) goto L62
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L62:
            Q0.f r2 = r0.f15588c
            r3 = 0
            if (r2 != 0) goto L6b
        L67:
            r19 = r3
            goto L168
        L6b:
            androidx.compose.ui.platform.a r4 = r0.f15586a
            android.view.autofill.AutofillId r4 = r4.getAutofillId()
            w1.y r5 = r1.l()
            if (r5 == 0) goto L81
            int r4 = r5.f80192g
            long r4 = (long) r4
            android.view.autofill.AutofillId r4 = r2.e(r4)
            if (r4 != 0) goto L81
            goto L67
        L81:
            int r5 = r1.f80192g
            long r6 = (long) r5
            s1.b r2 = r2.a(r4, r6)
            w1.K<kotlin.Unit> r4 = p447w1.D.f80060K
            w1.q r6 = r1.f80189d
            F.K<w1.K<?>, java.lang.Object> r7 = r6.f80178a
            boolean r4 = r7.b(r4)
            if (r4 == 0) goto L95
            goto L67
        L95:
            android.view.ViewStructure r7 = r2.f75174a
            android.os.Bundle r4 = r7.getExtras()
            if (r4 == 0) goto Lab
            java.lang.String r8 = "android.view.contentcapture.EventTimestamp"
            long r9 = r0.l
            r4.putLong(r8, r9)
            java.lang.String r8 = "android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX"
            r9 = r21
            r4.putInt(r8, r9)
        Lab:
            w1.K<java.lang.String> r4 = p447w1.D.f80089z
            java.lang.Object r4 = p447w1.r.a(r6, r4)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto Lb8
            r7.setId(r5, r3, r3, r4)
        Lb8:
            w1.K<java.lang.Boolean> r4 = p447w1.D.f80077m
            java.lang.Object r4 = p447w1.r.a(r6, r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            if (r4 == 0) goto Lc7
            java.lang.String r4 = "android.widget.ViewGroup"
            r7.setClassName(r4)
        Lc7:
            w1.K<java.util.List<z1.c>> r4 = p447w1.D.f80051B
            java.lang.Object r4 = p447w1.r.a(r6, r4)
            java.util.List r4 = (java.util.List) r4
            r5 = 62
            java.lang.String r8 = "\n"
            if (r4 == 0) goto Le1
            java.lang.String r9 = "android.widget.TextView"
            r7.setClassName(r9)
            java.lang.String r4 = Q1.a.b(r4, r8, r3, r5)
            r7.setText(r4)
        Le1:
            w1.K<z1.c> r4 = p447w1.D.f80055F
            java.lang.Object r4 = p447w1.r.a(r6, r4)
            z1.c r4 = (p507z1.C7015c) r4
            if (r4 == 0) goto Lf3
            java.lang.String r9 = "android.widget.EditText"
            r7.setClassName(r9)
            r7.setText(r4)
        Lf3:
            w1.K<java.util.List<java.lang.String>> r4 = p447w1.D.f80066a
            java.lang.Object r4 = p447w1.r.a(r6, r4)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L104
            java.lang.String r4 = Q1.a.b(r4, r8, r3, r5)
            r7.setContentDescription(r4)
        L104:
            w1.K<w1.l> r4 = p447w1.D.f80088y
            java.lang.Object r4 = p447w1.r.a(r6, r4)
            w1.l r4 = (p447w1.C6557l) r4
            if (r4 == 0) goto L119
            int r4 = r4.f80145a
            java.lang.String r4 = p312p1.Y0.d(r4)
            if (r4 == 0) goto L119
            r7.setClassName(r4)
        L119:
            z1.Q r4 = p312p1.Y0.b(r6)
            if (r4 == 0) goto L13b
            z1.P r4 = r4.f86313a
            z1.X r5 = r4.f86304b
            z1.L r5 = r5.f86331a
            long r5 = r5.f86282b
            float r5 = O1.p.c(r5)
            O1.c r4 = r4.f86309g
            float r6 = r4.getDensity()
            float r6 = r6 * r5
            float r4 = r4.y1()
            float r4 = r4 * r6
            r5 = 0
            r7.setTextStyle(r4, r5, r5, r5)
        L13b:
            o1.d0 r4 = r1.d()
            if (r4 == 0) goto L151
            O0.i$c r5 = r4.n1()
            boolean r5 = r5.f14366H
            if (r5 == 0) goto L14a
            r3 = r4
        L14a:
            if (r3 == 0) goto L151
            U0.d r3 = r1.a(r3)
            goto L153
        L151:
            U0.d r3 = U0.d.f21744e
        L153:
            float r4 = r3.f21745a
            int r8 = (int) r4
            float r5 = r3.f21746b
            int r9 = (int) r5
            float r6 = r3.f21747c
            float r6 = r6 - r4
            int r12 = (int) r6
            float r3 = r3.f21748d
            float r3 = r3 - r5
            int r13 = (int) r3
            r10 = 0
            r11 = 0
            r7.setDimens(r8, r9, r10, r11, r12, r13)
            r19 = r2
        L168:
            if (r19 != 0) goto L16b
            goto L17d
        L16b:
            java.util.ArrayList r2 = r0.f15589d
            Q0.d r14 = new Q0.d
            long r3 = r0.l
            Q0.e r18 = Q0.e.VIEW_APPEAR
            int r15 = r1.f80192g
            r16 = r3
            r14.<init>(r15, r16, r18, r19)
            r2.add(r14)
        L17d:
            Q0.a$f r2 = new Q0.a$f
            r2.<init>(r0)
            r0.c(r1, r2)
            return
    }

    public final void j(p447w1.y r8) {
            r7 = this;
            boolean r0 = r7.e()
            if (r0 != 0) goto L7
            goto L33
        L7:
            int r2 = r8.f80192g
            java.util.ArrayList r0 = r7.f15589d
            Q0.d r1 = new Q0.d
            long r3 = r7.l
            Q0.e r5 = Q0.e.VIEW_DISAPPEAR
            r6 = 0
            r1.<init>(r2, r3, r5, r6)
            r0.add(r1)
            r0 = 4
            java.util.List r8 = p447w1.y.j(r0, r8)
            r0 = r8
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L25:
            if (r1 >= r0) goto L33
            java.lang.Object r2 = r8.get(r1)
            w1.y r2 = (p447w1.y) r2
            r7.j(r2)
            int r1 = r1 + 1
            goto L25
        L33:
            return
    }

    public final void k() {
            r17 = this;
            r0 = r17
            F.B<p1.X0> r1 = r0.f15596x
            r1.c()
            F.k r2 = r0.d()
            int[] r3 = r2.f3640b
            java.lang.Object[] r4 = r2.f3641c
            long[] r2 = r2.f3639a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L5e
            r7 = 0
        L17:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L31:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            w1.A r13 = (p447w1.A) r13
            p1.X0 r15 = new p1.X0
            w1.y r13 = r13.f80043a
            F.k r6 = r0.d()
            r15.<init>(r13, r6)
            r1.i(r14, r15)
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L31
        L57:
            if (r10 != r11) goto L5e
        L59:
            if (r7 == r5) goto L5e
            int r7 = r7 + 1
            goto L17
        L5e:
            p1.X0 r1 = new p1.X0
            androidx.compose.ui.platform.a r2 = r0.f15586a
            w1.B r2 = r2.getSemanticsOwner()
            w1.y r2 = r2.a()
            F.k r3 = r0.d()
            r1.<init>(r2, r3)
            r0.f15597y = r1
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onStart(androidx.lifecycle.C r2) {
            r1 = this;
            androidx.compose.ui.platform.a$d r2 = r1.f15587b
            java.lang.Object r2 = r2.invoke()
            Q0.f r2 = (Q0.f) r2
            r1.f15588c = r2
            androidx.compose.ui.platform.a r2 = r1.f15586a
            w1.B r2 = r2.getSemanticsOwner()
            w1.y r2 = r2.a()
            r0 = -1
            r1.h(r0, r2)
            r1.f()
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onStop(androidx.lifecycle.C r1) {
            r0 = this;
            androidx.compose.ui.platform.a r1 = r0.f15586a
            w1.B r1 = r1.getSemanticsOwner()
            w1.y r1 = r1.a()
            r0.j(r1)
            r0.f()
            r1 = 0
            r0.f15588c = r1
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            android.os.Handler r2 = r1.f15594j
            J4.c r0 = r1.f15585L
            r2.removeCallbacks(r0)
            r2 = 0
            r1.f15588c = r2
            return
    }
}
