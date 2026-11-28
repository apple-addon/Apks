package Sb;

/* JADX INFO: renamed from: Sb.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2214i5 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final java.util.Set<p398t8.d> f20215o = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.A0 f20216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.C7012z0 f20217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p506z0.C0 f20218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f20219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f20220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Sb.C2235l5 f20221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f20222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f20223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Uj.C2505d f20224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Nj.J0 f20225j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Nj.J0 f20226k;
    public Nj.J0 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public android.os.Handler f20227m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f20228n;

    /* JADX INFO: renamed from: Sb.i5$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20229a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.IDLE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.REQUEST_RECEIVED     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                t8.d r1 = p398t8.d.SERVICE_PAUSED     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                t8.d r1 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                t8.d r1 = p398t8.d.SERVICE_OUT_OF_STORAGE     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                Sb.C2214i5.a.f20229a = r0
                return
        }
    }

    /* JADX INFO: renamed from: Sb.i5$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1", f = "TrackActionButtonStateHolder.kt", l = {403, 408}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd f20231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f20233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Sb.C2214i5 f20234e;

        /* JADX INFO: renamed from: Sb.i5$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Qj.InterfaceC1832g<com.apple.android.music.mediaapi.repository.MediaApiResponse> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1832g f20235a;

            /* JADX INFO: renamed from: Sb.i5$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0202a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f20236a;

                /* JADX INFO: renamed from: Sb.i5$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$refreshEntityAndUpdateState$1$invokeSuspend$$inlined$filter$1$2", f = "TrackActionButtonStateHolder.kt", l = {50}, m = "emit")
                public static final class C0203a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f20237a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f20238b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ Sb.C2214i5.b.a.C0202a f20239c;

                    public C0203a(Sb.C2214i5.b.a.C0202a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f20239c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f20237a = r2
                            int r2 = r1.f20238b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f20238b = r2
                            Sb.i5$b$a$a r2 = r1.f20239c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0202a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f20236a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof Sb.C2214i5.b.a.C0202a.C0203a
                        if (r0 == 0) goto L13
                        r0 = r6
                        Sb.i5$b$a$a$a r0 = (Sb.C2214i5.b.a.C0202a.C0203a) r0
                        int r1 = r0.f20238b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f20238b = r1
                        goto L18
                    L13:
                        Sb.i5$b$a$a$a r0 = new Sb.i5$b$a$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f20237a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f20238b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L51
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
                        if (r6 == 0) goto L51
                        com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()
                        if (r6 == 0) goto L51
                        int r6 = r6.length
                        if (r6 != 0) goto L42
                        r6 = r3
                        goto L43
                    L42:
                        r6 = 0
                    L43:
                        r6 = r6 ^ r3
                        if (r6 != r3) goto L51
                        r0.f20238b = r3
                        Qj.h r4 = r4.f20236a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L51
                        return r1
                    L51:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public a(Qj.InterfaceC1832g r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f20235a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super com.apple.android.music.mediaapi.repository.MediaApiResponse> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    Sb.i5$b$a$a r0 = new Sb.i5$b$a$a
                    r0.<init>(r2)
                    Qj.g r1 = r1.f20235a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public b(com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1, java.lang.String r2, com.apple.android.music.mediaapi.models.MediaEntity r3, Sb.C2214i5 r4, kotlin.coroutines.Continuation<? super Sb.C2214i5.b> r5) {
                r0 = this;
                r0.f20231b = r1
                r0.f20232c = r2
                r0.f20233d = r3
                r0.f20234e = r4
                r1 = 2
                r0.<init>(r1, r5)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
                r6 = this;
                Sb.i5$b r0 = new Sb.i5$b
                com.apple.android.music.mediaapi.models.MediaEntity r3 = r6.f20233d
                Sb.i5 r4 = r6.f20234e
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r6.f20231b
                java.lang.String r2 = r6.f20232c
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
                Sb.i5$b r0 = (Sb.C2214i5.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f20230a
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1c
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r7)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                goto L44
            L10:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L18:
                p020ai.r.b(r7)
                goto L2a
            L1c:
                p020ai.r.b(r7)
                r6.f20230a = r3
                r4 = 150(0x96, double:7.4E-322)
                java.lang.Object r7 = Nj.S.b(r4, r6)
                if (r7 != r0) goto L2a
                goto L43
            L2a:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r7 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.repository.MediaApiRepository r7 = r7.getInstance()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r6.f20231b     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Qj.g r7 = r7.queryEntityWithFlow(r1)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Sb.i5$b$a r1 = new Sb.i5$b$a     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r1.<init>(r7)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r6.f20230a = r2     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                java.lang.Object r7 = com.apple.android.music.library3.Q0.x(r1, r6)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r7 != r0) goto L44
            L43:
                return r0
            L44:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r0 = 0
                if (r7 == 0) goto L56
                com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getData()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r7 == 0) goto L56
                java.lang.Object r7 = p042bi.n.S(r7)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                goto L57
            L56:
                r7 = r0
            L57:
                if (r7 != 0) goto L61
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.f20233d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r6.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                return r6
            L61:
                Sb.i5 r1 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                java.util.Set<t8.d> r2 = Sb.C2214i5.f20215o     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r1 == 0) goto L6f
                java.lang.String r0 = r1.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            L6f:
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r6.f20233d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                java.lang.String r1 = r1.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r0 != 0) goto L91
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f20233d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r0.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Sb.i5 r6 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.f()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r6 == 0) goto L8b
                r6.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            L8b:
                r7.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                return r6
            L91:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f20233d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r0.getLibraryAttributes()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r7.getLibraryAttributes()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r6.f20233d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r2.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r7.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r7.getPersistentId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r1 == 0) goto Lab
                r1.getInMyLibrary()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            Lab:
                if (r1 == 0) goto Lb0
                r1.isDownloaded()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            Lb0:
                if (r1 == 0) goto Lbb
                int r1 = r1.getActionButtonState()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                java.lang.Integer r2 = new java.lang.Integer     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r2.<init>(r1)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            Lbb:
                if (r0 == 0) goto Lc0
                r0.getInMyLibrary()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            Lc0:
                if (r0 == 0) goto Lc5
                r0.isDownloaded()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
            Lc5:
                Sb.i5 r0 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                z0.C0 r0 = r0.f20220e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r0.setValue(r7)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                java.lang.Long r0 = r7.getPersistentId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r0 == 0) goto Ld7
                long r0 = r0.longValue()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                goto Ld9
            Ld7:
                r0 = 0
            Ld9:
                Sb.i5 r2 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                java.lang.Long r4 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                z0.C0 r2 = r2.f20219d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r2.setValue(r4)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Sb.i5 r2 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r2.f20223h = r0     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Sb.i5 r0 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r0.d(r7)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f20233d     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r0.getId()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Sb.i5 r0 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                z0.A0 r0 = r0.f20216a     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r0.p()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                Sb.i5 r0 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                boolean r0 = r0.f20228n     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r0 == 0) goto L116
                com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r7 == 0) goto L116
                boolean r7 = r7.getInMyLibrary()     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                if (r7 != r3) goto L116
                Sb.i5 r6 = r6.f20234e     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                r7 = 0
                r6.n(r7)     // Catch: java.lang.Exception -> L112 java.util.concurrent.CancellationException -> L119
                goto L116
            L112:
                r6 = move-exception
                r6.getMessage()
            L116:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
            L119:
                r6 = move-exception
                throw r6
        }
    }

    /* JADX INFO: renamed from: Sb.i5$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$syncLibraryStateFromMediaLibrary$1", f = "TrackActionButtonStateHolder.kt", l = {498, 503}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f20240a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f20241b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20242c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f20243d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Sb.C2214i5 f20244e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.lang.String f20245f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.MediaEntity f20246g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f20247h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ boolean f20248j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f20249k;
        public final /* synthetic */ Sb.C2214i5 l;

        public c(boolean r1, java.lang.String r2, Sb.C2214i5 r3, kotlin.coroutines.Continuation<? super Sb.C2214i5.c> r4) {
                r0 = this;
                r0.f20248j = r1
                r0.f20249k = r2
                r0.l = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                Sb.i5$c r3 = new Sb.i5$c
                Sb.i5 r0 = r2.l
                boolean r1 = r2.f20248j
                java.lang.String r2 = r2.f20249k
                r3.<init>(r1, r2, r0, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                Sb.i5$c r0 = (Sb.C2214i5.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
                r14 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r14.f20247h
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L39
                if (r1 == r3) goto L29
                if (r1 != r2) goto L21
                int r1 = r14.f20241b
                boolean r4 = r14.f20243d
                int r5 = r14.f20240a
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r14.f20246g
                java.lang.String r7 = r14.f20245f
                Sb.i5 r8 = r14.f20244e
                p020ai.r.b(r15)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
            L1b:
                r13 = r5
                r5 = r4
                r4 = r6
                r6 = r13
                goto La4
            L21:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L29:
                int r1 = r14.f20242c
                int r4 = r14.f20241b
                boolean r5 = r14.f20243d
                int r6 = r14.f20240a
                java.lang.String r7 = r14.f20245f
                Sb.i5 r8 = r14.f20244e
                p020ai.r.b(r15)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                goto L6e
            L39:
                p020ai.r.b(r15)
                boolean r15 = r14.f20248j     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r15 == 0) goto L42
                r1 = 4
                goto L43
            L42:
                r1 = r3
            L43:
                Sb.i5 r4 = r14.l     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                java.lang.String r5 = r14.f20249k     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r6 = 0
                r7 = r6
                r6 = r1
                r1 = r7
                r8 = r4
                r7 = r5
                r5 = r15
            L4e:
                if (r1 >= r6) goto Lcb
                if (r5 == 0) goto L73
                r9 = 200(0xc8, double:9.9E-322)
                long r9 = r9 << r1
                r14.f20244e = r8     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20245f = r7     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r15 = 0
                r14.f20246g = r15     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20240a = r6     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20243d = r5     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20241b = r1     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20242c = r1     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20247h = r3     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                java.lang.Object r15 = Nj.S.b(r9, r14)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r15 != r0) goto L6d
                goto La3
            L6d:
                r4 = r1
            L6e:
                r15 = r1
                r1 = r4
            L70:
                r4 = r5
                r5 = r6
                goto L75
            L73:
                r15 = r1
                goto L70
            L75:
                java.util.Set<t8.d> r6 = Sb.C2214i5.f20215o     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                com.apple.android.music.mediaapi.models.MediaEntity r6 = r8.f()     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r6 != 0) goto L80
                kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                return r14
            L80:
                java.lang.String r9 = Sb.C2214i5.e(r6)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                boolean r9 = kotlin.jvm.internal.l.c(r9, r7)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r9 != 0) goto L8d
                kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                return r14
            L8d:
                r14.f20244e = r8     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20245f = r7     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20246g = r6     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20240a = r5     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20243d = r4     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20241b = r1     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20242c = r15     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r14.f20247h = r2     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                java.lang.Object r15 = Sb.C2214i5.b(r8, r6, r14)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r15 != r0) goto L1b
            La3:
                return r0
            La4:
                com.apple.android.music.model.CollectionItemView r15 = (com.apple.android.music.model.CollectionItemView) r15     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r15 == 0) goto Lc9
                long r9 = r15.getPersistentId()     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r11 = 0
                int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r9 == 0) goto Lc9
                r15.getPersistentId()     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                r15.isDownloaded()     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                Sb.C2214i5.a(r8, r4, r15)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                z0.A0 r14 = r8.f20216a     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                int r14 = r14.p()     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                if (r14 == r2) goto Lc6
                r8.d(r4)     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
            Lc6:
                kotlin.Unit r14 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> Lcb java.util.concurrent.CancellationException -> Lce
                return r14
            Lc9:
                int r1 = r1 + r3
                goto L4e
            Lcb:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
            Lce:
                r14 = move-exception
                throw r14
        }
    }

    static {
            t8.d r0 = p398t8.d.SERVICE_CANCEL_ALL
            t8.d r1 = p398t8.d.SERVICE_COMPLETE_ALL
            t8.d r2 = p398t8.d.SERVICE_OUT_OF_STORAGE
            t8.d r3 = p398t8.d.SERVICE_PAUSED
            t8.d[] r0 = new p398t8.d[]{r0, r1, r2, r3}
            java.util.Set r0 = p042bi.n.q0(r0)
            Sb.C2214i5.f20215o = r0
            return
    }

    public C2214i5() {
            r2 = this;
            r2.<init>()
            z0.A0 r0 = new z0.A0
            r1 = 100
            r0.<init>(r1)
            r2.f20216a = r0
            z0.z0 r0 = new z0.z0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.<init>(r1)
            r2.f20217b = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r2.f20218c = r0
            r0 = 0
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            z0.C0 r0 = C4.f.h(r0)
            r2.f20219d = r0
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r2.f20220e = r0
            return
    }

    public static final void a(Sb.C2214i5 r4, com.apple.android.music.mediaapi.models.MediaEntity r5, com.apple.android.music.model.CollectionItemView r6) {
            r4.getClass()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r5.getLibraryAttributes()
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.Album
            r2 = 0
            if (r1 == 0) goto L2a
            boolean r3 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L14
            r3 = r0
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r3
            goto L15
        L14:
            r3 = r2
        L15:
            if (r3 != 0) goto L28
            boolean r3 = r6 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r3 == 0) goto L1f
            r3 = r6
            com.apple.android.music.model.AlbumCollectionItem r3 = (com.apple.android.music.model.AlbumCollectionItem) r3
            goto L20
        L1f:
            r3 = r2
        L20:
            if (r3 == 0) goto L5e
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r2 = new com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r2.<init>(r3)
            goto L5e
        L28:
            r2 = r3
            goto L5e
        L2a:
            boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r3 == 0) goto L4a
            boolean r3 = r0 instanceof com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            if (r3 == 0) goto L36
            r3 = r0
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r3 = (com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes) r3
            goto L37
        L36:
            r3 = r2
        L37:
            if (r3 != 0) goto L28
            boolean r3 = r6 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r3 == 0) goto L41
            r3 = r6
            com.apple.android.music.model.PlaylistCollectionItem r3 = (com.apple.android.music.model.PlaylistCollectionItem) r3
            goto L42
        L41:
            r3 = r2
        L42:
            if (r3 == 0) goto L5e
            com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes r2 = new com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes
            r2.<init>(r3)
            goto L5e
        L4a:
            if (r0 != 0) goto L5d
            boolean r3 = r6 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r3 == 0) goto L54
            r3 = r6
            com.apple.android.music.model.BasePlaybackItem r3 = (com.apple.android.music.model.BasePlaybackItem) r3
            goto L55
        L54:
            r3 = r2
        L55:
            if (r3 == 0) goto L5e
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r2 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            r2.<init>(r3)
            goto L5e
        L5d:
            r2 = r0
        L5e:
            if (r2 != 0) goto L6c
            if (r0 != 0) goto L6d
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = new com.apple.android.music.mediaapi.models.internals.LibraryAttributes
            long r2 = r6.getPersistentId()
            r0.<init>(r2)
            goto L6d
        L6c:
            r0 = r2
        L6d:
            if (r1 == 0) goto L77
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r1 != 0) goto L77
            r5.getId()
            return
        L77:
            long r1 = r6.getPersistentId()
            r0.setPersistentId(r1)
            r1 = 1
            r0.setInMyLibrary(r1)
            boolean r1 = r6.isDownloaded()
            r0.setDownloaded(r1)
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r1 == 0) goto La5
            boolean r1 = r6 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r1 == 0) goto La5
            r1 = r0
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            r2 = r6
            com.apple.android.music.model.AlbumCollectionItem r2 = (com.apple.android.music.model.AlbumCollectionItem) r2
            int r3 = r2.getItemCount()
            r1.setLibraryItemCount(r3)
            int r2 = r2.getDownloadedItemCount()
            r1.setDownloadedItemCount(r2)
        La5:
            r5.setLibraryAttributes(r0)
            long r0 = r6.getPersistentId()
            java.lang.Long r5 = java.lang.Long.valueOf(r0)
            z0.C0 r0 = r4.f20219d
            r0.setValue(r5)
            long r5 = r6.getPersistentId()
            r4.f20223h = r5
            return
    }

    public static final java.lang.Object b(Sb.C2214i5 r11, com.apple.android.music.mediaapi.models.MediaEntity r12, p150gi.c r13) {
            boolean r0 = r13 instanceof Sb.C2249n5
            if (r0 == 0) goto L13
            r0 = r13
            Sb.n5 r0 = (Sb.C2249n5) r0
            int r1 = r0.f20346f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20346f = r1
            goto L18
        L13:
            Sb.n5 r0 = new Sb.n5
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f20344d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f20346f
            r3 = 2
            r4 = 1
            r5 = 0
            r7 = 0
            if (r2 == 0) goto L43
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            p020ai.r.b(r13)
            return r13
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            com.apple.android.music.model.BaseContentItem r11 = r0.f20343c
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r0.f20342b
            Sb.i5 r2 = r0.f20341a
            p020ai.r.b(r13)
            r10 = r13
            r13 = r11
            r11 = r2
            r2 = r10
            goto L6d
        L43:
            p020ai.r.b(r13)
            android.os.Bundle r13 = new android.os.Bundle
            r13.<init>()
            r2 = 0
            com.apple.android.music.model.CollectionItemView r13 = r12.toCollectionItemView(r13, r2)
            boolean r2 = r13 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L57
            com.apple.android.music.model.BaseContentItem r13 = (com.apple.android.music.model.BaseContentItem) r13
            goto L58
        L57:
            r13 = r7
        L58:
            if (r13 != 0) goto L5e
            r12.getId()
            return r7
        L5e:
            r0.f20341a = r11
            r0.f20342b = r12
            r0.f20343c = r13
            r0.f20346f = r4
            java.io.Serializable r2 = r11.i(r13, r5, r0)
            if (r2 != r1) goto L6d
            goto L91
        L6d:
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r2 == 0) goto L72
            return r2
        L72:
            java.lang.Long r12 = r12.getPersistentId()
            if (r12 == 0) goto L7d
            long r8 = r12.longValue()
            goto L7e
        L7d:
            r8 = r5
        L7e:
            int r12 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r12 != 0) goto L83
            return r7
        L83:
            r0.f20341a = r7
            r0.f20342b = r7
            r0.f20343c = r7
            r0.f20346f = r3
            java.io.Serializable r11 = r11.i(r13, r8, r0)
            if (r11 != r1) goto L92
        L91:
            return r1
        L92:
            return r11
    }

    public static final void c(Sb.C2214i5 r2, p308oi.a r3) {
            r2.getClass()
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L15
            r3.invoke()
            return
        L15:
            android.os.Handler r2 = r2.f20227m
            if (r2 == 0) goto L22
            Sb.h5 r0 = new Sb.h5
            r1 = 0
            r0.<init>(r3, r1)
            r2.post(r0)
        L22:
            return
    }

    public static java.lang.String e(com.apple.android.music.mediaapi.models.MediaEntity r2) {
            java.lang.String r0 = r2.catalogId()
            if (r0 == 0) goto L12
            int r1 = r0.length()
            if (r1 <= 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            java.lang.String r2 = r2.getId()
            return r2
    }

    public final void d(com.apple.android.music.mediaapi.models.MediaEntity r14) {
            r13 = this;
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.models.Album
            r1 = 3
            r2 = 4
            r3 = 1
            r4 = 2
            r5 = 0
            if (r0 == 0) goto Lc4
            com.apple.android.music.mediaapi.models.Album r14 = (com.apple.android.music.mediaapi.models.Album) r14
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r14.getLibraryAttributes()
            boolean r6 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r6 == 0) goto L16
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L17
        L16:
            r0 = 0
        L17:
            if (r0 == 0) goto L1e
            int r6 = r0.getLibraryItemCount()
            goto L1f
        L1e:
            r6 = r5
        L1f:
            if (r0 == 0) goto L26
            int r0 = r0.getDownloadedItemCount()
            goto L27
        L26:
            r0 = r5
        L27:
            com.apple.android.music.mediaapi.models.internals.Attributes r7 = r14.getAttributes()
            if (r7 == 0) goto L38
            java.lang.Integer r7 = r7.getTrackCount()
            if (r7 == 0) goto L38
            int r7 = r7.intValue()
            goto L39
        L38:
            r7 = r5
        L39:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r14.getLibraryAttributes()
            if (r8 == 0) goto L44
            boolean r8 = r8.isDownloaded()
            goto L45
        L44:
            r8 = r5
        L45:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r14.getLibraryAttributes()
            if (r9 == 0) goto L53
            int r9 = r9.getActionButtonState()
            if (r9 != r4) goto L53
            r9 = r3
            goto L54
        L53:
            r9 = r5
        L54:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r10 = r14.getLibraryAttributes()
            if (r10 == 0) goto L62
            int r10 = r10.getActionButtonState()
            if (r10 != r2) goto L62
            r10 = r3
            goto L63
        L62:
            r10 = r5
        L63:
            if (r8 != 0) goto L70
            if (r6 <= 0) goto L6e
            if (r0 <= 0) goto L6e
            if (r6 != r0) goto L6e
            if (r6 >= r7) goto L6e
            goto L70
        L6e:
            r11 = r5
            goto L71
        L70:
            r11 = r3
        L71:
            if (r8 != 0) goto L7c
            if (r0 <= 0) goto L7a
            if (r0 != r7) goto L7a
            if (r6 != r7) goto L7a
            goto L7c
        L7a:
            r0 = r5
            goto L7d
        L7c:
            r0 = r3
        L7d:
            com.apple.android.music.download.controller.a r8 = com.apple.android.music.download.controller.a.f43025a
            r8.getClass()
            boolean r8 = com.apple.android.music.download.controller.a.j(r14, r5)
            if (r6 <= 0) goto L8e
            if (r7 <= 0) goto L8e
            if (r6 >= r7) goto L8e
            r12 = r3
            goto L8f
        L8e:
            r12 = r5
        L8f:
            if (r6 <= 0) goto L97
            if (r7 <= 0) goto L97
            if (r6 != r7) goto L97
            r6 = r3
            goto L98
        L97:
            r6 = r5
        L98:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r14 = r14.getLibraryAttributes()
            if (r14 == 0) goto La6
            boolean r14 = r14.getInMyLibrary()
            if (r14 != r3) goto La6
            r14 = r3
            goto La7
        La6:
            r14 = r5
        La7:
            if (r0 != 0) goto Lc0
            if (r11 != 0) goto Lc0
            if (r8 == 0) goto Lae
            goto Lc0
        Lae:
            if (r9 == 0) goto Lb2
            r1 = r4
            goto Lc0
        Lb2:
            if (r12 != 0) goto Lbf
            if (r6 != 0) goto Lbf
            if (r14 == 0) goto Lb9
            goto Lbf
        Lb9:
            if (r10 == 0) goto Lbd
            r1 = r2
            goto Lc0
        Lbd:
            r1 = r5
            goto Lc0
        Lbf:
            r1 = r3
        Lc0:
            r13.l(r1, r5)
            return
        Lc4:
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L114
            com.apple.android.music.mediaapi.models.Playlist r14 = (com.apple.android.music.mediaapi.models.Playlist) r14
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            boolean r0 = com.apple.android.music.download.controller.a.o(r14)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r6 = r14.getLibraryAttributes()
            if (r6 == 0) goto Le1
            int r6 = r6.getActionButtonState()
            if (r6 != r4) goto Le1
            r6 = r3
            goto Le2
        Le1:
            r6 = r5
        Le2:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r14.getLibraryAttributes()
            if (r7 == 0) goto Lf0
            boolean r7 = r7.getInMyLibrary()
            if (r7 != r3) goto Lf0
            r7 = r3
            goto Lf1
        Lf0:
            r7 = r5
        Lf1:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r14 = r14.getLibraryAttributes()
            if (r14 == 0) goto Lff
            int r14 = r14.getActionButtonState()
            if (r14 != r2) goto Lff
            r14 = r3
            goto L100
        Lff:
            r14 = r5
        L100:
            if (r0 == 0) goto L103
            goto L110
        L103:
            if (r6 == 0) goto L107
            r1 = r4
            goto L110
        L107:
            if (r7 == 0) goto L10b
            r1 = r3
            goto L110
        L10b:
            if (r14 == 0) goto L10f
            r1 = r2
            goto L110
        L10f:
            r1 = r5
        L110:
            r13.l(r1, r5)
            return
        L114:
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r0 == 0) goto L120
            boolean r0 = r13.f20228n
            if (r0 == 0) goto L120
            r13.o(r14)
            return
        L120:
            boolean r0 = r14 instanceof com.apple.android.music.mediaapi.models.Movie
            if (r0 == 0) goto L12c
            boolean r0 = r13.f20228n
            if (r0 == 0) goto L12c
            r13.o(r14)
            return
        L12c:
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            int r14 = com.apple.android.music.download.controller.a.i(r14)
            r13.l(r14, r5)
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity f() {
            r0 = this;
            z0.C0 r0 = r0.f20220e
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            return r0
    }

    public final boolean g(E9.b r6) {
            r5 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f()
            r0 = 0
            if (r5 != 0) goto L8
            return r0
        L8:
            java.lang.Long r5 = r5.getCollectionPersistentId()
            if (r5 != 0) goto Lf
            goto L19
        Lf:
            long r1 = r5.longValue()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L28
        L19:
            long r1 = r6.f3288b
            if (r5 != 0) goto L1e
            goto L28
        L1e:
            long r5 = r5.longValue()
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L28
            r5 = 1
            return r5
        L28:
            return r0
    }

    public final boolean h(E9.b r8) {
            r7 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.f()
            r0 = 0
            if (r7 != 0) goto L8
            return r0
        L8:
            long r1 = r8.f3288b
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r4 = 1
            if (r3 == 0) goto L21
            java.lang.Long r3 = r7.getPersistentId()
            if (r3 != 0) goto L18
            goto L21
        L18:
            long r5 = r3.longValue()
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 != 0) goto L21
            return r4
        L21:
            java.lang.String r8 = r8.f3287a
            if (r8 != 0) goto L26
            return r0
        L26:
            java.lang.String r1 = r7.getId()
            boolean r1 = r8.equals(r1)
            if (r1 != 0) goto L4e
            java.lang.String r1 = r7.catalogId()
            boolean r1 = r8.equals(r1)
            if (r1 != 0) goto L4e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r7 = r7.getLibraryAttributes()
            if (r7 == 0) goto L45
            java.lang.String r7 = r7.getCloudId()
            goto L46
        L45:
            r7 = 0
        L46:
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L4d
            goto L4e
        L4d:
            return r0
        L4e:
            return r4
    }

    public final java.io.Serializable i(com.apple.android.music.model.BaseContentItem r5, long r6, p150gi.c r8) {
            r4 = this;
            boolean r0 = r8 instanceof Sb.C2242m5
            if (r0 == 0) goto L13
            r0 = r8
            Sb.m5 r0 = (Sb.C2242m5) r0
            int r1 = r0.f20322c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f20322c = r1
            goto L18
        L13:
            Sb.m5 r0 = new Sb.m5
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r4 = r0.f20320a
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f20322c
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L47
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            r5.setPersistentId(r6)
            zh.m r4 = F9.o.x(r5)
            K.b0 r1 = new K.b0
            r1.<init>(r5, r6)
            r0.f20322c = r2
            java.lang.Object r4 = p515z9.j.c(r4, r1, r0)
            if (r4 != r8) goto L47
            return r8
        L47:
            com.apple.android.mediaservices.utils.b r4 = (com.apple.android.mediaservices.utils.b) r4
            r5 = 0
            if (r4 == 0) goto L5d
            boolean r6 = r4.b()
            if (r6 != 0) goto L53
            goto L54
        L53:
            r4 = r5
        L54:
            if (r4 == 0) goto L5d
            java.lang.Object r4 = r4.a()
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            return r4
        L5d:
            return r5
    }

    public final void j() {
            r8 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r8.f()
            if (r3 != 0) goto L7
            goto L12
        L7:
            Uj.d r6 = r8.f20224i
            if (r6 != 0) goto Lc
            goto L12
        Lc:
            java.lang.String r2 = e(r3)
            if (r2 != 0) goto L13
        L12:
            return
        L13:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto L1d
            com.apple.android.music.mediaapi.models.Album r0 = new com.apple.android.music.mediaapi.models.Album
            r0.<init>(r2)
            goto L40
        L1d:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Playlist
            if (r0 == 0) goto L27
            com.apple.android.music.mediaapi.models.Playlist r0 = new com.apple.android.music.mediaapi.models.Playlist
            r0.<init>(r2)
            goto L40
        L27:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r0 == 0) goto L31
            com.apple.android.music.mediaapi.models.MusicVideo r0 = new com.apple.android.music.mediaapi.models.MusicVideo
            r0.<init>(r2)
            goto L40
        L31:
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Movie
            if (r0 == 0) goto L3b
            com.apple.android.music.mediaapi.models.Movie r0 = new com.apple.android.music.mediaapi.models.Movie
            r0.<init>(r2)
            goto L40
        L3b:
            com.apple.android.music.mediaapi.models.Song r0 = new com.apple.android.music.mediaapi.models.Song
            r0.<init>(r2)
        L40:
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r1 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder
            r1.<init>()
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r1.forEntity(r0)
            r1 = 1
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            r5 = 2
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            java.lang.Integer[] r4 = new java.lang.Integer[]{r4, r7}
            java.util.Set r4 = p042bi.n.q0(r4)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withSources(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.Integer[] r1 = new java.lang.Integer[]{r1, r4}
            java.util.Set r1 = p042bi.n.q0(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd$Builder r0 = r0.withMergeStrategy(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd r1 = r0.build()
            Nj.J0 r0 = r8.f20226k
            r7 = 0
            if (r0 == 0) goto L7f
            r0.a(r7)
        L7f:
            Sb.i5$b r0 = new Sb.i5$b
            r5 = 0
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = 3
            Nj.J0 r8 = Nj.C1699g.c(r6, r7, r7, r0, r8)
            r4.f20226k = r8
            return
    }

    public final void k() {
            r3 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r3.f()
            if (r0 != 0) goto L7
            return
        L7:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3.m(r1)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            if (r2 == 0) goto L19
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2.setDownloadProgress(r1)
        L19:
            r3.d(r0)
            return
    }

    public final void l(int r2, boolean r3) {
            r1 = this;
            if (r3 != 0) goto L8
            r3 = 6
            if (r2 != r3) goto L6
            goto L8
        L6:
            r3 = 0
            goto L9
        L8:
            r3 = 1
        L9:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            z0.C0 r0 = r1.f20218c
            r0.setValue(r3)
            z0.A0 r1 = r1.f20216a
            r1.f(r2)
            return
    }

    public final void m(float r1) {
            r0 = this;
            z0.z0 r0 = r0.f20217b
            r0.o(r1)
            return
    }

    public final void n(boolean r5) {
            r4 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f()
            if (r0 != 0) goto L7
            goto Lb
        L7:
            Uj.d r1 = r4.f20224i
            if (r1 != 0) goto Lc
        Lb:
            return
        Lc:
            java.lang.String r0 = e(r0)
            Nj.J0 r2 = r4.l
            r3 = 0
            if (r2 == 0) goto L18
            r2.a(r3)
        L18:
            Sb.i5$c r2 = new Sb.i5$c
            r2.<init>(r5, r0, r4, r3)
            r5 = 3
            Nj.J0 r5 = Nj.C1699g.c(r1, r3, r3, r2, r5)
            r4.l = r5
            return
    }

    public final void o(com.apple.android.music.mediaapi.models.MediaEntity r8) {
            r7 = this;
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r8.getLibraryAttributes()
            r0 = 2
            r1 = 1
            r2 = 0
            if (r8 == 0) goto L11
            int r3 = r8.getActionButtonState()
            if (r3 != r0) goto L11
            r3 = r1
            goto L12
        L11:
            r3 = r2
        L12:
            r4 = 4
            if (r8 == 0) goto L1d
            int r5 = r8.getActionButtonState()
            if (r5 != r4) goto L1d
            r5 = r1
            goto L1e
        L1d:
            r5 = r2
        L1e:
            if (r8 == 0) goto L28
            boolean r6 = r8.isDownloaded()
            if (r6 != r1) goto L28
            r0 = 3
            goto L3a
        L28:
            if (r3 == 0) goto L2b
            goto L3a
        L2b:
            if (r8 == 0) goto L35
            boolean r8 = r8.getInMyLibrary()
            if (r8 != r1) goto L35
            r0 = r1
            goto L3a
        L35:
            if (r5 == 0) goto L39
            r0 = r4
            goto L3a
        L39:
            r0 = r2
        L3a:
            r7.l(r0, r2)
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.h(r2)
            if (r2 == 0) goto L10
            r2 = 0
            r0 = 1
            r1.l(r0, r2)
        L10:
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadedEvent r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            boolean r3 = r2.h(r3)
            if (r3 == 0) goto L28
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r2.f()
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r3 == 0) goto L20
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L20
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r3.setDownloadProgress(r1)
        L20:
            r2.m(r0)
            r3 = 0
            r0 = 3
            r2.l(r0, r3)
        L28:
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonDownloadingEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.h(r2)
            if (r2 == 0) goto L10
            r2 = 0
            r0 = 2
            r1.l(r0, r2)
        L10:
            return
    }

    public final void onEventMainThread(com.apple.android.music.common.event.AddDownloadStateButtonLoadingEvent r2) {
            r1 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r2 = r1.h(r2)
            if (r2 == 0) goto L10
            r2 = 0
            r0 = 4
            r1.l(r0, r2)
        L10:
            return
    }

    public final void onEventMainThread(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r7) {
            r6 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r7, r0)
            Dh.b r7 = r7.a()
            if (r7 != 0) goto Lc
            goto L43
        Lc:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r6.f()
            if (r0 != 0) goto L13
            goto L43
        L13:
            Sb.l5 r1 = r6.f20221f     // Catch: java.lang.Exception -> L3f
            if (r1 != 0) goto L1e
            Sb.l5 r1 = new Sb.l5     // Catch: java.lang.Exception -> L3f
            r1.<init>(r6)     // Catch: java.lang.Exception -> L3f
            r6.f20221f = r1     // Catch: java.lang.Exception -> L3f
        L1e:
            com.apple.android.music.download.controller.a r6 = com.apple.android.music.download.controller.a.f43025a     // Catch: java.lang.Exception -> L3f
            r6.getClass()     // Catch: java.lang.Exception -> L3f
            java.lang.Long r6 = r0.getPersistentId()     // Catch: java.lang.Exception -> L3f
            if (r6 != 0) goto L2a
            goto L34
        L2a:
            long r2 = r6.longValue()     // Catch: java.lang.Exception -> L3f
            r4 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 == 0) goto L36
        L34:
            r6 = 1
            goto L37
        L36:
            r6 = 0
        L37:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)     // Catch: java.lang.Exception -> L3f
            r7.a(r6, r1)     // Catch: java.lang.Exception -> L3f
            return
        L3f:
            r6 = move-exception
            r6.getMessage()
        L43:
            return
    }
}
