package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001f\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010!R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'0+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/apple/android/music/settings2/model/AudioQualitySettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "LO2/e;", "preferences", "Lkotlin/Function0;", "", "onCellularStreamingClick", "onWifiStreamingClick", "onDownloadsStreamingClick", "Lcom/apple/android/music/settings2/model/b$a;", "getAudioPreference", "(LO2/e;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "", "enabled", "onLosslessToggled", "(Z)V", "onScreenStarted", "()V", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/a;Loi/a;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "", "_refreshSignal", "refreshSignal", "getRefreshSignal", "", "Lcom/apple/android/music/playback/model/AudioQuality;", "audioQualityLabels", "Ljava/util/Map;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualitySettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    private final Qj.j0<O2.e> _preferencesStateFlow;
    private final Qj.j0<java.lang.Integer> _refreshSignal;
    private final java.util.Map<com.apple.android.music.playback.model.AudioQuality, java.lang.Integer> audioQualityLabels;
    private final Qj.x0<O2.e> preferencesStateFlow;
    private final Qj.x0<java.lang.Integer> refreshSignal;
    private final p202ja.E0 settingsManager;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$1", f = "AudioQualitySettingsViewModel.kt", l = {53}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualitySettingsViewModel f49695b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0587a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.AudioQualitySettingsViewModel f49696a;

            public C0587a(com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49696a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    O2.e r1 = (O2.e) r1
                    com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r0 = r0.f49696a
                    Qj.j0 r0 = com.apple.android.music.settings2.model.AudioQualitySettingsViewModel.access$get_preferencesStateFlow$p(r0)
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto L11
                    return r0
                L11:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.AudioQualitySettingsViewModel.a> r2) {
                r0 = this;
                r0.f49695b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a r1 = new com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r0 = r0.f49695b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a r0 = (com.apple.android.music.settings2.model.AudioQualitySettingsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49694a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L32
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r5 = r4.f49695b
                ja.E0 r1 = r5.getSettingsManager()
                K2.i<O2.e> r1 = r1.f60418a
                Qj.g r1 = r1.getData()
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a$a r3 = new com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a$a
                r3.<init>(r5)
                r4.f49694a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.l<java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(java.lang.Boolean r1) {
                r0 = this;
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                java.lang.Object r0 = r0.receiver
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r0 = (com.apple.android.music.settings2.model.AudioQualitySettingsViewModel) r0
                com.apple.android.music.settings2.model.AudioQualitySettingsViewModel.access$onLosslessToggled(r0, r1)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public AudioQualitySettingsViewModel(android.app.Application r7) {
            r6 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>(r7)
            com.apple.android.music.AppleMusicApplication r7 = (com.apple.android.music.AppleMusicApplication) r7
            ja.E0 r7 = r7.e()
            r6.settingsManager = r7
            r7 = 0
            Qj.y0 r0 = Qj.z0.a(r7)
            r6._preferencesStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r6.preferencesStateFlow = r0
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            Qj.y0 r0 = Qj.z0.a(r0)
            r6._refreshSignal = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r6.refreshSignal = r0
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            r1 = 2132019601(0x7f140991, float:1.9677541E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r1)
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_QUALITY
            r1 = 2132019603(0x7f140993, float:1.9677546E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r1)
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            r1 = 2132019615(0x7f14099f, float:1.967757E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r1)
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.HIGH_RES_LOSSLESS
            r1 = 2132019610(0x7f14099a, float:1.967756E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r0, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r2, r3, r4, r5}
            java.util.Map r0 = p042bi.H.s(r0)
            r6.audioQualityLabels = r0
            u3.a r0 = androidx.lifecycle.c0.a(r6)
            com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a r1 = new com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$a
            r1.<init>(r6, r7)
            r6 = 3
            Nj.C1699g.c(r0, r7, r7, r1, r6)
            return
    }

    public static final /* synthetic */ Qj.j0 access$get_preferencesStateFlow$p(com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r0) {
            Qj.j0<O2.e> r0 = r0._preferencesStateFlow
            return r0
    }

    public static final /* synthetic */ void access$onLosslessToggled(com.apple.android.music.settings2.model.AudioQualitySettingsViewModel r0, boolean r1) {
            r0.onLosslessToggled(r1)
            return
    }

    private final com.apple.android.music.settings2.model.b.a getAudioPreference(O2.e r25, p308oi.a<kotlin.Unit> r26, p308oi.a<kotlin.Unit> r27, p308oi.a<kotlin.Unit> r28) {
            r24 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r7 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            boolean r9 = r7.isLosslessEnabled()
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            android.app.Application r0 = r24.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            r1 = 2132019574(0x7f140976, float:1.9677487E38)
            java.lang.String r10 = r0.getString(r1)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r10, r8)
            android.app.Application r0 = r24.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            r1 = 2132019573(0x7f140975, float:1.9677485E38)
            java.lang.String r11 = r0.getString(r1)
            com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$b r13 = new com.apple.android.music.settings2.model.AudioQualitySettingsViewModel$b
            java.lang.String r5 = "onLosslessToggled(Z)V"
            r6 = 0
            r1 = 1
            java.lang.Class<com.apple.android.music.settings2.model.AudioQualitySettingsViewModel> r3 = com.apple.android.music.settings2.model.AudioQualitySettingsViewModel.class
            java.lang.String r4 = "onLosslessToggled"
            r2 = r24
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r8
            com.apple.android.music.settings2.model.b$b$e r8 = new com.apple.android.music.settings2.model.b$b$e
            r14 = 8
            r12 = 0
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r15.add(r8)
            android.app.Application r0 = r2.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            r3 = 2132019530(0x7f14094a, float:1.9677397E38)
            java.lang.String r0 = r0.getString(r3)
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Map<com.apple.android.music.playback.model.AudioQuality, java.lang.Integer> r3 = r2.audioQualityLabels
            com.apple.android.music.playback.model.AudioQuality r4 = r7.getCellularAudioQuality()
            java.lang.Object r3 = r3.get(r4)
            java.lang.Integer r3 = (java.lang.Integer) r3
            r4 = 0
            if (r3 == 0) goto L85
            android.app.Application r5 = r2.getApplication()
            android.content.Context r5 = r5.getApplicationContext()
            int r3 = r3.intValue()
            java.lang.String r3 = r5.getString(r3)
            r18 = r3
            goto L87
        L85:
            r18 = r4
        L87:
            com.apple.android.music.settings2.model.b$b$b r16 = new com.apple.android.music.settings2.model.b$b$b
            r20 = 0
            r21 = 0
            r19 = 0
            r23 = 378(0x17a, float:5.3E-43)
            r22 = r26
            r17 = r0
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r0 = r16
            r15.add(r0)
            if (r9 == 0) goto L14e
            android.app.Application r0 = r2.getApplication()
            android.content.Context r0 = r0.getApplicationContext()
            r3 = 2132019619(0x7f1409a3, float:1.9677578E38)
            java.lang.String r0 = r0.getString(r3)
            kotlin.jvm.internal.l.f(r0, r1)
            java.util.Map<com.apple.android.music.playback.model.AudioQuality, java.lang.Integer> r3 = r2.audioQualityLabels
            com.apple.android.music.playback.model.AudioQuality r5 = r7.getWifiAudioQuality()
            java.lang.Object r3 = r3.get(r5)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto Ld2
            android.app.Application r5 = r2.getApplication()
            android.content.Context r5 = r5.getApplicationContext()
            int r3 = r3.intValue()
            java.lang.String r3 = r5.getString(r3)
            r18 = r3
            goto Ld4
        Ld2:
            r18 = r4
        Ld4:
            com.apple.android.music.settings2.model.b$b$b r16 = new com.apple.android.music.settings2.model.b$b$b
            r20 = 0
            r21 = 0
            r19 = 0
            r23 = 378(0x17a, float:5.3E-43)
            r22 = r27
            r17 = r0
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r0 = r16
            r15.add(r0)
            ja.u0 r0 = p202ja.C5143u0.f60961a     // Catch: java.lang.Throwable -> L102
            r0.getClass()     // Catch: java.lang.Throwable -> L102
            O2.e$a<java.lang.String> r0 = p202ja.C5143u0.f60963c     // Catch: java.lang.Throwable -> L102
            r3 = r25
            java.lang.Object r0 = r3.c(r0)     // Catch: java.lang.Throwable -> L102
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L102
            if (r0 != 0) goto Lfd
            java.lang.String r0 = p202ja.C5143u0.f60964d     // Catch: java.lang.Throwable -> L102
        Lfd:
            com.apple.android.music.playback.model.AudioQuality r0 = com.apple.android.music.playback.model.AudioQuality.valueOf(r0)     // Catch: java.lang.Throwable -> L102
            goto L107
        L102:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L107:
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            boolean r5 = r0 instanceof ai.q.a
            if (r5 == 0) goto L10e
            r0 = r3
        L10e:
            com.apple.android.music.playback.model.AudioQuality r0 = (com.apple.android.music.playback.model.AudioQuality) r0
            android.app.Application r3 = r2.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r5 = 2132019559(0x7f140967, float:1.9677456E38)
            java.lang.String r7 = r3.getString(r5)
            kotlin.jvm.internal.l.f(r7, r1)
            java.util.Map<com.apple.android.music.playback.model.AudioQuality, java.lang.Integer> r1 = r2.audioQualityLabels
            java.lang.Object r0 = r1.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L13e
            android.app.Application r1 = r2.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            int r0 = r0.intValue()
            java.lang.String r0 = r1.getString(r0)
            r8 = r0
            goto L13f
        L13e:
            r8 = r4
        L13f:
            com.apple.android.music.settings2.model.b$b$b r6 = new com.apple.android.music.settings2.model.b$b$b
            r10 = 0
            r11 = 0
            r9 = 0
            r13 = 378(0x17a, float:5.3E-43)
            r12 = r28
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r15.add(r6)
        L14e:
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            r1 = 59
            r0.<init>(r4, r15, r4, r1)
            return r0
    }

    private final void onLosslessToggled(boolean r3) {
            r2 = this;
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            java.lang.String r1 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            boolean r1 = r0.isLosslessEnabled()
            r0.setLosslessEnabled(r3)
            if (r3 != 0) goto L30
            if (r1 == 0) goto L30
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.HIGH_EFFICIENCY
            r0.setCellularAudioQuality(r3)
            com.apple.android.music.playback.model.AudioQuality r3 = com.apple.android.music.playback.model.AudioQuality.LOSSLESS
            r0.setWifiAudioQuality(r3)
            ja.u0 r3 = p202ja.C5143u0.f60961a
            ja.u0 r3 = p202ja.C5143u0.f60961a
            r3.getClass()
            ja.E0 r3 = p202ja.C5143u0.j()
            O2.e$a<java.lang.String> r0 = p202ja.C5143u0.f60963c
            java.lang.String r1 = "LOSSLESS"
            r3.h(r0, r1)
        L30:
            Qj.j0<java.lang.Integer> r2 = r2._refreshSignal
        L32:
            java.lang.Object r3 = r2.getValue()
            r0 = r3
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r3 = r2.compareAndSet(r3, r0)
            if (r3 == 0) goto L32
            return
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<kotlin.Unit> r2, p308oi.a<kotlin.Unit> r3, p308oi.a<kotlin.Unit> r4) {
            r1 = this;
            java.lang.String r0 = "onCellularStreamingClick"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "onWifiStreamingClick"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onDownloadsStreamingClick"
            kotlin.jvm.internal.l.g(r4, r0)
            Qj.j0<O2.e> r0 = r1._preferencesStateFlow
            java.lang.Object r0 = r0.getValue()
            O2.e r0 = (O2.e) r0
            if (r0 != 0) goto L1c
            bi.x r1 = p042bi.x.f36258a
            return r1
        L1c:
            com.apple.android.music.settings2.model.b$a r1 = r1.getAudioPreference(r0, r2, r3, r4)
            java.util.List r1 = Bd.c.l(r1)
            return r1
    }

    public final Qj.x0<O2.e> getPreferencesStateFlow() {
            r0 = this;
            Qj.x0<O2.e> r0 = r0.preferencesStateFlow
            return r0
    }

    public final Qj.x0<java.lang.Integer> getRefreshSignal() {
            r0 = this;
            Qj.x0<java.lang.Integer> r0 = r0.refreshSignal
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final void onScreenStarted() {
            r2 = this;
            Qj.j0<java.lang.Integer> r2 = r2._refreshSignal
        L2:
            java.lang.Object r0 = r2.getValue()
            r1 = r0
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            boolean r0 = r2.compareAndSet(r0, r1)
            if (r0 == 0) goto L2
            return
    }
}
