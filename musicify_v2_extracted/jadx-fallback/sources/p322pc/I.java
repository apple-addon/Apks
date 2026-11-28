package p322pc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.widget.composables.ImageViewKt$ImageView$2$1", f = "ImageView.kt", l = {141, 149}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p506z0.InterfaceC7000t0 f68364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f68365b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f68366c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.content.Context f68367d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f68368e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ float f68369f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f68370g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<android.graphics.Bitmap> f68371h;

        public a(java.lang.String r1, android.content.Context r2, float r3, float r4, int r5, p506z0.InterfaceC7000t0<android.graphics.Bitmap> r6, kotlin.coroutines.Continuation<? super pc.I.a> r7) {
                r0 = this;
                r0.f68366c = r1
                r0.f68367d = r2
                r0.f68368e = r3
                r0.f68369f = r4
                r0.f68370g = r5
                r0.f68371h = r6
                r1 = 2
                r0.<init>(r1, r7)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
                r8 = this;
                pc.I$a r0 = new pc.I$a
                int r5 = r8.f68370g
                z0.t0<android.graphics.Bitmap> r6 = r8.f68371h
                java.lang.String r1 = r8.f68366c
                android.content.Context r2 = r8.f68367d
                float r3 = r8.f68368e
                float r4 = r8.f68369f
                r7 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                pc.I$a r0 = (pc.I.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f68365b
                r2 = 2
                r3 = 1
                z0.t0<android.graphics.Bitmap> r4 = r12.f68371h
                if (r1 == 0) goto L23
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                z0.t0 r4 = r12.f68364a
                p020ai.r.b(r13)
                goto L73
            L14:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L1c:
                z0.t0 r1 = r12.f68364a
                p020ai.r.b(r13)
                r10 = r12
                goto L4f
            L23:
                p020ai.r.b(r13)
                r13 = 0
                r4.setValue(r13)
                java.lang.String r13 = r12.f68366c
                if (r13 == 0) goto L34
                int r13 = r13.length()
                if (r13 != 0) goto L36
            L34:
                r10 = r12
                goto L54
            L36:
                mc.O r5 = p263mc.O.f65263a
                r12.f68364a = r4
                r12.f68365b = r3
                float r9 = r12.f68369f
                r11 = 16
                android.content.Context r6 = r12.f68367d
                float r7 = r12.f68368e
                java.lang.String r8 = r12.f68366c
                r10 = r12
                java.lang.Object r13 = p263mc.O.n(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L4e
                goto L72
            L4e:
                r1 = r4
            L4f:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
                r1.setValue(r13)
            L54:
                java.lang.Object r12 = r4.getValue()
                android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
                if (r12 != 0) goto L78
                mc.O r5 = p263mc.O.f65263a
                r10.f68364a = r4
                r10.f68365b = r2
                int r8 = r10.f68370g
                float r9 = r10.f68369f
                android.content.Context r6 = r10.f68367d
                float r7 = r10.f68368e
                r11 = r10
                r10 = 0
                java.lang.Object r13 = r5.o(r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L73
            L72:
                return r0
            L73:
                android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
                r4.setValue(r13)
            L78:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X2.E f68373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f68374c;

        public b(float r1, X2.E r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f68372a = r1
                r0.f68373b = r2
                r0.f68374c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L35
            L19:
                X2.s$a r9 = X2.s.a.f25535a
                X2.s r9 = p135g3.B.c(r9)
                X2.s r9 = p135g3.B.a(r9)
                float r10 = r8.f68372a
                X2.s r2 = Z2.H.a(r9, r10)
                X2.E r0 = r8.f68373b
                r6 = 0
                r7 = 16
                java.lang.String r1 = r8.f68374c
                r3 = 0
                r4 = 0
                X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L35:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f68375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ X2.E f68376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f68377c;

        public c(float r1, X2.E r2, java.lang.String r3) {
                r0 = this;
                r0.<init>()
                r0.f68375a = r1
                r0.f68376b = r2
                r0.f68377c = r3
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L2d
            L19:
                X2.s$a r9 = X2.s.a.f25535a
                float r10 = r8.f68375a
                X2.s r2 = p135g3.B.e(r9, r10)
                X2.E r0 = r8.f68376b
                r6 = 0
                r7 = 24
                java.lang.String r1 = r8.f68377c
                r3 = 0
                r4 = 0
                X2.D.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L2d:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    public static final void a(float r10, p263mc.InterfaceC5482a r11, p506z0.InterfaceC6988n r12, int r13) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r11, r0)
            r0 = -1089004097(0xffffffffbf171dbf, float:-0.59029764)
            z0.q r7 = r12.i(r0)
            boolean r12 = r7.d(r10)
            r0 = 2
            if (r12 == 0) goto L15
            r12 = 4
            goto L16
        L15:
            r12 = r0
        L16:
            r12 = r12 | r13
            boolean r1 = r7.O(r11)
            if (r1 == 0) goto L20
            r1 = 32
            goto L22
        L20:
            r1 = 16
        L22:
            r12 = r12 | r1
            r1 = r12 & 19
            r2 = 18
            if (r1 != r2) goto L35
            boolean r1 = r7.j()
            if (r1 != 0) goto L30
            goto L35
        L30:
            r7.I()
            r2 = r10
            goto L77
        L35:
            boolean r1 = r11 instanceof p263mc.F
            r2 = 0
            if (r1 == 0) goto L48
            r1 = r11
            mc.F r1 = (p263mc.F) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f65217d
            int r1 = r1.getContentType()
            r3 = 6
            if (r1 != r3) goto L48
            r1 = 1
            goto L49
        L48:
            r1 = r2
        L49:
            if (r1 == 0) goto L61
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r1 <= r3) goto L54
            float r1 = p302oc.b.f67306B
            goto L55
        L54:
            float r1 = (float) r2
        L55:
            float r0 = (float) r0
            float r1 = r1 * r0
            float r1 = r10 - r1
            float r1 = r1 / r0
            O1.f r0 = new O1.f
            r0.<init>(r1)
        L5f:
            r5 = r0
            goto L63
        L61:
            r0 = 0
            goto L5f
        L63:
            java.lang.String r3 = r11.getArtworkUrl()
            int r4 = d(r11)
            int r12 = r12 << 3
            r8 = r12 & 112(0x70, float:1.57E-43)
            r1 = 0
            r6 = 0
            r9 = 33
            r2 = r10
            b(r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L77:
            z0.S0 r10 = r7.a0()
            if (r10 == 0) goto L84
            pc.H r12 = new pc.H
            r12.<init>(r2, r11, r13)
            r10.f85921d = r12
        L84:
            return
    }

    public static final void b(X2.s r16, float r17, java.lang.String r18, int r19, O1.f r20, java.lang.String r21, p506z0.InterfaceC6988n r22, int r23, int r24) {
            r2 = r17
            r3 = r18
            r8 = r19
            r0 = r20
            r1 = r23
            r4 = 326803023(0x137a9e4f, float:3.1632488E-27)
            r5 = r22
            z0.q r11 = r5.i(r4)
            r4 = r24 & 1
            r5 = 2
            if (r4 == 0) goto L1e
            r6 = r1 | 6
            r7 = r6
            r6 = r16
            goto L32
        L1e:
            r6 = r1 & 6
            if (r6 != 0) goto L2f
            r6 = r16
            boolean r7 = r11.O(r6)
            if (r7 == 0) goto L2c
            r7 = 4
            goto L2d
        L2c:
            r7 = r5
        L2d:
            r7 = r7 | r1
            goto L32
        L2f:
            r6 = r16
            r7 = r1
        L32:
            r9 = r1 & 48
            if (r9 != 0) goto L42
            boolean r9 = r11.d(r2)
            if (r9 == 0) goto L3f
            r9 = 32
            goto L41
        L3f:
            r9 = 16
        L41:
            r7 = r7 | r9
        L42:
            r9 = r1 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L52
            boolean r9 = r11.O(r3)
            if (r9 == 0) goto L4f
            r9 = 256(0x100, float:3.59E-43)
            goto L51
        L4f:
            r9 = 128(0x80, float:1.8E-43)
        L51:
            r7 = r7 | r9
        L52:
            r9 = r1 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L62
            boolean r9 = r11.e(r8)
            if (r9 == 0) goto L5f
            r9 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r9 = 1024(0x400, float:1.435E-42)
        L61:
            r7 = r7 | r9
        L62:
            r9 = r1 & 24576(0x6000, float:3.4438E-41)
            if (r9 != 0) goto L72
            boolean r9 = r11.O(r0)
            if (r9 == 0) goto L6f
            r9 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r9 = 8192(0x2000, float:1.148E-41)
        L71:
            r7 = r7 | r9
        L72:
            r9 = r24 & 32
            r13 = 196608(0x30000, float:2.75506E-40)
            if (r9 == 0) goto L7c
            r7 = r7 | r13
        L79:
            r13 = r21
            goto L8d
        L7c:
            r13 = r13 & r1
            if (r13 != 0) goto L79
            r13 = r21
            boolean r14 = r11.O(r13)
            if (r14 == 0) goto L8a
            r14 = 131072(0x20000, float:1.83671E-40)
            goto L8c
        L8a:
            r14 = 65536(0x10000, float:9.1835E-41)
        L8c:
            r7 = r7 | r14
        L8d:
            r14 = 74899(0x12493, float:1.04956E-40)
            r14 = r14 & r7
            r15 = 74898(0x12492, float:1.04954E-40)
            if (r14 != r15) goto La6
            boolean r14 = r11.j()
            if (r14 != 0) goto L9d
            goto La6
        L9d:
            r11.I()
            r1 = r6
            r4 = r8
            r8 = r11
        La3:
            r6 = r13
            goto L1da
        La6:
            if (r4 == 0) goto Lac
            X2.s$a r4 = X2.s.a.f25535a
            r14 = r4
            goto Lad
        Lac:
            r14 = r6
        Lad:
            if (r9 == 0) goto Lb0
            r13 = 0
        Lb0:
            z0.E1 r6 = X2.j.f25517b
            java.lang.Object r6 = r11.y(r6)
            android.content.Context r6 = (android.content.Context) r6
            int r9 = android.os.Build.VERSION.SDK_INT
            r15 = 30
            r12 = 0
            if (r9 <= r15) goto Lc1
            r15 = 1
            goto Lc2
        Lc1:
            r15 = r12
        Lc2:
            if (r15 == 0) goto Lc7
            float r9 = p302oc.b.f67306B
            goto Lc8
        Lc7:
            float r9 = (float) r12
        Lc8:
            float r5 = (float) r5
            float r5 = r5 * r9
            float r5 = r2 - r5
            r16 = 0
            if (r0 == 0) goto Ld3
            float r4 = r0.f14397a
            goto Ld7
        Ld3:
            float r4 = p302oc.b.a(r2)
        Ld7:
            float r10 = r4 + r9
            r12 = -1427012447(0xffffffffaaf184a1, float:-4.290223E-13)
            r11.P(r12)
            java.lang.Object r12 = r11.A()
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r0) goto Lee
            z0.C0 r12 = C4.f.h(r16)
            r11.t(r12)
        Lee:
            z0.t0 r12 = (p506z0.InterfaceC7000t0) r12
            r1 = 0
            r11.Y(r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
            O1.f r8 = new O1.f
            r8.<init>(r5)
            r16 = r9
            O1.f r9 = new O1.f
            r9.<init>(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r3, r1, r8, r9}
            r8 = -1427008203(0xffffffffaaf19535, float:-4.2913733E-13)
            r11.P(r8)
            r8 = r7 & 896(0x380, float:1.256E-42)
            r9 = 256(0x100, float:3.59E-43)
            if (r8 != r9) goto L116
            r8 = 1
            goto L117
        L116:
            r8 = 0
        L117:
            boolean r9 = r11.C(r6)
            r8 = r8 | r9
            boolean r9 = r11.d(r5)
            r8 = r8 | r9
            boolean r9 = r11.d(r4)
            r8 = r8 | r9
            r7 = r7 & 7168(0x1c00, float:1.0045E-41)
            r9 = 2048(0x800, float:2.87E-42)
            if (r7 != r9) goto L12e
            r7 = 1
            goto L12f
        L12e:
            r7 = 0
        L12f:
            r7 = r7 | r8
            java.lang.Object r8 = r11.A()
            if (r7 != 0) goto L141
            if (r8 != r0) goto L139
            goto L141
        L139:
            r7 = r4
            r0 = r10
            r9 = r12
            r12 = r16
            r4 = r19
            goto L159
        L141:
            pc.I$a r3 = new pc.I$a
            r9 = r10
            r10 = 0
            r0 = r6
            r6 = r5
            r5 = r0
            r8 = r19
            r7 = r4
            r0 = r9
            r9 = r12
            r12 = r16
            r4 = r18
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r4 = r8
            r11.t(r3)
            r8 = r3
        L159:
            oi.p r8 = (p308oi.p) r8
            r3 = 0
            r11.Y(r3)
            p506z0.V.h(r1, r8, r11)
            java.lang.Object r1 = r9.getValue()
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            if (r1 == 0) goto L170
            X2.e r3 = new X2.e
            r3.<init>(r1)
            goto L175
        L170:
            X2.a r3 = new X2.a
            r3.<init>(r4)
        L175:
            if (r15 == 0) goto L1b4
            r1 = -1286982876(0xffffffffb34a3324, float:-4.7078302E-8)
            r11.P(r1)
            X2.s r1 = p135g3.B.e(r14, r2)
            X2.s r0 = Z2.H.a(r1, r0)
            m3.d r1 = new m3.d
            r5 = 2131099691(0x7f06002b, float:1.7811742E38)
            r1.<init>(r5)
            X2.d$a r5 = new X2.d$a
            r5.<init>(r1)
            X2.s r0 = r0.d(r5)
            X2.s r5 = p135g3.t.b(r0, r12)
            pc.I$b r0 = new pc.I$b
            r0.<init>(r7, r3, r13)
            r1 = 367962806(0x15eeaab6, float:9.639677E-26)
            r3 = 1
            H0.h r7 = H0.i.c(r1, r3, r0, r11)
            r10 = 2
            r6 = 0
            r9 = 384(0x180, float:5.38E-43)
            r8 = r11
            p135g3.f.a(r5, r6, r7, r8, r9, r10)
            r1 = 0
            r8.Y(r1)
            goto L1d7
        L1b4:
            r8 = r11
            r0 = -1286408477(0xffffffffb352f6e3, float:-4.9118977E-8)
            r8.P(r0)
            X2.s r5 = p135g3.B.h(r14)
            pc.I$c r0 = new pc.I$c
            r0.<init>(r2, r3, r13)
            r1 = -1041027955(0xffffffffc1f32c8d, float:-30.396753)
            r3 = 1
            H0.h r7 = H0.i.c(r1, r3, r0, r8)
            r10 = 2
            r6 = 0
            r9 = 384(0x180, float:5.38E-43)
            p135g3.f.a(r5, r6, r7, r8, r9, r10)
            r1 = 0
            r8.Y(r1)
        L1d7:
            r1 = r14
            goto La3
        L1da:
            z0.S0 r9 = r8.a0()
            if (r9 == 0) goto L1ef
            pc.G r0 = new pc.G
            r3 = r18
            r5 = r20
            r7 = r23
            r8 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f85921d = r0
        L1ef:
            return
    }

    public static final int c(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getContentType()
            r1 = 4
            if (r0 != r1) goto L1a
            boolean r2 = r3 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r2 == 0) goto L1a
            boolean r3 = r3.isSmart()
            if (r3 == 0) goto L1a
            r3 = 2131232653(0x7f08078d, float:1.8081421E38)
            return r3
        L1a:
            if (r0 != r1) goto L20
            r3 = 2131232647(0x7f080787, float:1.808141E38)
            return r3
        L20:
            r3 = 6
            if (r0 != r3) goto L27
            r3 = 2131232645(0x7f080785, float:1.8081405E38)
            return r3
        L27:
            r3 = 2
            if (r0 == r3) goto L33
            r3 = 30
            if (r0 != r3) goto L2f
            goto L33
        L2f:
            r3 = 2131232650(0x7f08078a, float:1.8081415E38)
            return r3
        L33:
            r3 = 2131232654(0x7f08078e, float:1.8081423E38)
            return r3
    }

    public static final int d(p263mc.InterfaceC5482a r1) {
            java.lang.String r0 = "entity"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.a()
            int r1 = c(r1)
            return r1
    }
}
