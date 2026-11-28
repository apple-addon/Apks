package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 52\u00020\u0001:\u0003678B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\u0006\u0010\u0013\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00020\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001a¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010(\u001a\u00020'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00069"}, d2 = {"Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "", "LSa/Q;", "buildOptions", "()Ljava/util/List;", "Lcom/apple/android/music/playback/model/AudioQuality;", "initialSelection", "()Lcom/apple/android/music/playback/model/AudioQuality;", "", "name", "parseQuality", "(Ljava/lang/String;)Lcom/apple/android/music/playback/model/AudioQuality;", "quality", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$d;", "confirmationsFor", "(Lcom/apple/android/music/playback/model/AudioQuality;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isDownloadingOnCellular", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "applyQuality", "(Lcom/apple/android/music/playback/model/AudioQuality;)V", "onQualitySelected", "onConfirmationAccepted", "()V", "onConfirmationDismissed", "Lja/E0;", "settingsManager", "Lja/E0;", "Lcom/apple/android/music/settings2/model/a;", "audioType", "Lcom/apple/android/music/settings2/model/a;", "", "screenTitleRes", "I", "getScreenTitleRes", "()I", "LQj/j0;", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Companion", "d", "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualityOptionsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.c Companion = null;
    private static final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d HIGH_RES_DOWNLOAD_CONFIRMATION = null;
    private static final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d HIGH_RES_HARDWARE_CONFIRMATION = null;
    private static final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d HIGH_RES_STREAMING_CONFIRMATION = null;
    private static final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d LOSSLESS_DOWNLOAD_CONFIRMATION = null;
    private static final com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d LOSSLESS_STREAMING_CONFIRMATION = null;
    private static final java.util.Map<com.apple.android.music.playback.model.AudioQuality, kotlin.Pair<java.lang.Integer, java.lang.Integer>> optionLabels = null;
    private final Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b> _state;
    private final com.apple.android.music.settings2.model.a audioType;
    private final int screenTitleRes;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$1", f = "AudioQualityOptionsViewModel.kt", l = {106}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel f49670b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0584a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel f49671a;

            public C0584a(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49671a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    r5 = this;
                    java.lang.String r6 = (java.lang.String) r6
                    com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r5 = r5.f49671a
                    Qj.j0 r7 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$get_state$p(r5)
                L8:
                    java.lang.Object r0 = r7.getValue()
                    r1 = r0
                    com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r1
                    com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$parseQuality(r5, r6)
                    r3 = 61
                    r4 = 0
                    com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b.a(r1, r2, r4, r4, r3)
                    boolean r0 = r7.compareAndSet(r0, r1)
                    if (r0 == 0) goto L8
                    kotlin.Unit r5 = kotlin.Unit.f62964a
                    return r5
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<java.lang.String> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.InterfaceC1832g f49672a;

            /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0585a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f49673a;

                /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$1$invokeSuspend$$inlined$map$1$2", f = "AudioQualityOptionsViewModel.kt", l = {50}, m = "emit")
                public static final class C0586a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f49674a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f49675b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.a.b.C0585a f49676c;

                    public C0586a(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.a.b.C0585a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f49676c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f49674a = r2
                            int r2 = r1.f49675b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f49675b = r2
                            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a r2 = r1.f49676c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public C0585a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f49673a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.a.b.C0585a.C0586a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a$a r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.a.b.C0585a.C0586a) r0
                        int r1 = r0.f49675b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f49675b = r1
                        goto L18
                    L13:
                        com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a$a r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f49674a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f49675b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L50
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        O2.e r5 = (O2.e) r5
                        ja.u0 r6 = p202ja.C5143u0.f60961a
                        r6.getClass()
                        O2.e$a<java.lang.String> r6 = p202ja.C5143u0.f60963c
                        java.lang.Object r5 = r5.c(r6)
                        java.lang.String r5 = (java.lang.String) r5
                        if (r5 != 0) goto L45
                        java.lang.String r5 = p202ja.C5143u0.f60964d
                    L45:
                        r0.f49675b = r3
                        Qj.h r4 = r4.f49673a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L50
                        return r1
                    L50:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.InterfaceC1832g r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49672a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super java.lang.String> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b$a
                    r0.<init>(r2)
                    Qj.g r1 = r1.f49672a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.a> r2) {
                r0 = this;
                r0.f49670b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a r1 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0 = r0.f49670b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49669a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L3b
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r5 = r4.f49670b
                ja.E0 r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$getSettingsManager$p(r5)
                K2.i<O2.e> r1 = r1.f60418a
                Qj.g r1 = r1.getData()
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b r3 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$b
                r3.<init>(r1)
                Qj.g r1 = com.apple.android.music.library3.Q0.o(r3)
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$a r3 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a$a
                r3.<init>(r5)
                r4.f49669a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L3b
                return r0
            L3b:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.List<Sa.Q> f49677a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.apple.android.music.playback.model.AudioQuality f49678b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49679c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49680d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final com.apple.android.music.playback.model.AudioQuality f49681e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d> f49682f;

        public b(java.util.List<Sa.Q> r2, com.apple.android.music.playback.model.AudioQuality r3, int r4, boolean r5, com.apple.android.music.playback.model.AudioQuality r6, java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d> r7) {
                r1 = this;
                java.lang.String r0 = "options"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "selected"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "confirmations"
                kotlin.jvm.internal.l.g(r7, r0)
                r1.<init>()
                r1.f49677a = r2
                r1.f49678b = r3
                r1.f49679c = r4
                r1.f49680d = r5
                r1.f49681e = r6
                r1.f49682f = r7
                return
        }

        public static com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b a(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b r7, com.apple.android.music.playback.model.AudioQuality r8, com.apple.android.music.playback.model.AudioQuality r9, java.util.List r10, int r11) {
                java.util.List<Sa.Q> r1 = r7.f49677a
                r0 = r11 & 2
                if (r0 == 0) goto L8
                com.apple.android.music.playback.model.AudioQuality r8 = r7.f49678b
            L8:
                r2 = r8
                int r3 = r7.f49679c
                boolean r4 = r7.f49680d
                r8 = r11 & 16
                if (r8 == 0) goto L13
                com.apple.android.music.playback.model.AudioQuality r9 = r7.f49681e
            L13:
                r5 = r9
                r8 = r11 & 32
                if (r8 == 0) goto L1a
                java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r10 = r7.f49682f
            L1a:
                r6 = r10
                r7.getClass()
                java.lang.String r7 = "options"
                kotlin.jvm.internal.l.g(r1, r7)
                java.lang.String r7 = "selected"
                kotlin.jvm.internal.l.g(r2, r7)
                java.lang.String r7 = "confirmations"
                kotlin.jvm.internal.l.g(r6, r7)
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r5 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r5
                java.util.List<Sa.Q> r1 = r5.f49677a
                java.util.List<Sa.Q> r3 = r4.f49677a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                com.apple.android.music.playback.model.AudioQuality r1 = r4.f49678b
                com.apple.android.music.playback.model.AudioQuality r3 = r5.f49678b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                int r1 = r4.f49679c
                int r3 = r5.f49679c
                if (r1 == r3) goto L25
                return r2
            L25:
                boolean r1 = r4.f49680d
                boolean r3 = r5.f49680d
                if (r1 == r3) goto L2c
                return r2
            L2c:
                com.apple.android.music.playback.model.AudioQuality r1 = r4.f49681e
                com.apple.android.music.playback.model.AudioQuality r3 = r5.f49681e
                if (r1 == r3) goto L33
                return r2
            L33:
                java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r4 = r4.f49682f
                java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r5 = r5.f49682f
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L3e
                return r2
            L3e:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.util.List<Sa.Q> r0 = r3.f49677a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                com.apple.android.music.playback.model.AudioQuality r2 = r3.f49678b
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                int r0 = r3.f49679c
                int r0 = I.W.a(r0, r2, r1)
                boolean r2 = r3.f49680d
                int r0 = F9.j.b(r0, r1, r2)
                com.apple.android.music.playback.model.AudioQuality r2 = r3.f49681e
                if (r2 != 0) goto L23
                r2 = 0
                goto L27
            L23:
                int r2 = r2.hashCode()
            L27:
                int r0 = r0 + r2
                int r0 = r0 * r1
                java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r3 = r3.f49682f
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "AudioQualityOptionsState(options="
                r0.<init>(r1)
                java.util.List<Sa.Q> r1 = r2.f49677a
                r0.append(r1)
                java.lang.String r1 = ", selected="
                r0.append(r1)
                com.apple.android.music.playback.model.AudioQuality r1 = r2.f49678b
                r0.append(r1)
                java.lang.String r1 = ", mouseprintRes="
                r0.append(r1)
                int r1 = r2.f49679c
                r0.append(r1)
                java.lang.String r1 = ", isLosslessInfoShown="
                r0.append(r1)
                boolean r1 = r2.f49680d
                r0.append(r1)
                java.lang.String r1 = ", pendingSelection="
                r0.append(r1)
                com.apple.android.music.playback.model.AudioQuality r1 = r2.f49681e
                r0.append(r1)
                java.lang.String r1 = ", confirmations="
                r0.append(r1)
                java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r2 = r2.f49682f
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f49685c;

        public d(int r1, int r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f49683a = r1
                r0.f49684b = r2
                r0.f49685c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L20
            L3:
                boolean r0 = r3 instanceof com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d
                if (r0 != 0) goto L8
                goto L1e
            L8:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r3 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d) r3
                int r0 = r3.f49683a
                int r1 = r2.f49683a
                if (r1 == r0) goto L11
                goto L1e
            L11:
                int r0 = r2.f49684b
                int r1 = r3.f49684b
                if (r0 == r1) goto L18
                goto L1e
            L18:
                int r2 = r2.f49685c
                int r3 = r3.f49685c
                if (r2 == r3) goto L20
            L1e:
                r2 = 0
                return r2
            L20:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                int r0 = r3.f49683a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f49684b
                int r0 = I.W.a(r2, r0, r1)
                int r3 = r3.f49685c
                int r3 = java.lang.Integer.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Confirmation(titleRes="
                r0.<init>(r1)
                int r1 = r2.f49683a
                r0.append(r1)
                java.lang.String r1 = ", messageRes="
                r0.append(r1)
                int r1 = r2.f49684b
                r0.append(r1)
                java.lang.String r1 = ", positiveRes="
                r0.append(r1)
                int r2 = r2.f49685c
                java.lang.String r1 = ")"
                java.lang.String r2 = G8.m.b(r2, r1, r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49686a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f49687b = null;

        static {
                com.apple.android.music.settings2.model.a[] r0 = com.apple.android.music.settings2.model.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.settings2.model.a r2 = com.apple.android.music.settings2.model.a.CELLULAR     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.settings2.model.a r3 = com.apple.android.music.settings2.model.a.WIFI     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.settings2.model.a r3 = com.apple.android.music.settings2.model.a.DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L22
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r4 = 3
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49686a = r0
                com.apple.android.music.playback.model.AudioQuality[] r0 = com.apple.android.music.playback.model.AudioQuality.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS     // Catch: java.lang.NoSuchFieldError -> L33
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49687b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel", f = "AudioQualityOptionsViewModel.kt", l = {212, 224}, m = "confirmationsFor")
    public static final class f extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f49688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel f49689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f49690c;

        public f(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.f> r2) {
                r0 = this;
                r0.f49689b = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f49688a = r2
                int r2 = r1.f49690c
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f49690c = r2
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r2 = r1.f49689b
                r0 = 0
                java.lang.Object r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$confirmationsFor(r2, r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$isDownloadingOnCellular$2", f = "AudioQualityOptionsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.Boolean>, java.lang.Object> {
        public g() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$g r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$g
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.Boolean> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$g r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r1) {
                r0 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r1)
                boolean r0 = p202ja.J.d()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$onQualitySelected$1", f = "AudioQualityOptionsViewModel.kt", l = {122}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualityOptionsViewModel f49692b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.playback.model.AudioQuality f49693c;

        public h(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r1, com.apple.android.music.playback.model.AudioQuality r2, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.h> r3) {
                r0 = this;
                r0.f49692b = r1
                r0.f49693c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$h r2 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$h
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0 = r1.f49692b
                com.apple.android.music.playback.model.AudioQuality r1 = r1.f49693c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$h r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f49691a
                com.apple.android.music.playback.model.AudioQuality r2 = r5.f49693c
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r3 = r5.f49692b
                r4 = 1
                if (r1 == 0) goto L19
                if (r1 != r4) goto L11
                p020ai.r.b(r6)
                goto L25
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                r5.f49691a = r4
                java.lang.Object r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$confirmationsFor(r3, r2, r5)
                if (r6 != r0) goto L25
                return r0
            L25:
                java.util.List r6 = (java.util.List) r6
                boolean r5 = r6.isEmpty()
                if (r5 == 0) goto L31
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$applyQuality(r3, r2)
                goto L49
            L31:
                Qj.j0 r5 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.access$get_state$p(r3)
            L35:
                java.lang.Object r0 = r5.getValue()
                r1 = r0
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r1
                r3 = 0
                r4 = 15
                com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b.a(r1, r3, r2, r6, r4)
                boolean r0 = r5.compareAndSet(r0, r1)
                if (r0 == 0) goto L35
            L49:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    static {
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$c r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$c
            r0.<init>()
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.Companion = r0
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            r1 = 2132019601(0x7f140991, float:1.9677541E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 2132019600(0x7f140990, float:1.967754E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r3)
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            r2 = 2132019603(0x7f140993, float:1.9677546E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 2132019602(0x7f140992, float:1.9677544E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r4)
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            r3 = 2132019615(0x7f14099f, float:1.967757E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 2132019614(0x7f14099e, float:1.9677568E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r3, r4)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r5)
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            r4 = 2132019610(0x7f14099a, float:1.967756E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r5 = 2132019607(0x7f140997, float:1.9677554E38)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r4, r5)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r6)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2, r3, r4}
            java.util.Map r0 = p042bi.H.s(r0)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.optionLabels = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d
            r1 = 2132019611(0x7f14099b, float:1.9677562E38)
            r2 = 2132019612(0x7f14099c, float:1.9677564E38)
            r3 = 2132019613(0x7f14099d, float:1.9677566E38)
            r0.<init>(r3, r1, r2)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.LOSSLESS_STREAMING_CONFIRMATION = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d
            r1 = 2132019555(0x7f140963, float:1.9677448E38)
            r2 = 2132019556(0x7f140964, float:1.967745E38)
            r3 = 2132019557(0x7f140965, float:1.9677452E38)
            r0.<init>(r3, r1, r2)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.LOSSLESS_DOWNLOAD_CONFIRMATION = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d
            r1 = 2132019604(0x7f140994, float:1.9677548E38)
            r2 = 2132019605(0x7f140995, float:1.967755E38)
            r3 = 2132019606(0x7f140996, float:1.9677552E38)
            r0.<init>(r3, r1, r2)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_STREAMING_CONFIRMATION = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d
            r1 = 2132019608(0x7f140998, float:1.9677556E38)
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            r3 = 2132019609(0x7f140999, float:1.9677558E38)
            r0.<init>(r3, r1, r2)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_HARDWARE_CONFIRMATION = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d
            r1 = 2132019552(0x7f140960, float:1.9677442E38)
            r2 = 2132019553(0x7f140961, float:1.9677444E38)
            r3 = 2132019554(0x7f140962, float:1.9677446E38)
            r0.<init>(r3, r1, r2)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_DOWNLOAD_CONFIRMATION = r0
            return
    }

    public AudioQualityOptionsViewModel(android.app.Application r13, androidx.lifecycle.SavedStateHandle r14) {
            r12 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r14, r0)
            r12.<init>(r13)
            com.apple.android.music.AppleMusicApplication r13 = (com.apple.android.music.AppleMusicApplication) r13
            ja.E0 r13 = r13.e()
            r12.settingsManager = r13
            com.apple.android.music.settings2.model.a$a r13 = com.apple.android.music.settings2.model.a.Companion
            java.lang.String r0 = "audio_type"
            java.lang.Object r14 = r14.a(r0)
            java.lang.String r14 = (java.lang.String) r14
            r13.getClass()
            hi.a r13 = com.apple.android.music.settings2.model.a.a()
            java.util.Iterator r13 = r13.iterator()
        L2a:
            boolean r0 = r13.hasNext()
            r1 = 0
            if (r0 == 0) goto L43
            java.lang.Object r0 = r13.next()
            r2 = r0
            com.apple.android.music.settings2.model.a r2 = (com.apple.android.music.settings2.model.a) r2
            java.lang.String r2 = r2.name()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r14)
            if (r2 == 0) goto L2a
            goto L44
        L43:
            r0 = r1
        L44:
            com.apple.android.music.settings2.model.a r0 = (com.apple.android.music.settings2.model.a) r0
            if (r0 != 0) goto L4a
            com.apple.android.music.settings2.model.a r0 = com.apple.android.music.settings2.model.a.CELLULAR
        L4a:
            r12.audioType = r0
            int[] r13 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49686a
            int r14 = r0.ordinal()
            r14 = r13[r14]
            r2 = 3
            r3 = 2
            r4 = 1
            if (r14 == r4) goto L6b
            if (r14 == r3) goto L67
            if (r14 != r2) goto L61
            r14 = 2132019559(0x7f140967, float:1.9677456E38)
            goto L6e
        L61:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        L67:
            r14 = 2132019619(0x7f1409a3, float:1.9677578E38)
            goto L6e
        L6b:
            r14 = 2132019530(0x7f14094a, float:1.9677397E38)
        L6e:
            r12.screenTitleRes = r14
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r5 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b
            java.util.List r6 = r12.buildOptions()
            com.apple.android.music.playback.model.AudioQuality r7 = r12.initialSelection()
            int r14 = r0.ordinal()
            r13 = r13[r14]
            if (r13 == r4) goto L95
            if (r13 == r3) goto L91
            if (r13 != r2) goto L8b
            r13 = 2132019517(0x7f14093d, float:1.9677371E38)
        L89:
            r8 = r13
            goto L99
        L8b:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        L91:
            r13 = 2132019518(0x7f14093e, float:1.9677373E38)
            goto L89
        L95:
            r13 = 2132019515(0x7f14093b, float:1.9677367E38)
            goto L89
        L99:
            com.apple.android.music.settings2.model.a r13 = com.apple.android.music.settings2.model.a.CELLULAR
            if (r0 != r13) goto La9
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r13 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r13 = r13.isLosslessEnabled()
            if (r13 == 0) goto La8
            goto La9
        La8:
            r4 = 0
        La9:
            r9 = r4
            bi.x r11 = p042bi.x.f36258a
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            Qj.y0 r13 = Qj.z0.a(r5)
            r12._state = r13
            Qj.l0 r13 = com.apple.android.music.library3.Q0.f(r13)
            r12.state = r13
            com.apple.android.music.settings2.model.a r13 = com.apple.android.music.settings2.model.a.DOWNLOAD
            if (r0 != r13) goto Lcc
            u3.a r13 = androidx.lifecycle.c0.a(r12)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a r14 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$a
            r14.<init>(r12, r1)
            Nj.C1699g.c(r13, r1, r1, r14, r2)
        Lcc:
            return
    }

    public static final /* synthetic */ void access$applyQuality(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0, com.apple.android.music.playback.model.AudioQuality r1) {
            r0.applyQuality(r1)
            return
    }

    public static final /* synthetic */ java.lang.Object access$confirmationsFor(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0, com.apple.android.music.playback.model.AudioQuality r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.confirmationsFor(r1, r2)
            return r0
    }

    public static final /* synthetic */ p202ja.E0 access$getSettingsManager$p(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0) {
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_state$p(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0) {
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r0 = r0._state
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$isDownloadingOnCellular(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.isDownloadingOnCellular(r1)
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.playback.model.AudioQuality access$parseQuality(com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r0, java.lang.String r1) {
            com.apple.android.music.playback.model.AudioQuality r0 = r0.parseQuality(r1)
            return r0
    }

    private final void applyQuality(com.apple.android.music.playback.model.AudioQuality r5) {
            r4 = this;
            com.apple.android.music.settings2.model.a r0 = r4.audioType
            int[] r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49686a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L3b
            r1 = 2
            if (r0 == r1) goto L33
            r1 = 3
            if (r0 != r1) goto L2d
            java.lang.String r0 = r5.name()
            ja.u0 r1 = p202ja.C5143u0.f60961a
            java.lang.String r1 = "value"
            kotlin.jvm.internal.l.g(r0, r1)
            ja.u0 r1 = p202ja.C5143u0.f60961a
            r1.getClass()
            ja.E0 r1 = p202ja.C5143u0.j()
            O2.e$a<java.lang.String> r2 = p202ja.C5143u0.f60963c
            r1.h(r2, r0)
            goto L42
        L2d:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L33:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r0.setWifiAudioQuality(r5)
            goto L42
        L3b:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            r0.setCellularAudioQuality(r5)
        L42:
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r4 = r4._state
        L44:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r1
            r2 = 61
            r3 = 0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b.a(r1, r5, r3, r3, r2)
            boolean r0 = r4.compareAndSet(r0, r1)
            if (r0 == 0) goto L44
            return
    }

    private final java.util.List<Sa.Q> buildOptions() {
            r7 = this;
            com.apple.android.music.settings2.model.a r0 = r7.audioType
            int[] r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49686a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L37
            r1 = 2
            if (r0 == r1) goto L28
            r1 = 3
            if (r0 != r1) goto L22
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            com.apple.android.music.playback.model.AudioQuality[] r0 = new com.apple.android.music.playback.model.AudioQuality[]{r0, r1, r2}
            java.util.List r0 = p042bi.o.t(r0)
            goto L5e
        L22:
            ai.n r7 = new ai.n
            r7.<init>()
            throw r7
        L28:
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            com.apple.android.music.playback.model.AudioQuality[] r0 = new com.apple.android.music.playback.model.AudioQuality[]{r0, r1, r2}
            java.util.List r0 = p042bi.o.t(r0)
            goto L5e
        L37:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            boolean r0 = r0.isLosslessEnabled()
            if (r0 == 0) goto L52
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            com.apple.android.music.playback.model.AudioQuality[] r0 = new com.apple.android.music.playback.model.AudioQuality[]{r0, r1, r2, r3}
            java.util.List r0 = p042bi.o.t(r0)
            goto L5e
        L52:
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            com.apple.android.music.playback.model.AudioQuality[] r0 = new com.apple.android.music.playback.model.AudioQuality[]{r0, r1}
            java.util.List r0 = p042bi.o.t(r0)
        L5e:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L69:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto Lbd
            java.lang.Object r2 = r0.next()
            com.apple.android.music.playback.model.AudioQuality r2 = (com.apple.android.music.playback.model.AudioQuality) r2
            java.util.Map<com.apple.android.music.playback.model.AudioQuality, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r3 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.optionLabels
            java.lang.Object r3 = r3.get(r2)
            kotlin.Pair r3 = (kotlin.Pair) r3
            if (r3 == 0) goto Lb6
            java.lang.Object r4 = r3.component1()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            java.lang.Object r3 = r3.component2()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            Sa.Q r5 = new Sa.Q
            android.app.Application r6 = r7.getApplication()
            android.content.Context r6 = r6.getApplicationContext()
            java.lang.String r4 = r6.getString(r4)
            java.lang.String r6 = "getString(...)"
            kotlin.jvm.internal.l.f(r4, r6)
            android.app.Application r6 = r7.getApplication()
            android.content.Context r6 = r6.getApplicationContext()
            java.lang.String r3 = r6.getString(r3)
            r5.<init>(r2, r4, r3)
            goto Lb7
        Lb6:
            r5 = 0
        Lb7:
            if (r5 == 0) goto L69
            r1.add(r5)
            goto L69
        Lbd:
            return r1
    }

    private final java.lang.Object confirmationsFor(com.apple.android.music.playback.model.AudioQuality r7, kotlin.coroutines.Continuation<? super java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d>> r8) {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.f
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.f) r0
            int r1 = r0.f49690c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f49690c = r1
            goto L18
        L13:
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$f
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f49688a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f49690c
            bi.x r3 = p042bi.x.f36258a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L38
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            p020ai.r.b(r8)
            goto L73
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r8)
            goto L9c
        L38:
            p020ai.r.b(r8)
            int[] r8 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49687b
            int r7 = r7.ordinal()
            r7 = r8[r7]
            if (r7 == r5) goto L82
            if (r7 == r4) goto L48
            goto Lab
        L48:
            com.apple.android.music.settings2.model.a r7 = r6.audioType
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.CELLULAR
            if (r7 != r8) goto L5b
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_STREAMING_CONFIRMATION
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r7 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_HARDWARE_CONFIRMATION
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d[] r6 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.d[]{r6, r7}
            java.util.List r6 = p042bi.o.t(r6)
            return r6
        L5b:
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.WIFI
            if (r7 != r8) goto L66
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_HARDWARE_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L66:
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.DOWNLOAD
            if (r7 != r8) goto Lab
            r0.f49690c = r4
            java.lang.Object r8 = r6.isDownloadingOnCellular(r0)
            if (r8 != r1) goto L73
            goto L9b
        L73:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto Lab
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.HIGH_RES_DOWNLOAD_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L82:
            com.apple.android.music.settings2.model.a r7 = r6.audioType
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.CELLULAR
            if (r7 != r8) goto L8f
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.LOSSLESS_STREAMING_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L8f:
            com.apple.android.music.settings2.model.a r8 = com.apple.android.music.settings2.model.a.DOWNLOAD
            if (r7 != r8) goto Lab
            r0.f49690c = r5
            java.lang.Object r8 = r6.isDownloadingOnCellular(r0)
            if (r8 != r1) goto L9c
        L9b:
            return r1
        L9c:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 == 0) goto Lab
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d r6 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.LOSSLESS_DOWNLOAD_CONFIRMATION
            java.util.List r6 = Bd.c.l(r6)
            return r6
        Lab:
            return r3
    }

    private final com.apple.android.music.playback.model.AudioQuality initialSelection() {
            r2 = this;
            com.apple.android.music.settings2.model.a r0 = r2.audioType
            int[] r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.e.f49686a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L33
            r1 = 2
            if (r0 == r1) goto L25
            r1 = 3
            if (r0 != r1) goto L1f
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            java.lang.String r0 = p202ja.C5143u0.f60964d
            com.apple.android.music.playback.model.AudioQuality r2 = r2.parseQuality(r0)
            return r2
        L1f:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        L25:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.playback.model.AudioQuality r2 = r2.getWifiAudioQuality()
            java.lang.String r0 = "getWifiAudioQuality(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
        L33:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r2 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.playback.model.AudioQuality r2 = r2.getCellularAudioQuality()
            java.lang.String r0 = "getCellularAudioQuality(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }

    private final java.lang.Object isDownloadingOnCellular(kotlin.coroutines.Continuation<? super java.lang.Boolean> r4) {
            r3 = this;
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$g r0 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$g
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            java.lang.Object r3 = Nj.C1699g.f(r3, r0, r4)
            return r3
    }

    private final com.apple.android.music.playback.model.AudioQuality parseQuality(java.lang.String r2) {
            r1 = this;
            com.apple.android.music.playback.model.AudioQuality r1 = com.apple.android.music.playback.model.AudioQuality.valueOf(r2)     // Catch: java.lang.Throwable -> L5
            goto La
        L5:
            r1 = move-exception
            ai.q$a r1 = p020ai.r.a(r1)
        La:
            com.apple.android.music.playback.model.AudioQuality r2 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            boolean r0 = r1 instanceof ai.q.a
            if (r0 == 0) goto L11
            r1 = r2
        L11:
            com.apple.android.music.playback.model.AudioQuality r1 = (com.apple.android.music.playback.model.AudioQuality) r1
            return r1
    }

    public final int getScreenTitleRes() {
            r0 = this;
            int r0 = r0.screenTitleRes
            return r0
    }

    public final Qj.x0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b> getState() {
            r0 = this;
            Qj.x0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r0 = r0.state
            return r0
    }

    public final void onConfirmationAccepted() {
            r7 = this;
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r0 = r7._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r0
            java.util.List<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$d> r0 = r0.f49682f
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r1 = 1
            java.util.List r0 = p042bi.v.V(r0, r1)
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r2 = 0
            if (r1 != 0) goto L31
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r1 = r7._state
        L1d:
            java.lang.Object r7 = r1.getValue()
            r3 = r7
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r3 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r3
            r4 = 31
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r3 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b.a(r3, r2, r2, r0, r4)
            boolean r7 = r1.compareAndSet(r7, r3)
            if (r7 == 0) goto L1d
            goto L57
        L31:
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r0 = r7._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r0
            com.apple.android.music.playback.model.AudioQuality r0 = r0.f49681e
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r1 = r7._state
        L3d:
            java.lang.Object r3 = r1.getValue()
            r4 = r3
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r4 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r4
            bi.x r5 = p042bi.x.f36258a
            r6 = 15
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r4 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b.a(r4, r2, r2, r5, r6)
            boolean r3 = r1.compareAndSet(r3, r4)
            if (r3 == 0) goto L3d
            if (r0 == 0) goto L57
            r7.applyQuality(r0)
        L57:
            return
    }

    public final void onConfirmationDismissed() {
            r5 = this;
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r5 = r5._state
        L2:
            java.lang.Object r0 = r5.getValue()
            r1 = r0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r1
            bi.x r2 = p042bi.x.f36258a
            r3 = 15
            r4 = 0
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r1 = com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b.a(r1, r4, r4, r2, r3)
            boolean r0 = r5.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }

    public final void onQualitySelected(com.apple.android.music.playback.model.AudioQuality r4) {
            r3 = this;
            java.lang.String r0 = "quality"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.j0<com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b> r0 = r3._state
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$b r0 = (com.apple.android.music.settings2.model.AudioQualityOptionsViewModel.b) r0
            com.apple.android.music.playback.model.AudioQuality r0 = r0.f49678b
            if (r4 != r0) goto L12
            return
        L12:
            u3.a r0 = androidx.lifecycle.c0.a(r3)
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$h r1 = new com.apple.android.music.settings2.model.AudioQualityOptionsViewModel$h
            r2 = 0
            r1.<init>(r3, r4, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            return
    }
}
