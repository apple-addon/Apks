package p446w0;

/* JADX INFO: renamed from: w0.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6416h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.T0 f79178a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79179b = 0.0f;

    /* JADX INFO: renamed from: w0.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$1$1", f = "DateRangePicker.kt", l = {775}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f79181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f79182c;

        public a(U.L r1, int r2, kotlin.coroutines.Continuation<? super p446w0.C6416h1.a> r3) {
                r0 = this;
                r0.f79181b = r1
                r0.f79182c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                w0.h1$a r2 = new w0.h1$a
                U.L r0 = r1.f79181b
                int r1 = r1.f79182c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.h1$a r0 = (p446w0.C6416h1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f79180a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3c
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                U.L r6 = r5.f79181b
                int r1 = r6.h()
                int r3 = r5.f79182c
                if (r1 == r3) goto L3c
                r5.f79180a = r2
                r6.getClass()
                U.M r1 = new U.M
                r2 = 0
                r4 = 0
                r1.<init>(r6, r3, r4, r2)
                K.O0 r2 = K.O0.Default
                java.lang.Object r5 = r6.a(r2, r1, r5)
                if (r5 != r0) goto L37
                goto L39
            L37:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L39:
                if (r5 != r0) goto L3c
                return r0
            L3c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: renamed from: w0.h1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Long f79183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Long f79184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<java.lang.Long, java.lang.Long, kotlin.Unit> f79185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ U.L f79186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p425ui.f f79187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p466x0.M f79188f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p466x0.P f79189g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p446w0.H0 f79190h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ p446w0.F0 f79191j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ p466x0.L f79192k;
        public final /* synthetic */ p446w0.Z3 l;

        public b(java.lang.Long r1, java.lang.Long r2, p308oi.p<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r3, U.L r4, p425ui.f r5, p466x0.M r6, p466x0.P r7, p446w0.H0 r8, p446w0.F0 r9, p466x0.L r10, p446w0.Z3 r11) {
                r0 = this;
                r0.<init>()
                r0.f79183a = r1
                r0.f79184b = r2
                r0.f79185c = r3
                r0.f79186d = r4
                r0.f79187e = r5
                r0.f79188f = r6
                r0.f79189g = r7
                r0.f79190h = r8
                r0.f79191j = r9
                r0.f79192k = r10
                r0.l = r11
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r26, java.lang.Integer r27) {
                r25 = this;
                r0 = r25
                r1 = 3
                r11 = r26
                z0.n r11 = (p506z0.InterfaceC6988n) r11
                r2 = r27
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r3 = r2 & 3
                r4 = 0
                r5 = 2
                r6 = 1
                if (r3 == r5) goto L18
                r3 = r6
                goto L19
            L18:
                r3 = r4
            L19:
                r2 = r2 & r6
                boolean r2 = r11.s(r2, r3)
                if (r2 == 0) goto L12c
                java.lang.Object r2 = r11.A()
                z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r3) goto L37
                z0.S r2 = p506z0.V.f85954a
                ei.e r2 = r11.p()
                z0.e1 r5 = new z0.e1
                r5.<init>(r2)
                r11.t(r5)
                r2 = r5
            L37:
                Nj.G r2 = (Nj.G) r2
                r5 = 2132018825(0x7f140689, float:1.9675968E38)
                java.lang.String r5 = B3.h.l(r11, r5)
                r6 = 2132018824(0x7f140688, float:1.9675966E38)
                java.lang.String r6 = B3.h.l(r11, r6)
                java.lang.Long r7 = r0.f79183a
                boolean r8 = r11.O(r7)
                java.lang.Long r9 = r0.f79184b
                boolean r10 = r11.O(r9)
                r8 = r8 | r10
                oi.p<java.lang.Long, java.lang.Long, kotlin.Unit> r10 = r0.f79185c
                boolean r12 = r11.O(r10)
                r8 = r8 | r12
                java.lang.Object r12 = r11.A()
                if (r8 != 0) goto L63
                if (r12 != r3) goto L6b
            L63:
                w0.j1 r12 = new w0.j1
                r12.<init>(r7, r9, r10)
                r11.t(r12)
            L6b:
                oi.l r12 = (p308oi.l) r12
                Ck.z0 r8 = new Ck.z0
                U.L r10 = r0.f79186d
                r13 = 5
                r8.<init>(r10, r13, r2)
                com.apple.android.music.profiles.E r13 = new com.apple.android.music.profiles.E
                r13.<init>(r10, r1, r2)
                w1.g r1 = new w1.g
                r1.<init>(r5, r8)
                w1.g r2 = new w1.g
                r2.<init>(r6, r13)
                w1.g[] r1 = new p447w1.C6552g[]{r1, r2}
                java.util.List r1 = p042bi.o.t(r1)
                O0.i$a r2 = O0.i.a.f14365a
                java.lang.Object r5 = r11.A()
                if (r5 != r3) goto L9d
                Sa.E r5 = new Sa.E
                r6 = 7
                r5.<init>(r6)
                r11.t(r5)
            L9d:
                oi.l r5 = (p308oi.l) r5
                O0.i r2 = p447w1.v.b(r2, r4, r5)
                ui.f r4 = r0.f79187e
                boolean r4 = r11.C(r4)
                x0.M r5 = r0.f79188f
                boolean r5 = r11.C(r5)
                r4 = r4 | r5
                x0.P r5 = r0.f79189g
                boolean r5 = r11.O(r5)
                r4 = r4 | r5
                w0.H0 r5 = r0.f79190h
                boolean r5 = r11.C(r5)
                r4 = r4 | r5
                boolean r5 = r11.C(r1)
                r4 = r4 | r5
                w0.F0 r5 = r0.f79191j
                boolean r6 = r11.O(r5)
                r4 = r4 | r6
                boolean r6 = r11.O(r7)
                r4 = r4 | r6
                boolean r6 = r11.O(r9)
                r4 = r4 | r6
                boolean r6 = r11.O(r12)
                r4 = r4 | r6
                x0.L r6 = r0.f79192k
                boolean r6 = r11.O(r6)
                r4 = r4 | r6
                w0.Z3 r6 = r0.l
                boolean r6 = r11.O(r6)
                r4 = r4 | r6
                java.lang.Object r6 = r11.A()
                if (r4 != 0) goto Lef
                if (r6 != r3) goto L11a
            Lef:
                w0.k1 r13 = new w0.k1
                x0.L r3 = r0.f79192k
                w0.H0 r4 = r0.f79190h
                ui.f r14 = r0.f79187e
                x0.M r15 = r0.f79188f
                x0.P r6 = r0.f79189g
                java.lang.Long r7 = r0.f79183a
                java.lang.Long r8 = r0.f79184b
                w0.Z3 r9 = r0.l
                r24 = r1
                r20 = r3
                r21 = r4
                r23 = r5
                r16 = r6
                r17 = r7
                r18 = r8
                r22 = r9
                r19 = r12
                r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
                r11.t(r13)
                r6 = r13
            L11a:
                r10 = r6
                oi.l r10 = (p308oi.l) r10
                r12 = 0
                r13 = 508(0x1fc, float:7.12E-43)
                U.L r3 = r0.f79186d
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                U.C2403c.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                goto L12f
            L12c:
                r11.I()
            L12f:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: renamed from: w0.h1$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", f = "DateRangePicker.kt", l = {901}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f79194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<java.lang.Long, kotlin.Unit> f79195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p466x0.M f79196d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p425ui.f f79197e;

        public c(U.L r1, p308oi.l<? super java.lang.Long, kotlin.Unit> r2, p466x0.M r3, p425ui.f r4, kotlin.coroutines.Continuation<? super p446w0.C6416h1.c> r5) {
                r0 = this;
                r0.f79194b = r1
                r0.f79195c = r2
                r0.f79196d = r3
                r0.f79197e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                w0.h1$c r0 = new w0.h1$c
                x0.M r3 = r6.f79196d
                ui.f r4 = r6.f79197e
                U.L r1 = r6.f79194b
                oi.l<java.lang.Long, kotlin.Unit> r2 = r6.f79195c
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w0.h1$c r0 = (p446w0.C6416h1.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f79193a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L40
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                r6.f79193a = r2
                float r7 = p446w0.U0.f78631a
                Ck.F r7 = new Ck.F
                U.L r1 = r6.f79194b
                r2 = 8
                r7.<init>(r1, r2)
                Qj.m0 r7 = C4.f.l(r7)
                w0.X0 r2 = new w0.X0
                x0.M r3 = r6.f79196d
                ui.f r4 = r6.f79197e
                oi.l<java.lang.Long, kotlin.Unit> r5 = r6.f79195c
                r2.<init>(r1, r5, r3, r4)
                java.lang.Object r6 = r7.collect(r2, r6)
                if (r6 != r0) goto L3b
                goto L3d
            L3b:
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L3d:
                if (r6 != r0) goto L40
                return r0
            L40:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            r0 = 24
            float r0 = (float) r0
            r1 = 20
            float r1 = (float) r1
            r2 = 8
            float r2 = (float) r2
            r3 = 4
            r4 = 0
            S.T0 r0 = S.O0.b(r0, r1, r4, r2, r3)
            p446w0.C6416h1.f79178a = r0
            r0 = 64
            float r0 = (float) r0
            r1 = 12
            float r1 = (float) r1
            r2 = 10
            S.O0.b(r0, r4, r1, r4, r2)
            r2 = 2
            S.O0.b(r0, r4, r1, r1, r2)
            r0 = 60
            float r0 = (float) r0
            p446w0.C6416h1.f79179b = r0
            return
    }

    public static final void a(p446w0.C6472p1 r19, O0.i r20, p446w0.H0 r21, p446w0.F0 r22, H0.h r23, H0.h r24, boolean r25, T0.A r26, p506z0.InterfaceC6988n r27, int r28) {
            r1 = r19
            r4 = r22
            r10 = r25
            r11 = r28
            r6 = 1
            r0 = 1969726368(0x7567a3a0, float:2.9363752E32)
            r2 = r27
            z0.q r8 = r2.i(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L21
            boolean r0 = r8.O(r1)
            if (r0 == 0) goto L1e
            r0 = 4
            goto L1f
        L1e:
            r0 = 2
        L1f:
            r0 = r0 | r11
            goto L22
        L21:
            r0 = r11
        L22:
            r2 = r11 & 48
            r7 = r20
            if (r2 != 0) goto L34
            boolean r2 = r8.O(r7)
            if (r2 == 0) goto L31
            r2 = 32
            goto L33
        L31:
            r2 = 16
        L33:
            r0 = r0 | r2
        L34:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3a
            r0 = r0 | 128(0x80, float:1.8E-43)
        L3a:
            r2 = r11 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L4a
            boolean r2 = r8.O(r4)
            if (r2 == 0) goto L47
            r2 = 2048(0x800, float:2.87E-42)
            goto L49
        L47:
            r2 = 1024(0x400, float:1.435E-42)
        L49:
            r0 = r0 | r2
        L4a:
            r2 = r11 & 24576(0x6000, float:3.4438E-41)
            r9 = r23
            if (r2 != 0) goto L5c
            boolean r2 = r8.C(r9)
            if (r2 == 0) goto L59
            r2 = 16384(0x4000, float:2.2959E-41)
            goto L5b
        L59:
            r2 = 8192(0x2000, float:1.148E-41)
        L5b:
            r0 = r0 | r2
        L5c:
            r2 = 196608(0x30000, float:2.75506E-40)
            r2 = r2 & r11
            r12 = r24
            if (r2 != 0) goto L6f
            boolean r2 = r8.C(r12)
            if (r2 == 0) goto L6c
            r2 = 131072(0x20000, float:1.83671E-40)
            goto L6e
        L6c:
            r2 = 65536(0x10000, float:9.1835E-41)
        L6e:
            r0 = r0 | r2
        L6f:
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r11
            if (r2 != 0) goto L80
            boolean r2 = r8.c(r10)
            if (r2 == 0) goto L7d
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L7f
        L7d:
            r2 = 524288(0x80000, float:7.34684E-40)
        L7f:
            r0 = r0 | r2
        L80:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r0 = r0 | r2
            r2 = 4793491(0x492493, float:6.717112E-39)
            r2 = r2 & r0
            r3 = 4793490(0x492492, float:6.71711E-39)
            r5 = 0
            if (r2 == r3) goto L8f
            r2 = r6
            goto L90
        L8f:
            r2 = r5
        L90:
            r3 = r0 & 1
            boolean r2 = r8.s(r3, r2)
            if (r2 == 0) goto L15e
            r8.z0()
            r2 = r11 & 1
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 == 0) goto Lb3
            boolean r2 = r8.g0()
            if (r2 == 0) goto La8
            goto Lb3
        La8:
            r8.I()
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            r2 = r21
            r13 = r26
        Lb1:
            r14 = r0
            goto Ld8
        Lb3:
            java.lang.Object r2 = r8.A()
            if (r2 != r3) goto Lc3
            ui.f r2 = p446w0.G0.f78193a
            w0.I0 r2 = new w0.I0
            r2.<init>()
            r8.t(r2)
        Lc3:
            w0.H0 r2 = (p446w0.H0) r2
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
            java.lang.Object r13 = r8.A()
            if (r13 != r3) goto Ld5
            T0.A r13 = new T0.A
            r13.<init>()
            r8.t(r13)
        Ld5:
            T0.A r13 = (T0.A) r13
            goto Lb1
        Ld8:
            r8.Z()
            java.util.Locale r0 = r1.f79582b
            boolean r0 = r8.O(r0)
            java.lang.Object r15 = r8.A()
            if (r0 != 0) goto Le9
            if (r15 != r3) goto Lee
        Le9:
            x0.N r15 = r1.f79583c
            r8.t(r15)
        Lee:
            x0.M r15 = (p466x0.M) r15
            if (r10 == 0) goto L10a
            r0 = -2018438858(0xffffffff87b11136, float:-2.6642116E-34)
            r8.P(r0)
            w0.f1 r0 = new w0.f1
            r0.<init>(r1, r4)
            r3 = 1343236786(0x50102ab2, float:9.674869E9)
            H0.h r0 = H0.i.c(r3, r6, r0, r8)
            r8.Y(r5)
        L107:
            r16 = r0
            goto L115
        L10a:
            r0 = -2018051234(0xffffffff87b6fb5e, float:-2.7532057E-34)
            r8.P(r0)
            r8.Y(r5)
            r0 = 0
            goto L107
        L115:
            y0.V r0 = p486y0.C6894n.f84661t
            z1.X r17 = p446w0.o6.a(r0, r8)
            float r0 = p486y0.C6894n.f84660s
            float r3 = p446w0.C6416h1.f79179b
            float r18 = r0 - r3
            w0.g1 r0 = new w0.g1
            r3 = r2
            r5 = r13
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r13 = r3
            r15 = r5
            r1 = 684885105(0x28d28471, float:2.337212E-14)
            H0.h r0 = H0.i.c(r1, r6, r0, r8)
            int r1 = r14 >> 3
            r1 = r1 & 14
            r2 = 14155776(0xd80000, float:1.9836467E-38)
            r1 = r1 | r2
            int r2 = r14 >> 9
            r3 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            r2 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            int r3 = r14 << 3
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = r7
            r7 = r0
            r0 = r2
            r2 = r9
            r9 = r1
            r1 = r2
            r4 = r22
            r2 = r12
            r3 = r16
            r5 = r17
            r6 = r18
            p446w0.U0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r8
            r3 = r13
            r8 = r15
            goto L166
        L15e:
            r8.I()
            r3 = r21
            r0 = r8
            r8 = r26
        L166:
            z0.S0 r12 = r0.a0()
            if (r12 == 0) goto L17f
            w0.a1 r0 = new w0.a1
            r1 = r19
            r2 = r20
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r10
            r9 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r12.f85921d = r0
        L17f:
            return
    }

    public static final void b(java.lang.Long r18, java.lang.Long r19, long r20, p308oi.p<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r22, p308oi.l<? super java.lang.Long, kotlin.Unit> r23, p466x0.M r24, p425ui.f r25, p446w0.H0 r26, p446w0.Z3 r27, p446w0.F0 r28, p506z0.InterfaceC6988n r29, int r30) {
            r3 = r20
            r7 = r24
            r8 = r25
            r11 = r28
            r0 = -787063721(0xffffffffd1165c57, float:-4.0362144E10)
            r1 = r29
            z0.q r15 = r1.i(r0)
            r6 = r18
            boolean r0 = r15.O(r6)
            if (r0 == 0) goto L1b
            r0 = 4
            goto L1c
        L1b:
            r0 = 2
        L1c:
            r0 = r30 | r0
            r2 = r19
            boolean r5 = r15.O(r2)
            if (r5 == 0) goto L29
            r5 = 32
            goto L2b
        L29:
            r5 = 16
        L2b:
            r0 = r0 | r5
            boolean r5 = r15.f(r3)
            if (r5 == 0) goto L35
            r5 = 256(0x100, float:3.59E-43)
            goto L37
        L35:
            r5 = 128(0x80, float:1.8E-43)
        L37:
            r0 = r0 | r5
            r5 = r22
            boolean r9 = r15.C(r5)
            if (r9 == 0) goto L43
            r9 = 2048(0x800, float:2.87E-42)
            goto L45
        L43:
            r9 = 1024(0x400, float:1.435E-42)
        L45:
            r0 = r0 | r9
            r9 = r23
            boolean r10 = r15.C(r9)
            if (r10 == 0) goto L51
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L53
        L51:
            r10 = 8192(0x2000, float:1.148E-41)
        L53:
            r0 = r0 | r10
            boolean r10 = r15.C(r7)
            if (r10 == 0) goto L5d
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L5f
        L5d:
            r10 = 65536(0x10000, float:9.1835E-41)
        L5f:
            r0 = r0 | r10
            boolean r10 = r15.C(r8)
            if (r10 == 0) goto L69
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto L6b
        L69:
            r10 = 524288(0x80000, float:7.34684E-40)
        L6b:
            r0 = r0 | r10
            r12 = r26
            boolean r10 = r15.O(r12)
            if (r10 == 0) goto L77
            r10 = 8388608(0x800000, float:1.1754944E-38)
            goto L79
        L77:
            r10 = 4194304(0x400000, float:5.877472E-39)
        L79:
            r0 = r0 | r10
            r10 = r27
            boolean r13 = r15.O(r10)
            if (r13 == 0) goto L85
            r13 = 67108864(0x4000000, float:1.5046328E-36)
            goto L87
        L85:
            r13 = 33554432(0x2000000, float:9.403955E-38)
        L87:
            r0 = r0 | r13
            boolean r13 = r15.O(r11)
            if (r13 == 0) goto L91
            r13 = 536870912(0x20000000, float:1.0842022E-19)
            goto L93
        L91:
            r13 = 268435456(0x10000000, float:2.524355E-29)
        L93:
            r0 = r0 | r13
            r13 = 306783379(0x12492493, float:6.34695E-28)
            r13 = r13 & r0
            r29 = 1
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r13 == r14) goto La2
            r13 = r29
            goto La3
        La2:
            r13 = 0
        La3:
            r14 = r0 & 1
            boolean r13 = r15.s(r14, r13)
            if (r13 == 0) goto L184
            x0.P r13 = r7.f(r3)
            r13.getClass()
            int r14 = r8.f76976a
            int r1 = r13.f82552a
            int r1 = r1 - r14
            int r1 = r1 * 12
            int r13 = r13.f82553b
            int r1 = r1 + r13
            int r1 = r1 + (-1)
            if (r1 >= 0) goto Lc1
            r1 = 0
        Lc1:
            r13 = 2
            U.L r5 = U.O.a(r1, r15, r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r1)
            boolean r14 = r15.O(r5)
            boolean r17 = r15.e(r1)
            r14 = r14 | r17
            java.lang.Object r2 = r15.A()
            if (r14 != 0) goto Lde
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r14) goto Le7
        Lde:
            w0.h1$a r2 = new w0.h1$a
            r14 = 0
            r2.<init>(r5, r1, r14)
            r15.t(r2)
        Le7:
            oi.p r2 = (p308oi.p) r2
            p506z0.V.g(r13, r2, r15)
            O0.i$a r1 = O0.i.a.f14365a
            float r2 = p446w0.U0.f78632b
            r13 = 0
            r14 = 2
            O0.i r1 = S.O0.h(r1, r2, r13, r14)
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r13 = O0.c.a.f14350m
            r14 = 0
            S.z r2 = S.C2099x.a(r2, r13, r15, r14)
            int r13 = r15.K()
            z0.J0 r14 = r15.T()
            O0.i r1 = O0.h.c(r1, r15)
            o1.g$a r16 = p291o1.InterfaceC5563g.f66765I
            r16.getClass()
            o1.E$a r3 = p291o1.InterfaceC5563g.a.f66767b
            r15.G()
            boolean r4 = r15.f86139S
            if (r4 == 0) goto L11d
            r15.H(r3)
            goto L120
        L11d:
            r15.r()
        L120:
            o1.g$a$c r3 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r3, r15)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r14, r2, r15)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            boolean r3 = r15.f86139S
            if (r3 != 0) goto L13e
            java.lang.Object r3 = r15.A()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L141
        L13e:
            F9.b.b(r13, r15, r13, r2)
        L141:
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r15)
            int r1 = r0 >> 27
            r1 = r1 & 14
            int r2 = r0 >> 12
            r2 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r2
            p446w0.U0.g(r11, r7, r15, r1)
            int r1 = r0 << 3
            r1 = r1 & 1008(0x3f0, float:1.413E-42)
            r2 = r0 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            r2 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 29360128(0x1c00000, float:7.052966E-38)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r0
            r1 = r1 | r2
            r2 = 1879048192(0x70000000, float:1.5845633E29)
            r0 = r0 & r2
            r16 = r1 | r0
            r0 = r29
            r13 = r10
            r14 = r11
            r10 = r7
            r11 = r8
            r7 = r19
            r8 = r22
            d(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r15.Y(r0)
            goto L187
        L184:
            r15.I()
        L187:
            z0.S0 r13 = r15.a0()
            if (r13 == 0) goto L1aa
            w0.c1 r0 = new w0.c1
            r1 = r18
            r2 = r19
            r3 = r20
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r27
            r11 = r28
            r12 = r30
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L1aa:
            return
    }

    public static final void c(java.lang.Long r25, java.lang.Long r26, long r27, int r29, p308oi.p r30, p308oi.l r31, p466x0.M r32, p425ui.f r33, p446w0.H0 r34, p446w0.Z3 r35, p446w0.F0 r36, T0.A r37, p506z0.InterfaceC6988n r38, int r39) {
            r5 = r29
            r0 = 621028059(0x250422db, float:1.1460984E-16)
            r1 = r38
            z0.q r11 = r1.i(r0)
            r1 = r25
            boolean r0 = r11.O(r1)
            if (r0 == 0) goto L15
            r0 = 4
            goto L16
        L15:
            r0 = 2
        L16:
            r0 = r39 | r0
            r14 = r26
            boolean r4 = r11.O(r14)
            r7 = 32
            if (r4 == 0) goto L24
            r4 = r7
            goto L26
        L24:
            r4 = 16
        L26:
            r0 = r0 | r4
            r8 = r27
            boolean r4 = r11.f(r8)
            if (r4 == 0) goto L32
            r4 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r4 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r4
            boolean r4 = r11.e(r5)
            if (r4 == 0) goto L3e
            r4 = 2048(0x800, float:2.87E-42)
            goto L40
        L3e:
            r4 = 1024(0x400, float:1.435E-42)
        L40:
            r0 = r0 | r4
            r4 = r30
            boolean r10 = r11.C(r4)
            if (r10 == 0) goto L4c
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L4e
        L4c:
            r10 = 8192(0x2000, float:1.148E-41)
        L4e:
            r0 = r0 | r10
            r10 = r31
            boolean r12 = r11.C(r10)
            if (r12 == 0) goto L5a
            r12 = 131072(0x20000, float:1.83671E-40)
            goto L5c
        L5a:
            r12 = 65536(0x10000, float:9.1835E-41)
        L5c:
            r0 = r0 | r12
            r12 = r32
            boolean r13 = r11.C(r12)
            if (r13 == 0) goto L68
            r13 = 1048576(0x100000, float:1.469368E-39)
            goto L6a
        L68:
            r13 = 524288(0x80000, float:7.34684E-40)
        L6a:
            r0 = r0 | r13
            r13 = r33
            boolean r15 = r11.C(r13)
            if (r15 == 0) goto L76
            r15 = 8388608(0x800000, float:1.1754944E-38)
            goto L78
        L76:
            r15 = 4194304(0x400000, float:5.877472E-39)
        L78:
            r0 = r0 | r15
            r15 = r34
            boolean r16 = r11.O(r15)
            if (r16 == 0) goto L84
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L86
        L84:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L86:
            r0 = r0 | r16
            r2 = r35
            boolean r16 = r11.O(r2)
            if (r16 == 0) goto L93
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L95
        L93:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L95:
            r0 = r0 | r16
            r3 = r36
            boolean r17 = r11.O(r3)
            if (r17 == 0) goto La4
            r16 = 4
        La1:
            r6 = r37
            goto La7
        La4:
            r16 = 2
            goto La1
        La7:
            boolean r17 = r11.O(r6)
            if (r17 == 0) goto Lae
            goto Lb0
        Lae:
            r7 = 16
        Lb0:
            r7 = r16 | r7
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r38 = r0
            r0 = r38 & r16
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r1) goto Lc7
            r0 = r7 & 19
            r1 = 18
            if (r0 == r1) goto Lc5
            goto Lc7
        Lc5:
            r0 = 0
            goto Lc8
        Lc7:
            r0 = 1
        Lc8:
            r1 = r38 & 1
            boolean r0 = r11.s(r1, r0)
            if (r0 == 0) goto L123
            y0.A r0 = p486y0.A.FastEffects
            I.E r0 = p446w0.U2.b(r0, r11)
            O0.i$a r1 = O0.i.a.f14365a
            java.lang.Object r7 = r11.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r2) goto Le9
            com.apple.android.music.common.views.N0 r7 = new com.apple.android.music.common.views.N0
            r2 = 5
            r7.<init>(r2)
            r11.t(r7)
        Le9:
            oi.l r7 = (p308oi.l) r7
            r2 = 0
            O0.i r7 = p447w1.v.b(r1, r2, r7)
            w0.y1 r6 = new w0.y1
            r6.<init>(r5)
            w0.i1 r12 = new w0.i1
            r19 = r32
            r22 = r35
            r24 = r37
            r23 = r3
            r17 = r4
            r18 = r10
            r20 = r13
            r21 = r15
            r13 = r25
            r15 = r8
            r12.<init>(r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = -773828161(0xffffffffd1e051bf, float:-1.2043052E11)
            r2 = 1
            H0.h r10 = H0.i.c(r1, r2, r12, r11)
            int r1 = r38 >> 9
            r1 = r1 & 14
            r12 = r1 | 24576(0x6000, float:3.4438E-41)
            r13 = 8
            r9 = 0
            r8 = r0
            H.C1174l0.b(r6, r7, r8, r9, r10, r11, r12, r13)
            goto L126
        L123:
            r11.I()
        L126:
            z0.S0 r15 = r11.a0()
            if (r15 == 0) goto L14b
            w0.b1 r0 = new w0.b1
            r1 = r25
            r2 = r26
            r3 = r27
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r13 = r37
            r14 = r39
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r15.f85921d = r0
        L14b:
            return
    }

    public static final void d(U.L r20, java.lang.Long r21, java.lang.Long r22, p308oi.p<? super java.lang.Long, ? super java.lang.Long, kotlin.Unit> r23, p308oi.l<? super java.lang.Long, kotlin.Unit> r24, p466x0.M r25, p425ui.f r26, p446w0.H0 r27, p446w0.Z3 r28, p446w0.F0 r29, p506z0.InterfaceC6988n r30, int r31) {
            r1 = r20
            r6 = r25
            r4 = r26
            r12 = r31
            r0 = 1257365001(0x4af1de09, float:7925508.5)
            r2 = r30
            z0.q r13 = r2.i(r0)
            boolean r0 = r13.O(r1)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r12
            r2 = r12 & 48
            if (r2 != 0) goto L2e
            r2 = r21
            boolean r3 = r13.O(r2)
            if (r3 == 0) goto L2a
            r3 = 32
            goto L2c
        L2a:
            r3 = 16
        L2c:
            r0 = r0 | r3
            goto L30
        L2e:
            r2 = r21
        L30:
            r3 = r12 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L45
            r3 = r22
            boolean r5 = r13.O(r3)
            if (r5 == 0) goto L3f
            r5 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r5 = 128(0x80, float:1.8E-43)
        L41:
            r0 = r0 | r5
        L42:
            r3 = r23
            goto L48
        L45:
            r3 = r22
            goto L42
        L48:
            boolean r5 = r13.C(r3)
            if (r5 == 0) goto L51
            r5 = 2048(0x800, float:2.87E-42)
            goto L53
        L51:
            r5 = 1024(0x400, float:1.435E-42)
        L53:
            r0 = r0 | r5
            r15 = r24
            boolean r5 = r13.C(r15)
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r5 == 0) goto L60
            r5 = r7
            goto L62
        L60:
            r5 = 8192(0x2000, float:1.148E-41)
        L62:
            r0 = r0 | r5
            boolean r5 = r13.C(r6)
            if (r5 == 0) goto L6c
            r5 = 131072(0x20000, float:1.83671E-40)
            goto L6e
        L6c:
            r5 = 65536(0x10000, float:9.1835E-41)
        L6e:
            r0 = r0 | r5
            boolean r5 = r13.C(r4)
            if (r5 == 0) goto L78
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L7a
        L78:
            r5 = 524288(0x80000, float:7.34684E-40)
        L7a:
            r0 = r0 | r5
            r8 = r27
            boolean r5 = r13.O(r8)
            if (r5 == 0) goto L86
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto L88
        L86:
            r5 = 4194304(0x400000, float:5.877472E-39)
        L88:
            r0 = r0 | r5
            r9 = r28
            boolean r5 = r13.O(r9)
            if (r5 == 0) goto L94
            r5 = 67108864(0x4000000, float:1.5046328E-36)
            goto L96
        L94:
            r5 = 33554432(0x2000000, float:9.403955E-38)
        L96:
            r0 = r0 | r5
            r10 = r29
            boolean r5 = r13.O(r10)
            if (r5 == 0) goto La2
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            goto La4
        La2:
            r5 = 268435456(0x10000000, float:2.524355E-29)
        La4:
            r16 = r0 | r5
            r0 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r16 & r0
            r5 = 1
            r11 = 306783378(0x12492492, float:6.3469493E-28)
            r17 = 0
            if (r0 == r11) goto Lb5
            r0 = r5
            goto Lb7
        Lb5:
            r0 = r17
        Lb7:
            r11 = r16 & 1
            boolean r0 = r13.s(r11, r0)
            if (r0 == 0) goto L145
            x0.L r10 = r6.g()
            boolean r0 = r13.O(r4)
            java.lang.Object r11 = r13.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto Ld1
            if (r11 != r14) goto Lda
        Ld1:
            int r0 = r4.f76976a
            x0.P r11 = r6.e(r0, r5)
            r13.t(r11)
        Lda:
            x0.P r11 = (p466x0.P) r11
            y0.V r0 = p486y0.C6894n.f84648f
            z1.X r0 = p446w0.o6.a(r0, r13)
            r18 = r0
            w0.h1$b r0 = new w0.h1$b
            r12 = r5
            r7 = r11
            r19 = r18
            r5 = r4
            r11 = r9
            r9 = r29
            r4 = r1
            r1 = r2
            r2 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r4 = r5
            r1 = 1090773432(0x4103e1b8, float:8.242607)
            H0.h r0 = H0.i.c(r1, r12, r0, r13)
            r1 = 48
            r2 = r19
            p446w0.S5.a(r2, r0, r13, r1)
            r0 = r16 & 14
            r1 = 4
            if (r0 != r1) goto L10b
            r5 = r12
            goto L10d
        L10b:
            r5 = r17
        L10d:
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r16 & r0
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r1) goto L117
            goto L119
        L117:
            r12 = r17
        L119:
            r0 = r5 | r12
            boolean r1 = r13.C(r6)
            r0 = r0 | r1
            boolean r1 = r13.C(r4)
            r0 = r0 | r1
            java.lang.Object r1 = r13.A()
            if (r0 != 0) goto L132
            if (r1 != r14) goto L12e
            goto L132
        L12e:
            r0 = r1
            r1 = r20
            goto L13f
        L132:
            w0.h1$c r0 = new w0.h1$c
            r5 = 0
            r1 = r20
            r3 = r6
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r13.t(r0)
        L13f:
            oi.p r0 = (p308oi.p) r0
            p506z0.V.g(r1, r0, r13)
            goto L148
        L145:
            r13.I()
        L148:
            z0.S0 r12 = r13.a0()
            if (r12 == 0) goto L169
            w0.d1 r0 = new w0.d1
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            r7 = r26
            r8 = r27
            r9 = r28
            r10 = r29
            r11 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f85921d = r0
        L169:
            return
    }
}
