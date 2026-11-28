package p300oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f67134a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$1$1", f = "RadioLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67136b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p300oa.f f67137c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67138d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f67139e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67140f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f67141g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ N8.d f67142h;

        public a(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p300oa.f r3, com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, java.lang.String r6, boolean r7, N8.d r8, kotlin.coroutines.Continuation<? super oa.f.a> r9) {
                r0 = this;
                r0.f67135a = r1
                r0.f67136b = r2
                r0.f67137c = r3
                r0.f67138d = r4
                r0.f67139e = r5
                r0.f67140f = r6
                r0.f67141g = r7
                r0.f67142h = r8
                r1 = 2
                r0.<init>(r1, r9)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
                r10 = this;
                oa.f$a r0 = new oa.f$a
                boolean r7 = r10.f67141g
                N8.d r8 = r10.f67142h
                java.lang.String r1 = r10.f67135a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r10.f67136b
                oa.f r3 = r10.f67137c
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r10.f67138d
                int r5 = r10.f67139e
                java.lang.String r6 = r10.f67140f
                r9 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                oa.f$a r0 = (oa.f.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f67136b
                java.lang.String r0 = r15.getId()
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.f67138d
                oa.f r2 = r14.f67137c
                r2.getClass()
                java.lang.String r2 = Zb.f.c(r1)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                r11 = 0
                r12 = 0
                int r1 = r14.f67139e
                java.lang.String r5 = r14.f67140f
                java.lang.String r6 = r14.f67135a
                boolean r8 = r14.f67141g
                r9 = 0
                N8.d r10 = r14.f67142h
                r13 = 6656(0x1a00, float:9.327E-42)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$3$1", f = "RadioLockupFactory.kt", l = {149}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f67143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.StationEvent f67144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f67145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p300oa.f f67146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.time.Instant> f67147e;

        public b(com.apple.android.music.mediaapi.models.StationEvent r1, com.apple.android.music.mediaapi.models.MediaEntity[] r2, p300oa.f r3, p506z0.InterfaceC7000t0<java.time.Instant> r4, kotlin.coroutines.Continuation<? super oa.f.b> r5) {
                r0 = this;
                r0.f67144b = r1
                r0.f67145c = r2
                r0.f67146d = r3
                r0.f67147e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                oa.f$b r0 = new oa.f$b
                oa.f r3 = r6.f67146d
                z0.t0<java.time.Instant> r4 = r6.f67147e
                com.apple.android.music.mediaapi.models.StationEvent r1 = r6.f67144b
                com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r6.f67145c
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
                oa.f$b r0 = (oa.f.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f67143a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L5c
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                com.apple.android.music.mediaapi.models.StationEvent r8 = r7.f67144b
                if (r8 != 0) goto L2e
                com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r7.f67145c
                if (r8 == 0) goto L2b
                int r8 = r8.length
                if (r8 != 0) goto L24
                goto L2b
            L24:
                oa.f r7 = r7.f67146d
                oi.a<kotlin.Unit> r7 = r7.f67134a
                r7.invoke()
            L2b:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L2e:
                com.apple.android.music.mediaapi.models.internals.Attributes r8 = r8.getAttributes()
                if (r8 == 0) goto L68
                java.lang.String r8 = r8.getEndTime()
                if (r8 == 0) goto L68
                java.time.Instant r8 = java.time.Instant.parse(r8)
                if (r8 != 0) goto L41
                goto L68
            L41:
                java.time.Instant r1 = java.time.Instant.now()
                java.time.Duration r8 = java.time.Duration.between(r1, r8)
                long r3 = r8.toMillis()
                r5 = 0
                int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r8 <= 0) goto L5c
                r7.f67143a = r2
                java.lang.Object r8 = Nj.S.b(r3, r7)
                if (r8 != r0) goto L5c
                return r0
            L5c:
                java.time.Instant r8 = java.time.Instant.now()
                z0.t0<java.time.Instant> r7 = r7.f67147e
                r7.setValue(r8)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L68:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$4$1", f = "RadioLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p300oa.f f67150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67151d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f67152e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67153f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f67154g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ N8.d f67155h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67156j;

        public c(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p300oa.f r3, com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, java.lang.String r6, boolean r7, N8.d r8, java.lang.String r9, kotlin.coroutines.Continuation<? super oa.f.c> r10) {
                r0 = this;
                r0.f67148a = r1
                r0.f67149b = r2
                r0.f67150c = r3
                r0.f67151d = r4
                r0.f67152e = r5
                r0.f67153f = r6
                r0.f67154g = r7
                r0.f67155h = r8
                r0.f67156j = r9
                r1 = 2
                r0.<init>(r1, r10)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r12, kotlin.coroutines.Continuation<?> r13) {
                r11 = this;
                oa.f$c r0 = new oa.f$c
                N8.d r8 = r11.f67155h
                java.lang.String r9 = r11.f67156j
                java.lang.String r1 = r11.f67148a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r11.f67149b
                oa.f r3 = r11.f67150c
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r11.f67151d
                int r5 = r11.f67152e
                java.lang.String r6 = r11.f67153f
                boolean r7 = r11.f67154g
                r10 = r13
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                oa.f$c r0 = (oa.f.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f67149b
                java.lang.String r0 = r15.getId()
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.f67151d
                oa.f r2 = r14.f67150c
                r2.getClass()
                java.lang.String r2 = Zb.f.c(r1)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                r11 = 0
                java.lang.String r12 = r14.f67156j
                int r1 = r14.f67152e
                java.lang.String r5 = r14.f67153f
                java.lang.String r6 = r14.f67148a
                boolean r8 = r14.f67154g
                r9 = 0
                N8.d r10 = r14.f67155h
                r13 = 2560(0xa00, float:3.587E-42)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.radio3.RadioLockupFactory$Lockup$5$1", f = "RadioLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67158b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p300oa.f f67159c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f67160d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f67161e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f67162f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ boolean f67163g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ N8.d f67164h;

        public d(java.lang.String r1, com.apple.android.music.mediaapi.models.MediaEntity r2, p300oa.f r3, com.apple.android.music.mediaapi.models.MediaEntity r4, int r5, java.lang.String r6, boolean r7, N8.d r8, kotlin.coroutines.Continuation<? super oa.f.d> r9) {
                r0 = this;
                r0.f67157a = r1
                r0.f67158b = r2
                r0.f67159c = r3
                r0.f67160d = r4
                r0.f67161e = r5
                r0.f67162f = r6
                r0.f67163g = r7
                r0.f67164h = r8
                r1 = 2
                r0.<init>(r1, r9)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r11, kotlin.coroutines.Continuation<?> r12) {
                r10 = this;
                oa.f$d r0 = new oa.f$d
                boolean r7 = r10.f67163g
                N8.d r8 = r10.f67164h
                java.lang.String r1 = r10.f67157a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r10.f67158b
                oa.f r3 = r10.f67159c
                com.apple.android.music.mediaapi.models.MediaEntity r4 = r10.f67160d
                int r5 = r10.f67161e
                java.lang.String r6 = r10.f67162f
                r9 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                oa.f$d r0 = (oa.f.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r15)
                com.apple.android.music.mediaapi.models.MediaEntity r15 = r14.f67158b
                java.lang.String r0 = r15.getId()
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r14.f67160d
                oa.f r2 = r14.f67159c
                r2.getClass()
                java.lang.String r2 = Zb.f.c(r1)
                int r3 = r15.getContentType()
                java.lang.String r4 = r15.getKind()
                r11 = 0
                r12 = 0
                int r1 = r14.f67161e
                java.lang.String r5 = r14.f67162f
                java.lang.String r6 = r14.f67157a
                boolean r8 = r14.f67163g
                r9 = 0
                N8.d r10 = r14.f67164h
                r13 = 6656(0x1a00, float:9.327E-42)
                r7 = r6
                Rb.I.c(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p506z0.Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f67165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p300oa.e f67166b;

        public e(androidx.lifecycle.C r1, p300oa.e r2) {
                r0 = this;
                r0.<init>()
                r0.f67165a = r1
                r0.f67166b = r2
                return
        }

        @Override // p506z0.Q
        public final void dispose() {
                r1 = this;
                androidx.lifecycle.C r0 = r1.f67165a
                androidx.lifecycle.u r0 = r0.getLifecycle()
                oa.e r1 = r1.f67166b
                r0.d(r1)
                return
        }
    }

    public f(p308oi.a<kotlin.Unit> r1) {
            r0 = this;
            r0.<init>()
            r0.f67134a = r1
            return
    }

    @Override // Zb.f, Zb.g
    public final void a(O0.i r54, int r55, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r56, W8.d r57, boolean r58, java.lang.String r59, p308oi.q<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, ? super com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType, kotlin.Unit> r60, p308oi.p<? super java.lang.Integer, ? super java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity>, kotlin.Unit> r61, boolean r62, p506z0.InterfaceC6988n r63, int r64) {
            r53 = this;
            r3 = r53
            r7 = r54
            r5 = r55
            r8 = r56
            r9 = r59
            r2 = r60
            r10 = r61
            r11 = r63
            java.lang.String r0 = "modifier"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "gridType"
            r12 = r57
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.String r0 = "onClicked"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onLongClicked"
            kotlin.jvm.internal.l.g(r10, r0)
            r0 = -1449020475(0xffffffffa9a1b3c5, float:-7.181021E-14)
            r11.P(r0)
            java.lang.Object r0 = r8.get(r5)
            r13 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r13.getAttributes()
            if (r0 == 0) goto L4e
            java.lang.String r0 = r0.getEditorialElementKind()
            if (r0 == 0) goto L4e
            int r0 = java.lang.Integer.parseInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6 = r0
            goto L4f
        L4e:
            r6 = 0
        L4f:
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r11.y(r0)
            N8.q r0 = (N8.q) r0
            N8.d r15 = r0.getMetricImpressionLogger()
            r1 = 320(0x140, float:4.48E-43)
            r4 = 317(0x13d, float:4.44E-43)
            r14 = 489(0x1e9, float:6.85E-43)
            if (r6 != 0) goto L64
            goto L6a
        L64:
            int r0 = r6.intValue()
            if (r0 == r14) goto L8c
        L6a:
            if (r6 != 0) goto L6d
            goto L73
        L6d:
            int r0 = r6.intValue()
            if (r0 == r4) goto L8c
        L73:
            if (r6 != 0) goto L76
            goto L7c
        L76:
            int r0 = r6.intValue()
            if (r0 == r1) goto L8c
        L7c:
            if (r6 != 0) goto L81
            r1 = 383(0x17f, float:5.37E-43)
            goto L8a
        L81:
            int r0 = r6.intValue()
            r1 = 383(0x17f, float:5.37E-43)
            if (r0 != r1) goto L8a
            goto L8e
        L8a:
            r4 = r8
            goto Ld7
        L8c:
            r1 = 383(0x17f, float:5.37E-43)
        L8e:
            r0 = r8
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r0, r4)
            r1.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        La0:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Ld6
            java.lang.Object r4 = r0.next()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.util.Map r14 = r4.getRelationships()
            r21 = r0
            if (r14 == 0) goto Lce
            java.lang.String r0 = "contents"
            java.lang.Object r0 = r14.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto Lce
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto Lce
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 != 0) goto Lcd
            goto Lce
        Lcd:
            r4 = r0
        Lce:
            r1.add(r4)
            r0 = r21
            r14 = 489(0x1e9, float:6.85E-43)
            goto La0
        Ld6:
            r4 = r1
        Ld7:
            java.lang.Object r0 = r4.get(r5)
            r14 = r0
            com.apple.android.music.mediaapi.models.MediaEntity r14 = (com.apple.android.music.mediaapi.models.MediaEntity) r14
            z0.E1 r0 = p312p1.C5675o0.l
            java.lang.Object r0 = r11.y(r0)
            d1.a r0 = (p069d1.a) r0
            java.lang.String r1 = r14.getType()
            java.lang.String r21 = r14.getArtworkBGColor()
            if (r21 == 0) goto Lff
            int r21 = com.apple.android.music.utils.F.o(r21)
            long r7 = F3.m.c(r21)
            V0.y r12 = new V0.y
            r12.<init>(r7)
            r8 = r12
            goto L100
        Lff:
            r8 = 0
        L100:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r14.getAttributes()
            r12 = 1
            r24 = 0
            if (r7 == 0) goto L118
            java.util.Map r7 = r7.getEditorialVideo()
            if (r7 == 0) goto L118
            boolean r7 = r7.isEmpty()
            r7 = r7 ^ r12
            if (r7 != r12) goto L118
            r7 = r12
            goto L11a
        L118:
            r7 = r24
        L11a:
            O0.i$a r25 = O0.i.a.f14365a
            r12 = -393127323(0xffffffffe8915a65, float:-5.491285E24)
            r11.P(r12)
            java.lang.Object r12 = r11.A()
            r22 = r8
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r12 != r8) goto L130
            Q.l r12 = H4.b.b(r11)
        L130:
            r26 = r12
            Q.k r26 = (Q.k) r26
            r11.J()
            r12 = -393133662(0xffffffffe89141a2, float:-5.487631E24)
            r11.P(r12)
            boolean r12 = r11.C(r0)
            r23 = 29360128(0x1c00000, float:7.052966E-38)
            r23 = r64 & r23
            r27 = 12582912(0xc00000, float:1.7632415E-38)
            r28 = r12
            r12 = r23 ^ r27
            r23 = r13
            r13 = 8388608(0x800000, float:1.1754944E-38)
            if (r12 <= r13) goto L157
            boolean r12 = r11.O(r10)
            if (r12 != 0) goto L15b
        L157:
            r12 = r64 & r27
            if (r12 != r13) goto L15d
        L15b:
            r12 = 1
            goto L15f
        L15d:
            r12 = r24
        L15f:
            r12 = r28 | r12
            r13 = r64 & 112(0x70, float:1.57E-43)
            r13 = r13 ^ 48
            r32 = r7
            r7 = 32
            if (r13 <= r7) goto L175
            boolean r27 = r11.e(r5)
            if (r27 != 0) goto L172
            goto L175
        L172:
            r27 = r12
            goto L17b
        L175:
            r27 = r12
            r12 = r64 & 48
            if (r12 != r7) goto L17d
        L17b:
            r12 = 1
            goto L17f
        L17d:
            r12 = r24
        L17f:
            r12 = r27 | r12
            boolean r27 = r11.C(r4)
            r12 = r12 | r27
            java.lang.Object r7 = r11.A()
            if (r12 != 0) goto L18f
            if (r7 != r8) goto L197
        L18f:
            oa.c r7 = new oa.c
            r7.<init>(r0, r10, r5, r4)
            r11.t(r7)
        L197:
            r29 = r7
            oi.a r29 = (p308oi.a) r29
            r11.J()
            r0 = -393140709(0xffffffffe891261b, float:-5.4835685E24)
            r11.P(r0)
            boolean r0 = r11.O(r1)
            r7 = 3670016(0x380000, float:5.142788E-39)
            r7 = r64 & r7
            r12 = 1572864(0x180000, float:2.204052E-39)
            r7 = r7 ^ r12
            r27 = r12
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r7 <= r12) goto L1bb
            boolean r7 = r11.O(r2)
            if (r7 != 0) goto L1bf
        L1bb:
            r7 = r64 & r27
            if (r7 != r12) goto L1c1
        L1bf:
            r7 = 1
            goto L1c3
        L1c1:
            r7 = r24
        L1c3:
            r0 = r0 | r7
            r7 = 32
            if (r13 <= r7) goto L1ce
            boolean r12 = r11.e(r5)
            if (r12 != 0) goto L1d2
        L1ce:
            r12 = r64 & 48
            if (r12 != r7) goto L1d4
        L1d2:
            r7 = 1
            goto L1d6
        L1d4:
            r7 = r24
        L1d6:
            r0 = r0 | r7
            boolean r7 = r11.C(r4)
            r0 = r0 | r7
            r7 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = r64 & r7
            r34 = 805306368(0x30000000, float:4.656613E-10)
            r7 = r7 ^ r34
            r12 = 536870912(0x20000000, float:1.0842022E-19)
            if (r7 <= r12) goto L1ee
            boolean r27 = r11.O(r3)
            if (r27 != 0) goto L1f1
        L1ee:
            r27 = r0
            goto L1f4
        L1f1:
            r27 = r0
            goto L1f8
        L1f4:
            r0 = r64 & r34
            if (r0 != r12) goto L1fa
        L1f8:
            r0 = 1
            goto L1fc
        L1fa:
            r0 = r24
        L1fc:
            r0 = r27 | r0
            boolean r27 = r11.O(r6)
            r0 = r0 | r27
            java.lang.Object r12 = r11.A()
            if (r0 != 0) goto L214
            if (r12 != r8) goto L20d
            goto L214
        L20d:
            r2 = r1
            r1 = r6
            r0 = r12
            r12 = 317(0x13d, float:4.44E-43)
            r6 = r5
            goto L225
        L214:
            oa.d r0 = new oa.d
            r12 = r5
            r5 = r3
            r3 = r12
            r12 = 317(0x13d, float:4.44E-43)
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r2 = r1
            r1 = r6
            r6 = r3
            r3 = r5
            r11.t(r0)
        L225:
            r30 = r0
            oi.a r30 = (p308oi.a) r30
            r11.J()
            r27 = 0
            r28 = 0
            r31 = 444(0x1bc, float:6.22E-43)
            O0.i r19 = K.U.d(r25, r26, r27, r28, r29, r30, r31)
            java.lang.String r4 = r14.getTitle()
            r25 = 458752(0x70000, float:6.42848E-40)
            r26 = 196608(0x30000, float:2.75506E-40)
            if (r1 != 0) goto L241
            goto L247
        L241:
            int r0 = r1.intValue()
            if (r0 == r12) goto L25d
        L247:
            if (r1 != 0) goto L24a
            goto L252
        L24a:
            int r0 = r1.intValue()
            r12 = 320(0x140, float:4.48E-43)
            if (r0 == r12) goto L25d
        L252:
            if (r1 != 0) goto L255
            goto L275
        L255:
            int r0 = r1.intValue()
            r12 = 383(0x17f, float:5.37E-43)
            if (r0 != r12) goto L275
        L25d:
            r20 = r4
            r3 = r7
            r5 = r13
            r39 = r14
            r10 = r19
            r2 = r23
            r1 = 131072(0x20000, float:1.83671E-40)
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            r6 = 32
            r29 = 1
            r7 = r54
            r13 = r8
            r8 = r15
            goto L66b
        L275:
            if (r1 != 0) goto L28c
        L277:
            r20 = r4
            r27 = r8
            r5 = r13
            r4 = r14
            r3 = r15
            r6 = r19
            r1 = r23
            r8 = 131072(0x20000, float:1.83671E-40)
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            r29 = 1
            r33 = 32
            goto L4d2
        L28c:
            int r0 = r1.intValue()
            r1 = 489(0x1e9, float:6.85E-43)
            if (r0 != r1) goto L277
            r0 = 699313235(0x29aeac53, float:7.757046E-14)
            r11.P(r0)
            r0 = -393085656(0xffffffffe891fd28, float:-5.5153044E24)
            r11.P(r0)
            java.lang.Object r0 = r11.A()
            if (r0 != r8) goto L2b1
            java.time.Instant r0 = java.time.Instant.now()
            z0.C0 r0 = C4.f.h(r0)
            r11.t(r0)
        L2b1:
            r1 = r0
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r11.J()
            java.util.Map r0 = r14.getRelationships()
            if (r0 == 0) goto L2cd
            java.lang.String r2 = "events"
            java.lang.Object r0 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L2cd
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            r2 = r0
            goto L2ce
        L2cd:
            r2 = 0
        L2ce:
            if (r2 == 0) goto L34b
            int r10 = r2.length
            r12 = r24
        L2d3:
            if (r12 >= r10) goto L34b
            r17 = r2[r12]
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r17.getAttributes()
            if (r0 == 0) goto L2f6
            java.lang.String r0 = r0.getStartTime()
            if (r0 == 0) goto L2f6
            java.time.Instant r0 = java.time.Instant.parse(r0)     // Catch: java.lang.Throwable -> L2e8
            goto L2ed
        L2e8:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L2ed:
            boolean r5 = r0 instanceof ai.q.a
            if (r5 == 0) goto L2f2
            r0 = 0
        L2f2:
            java.time.Instant r0 = (java.time.Instant) r0
            r5 = r0
            goto L2f7
        L2f6:
            r5 = 0
        L2f7:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r17.getAttributes()
            if (r0 == 0) goto L318
            java.lang.String r0 = r0.getEndTime()
            if (r0 == 0) goto L318
            java.time.Instant r0 = java.time.Instant.parse(r0)     // Catch: java.lang.Throwable -> L30a
        L307:
            r20 = r4
            goto L310
        L30a:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
            goto L307
        L310:
            boolean r4 = r0 instanceof ai.q.a
            if (r4 == 0) goto L315
            r0 = 0
        L315:
            java.time.Instant r0 = (java.time.Instant) r0
            goto L31b
        L318:
            r20 = r4
            r0 = 0
        L31b:
            if (r5 == 0) goto L346
            if (r0 == 0) goto L346
            java.lang.Object r4 = r1.getValue()
            java.time.Instant r4 = (java.time.Instant) r4
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L343
            java.lang.Object r4 = r1.getValue()
            java.time.Instant r4 = (java.time.Instant) r4
            boolean r4 = r4.isAfter(r5)
            if (r4 == 0) goto L346
            java.lang.Object r4 = r1.getValue()
            java.time.Instant r4 = (java.time.Instant) r4
            boolean r0 = r4.isBefore(r0)
            if (r0 == 0) goto L346
        L343:
            r0 = r17
            goto L34e
        L346:
            int r12 = r12 + 1
            r4 = r20
            goto L2d3
        L34b:
            r20 = r4
            r0 = 0
        L34e:
            boolean r4 = r0 instanceof com.apple.android.music.mediaapi.models.StationEvent
            if (r4 == 0) goto L355
            com.apple.android.music.mediaapi.models.StationEvent r0 = (com.apple.android.music.mediaapi.models.StationEvent) r0
            goto L356
        L355:
            r0 = 0
        L356:
            if (r0 == 0) goto L361
            java.lang.String r4 = r0.getSubtitle()
            if (r4 != 0) goto L35f
            goto L361
        L35f:
            r10 = r4
            goto L366
        L361:
            java.lang.String r4 = r23.getSubtitle()
            goto L35f
        L366:
            z0.O0<androidx.lifecycle.C> r4 = p333q3.c.f69365a
            java.lang.Object r4 = r11.y(r4)
            androidx.lifecycle.C r4 = (androidx.lifecycle.C) r4
            r5 = -393060020(0xffffffffe892614c, float:-5.5300825E24)
            r11.P(r5)
            boolean r5 = r11.C(r4)
            java.lang.Object r12 = r11.A()
            if (r5 != 0) goto L380
            if (r12 != r8) goto L389
        L380:
            W.u r12 = new W.u
            r5 = 4
            r12.<init>(r4, r5, r1)
            r11.t(r12)
        L389:
            oi.l r12 = (p308oi.l) r12
            r11.J()
            p506z0.V.c(r4, r12, r11)
            if (r0 == 0) goto L399
            java.util.Date r4 = r0.getEndTime()
            r12 = r4
            goto L39a
        L399:
            r12 = 0
        L39a:
            r4 = -393044112(0xffffffffe8929f70, float:-5.539253E24)
            r11.P(r4)
            boolean r4 = r11.C(r0)
            boolean r5 = r11.C(r2)
            r4 = r4 | r5
            r5 = 536870912(0x20000000, float:1.0842022E-19)
            if (r7 <= r5) goto L3b3
            boolean r17 = r11.O(r3)
            if (r17 != 0) goto L3b6
        L3b3:
            r54 = r0
            goto L3b9
        L3b6:
            r54 = r0
            goto L3bd
        L3b9:
            r0 = r64 & r34
            if (r0 != r5) goto L3bf
        L3bd:
            r0 = 1
            goto L3c1
        L3bf:
            r0 = r24
        L3c1:
            r0 = r0 | r4
            java.lang.Object r4 = r11.A()
            if (r0 != 0) goto L3d6
            if (r4 != r8) goto L3cb
            goto L3d6
        L3cb:
            r1 = r54
            r35 = r5
            r27 = r8
            r28 = r20
            r8 = 131072(0x20000, float:1.83671E-40)
            goto L3eb
        L3d6:
            oa.f$b r0 = new oa.f$b
            r35 = r5
            r5 = 0
            r4 = r1
            r27 = r8
            r28 = r20
            r8 = 131072(0x20000, float:1.83671E-40)
            r1 = r54
            r0.<init>(r1, r2, r3, r4, r5)
            r11.t(r0)
            r4 = r0
        L3eb:
            oi.p r4 = (p308oi.p) r4
            r11.J()
            p506z0.V.g(r12, r4, r11)
            java.lang.String r11 = r14.getTitle()
            if (r1 == 0) goto L3ff
            java.util.Date r0 = r1.getStartTime()
            r12 = r0
            goto L400
        L3ff:
            r12 = 0
        L400:
            if (r1 == 0) goto L409
            java.util.Date r0 = r1.getEndTime()
            r2 = r13
            r13 = r0
            goto L40b
        L409:
            r2 = r13
            r13 = 0
        L40b:
            if (r1 == 0) goto L413
            java.lang.String r0 = r1.getTitle()
            if (r0 != 0) goto L417
        L413:
            java.lang.String r0 = r23.getTitle()
        L417:
            if (r1 == 0) goto L423
            java.lang.String r1 = r1.getHeroImageUrl()
            if (r1 != 0) goto L420
            goto L423
        L420:
            r16 = r1
            goto L428
        L423:
            java.lang.String r1 = r23.getImageUrl()
            goto L420
        L428:
            r20 = 0
            r18 = 0
            r5 = r2
            r4 = r14
            r1 = r15
            r17 = r22
            r2 = r23
            r29 = 1
            r14 = r0
            r15 = r10
            r10 = r19
            r19 = r63
            Vb.m0.a(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r11 = r19
            java.lang.String r12 = r2.getId()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r6)
            r0 = -393001710(0xffffffffe8934512, float:-5.563696E24)
            r11.P(r0)
            r0 = r64 & r25
            r0 = r0 ^ r26
            if (r0 <= r8) goto L45a
            boolean r0 = r11.O(r9)
            if (r0 != 0) goto L45e
        L45a:
            r0 = r64 & r26
            if (r0 != r8) goto L461
        L45e:
            r0 = r29
            goto L463
        L461:
            r0 = r24
        L463:
            boolean r8 = r11.C(r2)
            r0 = r0 | r8
            r14 = 536870912(0x20000000, float:1.0842022E-19)
            if (r7 <= r14) goto L472
            boolean r7 = r11.O(r3)
            if (r7 != 0) goto L476
        L472:
            r7 = r64 & r34
            if (r7 != r14) goto L479
        L476:
            r7 = r29
            goto L47b
        L479:
            r7 = r24
        L47b:
            r0 = r0 | r7
            boolean r7 = r11.C(r4)
            r0 = r0 | r7
            r7 = 32
            if (r5 <= r7) goto L48b
            boolean r5 = r11.e(r6)
            if (r5 != 0) goto L48f
        L48b:
            r5 = r64 & 48
            if (r5 != r7) goto L491
        L48f:
            r24 = r29
        L491:
            r0 = r0 | r24
            r5 = r28
            boolean r7 = r11.O(r5)
            r0 = r0 | r7
            r7 = r32
            boolean r8 = r11.c(r7)
            r0 = r0 | r8
            boolean r8 = r11.C(r1)
            r0 = r0 | r8
            boolean r8 = r11.O(r15)
            r0 = r0 | r8
            java.lang.Object r8 = r11.A()
            if (r0 != 0) goto L4b5
            r10 = r27
            if (r8 != r10) goto L4c5
        L4b5:
            oa.f$c r0 = new oa.f$c
            r10 = 0
            r8 = r6
            r6 = r5
            r5 = r8
            r8 = r1
            r1 = r9
            r9 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r11.t(r0)
            r8 = r0
        L4c5:
            oi.p r8 = (p308oi.p) r8
            r11.J()
            p506z0.V.f(r12, r13, r8, r11)
            r11.J()
            goto L759
        L4d2:
            r0 = 702640279(0x29e17097, float:1.00115384E-13)
            r11.P(r0)
            com.apple.android.music.mediaapi.models.Type r0 = com.apple.android.music.mediaapi.models.Type.STATIONS
            java.lang.String r0 = r0.getType()
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L642
            if (r62 != 0) goto L642
            r0 = 702701039(0x29e25def, float:1.0052711E-13)
            r11.P(r0)
            r2 = r4
            java.lang.String r4 = r1.getTitle()
            r0 = 942479606(0x382d18f6, float:4.126966E-5)
            r11.P(r0)
            java.lang.String r0 = p300oa.g.b(r1)
            if (r0 != 0) goto L543
            r0 = -233105471(0xfffffffff21b17c1, float:-3.0719292E30)
            r11.P(r0)
            java.lang.String r0 = r1.getSubtitle()
            if (r0 != 0) goto L540
            r0 = 1922064422(0x72906026, float:5.719306E30)
            r11.P(r0)
            boolean r0 = r1 instanceof com.apple.android.music.mediaapi.models.RadioStation
            if (r0 == 0) goto L517
            r13 = r1
            com.apple.android.music.mediaapi.models.RadioStation r13 = (com.apple.android.music.mediaapi.models.RadioStation) r13
            goto L518
        L517:
            r13 = 0
        L518:
            if (r13 == 0) goto L525
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r13.getAttributes()
            if (r0 == 0) goto L525
            java.lang.String r0 = r0.getStreamingRadioSubType()
            goto L526
        L525:
            r0 = 0
        L526:
            if (r0 == 0) goto L532
            int r0 = r0.length()
            if (r0 != 0) goto L52f
            goto L532
        L52f:
            r16 = 0
            goto L53b
        L532:
            r0 = 2132019290(0x7f14085a, float:1.967691E38)
            java.lang.String r0 = O1.q.s(r11, r0)
            r16 = r0
        L53b:
            r11.J()
            r0 = r16
        L540:
            r11.J()
        L543:
            r11.J()
            r9 = r7
            java.lang.String r7 = r1.getImageUrl()
            float r10 = r1.getImageAspectRatio()
            r35 = r14
            int r14 = com.apple.android.music.utils.C4170q0.c(r1)
            boolean r12 = r1.isExplicit()
            boolean r13 = r1.isFavorite()
            r19 = 0
            r21 = 0
            r15 = r2
            r2 = 0
            r16 = r3
            r3 = 0
            r23 = r1
            r1 = r6
            r6 = 0
            r18 = r8
            r8 = 0
            r11 = 0
            r17 = r15
            r15 = 0
            r28 = r16
            r16 = 0
            r30 = r17
            r17 = 0
            r31 = r18
            r18 = 0
            r36 = r9
            r9 = r22
            r22 = 0
            r37 = r23
            r23 = 509094(0x7c4a6, float:7.13393E-40)
            r42 = r5
            r44 = r20
            r41 = r27
            r38 = r28
            r39 = r30
            r40 = r32
            r43 = r36
            r20 = r63
            r5 = r0
            Vb.x0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            r11 = r20
            java.lang.String r10 = r37.getId()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r55)
            r0 = -392952136(0xffffffffe89406b8, float:-5.5922734E24)
            r11.P(r0)
            r0 = r64 & r25
            r0 = r0 ^ r26
            r1 = 131072(0x20000, float:1.83671E-40)
            r7 = r59
            if (r0 <= r1) goto L5bc
            boolean r0 = r11.O(r7)
            if (r0 != 0) goto L5c0
        L5bc:
            r0 = r64 & r26
            if (r0 != r1) goto L5c5
        L5c0:
            r0 = r29
        L5c2:
            r2 = r37
            goto L5c8
        L5c5:
            r0 = r24
            goto L5c2
        L5c8:
            boolean r1 = r11.C(r2)
            r0 = r0 | r1
            r3 = r43
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            if (r3 <= r4) goto L5dc
            r3 = r53
            boolean r1 = r11.O(r3)
            if (r1 != 0) goto L5e2
            goto L5de
        L5dc:
            r3 = r53
        L5de:
            r1 = r64 & r34
            if (r1 != r4) goto L5e5
        L5e2:
            r1 = r29
            goto L5e7
        L5e5:
            r1 = r24
        L5e7:
            r0 = r0 | r1
            r4 = r39
            boolean r1 = r11.C(r4)
            r0 = r0 | r1
            r5 = r42
            r6 = 32
            if (r5 <= r6) goto L5fe
            r5 = r55
            boolean r1 = r11.e(r5)
            if (r1 != 0) goto L604
            goto L600
        L5fe:
            r5 = r55
        L600:
            r1 = r64 & 48
            if (r1 != r6) goto L606
        L604:
            r24 = r29
        L606:
            r0 = r0 | r24
            r6 = r44
            boolean r1 = r11.O(r6)
            r0 = r0 | r1
            r1 = r40
            boolean r8 = r11.c(r1)
            r0 = r0 | r8
            r8 = r38
            boolean r9 = r11.C(r8)
            r0 = r0 | r9
            java.lang.Object r9 = r11.A()
            if (r0 != 0) goto L627
            r13 = r41
            if (r9 != r13) goto L636
        L627:
            oa.f$d r0 = new oa.f$d
            r9 = 0
            r52 = r7
            r7 = r1
            r1 = r52
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.t(r0)
            r9 = r0
        L636:
            oi.p r9 = (p308oi.p) r9
            r11.J()
            p506z0.V.f(r10, r12, r9, r11)
            r11.J()
            goto L666
        L642:
            r0 = 704123629(0x29f812ed, float:1.10166955E-13)
            r11.P(r0)
            r0 = 2147483646(0x7ffffffe, float:NaN)
            r12 = r64 & r0
            r1 = r53
            r2 = r54
            r3 = r55
            r4 = r56
            r5 = r57
            r6 = r58
            r7 = r59
            r8 = r60
            r9 = r10
            r10 = r62
            super.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r11.J()
        L666:
            r11.J()
            goto L759
        L66b:
            r0 = 698222035(0x299e05d3, float:7.01762E-14)
            r11.P(r0)
            O0.i r0 = r7.d1(r10)
            r33 = r6
            java.lang.String r6 = r39.getImageUrl()
            r18 = 0
            r28 = r20
            r20 = 0
            r31 = r1
            r1 = 0
            r37 = r2
            r2 = 0
            r36 = r3
            r3 = 0
            r35 = r4
            r4 = 0
            r42 = r5
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r27 = r13
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r38 = r8
            r8 = r22
            r22 = 523966(0x7febe, float:7.34233E-40)
            r19 = r63
            r48 = r27
            r51 = r28
            r47 = r32
            r50 = r36
            r23 = r37
            r45 = r38
            r46 = r39
            r49 = r42
            Vb.x0.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            r11 = r19
            java.lang.String r10 = r23.getId()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r55)
            r0 = -393109760(0xffffffffe8919f00, float:-5.5014094E24)
            r11.P(r0)
            r0 = r64 & r25
            r0 = r0 ^ r26
            r8 = 131072(0x20000, float:1.83671E-40)
            r1 = r59
            if (r0 <= r8) goto L6dc
            boolean r0 = r11.O(r1)
            if (r0 != 0) goto L6e0
        L6dc:
            r0 = r64 & r26
            if (r0 != r8) goto L6e5
        L6e0:
            r0 = r29
        L6e2:
            r2 = r23
            goto L6e8
        L6e5:
            r0 = r24
            goto L6e2
        L6e8:
            boolean r3 = r11.C(r2)
            r0 = r0 | r3
            r9 = r50
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            r3 = r53
            if (r9 <= r4) goto L6fb
            boolean r5 = r11.O(r3)
            if (r5 != 0) goto L6ff
        L6fb:
            r5 = r64 & r34
            if (r5 != r4) goto L702
        L6ff:
            r4 = r29
            goto L704
        L702:
            r4 = r24
        L704:
            r0 = r0 | r4
            r4 = r46
            boolean r5 = r11.C(r4)
            r0 = r0 | r5
            r5 = r49
            r7 = 32
            if (r5 <= r7) goto L71b
            r5 = r55
            boolean r6 = r11.e(r5)
            if (r6 != 0) goto L721
            goto L71d
        L71b:
            r5 = r55
        L71d:
            r6 = r64 & 48
            if (r6 != r7) goto L723
        L721:
            r24 = r29
        L723:
            r0 = r0 | r24
            r6 = r51
            boolean r7 = r11.O(r6)
            r0 = r0 | r7
            r7 = r47
            boolean r8 = r11.c(r7)
            r0 = r0 | r8
            r8 = r45
            boolean r9 = r11.C(r8)
            r0 = r0 | r9
            java.lang.Object r9 = r11.A()
            if (r0 != 0) goto L744
            r13 = r48
            if (r9 != r13) goto L74e
        L744:
            oa.f$a r0 = new oa.f$a
            r9 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r11.t(r0)
            r9 = r0
        L74e:
            oi.p r9 = (p308oi.p) r9
            r11.J()
            p506z0.V.f(r10, r12, r9, r11)
            r11.J()
        L759:
            r11.J()
            return
    }
}
