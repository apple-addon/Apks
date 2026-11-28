package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class V1 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$1$1", f = "MotionTextureView.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19879a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<Rb.q> f19880b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<java.lang.Boolean> f19881c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f19882d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f19883e;

        /* JADX INFO: renamed from: Sb.V1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0201a<T> implements Qj.InterfaceC1833h {
            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    kotlin.Pair r1 = (kotlin.Pair) r1
                    java.lang.Object r0 = r1.component1()
                    Rb.q r0 = (Rb.q) r0
                    java.lang.Object r1 = r1.component2()
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                    boolean r1 = r1.booleanValue()
                    if (r0 != 0) goto L17
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
                L17:
                    if (r1 == 0) goto L1d
                    r0.b()
                    goto L20
                L1d:
                    r0.a()
                L20:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(p506z0.InterfaceC7000t0<Rb.q> r1, p506z0.D1<java.lang.Boolean> r2, java.lang.String r3, java.lang.String r4, kotlin.coroutines.Continuation<? super Sb.V1.a> r5) {
                r0 = this;
                r0.f19880b = r1
                r0.f19881c = r2
                r0.f19882d = r3
                r0.f19883e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Sb.V1$a r0 = new Sb.V1$a
                java.lang.String r3 = r6.f19882d
                java.lang.String r4 = r6.f19883e
                z0.t0<Rb.q> r1 = r6.f19880b
                z0.D1<java.lang.Boolean> r2 = r6.f19881c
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
                Sb.V1$a r0 = (Sb.V1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f19879a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L34
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                Sb.U1 r6 = new Sb.U1
                z0.t0<Rb.q> r1 = r5.f19880b
                z0.D1<java.lang.Boolean> r3 = r5.f19881c
                r4 = 0
                r6.<init>(r1, r4, r3)
                Qj.m0 r6 = C4.f.l(r6)
                Sb.V1$a$a r1 = new Sb.V1$a$a
                r1.<init>()
                r5.f19879a = r2
                java.lang.Object r5 = r6.collect(r1, r5)
                if (r5 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.MotionTextureViewKt$MotionTextureView$3$1$1", f = "MotionTextureView.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.s<K.v1, android.view.Surface, java.lang.Integer, java.lang.Integer, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ K.v1 f19884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ android.view.Surface f19885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ int f19886c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ int f19887d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Rb.q f19888e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<Rb.q> f19889f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.figarometrics.events.ComponentRenderEvent f19890g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Sb.P1, kotlin.Unit> f19891h;

        public b(Rb.q r1, p506z0.InterfaceC7000t0<Rb.q> r2, com.apple.android.music.figarometrics.events.ComponentRenderEvent r3, p308oi.l<? super Sb.P1, kotlin.Unit> r4, kotlin.coroutines.Continuation<? super Sb.V1.b> r5) {
                r0 = this;
                r0.f19888e = r1
                r0.f19889f = r2
                r0.f19890g = r3
                r0.f19891h = r4
                r1 = 5
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r7)
                K.v1 r7 = r6.f19884a
                android.view.Surface r2 = r6.f19885b
                int r0 = r6.f19886c
                int r1 = r6.f19887d
                r3 = r1
                Rb.q r1 = r6.f19888e
                r1.d(r2, r0, r3)
                z0.t0<Rb.q> r0 = r6.f19889f
                r0.setValue(r1)
                Ck.d r0 = new Ck.d
                oi.l<Sb.P1, kotlin.Unit> r4 = r6.f19891h
                z0.t0<Rb.q> r5 = r6.f19889f
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = r6.f19890g
                r0.<init>(r1, r2, r3, r4, r5)
                r7.b(r0)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }

        @Override // p308oi.s
        public final java.lang.Object k(K.v1 r7, android.view.Surface r8, java.lang.Integer r9, java.lang.Integer r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
                r6 = this;
                K.v1 r7 = (K.v1) r7
                android.view.Surface r8 = (android.view.Surface) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                java.lang.Number r10 = (java.lang.Number) r10
                int r10 = r10.intValue()
                r5 = r11
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                Sb.V1$b r0 = new Sb.V1$b
                Rb.q r1 = r6.f19888e
                com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = r6.f19890g
                oi.l<Sb.P1, kotlin.Unit> r4 = r6.f19891h
                z0.t0<Rb.q> r2 = r6.f19889f
                r0.<init>(r1, r2, r3, r4, r5)
                r0.f19884a = r7
                r0.f19885b = r8
                r0.f19886c = r9
                r0.f19887d = r10
                kotlin.Unit r6 = kotlin.Unit.f62964a
                java.lang.Object r6 = r0.invokeSuspend(r6)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19892a = null;

        static {
                Sb.O1[] r0 = Sb.O1.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Sb.O1 r1 = Sb.O1.PlainTexture     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Sb.O1 r1 = Sb.O1.ExternalSurface     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Sb.V1.c.f19892a = r0
                return
        }
    }

    public static final void a(O0.i r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, Sb.O1 r30, p308oi.l<? super Sb.P1, kotlin.Unit> r31, p506z0.InterfaceC6988n r32, int r33, int r34) {
            r0 = r25
            r2 = r26
            r7 = r28
            r9 = r29
            r10 = r33
            java.lang.String r1 = "videoAssetUrl"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = -1639814749(0xffffffff9e4269a3, float:-1.029212E-20)
            r3 = r32
            z0.q r11 = r3.i(r1)
            r1 = r10 & 6
            if (r1 != 0) goto L27
            boolean r1 = r11.O(r0)
            if (r1 == 0) goto L24
            r1 = 4
            goto L25
        L24:
            r1 = 2
        L25:
            r1 = r1 | r10
            goto L28
        L27:
            r1 = r10
        L28:
            r3 = r10 & 48
            r13 = 32
            if (r3 != 0) goto L39
            boolean r3 = r11.O(r2)
            if (r3 == 0) goto L36
            r3 = r13
            goto L38
        L36:
            r3 = 16
        L38:
            r1 = r1 | r3
        L39:
            r3 = r10 & 384(0x180, float:5.38E-43)
            r6 = r27
            if (r3 != 0) goto L4b
            boolean r3 = r11.O(r6)
            if (r3 == 0) goto L48
            r3 = 256(0x100, float:3.59E-43)
            goto L4a
        L48:
            r3 = 128(0x80, float:1.8E-43)
        L4a:
            r1 = r1 | r3
        L4b:
            r3 = r10 & 3072(0xc00, float:4.305E-42)
            r4 = 2048(0x800, float:2.87E-42)
            if (r3 != 0) goto L5c
            boolean r3 = r11.O(r7)
            if (r3 == 0) goto L59
            r3 = r4
            goto L5b
        L59:
            r3 = 1024(0x400, float:1.435E-42)
        L5b:
            r1 = r1 | r3
        L5c:
            r3 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L6c
            boolean r3 = r11.O(r9)
            if (r3 == 0) goto L69
            r3 = 16384(0x4000, float:2.2959E-41)
            goto L6b
        L69:
            r3 = 8192(0x2000, float:1.148E-41)
        L6b:
            r1 = r1 | r3
        L6c:
            r3 = r34 & 32
            r5 = 196608(0x30000, float:2.75506E-40)
            if (r3 == 0) goto L76
            r1 = r1 | r5
        L73:
            r5 = r30
            goto L87
        L76:
            r5 = r5 & r10
            if (r5 != 0) goto L73
            r5 = r30
            boolean r8 = r11.O(r5)
            if (r8 == 0) goto L84
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L86
        L84:
            r8 = 65536(0x10000, float:9.1835E-41)
        L86:
            r1 = r1 | r8
        L87:
            r8 = r34 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r8 == 0) goto L92
            r1 = r1 | r16
            r15 = r31
            goto La5
        L92:
            r17 = r10 & r16
            r15 = r31
            if (r17 != 0) goto La5
            boolean r17 = r11.C(r15)
            if (r17 == 0) goto La1
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto La3
        La1:
            r17 = 524288(0x80000, float:7.34684E-40)
        La3:
            r1 = r1 | r17
        La5:
            r17 = 599187(0x92493, float:8.3964E-40)
            r12 = r1 & r17
            r14 = 599186(0x92492, float:8.39638E-40)
            if (r12 != r14) goto Lbe
            boolean r12 = r11.j()
            if (r12 != 0) goto Lb6
            goto Lbe
        Lb6:
            r11.I()
            r6 = r5
            r0 = r11
            r7 = r15
            goto L2b8
        Lbe:
            if (r3 == 0) goto Lc4
            Sb.O1 r3 = Sb.O1.ExternalSurface
            r12 = r3
            goto Lc5
        Lc4:
            r12 = r5
        Lc5:
            if (r8 == 0) goto Lc8
            r15 = 0
        Lc8:
            z0.E1 r5 = Rb.n.f17015j
            java.lang.Object r5 = r11.y(r5)
            r14 = r5
            Y7.a r14 = (Y7.a) r14
            r5 = 1284809029(0x4c94a145, float:7.7924904E7)
            r11.P(r5)
            r5 = r1 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != r4) goto Lde
            r18 = 1
            goto Le0
        Lde:
            r18 = 0
        Le0:
            r8 = r1 & 112(0x70, float:1.57E-43)
            if (r8 != r13) goto Le7
            r19 = 1
            goto Le9
        Le7:
            r19 = 0
        Le9:
            r18 = r18 | r19
            r19 = 0
            java.lang.Object r3 = r11.A()
            z0.n$a$a r13 = p506z0.InterfaceC6988n.a.f86081a
            if (r18 != 0) goto Lfb
            if (r3 != r13) goto Lf8
            goto Lfb
        Lf8:
            r20 = r5
            goto L10c
        Lfb:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = new com.apple.android.music.figarometrics.events.ComponentRenderEvent
            r3.<init>(r7, r9)
            r20 = r5
            long r4 = java.lang.System.currentTimeMillis()
            r3.setComponentPlaceholderAppearTime(r4)
            r11.t(r3)
        L10c:
            r5 = r3
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r5 = (com.apple.android.music.figarometrics.events.ComponentRenderEvent) r5
            r3 = 1284838460(0x4c95143c, float:7.816035E7)
            r4 = 0
            java.lang.Object r3 = J3.C.d(r3, r11, r4)
            if (r3 != r13) goto L120
            z0.C0 r3 = C4.f.h(r19)
            r11.t(r3)
        L120:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r11.Y(r4)
            z0.O0<androidx.lifecycle.C> r4 = p333q3.c.f69365a
            java.lang.Object r4 = r11.y(r4)
            androidx.lifecycle.C r4 = (androidx.lifecycle.C) r4
            androidx.lifecycle.u r4 = r4.getLifecycle()
            Qj.l0 r4 = r4.c()
            z0.t0 r4 = C4.f.c(r4, r11)
            z0.E1 r2 = Rb.n.f17018n
            java.lang.Object r2 = r11.y(r2)
            oi.a r2 = (p308oi.a) r2
            r19 = r3
            r3 = 1284867239(0x4c9584a7, float:7.8390584E7)
            r11.P(r3)
            boolean r3 = r11.O(r2)
            r21 = r3
            java.lang.Object r3 = r11.A()
            if (r21 != 0) goto L15b
            if (r3 != r13) goto L158
            goto L15b
        L158:
            r21 = r5
            goto L16a
        L15b:
            Rb.F r3 = new Rb.F
            r21 = r5
            r5 = 1
            r3.<init>(r2, r5, r4)
            z0.M r3 = C4.f.f(r3)
            r11.t(r3)
        L16a:
            r5 = r3
            z0.D1 r5 = (p506z0.D1) r5
            r4 = 0
            r11.Y(r4)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            r3 = 1284885509(0x4c95cc05, float:7.8536744E7)
            r11.P(r3)
            boolean r3 = r11.O(r5)
            r30 = r8
            r8 = r1 & 896(0x380, float:1.256E-42)
            r4 = 256(0x100, float:3.59E-43)
            if (r8 != r4) goto L187
            r4 = 1
            goto L188
        L187:
            r4 = 0
        L188:
            r3 = r3 | r4
            r18 = r1
            r1 = r20
            r4 = 2048(0x800, float:2.87E-42)
            if (r1 != r4) goto L193
            r4 = 1
            goto L194
        L193:
            r4 = 0
        L194:
            r1 = r3 | r4
            java.lang.Object r3 = r11.A()
            if (r1 != 0) goto L1a9
            if (r3 != r13) goto L19f
            goto L1a9
        L19f:
            r22 = r30
            r24 = r8
            r8 = r19
            r23 = r21
            r1 = 0
            goto L1bd
        L1a9:
            Sb.V1$a r3 = new Sb.V1$a
            r1 = r8
            r8 = 0
            r22 = r30
            r24 = r1
            r4 = r19
            r23 = r21
            r1 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            r8 = r4
            r11.t(r3)
        L1bd:
            oi.p r3 = (p308oi.p) r3
            r11.Y(r1)
            p506z0.V.g(r2, r3, r11)
            int[] r2 = Sb.V1.c.f19892a
            int r3 = r12.ordinal()
            r2 = r2[r3]
            r3 = 1
            if (r2 == r3) goto L26d
            r4 = 2
            if (r2 != r4) goto L264
            r2 = 1177957961(0x46363649, float:11661.571)
            r11.P(r2)
            r2 = 1284924045(0x4c96628d, float:7.884503E7)
            r11.P(r2)
            java.lang.Object r2 = r11.A()
            if (r2 != r13) goto L1fc
            Y7.e r2 = Y7.e.f26802a
            r2.getClass()
            w2.c<com.apple.android.music.playback.controller.SimpleMediaPlayerController> r2 = Y7.e.f26803b
            java.lang.Object r2 = r2.a()
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = (com.apple.android.music.playback.controller.SimpleMediaPlayerController) r2
            if (r2 != 0) goto L1f9
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController
            r2.<init>()
        L1f9:
            r11.t(r2)
        L1fc:
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = (com.apple.android.music.playback.controller.SimpleMediaPlayerController) r2
            r11.Y(r1)
            r4 = 1284929738(0x4c9678ca, float:7.889058E7)
            r11.P(r4)
            boolean r4 = r11.C(r2)
            r6 = r22
            r5 = 32
            if (r6 != r5) goto L213
            r5 = r3
            goto L214
        L213:
            r5 = r1
        L214:
            r4 = r4 | r5
            boolean r5 = r11.C(r14)
            r4 = r4 | r5
            r5 = r23
            boolean r6 = r11.C(r5)
            r4 = r4 | r6
            r7 = r24
            r6 = 256(0x100, float:3.59E-43)
            if (r7 != r6) goto L229
            r6 = r3
            goto L22a
        L229:
            r6 = r1
        L22a:
            r4 = r4 | r6
            r6 = 3670016(0x380000, float:5.142788E-39)
            r6 = r18 & r6
            r7 = 1048576(0x100000, float:1.469368E-39)
            if (r6 != r7) goto L234
            goto L235
        L234:
            r3 = r1
        L235:
            r3 = r3 | r4
            java.lang.Object r4 = r11.A()
            if (r3 != 0) goto L23e
            if (r4 != r13) goto L240
        L23e:
            r4 = r1
            goto L243
        L240:
            r14 = r1
            r7 = r15
            goto L254
        L243:
            Sb.Q1 r1 = new Sb.Q1
            r3 = r14
            r14 = r4
            r4 = r3
            r3 = r26
            r6 = r27
            r7 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r11.t(r1)
            r4 = r1
        L254:
            oi.l r4 = (p308oi.l) r4
            r11.Y(r14)
            r1 = r18 & 14
            K.C1557s.a(r0, r14, r4, r11, r1)
            r11.Y(r14)
            r5 = r7
            r7 = r11
            goto L2b5
        L264:
            r14 = r1
            r0 = 1284902846(0x4c960fbe, float:7.867544E7)
            ai.n r0 = J3.A.a(r0, r11, r14)
            throw r0
        L26d:
            r3 = r14
            r7 = r15
            r5 = r23
            r14 = r1
            r1 = 1177288485(0x462bff25, float:11007.786)
            r11.P(r1)
            r1 = 1284919876(0x4c965244, float:7.881168E7)
            r11.P(r1)
            java.lang.Object r1 = r11.A()
            if (r1 != r13) goto L28d
            D1.g r1 = new D1.g
            r2 = 3
            r1.<init>(r8, r2)
            r11.t(r1)
        L28d:
            r6 = r1
            oi.l r6 = (p308oi.l) r6
            r11.Y(r14)
            r1 = r18 & 14
            r1 = r1 | r16
            int r2 = r18 >> 3
            r4 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r4
            int r4 = r18 << 9
            r8 = 57344(0xe000, float:8.0356E-41)
            r4 = r4 & r8
            r1 = r1 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r4
            r8 = r1 | r2
            r4 = r26
            r1 = r27
            r2 = r5
            r5 = r7
            r7 = r11
            b(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r7.Y(r14)
        L2b5:
            r0 = r7
            r6 = r12
            r7 = r5
        L2b8:
            z0.S0 r11 = r0.a0()
            if (r11 == 0) goto L2d1
            Sb.R1 r0 = new Sb.R1
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r28
            r5 = r9
            r8 = r10
            r9 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.f85921d = r0
        L2d1:
            return
    }

    public static final void b(O0.i r18, java.lang.String r19, com.apple.android.music.figarometrics.events.ComponentRenderEvent r20, Y7.a r21, java.lang.String r22, p308oi.l r23, p308oi.l r24, p506z0.InterfaceC6988n r25, int r26) {
            r3 = r20
            r4 = r21
            r2 = r22
            r7 = r23
            r8 = r24
            r9 = r26
            r0 = 1805193893(0x6b9912a5, float:3.701074E26)
            r1 = r25
            z0.q r15 = r1.i(r0)
            r0 = r9 & 6
            r11 = r18
            if (r0 != 0) goto L26
            boolean r0 = r15.O(r11)
            if (r0 == 0) goto L23
            r0 = 4
            goto L24
        L23:
            r0 = 2
        L24:
            r0 = r0 | r9
            goto L27
        L26:
            r0 = r9
        L27:
            r1 = r9 & 48
            r5 = r19
            if (r1 != 0) goto L39
            boolean r1 = r15.O(r5)
            if (r1 == 0) goto L36
            r1 = 32
            goto L38
        L36:
            r1 = 16
        L38:
            r0 = r0 | r1
        L39:
            r1 = r9 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L49
            boolean r1 = r15.C(r3)
            if (r1 == 0) goto L46
            r1 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r1 = 128(0x80, float:1.8E-43)
        L48:
            r0 = r0 | r1
        L49:
            r1 = r9 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L62
            r1 = r9 & 4096(0x1000, float:5.74E-42)
            if (r1 != 0) goto L56
            boolean r1 = r15.O(r4)
            goto L5a
        L56:
            boolean r1 = r15.C(r4)
        L5a:
            if (r1 == 0) goto L5f
            r1 = 2048(0x800, float:2.87E-42)
            goto L61
        L5f:
            r1 = 1024(0x400, float:1.435E-42)
        L61:
            r0 = r0 | r1
        L62:
            r1 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L72
            boolean r1 = r15.O(r2)
            if (r1 == 0) goto L6f
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L71
        L6f:
            r1 = 8192(0x2000, float:1.148E-41)
        L71:
            r0 = r0 | r1
        L72:
            r1 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 & r9
            if (r1 != 0) goto L83
            boolean r1 = r15.C(r7)
            if (r1 == 0) goto L80
            r1 = 131072(0x20000, float:1.83671E-40)
            goto L82
        L80:
            r1 = 65536(0x10000, float:9.1835E-41)
        L82:
            r0 = r0 | r1
        L83:
            r1 = 1572864(0x180000, float:2.204052E-39)
            r1 = r1 & r9
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r1 != 0) goto L95
            boolean r1 = r15.C(r8)
            if (r1 == 0) goto L92
            r1 = r12
            goto L94
        L92:
            r1 = 524288(0x80000, float:7.34684E-40)
        L94:
            r0 = r0 | r1
        L95:
            r13 = r0
            r0 = 599187(0x92493, float:8.3964E-40)
            r0 = r0 & r13
            r1 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r1) goto Lab
            boolean r0 = r15.j()
            if (r0 != 0) goto La6
            goto Lab
        La6:
            r15.I()
            goto L171
        Lab:
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            r0 = 1849286031(0x6e39dd8f, float:1.4380644E28)
            r15.F(r0, r2)
            r0 = 1849284967(0x6e39d967, float:1.4379388E28)
            r15.P(r0)
            java.lang.Object r0 = r15.A()
            if (r0 != r14) goto Ld6
            Y7.e r0 = Y7.e.f26802a
            r0.getClass()
            w2.c<com.apple.android.music.playback.controller.SimpleMediaPlayerController> r0 = Y7.e.f26803b
            java.lang.Object r0 = r0.a()
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = (com.apple.android.music.playback.controller.SimpleMediaPlayerController) r0
            if (r0 != 0) goto Ld3
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController
            r0.<init>()
        Ld3:
            r15.t(r0)
        Ld6:
            r1 = r0
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = (com.apple.android.music.playback.controller.SimpleMediaPlayerController) r1
            r0 = 0
            r6 = 1849287230(0x6e39e23e, float:1.4382059E28)
            java.lang.Object r6 = J3.C.d(r6, r15, r0)
            if (r6 != r14) goto Lfb
            r16 = r0
            Rb.q r0 = new Rb.q
            F7.m r6 = new F7.m
            r10 = 2
            r6.<init>(r7, r10)
            r10 = r4
            r4 = r3
            r3 = r10
            r10 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r3 = r4
            r15.t(r0)
            r6 = r0
            goto Lfc
        Lfb:
            r10 = r0
        Lfc:
            Rb.q r6 = (Rb.q) r6
            r15.Y(r10)
            r0 = 1849301009(0x6e3a1811, float:1.4398327E28)
            r15.P(r0)
            boolean r0 = r15.C(r6)
            r1 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r13
            r2 = 1
            if (r1 != r12) goto L113
            r4 = r2
            goto L114
        L113:
            r4 = r10
        L114:
            r0 = r0 | r4
            boolean r4 = r15.C(r3)
            r0 = r0 | r4
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r13
            r5 = 131072(0x20000, float:1.83671E-40)
            if (r4 != r5) goto L123
            r4 = r2
            goto L124
        L123:
            r4 = r10
        L124:
            r0 = r0 | r4
            java.lang.Object r4 = r15.A()
            if (r0 != 0) goto L12d
            if (r4 != r14) goto L135
        L12d:
            Sb.S1 r4 = new Sb.S1
            r4.<init>(r6, r8, r3, r7)
            r15.t(r4)
        L135:
            oi.l r4 = (p308oi.l) r4
            r15.Y(r10)
            r0 = 1849359802(0x6e3afdba, float:1.4467737E28)
            r15.P(r0)
            if (r1 != r12) goto L144
            r0 = r2
            goto L145
        L144:
            r0 = r10
        L145:
            boolean r1 = r15.C(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r15.A()
            if (r0 != 0) goto L152
            if (r1 != r14) goto L15b
        L152:
            O.X0 r1 = new O.X0
            r0 = 1
            r1.<init>(r8, r0, r6)
            r15.t(r1)
        L15b:
            oi.l r1 = (p308oi.l) r1
            r15.Y(r10)
            int r0 = r13 << 3
            r16 = r0 & 112(0x70, float:1.57E-43)
            r12 = 0
            r14 = 0
            r17 = 20
            r13 = r1
            r0 = r10
            r10 = r4
            R1.e.a(r10, r11, r12, r13, r14, r15, r16, r17)
            r15.Y(r0)
        L171:
            z0.S0 r10 = r15.a0()
            if (r10 == 0) goto L189
            Sb.T1 r0 = new Sb.T1
            r1 = r18
            r2 = r19
            r4 = r21
            r5 = r22
            r6 = r7
            r7 = r8
            r8 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.f85921d = r0
        L189:
            return
    }
}
