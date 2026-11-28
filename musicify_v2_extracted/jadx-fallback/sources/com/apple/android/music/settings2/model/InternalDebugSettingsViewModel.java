package com.apple.android.music.settings2.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 k2\u00020\u0001:\u0001lB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u000eJ¥\u0005\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0014\b\u0002\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0014\b\u0002\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u000e\b\u0002\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u000e\b\u0002\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\b\b\u0002\u00108\u001a\u0002072\b\b\u0002\u00109\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\u00182\b\b\u0002\u0010;\u001a\u00020\u00182\b\b\u0002\u0010<\u001a\u00020\u00182\b\b\u0002\u0010=\u001a\u00020\u00182\b\b\u0002\u0010>\u001a\u00020\u00182\b\b\u0002\u0010?\u001a\u00020\b2\b\b\u0002\u0010@\u001a\u00020\b¢\u0006\u0004\bC\u0010DJ\u001d\u0010F\u001a\u00020E2\f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bF\u0010GJ1\u0010H\u001a\u00020E2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u0017H\u0002¢\u0006\u0004\bH\u0010IJ·\u0001\u0010J\u001a\u00020E2\u0006\u00108\u001a\u0002072\u0006\u0010:\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bJ\u0010KJ\u0081\u0002\u0010L\u001a\u00020E2\u0006\u0010>\u001a\u00020\u00182\u0006\u00109\u001a\u00020\u00182\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bL\u0010MJG\u0010N\u001a\u00020E2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\f\u00102\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bN\u0010OJO\u0010P\u001a\u00020E2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\u00152\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u0015H\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010S\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0017\u0010V\u001a\u00020U8\u0006¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001f\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0^8\u0006¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010bR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010]R\u001f\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0^8\u0006¢\u0006\f\n\u0004\be\u0010`\u001a\u0004\bf\u0010bR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010]R\u001f\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010g0^8\u0006¢\u0006\f\n\u0004\bi\u0010`\u001a\u0004\bj\u0010b¨\u0006m"}, d2 = {"Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "LSa/w;", "selection", "", "selected", "", "showSelectionDialog", "(LSa/w;Ljava/lang/String;)V", "dismissSelectionDialog", "()V", "LSa/H;", "textInput", "initialValue", "showTextInputDialog", "(LSa/H;Ljava/lang/String;)V", "dismissTextInputDialog", "Lkotlin/Function0;", "onChromecastAppIdClicked", "Lkotlin/Function1;", "", "onChromecastAllTypesToggled", "onAudioFlavorListClicked", "onRandomAudioFlavorToggled", "onBitStreamSwitchingToggled", "onHlsAlwaysToggled", "onDefaultBandwidthMeterToggled", "onExperimentalAdaptiveTrackToggled", "onKillMusicServiceClicked", "onInternalFeaturesClicked", "onDumpDbClicked", "onPafFileToggled", "onCaptureLogsClicked", "onForceDataSaverToggled", "onCrashAppleMusicClicked", "onLibraryLoggerToggled", "onLibraryAuditToggled", "onDeveloperTokenClicked", "onPrestoAppIdClicked", "onIdmsEnvClicked", "onAmsHeartbeatClicked", "onCpuLoggingWhenBackgroundedToggled", "onMockNearbyLocationClicked", "onWhatsNewClicked", "onInappBannerClicked", "onSonosUiClicked", "onConsumptionUiClicked", "onJingleIpClicked", "onLeakCanaryToggled", "onGuidClicked", "onApnsEnvironmentClicked", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;", "flavorSelection", "isDumpDbInProgress", "bitStreamSwitchingEnabled", "hlsAlwaysEnabled", "useDefaultBandwidthMeter", "experimentalAdaptiveTrackEnabled", "pafFileEnabled", "guid", "applicationUid", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;Loi/a;Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZZZLjava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/apple/android/music/settings2/model/b$a;", "getApnsCategory", "(Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getChromecastCategory", "(Loi/a;Loi/l;)Lcom/apple/android/music/settings2/model/b$a;", "getPlaybackCategory", "(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;ZZZZLoi/l;Loi/a;Loi/l;Loi/l;Loi/l;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getForceValuesCategory", "(ZZLoi/a;Loi/a;Loi/l;Loi/a;Loi/l;Loi/a;Loi/l;Loi/l;Loi/a;Loi/a;Loi/a;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getShortcutsCategory", "(Loi/a;Loi/a;Loi/a;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "getMiscellaneousCategory", "(Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/l;Loi/a;)Lcom/apple/android/music/settings2/model/b$a;", "Lcom/apple/android/music/AppleMusicApplication;", "appleMusicApplication", "Lcom/apple/android/music/AppleMusicApplication;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "LSa/x;", "_selectionDialog", "selectionDialog", "getSelectionDialog", "LSa/I;", "_textInputDialog", "textInputDialog", "getTextInputDialog", "Companion", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class InternalDebugSettingsViewModel extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.b Companion = null;
    private static final java.lang.String TAG = "InternalDebugSettingsViewModel";
    private final Qj.j0<O2.e> _preferencesStateFlow;
    private final Qj.j0<Sa.C2149x> _selectionDialog;
    private final Qj.j0<Sa.I> _textInputDialog;
    private final com.apple.android.music.AppleMusicApplication appleMusicApplication;
    private final Qj.x0<O2.e> preferencesStateFlow;
    private final Qj.x0<Sa.C2149x> selectionDialog;
    private final p202ja.E0 settingsManager;
    private final Qj.x0<Sa.I> textInputDialog;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$1", f = "InternalDebugSettingsViewModel.kt", l = {71}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.settings2.model.InternalDebugSettingsViewModel f49783b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0590a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.settings2.model.InternalDebugSettingsViewModel f49784a;

            public C0590a(com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f49784a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    O2.e r1 = (O2.e) r1
                    com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r0 = r0.f49784a
                    Qj.j0 r0 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.access$get_preferencesStateFlow$p(r0)
                    java.lang.Object r0 = r0.emit(r1, r2)
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    if (r0 != r1) goto L11
                    return r0
                L11:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.a> r2) {
                r0 = this;
                r0.f49783b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a
                com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r0 = r0.f49783b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a r0 = (com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f49782a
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
                com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r5 = r4.f49783b
                ja.E0 r1 = r5.getSettingsManager()
                K2.i<O2.e> r1 = r1.f60418a
                Qj.g r1 = r1.getData()
                com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a$a r3 = new com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a$a
                r3.<init>(r5)
                r4.f49782a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    static {
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$b r0 = new com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$b
            r0.<init>()
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.Companion = r0
            return
    }

    public InternalDebugSettingsViewModel(android.app.Application r3) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            r2.appleMusicApplication = r3
            ja.E0 r3 = r3.e()
            r2.settingsManager = r3
            r3 = 0
            Qj.y0 r0 = Qj.z0.a(r3)
            r2._preferencesStateFlow = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.preferencesStateFlow = r0
            Qj.y0 r0 = Qj.z0.a(r3)
            r2._selectionDialog = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.selectionDialog = r0
            Qj.y0 r0 = Qj.z0.a(r3)
            r2._textInputDialog = r0
            Qj.l0 r0 = com.apple.android.music.library3.Q0.f(r0)
            r2.textInputDialog = r0
            u3.a r0 = androidx.lifecycle.c0.a(r2)
            com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a r1 = new com.apple.android.music.settings2.model.InternalDebugSettingsViewModel$a
            r1.<init>(r2, r3)
            r2 = 3
            Nj.C1699g.c(r0, r3, r3, r1, r2)
            return
    }

    public static /* synthetic */ kotlin.Unit A() {
            kotlin.Unit r0 = getPreferenceItems$lambda$14()
            return r0
    }

    public static /* synthetic */ kotlin.Unit B(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$5(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit C(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$6(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit D() {
            kotlin.Unit r0 = getPreferenceItems$lambda$25()
            return r0
    }

    public static /* synthetic */ kotlin.Unit E() {
            kotlin.Unit r0 = getPreferenceItems$lambda$17()
            return r0
    }

    public static /* synthetic */ kotlin.Unit a() {
            kotlin.Unit r0 = getPreferenceItems$lambda$27()
            return r0
    }

    public static final /* synthetic */ Qj.j0 access$get_preferencesStateFlow$p(com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r0) {
            Qj.j0<O2.e> r0 = r0._preferencesStateFlow
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$11(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c() {
            kotlin.Unit r0 = getPreferenceItems$lambda$26()
            return r0
    }

    public static /* synthetic */ kotlin.Unit d() {
            kotlin.Unit r0 = getPreferenceItems$lambda$23()
            return r0
    }

    public static /* synthetic */ kotlin.Unit e(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$4(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit f() {
            kotlin.Unit r0 = getPreferenceItems$lambda$12()
            return r0
    }

    public static /* synthetic */ kotlin.Unit g() {
            kotlin.Unit r0 = getPreferenceItems$lambda$0()
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getApnsCategory(p308oi.a<kotlin.Unit> r13) {
            r12 = this;
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            r1 = 2132018139(0x7f1403db, float:1.9674576E38)
            java.lang.String r2 = "getString(...)"
            java.lang.String r1 = J3.C.f(r12, r1, r2)
            r3 = 2132018098(0x7f1403b2, float:1.9674493E38)
            java.lang.String r5 = J3.C.f(r12, r3, r2)
            android.app.Application r3 = r12.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r4 = 2132018102(0x7f1403b6, float:1.9674501E38)
            java.lang.String r6 = r3.getString(r4)
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r8 = 0
            r9 = 0
            r7 = 0
            r11 = 378(0x17a, float:5.3E-43)
            r10 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r13 = 2132018116(0x7f1403c4, float:1.967453E38)
            java.lang.String r7 = J3.C.f(r12, r13, r2)
            android.app.Application r12 = r12.getApplication()
            android.content.Context r12 = r12.getApplicationContext()
            r13 = 2132018117(0x7f1403c5, float:1.9674532E38)
            java.lang.String r8 = r12.getString(r13)
            Sa.N r6 = new Sa.N
            O2.e$a<java.lang.Boolean> r12 = p202ja.B.f60382h
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r6.<init>(r12, r13)
            com.apple.android.music.settings2.model.b$b$i r5 = new com.apple.android.music.settings2.model.b$b$i
            r10 = 24
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r12 = 2
            com.apple.android.music.settings2.model.b$b[] r12 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r12]
            r13 = 0
            r12[r13] = r4
            r13 = 1
            r12[r13] = r5
            java.util.List r12 = p042bi.o.t(r12)
            r13 = 58
            r2 = 0
            r0.<init>(r1, r12, r2, r13)
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getChromecastCategory(p308oi.a<kotlin.Unit> r13, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r14) {
            r12 = this;
            com.apple.android.music.settings2.model.b$a r0 = new com.apple.android.music.settings2.model.b$a
            r1 = 2132018140(0x7f1403dc, float:1.9674578E38)
            java.lang.String r2 = "getString(...)"
            java.lang.String r1 = J3.C.f(r12, r1, r2)
            r3 = 2132018107(0x7f1403bb, float:1.9674511E38)
            java.lang.String r5 = J3.C.f(r12, r3, r2)
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 382(0x17e, float:5.35E-43)
            r10 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r13 = 2132018120(0x7f1403c8, float:1.9674538E38)
            java.lang.String r7 = J3.C.f(r12, r13, r2)
            android.app.Application r13 = r12.getApplication()
            android.content.Context r13 = r13.getApplicationContext()
            r3 = 2132018121(0x7f1403c9, float:1.967454E38)
            java.lang.String r8 = r13.getString(r3)
            Sa.N r6 = new Sa.N
            O2.e$a<java.lang.Boolean> r13 = p202ja.B.f60377c
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r6.<init>(r13, r3)
            com.apple.android.music.settings2.model.b$b$i r5 = new com.apple.android.music.settings2.model.b$b$i
            r10 = 24
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r13 = 2132018118(0x7f1403c6, float:1.9674534E38)
            java.lang.String r8 = J3.C.f(r12, r13, r2)
            android.app.Application r12 = r12.getApplication()
            android.content.Context r12 = r12.getApplicationContext()
            r13 = 2132018119(0x7f1403c7, float:1.9674536E38)
            java.lang.String r9 = r12.getString(r13)
            Sa.N r7 = new Sa.N
            O2.e$a<java.lang.Boolean> r12 = p202ja.B.f60376b
            r7.<init>(r12, r3)
            com.apple.android.music.settings2.model.b$b$i r6 = new com.apple.android.music.settings2.model.b$b$i
            r11 = 8
            r10 = r14
            r6.<init>(r7, r8, r9, r10, r11)
            r12 = 3
            com.apple.android.music.settings2.model.b$b[] r12 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r12]
            r13 = 0
            r12[r13] = r4
            r13 = 1
            r12[r13] = r5
            r13 = 2
            r12[r13] = r6
            java.util.List r12 = p042bi.o.t(r12)
            r13 = 58
            r14 = 0
            r0.<init>(r1, r12, r14, r13)
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getForceValuesCategory(boolean r27, boolean r28, p308oi.a<kotlin.Unit> r29, p308oi.a<kotlin.Unit> r30, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r31, p308oi.a<kotlin.Unit> r32, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r33, p308oi.a<kotlin.Unit> r34, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r35, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r36, p308oi.a<kotlin.Unit> r37, p308oi.a<kotlin.Unit> r38, p308oi.a<kotlin.Unit> r39, p308oi.a<kotlin.Unit> r40, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r41, p308oi.a<kotlin.Unit> r42) {
            r26 = this;
            r0 = r26
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            r2 = 2132018142(0x7f1403de, float:1.9674582E38)
            java.lang.String r3 = "getString(...)"
            java.lang.String r2 = J3.C.f(r0, r2, r3)
            r4 = 2132018163(0x7f1403f3, float:1.9674625E38)
            java.lang.String r6 = J3.C.f(r0, r4, r3)
            com.apple.android.music.settings2.model.b$b$b r5 = new com.apple.android.music.settings2.model.b$b$b
            r9 = 0
            r10 = 0
            r7 = 0
            r8 = 0
            r12 = 382(0x17e, float:5.35E-43)
            r11 = r29
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            com.apple.android.music.settings2.model.b$b$b r6 = new com.apple.android.music.settings2.model.b$b$b
            r4 = 2132018080(0x7f1403a0, float:1.9674457E38)
            java.lang.String r7 = J3.C.f(r0, r4, r3)
            if (r28 == 0) goto L3c
            android.app.Application r8 = r0.getApplication()
            android.content.Context r8 = r8.getApplicationContext()
            r9 = 2132018079(0x7f14039f, float:1.9674455E38)
            java.lang.String r8 = r8.getString(r9)
            goto L3d
        L3c:
            r8 = 0
        L3d:
            r10 = 0
            r11 = 0
            r9 = 0
            r13 = 506(0x1fa, float:7.09E-43)
            r12 = r30
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r7 = 2132018173(0x7f1403fd, float:1.9674645E38)
            java.lang.String r10 = J3.C.f(r0, r7, r3)
            com.apple.android.music.settings2.model.b$b$e r8 = new com.apple.android.music.settings2.model.b$b$e
            r12 = 0
            r14 = 12
            r9 = r27
            r13 = r31
            r8.<init>(r9, r10, r11, r12, r13, r14)
            com.apple.android.music.settings2.model.b$b$b r9 = new com.apple.android.music.settings2.model.b$b$b
            r7 = 2132018103(0x7f1403b7, float:1.9674503E38)
            java.lang.String r10 = J3.C.f(r0, r7, r3)
            android.app.Application r7 = r0.getApplication()
            android.content.Context r7 = r7.getApplicationContext()
            r11 = 2132018106(0x7f1403ba, float:1.967451E38)
            java.lang.String r11 = r7.getString(r11)
            r13 = 0
            r14 = 0
            r16 = 506(0x1fa, float:7.09E-43)
            r15 = r32
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r7 = 2132018162(0x7f1403f2, float:1.9674623E38)
            java.lang.String r7 = J3.C.f(r0, r7, r3)
            Sa.N r10 = new Sa.N
            ja.c r11 = p202ja.C5107c.f60731a
            r11.getClass()
            O2.e$a<java.lang.Boolean> r11 = p202ja.C5107c.f60718N
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r10.<init>(r11, r12)
            com.apple.android.music.settings2.model.b$b$i r11 = new com.apple.android.music.settings2.model.b$b$i
            r13 = 0
            r14 = 0
            r15 = 28
            r29 = r7
            r28 = r10
            r27 = r11
            r30 = r13
            r31 = r14
            r32 = r15
            r27.<init>(r28, r29, r30, r31, r32)
            r7 = r27
            r10 = 2132018177(0x7f140401, float:1.9674653E38)
            java.lang.String r10 = J3.C.f(r0, r10, r3)
            Sa.N r11 = new Sa.N
            O2.e$a<java.lang.Boolean> r13 = p202ja.B.f60384j
            r11.<init>(r13, r12)
            com.apple.android.music.settings2.model.b$b$i r13 = new com.apple.android.music.settings2.model.b$b$i
            r14 = 0
            r15 = 0
            r16 = 28
            r29 = r10
            r28 = r11
            r27 = r13
            r30 = r14
            r31 = r15
            r32 = r16
            r27.<init>(r28, r29, r30, r31, r32)
            r10 = r27
            r11 = 2132018161(0x7f1403f1, float:1.967462E38)
            java.lang.String r11 = J3.C.f(r0, r11, r3)
            Sa.N r13 = new Sa.N
            O2.e$a<java.lang.Boolean> r14 = p202ja.B.f60387n
            r13.<init>(r14, r12)
            com.apple.android.music.settings2.model.b$b$i r14 = new com.apple.android.music.settings2.model.b$b$i
            r15 = 12
            r16 = 0
            r31 = r33
            r29 = r11
            r28 = r13
            r27 = r14
            r32 = r15
            r30 = r16
            r27.<init>(r28, r29, r30, r31, r32)
            r11 = r27
            com.apple.android.music.settings2.model.b$b$b r13 = new com.apple.android.music.settings2.model.b$b$b
            r14 = 2132018149(0x7f1403e5, float:1.9674596E38)
            java.lang.String r14 = J3.C.f(r0, r14, r3)
            android.app.Application r15 = r0.getApplication()
            android.content.Context r15 = r15.getApplicationContext()
            r4 = 2132018150(0x7f1403e6, float:1.9674599E38)
            java.lang.String r15 = r15.getString(r4)
            r17 = 0
            r18 = 0
            r16 = 0
            r20 = 506(0x1fa, float:7.09E-43)
            r19 = r34
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            r4 = 2132018168(0x7f1403f8, float:1.9674635E38)
            java.lang.String r16 = J3.C.f(r0, r4, r3)
            Sa.N r15 = new Sa.N
            ja.Y r4 = p202ja.Y.f60604a
            r4.getClass()
            O2.e$a<java.lang.Boolean> r4 = p202ja.Y.f60608e
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            r15.<init>(r4, r14)
            com.apple.android.music.settings2.model.b$b$i r14 = new com.apple.android.music.settings2.model.b$b$i
            r19 = 12
            r17 = 0
            r18 = r35
            r14.<init>(r15, r16, r17, r18, r19)
            r4 = 2132018170(0x7f1403fa, float:1.967464E38)
            java.lang.String r4 = J3.C.f(r0, r4, r3)
            Sa.N r15 = new Sa.N
            r32 = r4
            O2.e$a<java.lang.Boolean> r4 = p202ja.B.f60389p
            r15.<init>(r4, r12)
            com.apple.android.music.settings2.model.b$b$i r4 = new com.apple.android.music.settings2.model.b$b$i
            r16 = 12
            r17 = 0
            r34 = r36
            r30 = r4
            r31 = r15
            r35 = r16
            r33 = r17
            r30.<init>(r31, r32, r33, r34, r35)
            com.apple.android.music.settings2.model.b$b$b r15 = new com.apple.android.music.settings2.model.b$b$b
            r4 = 2132018151(0x7f1403e7, float:1.96746E38)
            java.lang.String r16 = J3.C.f(r0, r4, r3)
            r19 = 0
            r20 = 0
            r18 = 0
            r22 = 510(0x1fe, float:7.15E-43)
            r21 = r37
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r4 = 2132018178(0x7f140402, float:1.9674655E38)
            java.lang.String r4 = J3.C.f(r0, r4, r3)
            r33 = r4
            Sa.N r4 = new Sa.N
            ja.M0 r16 = p202ja.M0.f60526a
            r16.getClass()
            r16 = r5
            O2.e$a<java.lang.Boolean> r5 = p202ja.M0.f60527b
            r4.<init>(r5, r12)
            com.apple.android.music.settings2.model.b$b$i r5 = new com.apple.android.music.settings2.model.b$b$i
            r17 = 0
            r18 = 0
            r19 = 28
            r32 = r4
            r31 = r5
            r34 = r17
            r35 = r18
            r36 = r19
            r31.<init>(r32, r33, r34, r35, r36)
            r4 = r31
            r5 = 2132018097(0x7f1403b1, float:1.9674491E38)
            java.lang.String r5 = J3.C.f(r0, r5, r3)
            r27 = r4
            Sa.N r4 = new Sa.N
            r33 = r5
            O2.e$a<java.lang.Boolean> r5 = p202ja.B.f60396x
            r4.<init>(r5, r12)
            com.apple.android.music.settings2.model.b$b$i r5 = new com.apple.android.music.settings2.model.b$b$i
            r17 = 0
            r18 = 0
            r19 = 28
            r32 = r4
            r31 = r5
            r34 = r17
            r35 = r18
            r36 = r19
            r31.<init>(r32, r33, r34, r35, r36)
            r4 = r31
            r5 = 2132018130(0x7f1403d2, float:1.9674558E38)
            java.lang.String r18 = J3.C.f(r0, r5, r3)
            com.apple.android.music.settings2.model.b$b$b r17 = new com.apple.android.music.settings2.model.b$b$b
            r21 = 0
            r22 = 0
            r19 = 0
            r20 = 0
            r24 = 382(0x17e, float:5.35E-43)
            r23 = r38
            r17.<init>(r18, r19, r20, r21, r22, r23, r24)
            r5 = 2132018125(0x7f1403cd, float:1.9674548E38)
            java.lang.String r5 = J3.C.f(r0, r5, r3)
            com.apple.android.music.settings2.model.b$b$b r18 = new com.apple.android.music.settings2.model.b$b$b
            r20 = 0
            r22 = 0
            r23 = 382(0x17e, float:5.35E-43)
            r37 = r39
            r32 = r5
            r31 = r18
            r35 = r19
            r36 = r20
            r33 = r21
            r34 = r22
            r38 = r23
            r31.<init>(r32, r33, r34, r35, r36, r37, r38)
            r5 = r31
            com.apple.android.music.settings2.model.b$b$b r18 = new com.apple.android.music.settings2.model.b$b$b
            r28 = r4
            r4 = 2132018129(0x7f1403d1, float:1.9674556E38)
            java.lang.String r4 = J3.C.f(r0, r4, r3)
            r23 = 510(0x1fe, float:7.15E-43)
            r37 = r40
            r32 = r4
            r31 = r18
            r38 = r23
            r31.<init>(r32, r33, r34, r35, r36, r37, r38)
            r4 = 2132018148(0x7f1403e4, float:1.9674594E38)
            java.lang.String r4 = J3.C.f(r0, r4, r3)
            r34 = r4
            Sa.N r4 = new Sa.N
            r38 = r5
            O2.e$a<java.lang.Boolean> r5 = p202ja.B.f60379e
            r4.<init>(r5, r12)
            com.apple.android.music.settings2.model.b$b$i r5 = new com.apple.android.music.settings2.model.b$b$i
            r18 = 12
            r19 = 0
            r36 = r41
            r33 = r4
            r32 = r5
            r37 = r18
            r35 = r19
            r32.<init>(r33, r34, r35, r36, r37)
            r4 = r32
            r5 = 2132018155(0x7f1403eb, float:1.9674609E38)
            java.lang.String r5 = J3.C.f(r0, r5, r3)
            Sa.N r0 = new Sa.N
            r39 = r4
            O2.e$a<java.lang.Boolean> r4 = p202ja.B.f60391r
            r0.<init>(r4, r12)
            com.apple.android.music.settings2.model.b$b$i r4 = new com.apple.android.music.settings2.model.b$b$i
            r12 = 0
            r18 = 0
            r19 = 28
            r33 = r0
            r32 = r4
            r34 = r5
            r35 = r12
            r36 = r18
            r37 = r19
            r32.<init>(r33, r34, r35, r36, r37)
            r0 = r32
            com.apple.android.music.settings2.model.b$b$b r18 = new com.apple.android.music.settings2.model.b$b$b
            android.app.Application r4 = r26.getApplication()
            android.content.Context r4 = r4.getApplicationContext()
            r5 = 2132018171(0x7f1403fb, float:1.9674641E38)
            java.lang.String r4 = r4.getString(r5)
            kotlin.jvm.internal.l.f(r4, r3)
            android.app.Application r3 = r26.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r5 = 2132018172(0x7f1403fc, float:1.9674643E38)
            java.lang.String r20 = r3.getString(r5)
            r22 = 0
            r23 = 0
            r21 = 0
            r25 = 506(0x1fa, float:7.09E-43)
            r24 = r42
            r19 = r4
            r18.<init>(r19, r20, r21, r22, r23, r24, r25)
            r3 = 19
            com.apple.android.music.settings2.model.b$b[] r3 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r3]
            r4 = 0
            r3[r4] = r16
            r4 = 1
            r3[r4] = r6
            r4 = 2
            r3[r4] = r8
            r4 = 3
            r3[r4] = r9
            r4 = 4
            r3[r4] = r7
            r4 = 5
            r3[r4] = r10
            r4 = 6
            r3[r4] = r11
            r4 = 7
            r3[r4] = r13
            r4 = 8
            r3[r4] = r14
            r4 = 9
            r3[r4] = r30
            r4 = 10
            r3[r4] = r15
            r4 = 11
            r3[r4] = r27
            r4 = 12
            r3[r4] = r28
            r4 = 13
            r3[r4] = r17
            r4 = 14
            r3[r4] = r38
            r4 = 15
            r3[r4] = r31
            r4 = 16
            r3[r4] = r39
            r4 = 17
            r3[r4] = r0
            r0 = 18
            r3[r0] = r18
            java.util.List r0 = p042bi.o.t(r3)
            r3 = 58
            r4 = 0
            r1.<init>(r2, r0, r4, r3)
            return r1
    }

    private final com.apple.android.music.settings2.model.b.a getMiscellaneousCategory(java.lang.String r24, java.lang.String r25, p308oi.a<kotlin.Unit> r26, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r27, p308oi.a<kotlin.Unit> r28) {
            r23 = this;
            r0 = r23
            int r1 = r25.length()
            r2 = 2132018132(0x7f1403d4, float:1.9674562E38)
            if (r1 != 0) goto L19
            android.app.Application r1 = r0.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r1 = r1.getString(r2)
        L17:
            r3 = r1
            goto L2e
        L19:
            android.app.Application r1 = r0.getApplication()
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r1 = r1.getString(r2)
            java.lang.String r2 = ": "
            r3 = r25
            java.lang.String r1 = J3.C1334e.a(r1, r2, r3)
            goto L17
        L2e:
            kotlin.jvm.internal.l.d(r3)
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            r2 = 2132018143(0x7f1403df, float:1.9674584E38)
            java.lang.String r10 = "getString(...)"
            java.lang.String r11 = J3.C.f(r0, r2, r10)
            r2 = 2132018166(0x7f1403f6, float:1.967463E38)
            java.lang.String r13 = J3.C.f(r0, r2, r10)
            com.apple.android.music.settings2.model.b$b$b r12 = new com.apple.android.music.settings2.model.b$b$b
            r16 = 0
            r17 = 0
            r14 = 0
            r15 = 0
            r19 = 382(0x17e, float:5.35E-43)
            r18 = r26
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            com.apple.android.music.settings2.model.b$b$b r2 = new com.apple.android.music.settings2.model.b$b$b
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r9 = 1014(0x3f6, float:1.421E-42)
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r3 = 2132020010(0x7f140b2a, float:1.9678371E38)
            java.lang.String r6 = J3.C.f(r0, r3, r10)
            Sa.N r5 = new Sa.N
            O2.e$a<java.lang.Boolean> r3 = p202ja.B.f60398z
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r5.<init>(r3, r13)
            com.apple.android.music.settings2.model.b$b$i r4 = new com.apple.android.music.settings2.model.b$b$i
            r9 = 12
            r7 = 0
            r8 = r27
            r4.<init>(r5, r6, r7, r8, r9)
            r3 = 2132020009(0x7f140b29, float:1.967837E38)
            java.lang.String r16 = J3.C.f(r0, r3, r10)
            android.app.Application r3 = r0.getApplication()
            android.content.Context r3 = r3.getApplicationContext()
            r5 = 2132018147(0x7f1403e3, float:1.9674592E38)
            java.lang.String r17 = r3.getString(r5)
            Sa.N r15 = new Sa.N
            O2.e$a<java.lang.Boolean> r3 = p202ja.B.f60373A
            r15.<init>(r3, r13)
            com.apple.android.music.settings2.model.b$b$i r14 = new com.apple.android.music.settings2.model.b$b$i
            r19 = 24
            r18 = 0
            r14.<init>(r15, r16, r17, r18, r19)
            com.apple.android.music.settings2.model.b$b$b r15 = new com.apple.android.music.settings2.model.b$b$b
            r3 = 2132018152(0x7f1403e8, float:1.9674603E38)
            java.lang.String r16 = J3.C.f(r0, r3, r10)
            r19 = 0
            r20 = 0
            r18 = 0
            r22 = 506(0x1fa, float:7.09E-43)
            r17 = r24
            r21 = r28
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r0 = 5
            com.apple.android.music.settings2.model.b$b[] r0 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r0]
            r3 = 0
            r0[r3] = r12
            r3 = 1
            r0[r3] = r2
            r2 = 2
            r0[r2] = r4
            r2 = 3
            r0[r2] = r14
            r2 = 4
            r0[r2] = r15
            java.util.List r0 = p042bi.o.t(r0)
            r2 = 58
            r3 = 0
            r1.<init>(r11, r0, r3, r2)
            return r1
    }

    private final com.apple.android.music.settings2.model.b.a getPlaybackCategory(com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection r26, boolean r27, boolean r28, boolean r29, boolean r30, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r31, p308oi.a<kotlin.Unit> r32, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r33, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r34, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r35, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r36, p308oi.a<kotlin.Unit> r37) {
            r25 = this;
            r0 = r25
            r1 = 0
            int r2 = r26.ordinal()
            r3 = 1
            if (r2 <= 0) goto Lc
            r5 = r3
            goto Ld
        Lc:
            r5 = r1
        Ld:
            if (r5 == 0) goto L4c
            android.app.Application r2 = r0.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            android.content.res.Resources r2 = r2.getResources()
            r4 = 2130903042(0x7f030002, float:1.741289E38)
            java.lang.String[] r2 = r2.getStringArray(r4)
            java.lang.String r4 = "getStringArray(...)"
            kotlin.jvm.internal.l.f(r2, r4)
            android.app.Application r4 = r0.getApplication()
            android.content.Context r4 = r4.getApplicationContext()
            int r6 = r26.ordinal()
            int r6 = r6 - r3
            if (r6 < 0) goto L3c
            int r7 = r2.length
            if (r6 >= r7) goto L3c
            r2 = r2[r6]
            goto L40
        L3c:
            java.lang.String r2 = r26.name()
        L40:
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r6 = 2132018134(0x7f1403d6, float:1.9674566E38)
            java.lang.String r2 = r4.getString(r6, r2)
            goto L5b
        L4c:
            android.app.Application r2 = r0.getApplication()
            android.content.Context r2 = r2.getApplicationContext()
            r4 = 2132018135(0x7f1403d7, float:1.9674568E38)
            java.lang.String r2 = r2.getString(r4)
        L5b:
            kotlin.jvm.internal.l.d(r2)
            com.apple.android.music.settings2.model.b$a r12 = new com.apple.android.music.settings2.model.b$a
            r4 = 2132018144(0x7f1403e0, float:1.9674586E38)
            java.lang.String r13 = "getString(...)"
            java.lang.String r14 = J3.C.f(r0, r4, r13)
            r4 = 2132018175(0x7f1403ff, float:1.967465E38)
            java.lang.String r6 = J3.C.f(r0, r4, r13)
            com.apple.android.music.settings2.model.b$b$e r4 = new com.apple.android.music.settings2.model.b$b$e
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r31
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r15 = r4
            r4 = 2132018133(0x7f1403d5, float:1.9674564E38)
            java.lang.String r4 = J3.C.f(r0, r4, r13)
            r7 = r5
            r5 = r4
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r8 = 0
            r9 = 0
            r11 = 370(0x172, float:5.18E-43)
            r10 = r32
            r6 = r2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r2 = 2132018138(0x7f1403da, float:1.9674574E38)
            java.lang.String r7 = J3.C.f(r0, r2, r13)
            com.apple.android.music.settings2.model.b$b$e r5 = new com.apple.android.music.settings2.model.b$b$e
            r9 = 0
            r11 = 12
            r6 = r27
            r10 = r33
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2 = 2132018123(0x7f1403cb, float:1.9674544E38)
            java.lang.String r18 = J3.C.f(r0, r2, r13)
            com.apple.android.music.settings2.model.b$b$e r16 = new com.apple.android.music.settings2.model.b$b$e
            r19 = 0
            r20 = 0
            r22 = 12
            r17 = r28
            r21 = r34
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = 2132018180(0x7f140404, float:1.967466E38)
            java.lang.String r19 = J3.C.f(r0, r2, r13)
            com.apple.android.music.settings2.model.b$b$e r17 = new com.apple.android.music.settings2.model.b$b$e
            r20 = 0
            r21 = 0
            r23 = 12
            r18 = r29
            r22 = r35
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r2 = 2132018159(0x7f1403ef, float:1.9674617E38)
            java.lang.String r20 = J3.C.f(r0, r2, r13)
            com.apple.android.music.settings2.model.b$b$e r18 = new com.apple.android.music.settings2.model.b$b$e
            r21 = 0
            r22 = 0
            r24 = 12
            r19 = r30
            r23 = r36
            r18.<init>(r19, r20, r21, r22, r23, r24)
            r2 = 2132018160(0x7f1403f0, float:1.9674619E38)
            java.lang.String r2 = J3.C.f(r0, r2, r13)
            Sa.N r6 = new Sa.N
            ja.J r7 = p202ja.J.f60481a
            r7.getClass()
            O2.e$a<java.lang.Boolean> r7 = p202ja.J.f60487g
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r6.<init>(r7, r8)
            com.apple.android.music.settings2.model.b$b$i r7 = new com.apple.android.music.settings2.model.b$b$i
            r8 = 0
            r9 = 0
            r10 = 28
            r28 = r2
            r27 = r6
            r26 = r7
            r29 = r8
            r30 = r9
            r31 = r10
            r26.<init>(r27, r28, r29, r30, r31)
            r2 = r26
            com.apple.android.music.settings2.model.b$b$b r6 = new com.apple.android.music.settings2.model.b$b$b
            r7 = 2132018131(0x7f1403d3, float:1.967456E38)
            java.lang.String r0 = J3.C.f(r0, r7, r13)
            r7 = 0
            r10 = 0
            r11 = 510(0x1fe, float:7.15E-43)
            r31 = r37
            r26 = r0
            r25 = r6
            r29 = r7
            r30 = r8
            r27 = r9
            r28 = r10
            r32 = r11
            r25.<init>(r26, r27, r28, r29, r30, r31, r32)
            r0 = r25
            r6 = 8
            com.apple.android.music.settings2.model.b$b[] r6 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r6]
            r6[r1] = r15
            r6[r3] = r4
            r1 = 2
            r6[r1] = r5
            r1 = 3
            r6[r1] = r16
            r1 = 4
            r6[r1] = r17
            r1 = 5
            r6[r1] = r18
            r1 = 6
            r6[r1] = r2
            r1 = 7
            r6[r1] = r0
            java.util.List r0 = p042bi.o.t(r6)
            r1 = 58
            r2 = 0
            r12.<init>(r14, r0, r2, r1)
            return r12
    }

    public static /* synthetic */ java.util.List getPreferenceItems$default(com.apple.android.music.settings2.model.InternalDebugSettingsViewModel r24, p308oi.a r25, p308oi.l r26, p308oi.a r27, p308oi.l r28, p308oi.l r29, p308oi.l r30, p308oi.l r31, p308oi.l r32, p308oi.a r33, p308oi.a r34, p308oi.a r35, p308oi.l r36, p308oi.a r37, p308oi.l r38, p308oi.a r39, p308oi.l r40, p308oi.l r41, p308oi.a r42, p308oi.a r43, p308oi.a r44, p308oi.a r45, p308oi.l r46, p308oi.a r47, p308oi.a r48, p308oi.a r49, p308oi.a r50, p308oi.a r51, p308oi.a r52, p308oi.l r53, p308oi.a r54, p308oi.a r55, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection r56, boolean r57, boolean r58, boolean r59, boolean r60, boolean r61, boolean r62, java.lang.String r63, java.lang.String r64, int r65, int r66, java.lang.Object r67) {
            r0 = r65
            r1 = r66
            r2 = r0 & 1
            if (r2 == 0) goto Lf
            Qa.a r2 = new Qa.a
            r3 = 2
            r2.<init>(r3)
            goto L11
        Lf:
            r2 = r25
        L11:
            r3 = r0 & 2
            if (r3 == 0) goto L1c
            Sa.y r3 = new Sa.y
            r4 = 0
            r3.<init>(r4)
            goto L1e
        L1c:
            r3 = r26
        L1e:
            r4 = r0 & 4
            if (r4 == 0) goto L29
            Sa.B r4 = new Sa.B
            r5 = 0
            r4.<init>(r5)
            goto L2b
        L29:
            r4 = r27
        L2b:
            r5 = r0 & 8
            if (r5 == 0) goto L36
            Sa.C r5 = new Sa.C
            r6 = 0
            r5.<init>(r6)
            goto L38
        L36:
            r5 = r28
        L38:
            r6 = r0 & 16
            if (r6 == 0) goto L43
            Sa.D r6 = new Sa.D
            r7 = 0
            r6.<init>(r7)
            goto L45
        L43:
            r6 = r29
        L45:
            r7 = r0 & 32
            if (r7 == 0) goto L50
            Sa.E r7 = new Sa.E
            r8 = 0
            r7.<init>(r8)
            goto L52
        L50:
            r7 = r30
        L52:
            r8 = r0 & 64
            if (r8 == 0) goto L5d
            O.p0 r8 = new O.p0
            r9 = 1
            r8.<init>(r9)
            goto L5f
        L5d:
            r8 = r31
        L5f:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L6a
            K.y0 r9 = new K.y0
            r10 = 1
            r9.<init>(r10)
            goto L6c
        L6a:
            r9 = r32
        L6c:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L77
            Sa.F r10 = new Sa.F
            r11 = 0
            r10.<init>(r11)
            goto L79
        L77:
            r10 = r33
        L79:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L84
            Sa.G r11 = new Sa.G
            r12 = 0
            r11.<init>(r12)
            goto L86
        L84:
            r11 = r34
        L86:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L91
            K.C0 r12 = new K.C0
            r13 = 1
            r12.<init>(r13)
            goto L93
        L91:
            r12 = r35
        L93:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L9e
            I.H0 r13 = new I.H0
            r14 = 2
            r13.<init>(r14)
            goto La0
        L9e:
            r13 = r36
        La0:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto Lab
            I.I0 r14 = new I.I0
            r15 = 1
            r14.<init>(r15)
            goto Lad
        Lab:
            r14 = r37
        Lad:
            r15 = r0 & 8192(0x2000, float:1.148E-41)
            if (r15 == 0) goto Lba
            Cc.a r15 = new Cc.a
            r25 = r2
            r2 = 4
            r15.<init>(r2)
            goto Lbe
        Lba:
            r25 = r2
            r15 = r38
        Lbe:
            r2 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto Lc9
            F7.k r2 = new F7.k
            r0 = 1
            r2.<init>(r0)
            goto Lcb
        Lc9:
            r2 = r39
        Lcb:
            r0 = 32768(0x8000, float:4.5918E-41)
            r0 = r65 & r0
            if (r0 == 0) goto Ldb
            I.J0 r0 = new I.J0
            r26 = r2
            r2 = 1
            r0.<init>(r2)
            goto Ldf
        Ldb:
            r26 = r2
            r0 = r40
        Ldf:
            r2 = 65536(0x10000, float:9.1835E-41)
            r2 = r65 & r2
            if (r2 == 0) goto Lee
            O4.x r2 = new O4.x
            r27 = r0
            r0 = 1
            r2.<init>(r0)
            goto Lf2
        Lee:
            r27 = r0
            r2 = r41
        Lf2:
            r0 = 131072(0x20000, float:1.83671E-40)
            r0 = r65 & r0
            if (r0 == 0) goto L101
            K.V0 r0 = new K.V0
            r28 = r2
            r2 = 1
            r0.<init>(r2)
            goto L105
        L101:
            r28 = r2
            r0 = r42
        L105:
            r2 = 262144(0x40000, float:3.67342E-40)
            r2 = r65 & r2
            if (r2 == 0) goto L114
            Rb.f r2 = new Rb.f
            r29 = r0
            r0 = 1
            r2.<init>(r0)
            goto L118
        L114:
            r29 = r0
            r2 = r43
        L118:
            r0 = 524288(0x80000, float:7.34684E-40)
            r0 = r65 & r0
            if (r0 == 0) goto L127
            Rb.g r0 = new Rb.g
            r30 = r2
            r2 = 1
            r0.<init>(r2)
            goto L12b
        L127:
            r30 = r2
            r0 = r44
        L12b:
            r2 = 1048576(0x100000, float:1.469368E-39)
            r2 = r65 & r2
            if (r2 == 0) goto L13a
            Rb.i r2 = new Rb.i
            r31 = r0
            r0 = 1
            r2.<init>(r0)
            goto L13e
        L13a:
            r31 = r0
            r2 = r45
        L13e:
            r0 = 2097152(0x200000, float:2.938736E-39)
            r0 = r65 & r0
            if (r0 == 0) goto L14d
            Sa.z r0 = new Sa.z
            r32 = r2
            r2 = 0
            r0.<init>(r2)
            goto L151
        L14d:
            r32 = r2
            r0 = r46
        L151:
            r2 = 4194304(0x400000, float:5.877472E-39)
            r2 = r65 & r2
            if (r2 == 0) goto L160
            Rb.k r2 = new Rb.k
            r33 = r0
            r0 = 1
            r2.<init>(r0)
            goto L164
        L160:
            r33 = r0
            r2 = r47
        L164:
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r65 & r0
            if (r0 == 0) goto L173
            Rb.l r0 = new Rb.l
            r34 = r2
            r2 = 1
            r0.<init>(r2)
            goto L177
        L173:
            r34 = r2
            r0 = r48
        L177:
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r2 = r65 & r2
            if (r2 == 0) goto L186
            O.H r2 = new O.H
            r35 = r0
            r0 = 2
            r2.<init>(r0)
            goto L18a
        L186:
            r35 = r0
            r2 = r49
        L18a:
            r0 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r65 & r0
            if (r0 == 0) goto L199
            Ck.v0 r0 = new Ck.v0
            r36 = r2
            r2 = 3
            r0.<init>(r2)
            goto L19d
        L199:
            r36 = r2
            r0 = r50
        L19d:
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r2 = r65 & r2
            if (r2 == 0) goto L1ac
            Rb.m r2 = new Rb.m
            r37 = r0
            r0 = 1
            r2.<init>(r0)
            goto L1b0
        L1ac:
            r37 = r0
            r2 = r51
        L1b0:
            r0 = 134217728(0x8000000, float:3.85186E-34)
            r0 = r65 & r0
            if (r0 == 0) goto L1bf
            Qa.b r0 = new Qa.b
            r38 = r2
            r2 = 2
            r0.<init>(r2)
            goto L1c3
        L1bf:
            r38 = r2
            r0 = r52
        L1c3:
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r2 = r65 & r2
            if (r2 == 0) goto L1d2
            Fj.o r2 = new Fj.o
            r39 = r0
            r0 = 2
            r2.<init>(r0)
            goto L1d6
        L1d2:
            r39 = r0
            r2 = r53
        L1d6:
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r0 = r65 & r0
            if (r0 == 0) goto L1e5
            Sa.A r0 = new Sa.A
            r40 = r2
            r2 = 0
            r0.<init>(r2)
            goto L1e9
        L1e5:
            r40 = r2
            r0 = r54
        L1e9:
            r2 = 1073741824(0x40000000, float:2.0)
            r2 = r65 & r2
            if (r2 == 0) goto L1f8
            F7.a r2 = new F7.a
            r41 = r0
            r0 = 1
            r2.<init>(r0)
            goto L1fc
        L1f8:
            r41 = r0
            r2 = r55
        L1fc:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r65 & r0
            if (r0 == 0) goto L205
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences$FlavorSelection r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection.DISABLED
            goto L207
        L205:
            r0 = r56
        L207:
            r16 = r1 & 1
            r17 = 0
            if (r16 == 0) goto L210
            r16 = r17
            goto L212
        L210:
            r16 = r57
        L212:
            r18 = r1 & 2
            r19 = 1
            if (r18 == 0) goto L21b
            r18 = r19
            goto L21d
        L21b:
            r18 = r58
        L21d:
            r20 = r1 & 4
            if (r20 == 0) goto L224
            r20 = r17
            goto L226
        L224:
            r20 = r59
        L226:
            r21 = r1 & 8
            if (r21 == 0) goto L22d
            r21 = r17
            goto L22f
        L22d:
            r21 = r60
        L22f:
            r22 = r1 & 16
            if (r22 == 0) goto L234
            goto L236
        L234:
            r17 = r61
        L236:
            r22 = r1 & 32
            if (r22 == 0) goto L23b
            goto L23d
        L23b:
            r19 = r62
        L23d:
            r22 = r1 & 64
            java.lang.String r23 = ""
            if (r22 == 0) goto L246
            r22 = r23
            goto L248
        L246:
            r22 = r63
        L248:
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L29f
            r65 = r23
        L24e:
            r42 = r28
            r43 = r29
            r44 = r30
            r45 = r31
            r46 = r32
            r47 = r33
            r48 = r34
            r49 = r35
            r50 = r36
            r51 = r37
            r52 = r38
            r53 = r39
            r54 = r40
            r55 = r41
            r57 = r0
            r56 = r2
            r28 = r4
            r29 = r5
            r30 = r6
            r31 = r7
            r32 = r8
            r33 = r9
            r34 = r10
            r35 = r11
            r36 = r12
            r37 = r13
            r38 = r14
            r39 = r15
            r58 = r16
            r62 = r17
            r59 = r18
            r63 = r19
            r60 = r20
            r61 = r21
            r64 = r22
            r40 = r26
            r41 = r27
            r27 = r3
            r26 = r25
            r25 = r24
            goto L2a2
        L29f:
            r65 = r64
            goto L24e
        L2a2:
            java.util.List r0 = r25.getPreferenceItems(r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65)
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$0() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$1(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$10() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$11(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$12() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$13(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$14() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$15(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$16(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$17() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$18() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$19() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$2() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$20() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$21(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$22() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$23() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$24() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$25() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$26() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$27() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$28(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$29() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$3(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$30() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$4(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$5(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$6(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$7(boolean r0) {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$8() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private static final kotlin.Unit getPreferenceItems$lambda$9() {
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    private final com.apple.android.music.settings2.model.b.a getShortcutsCategory(p308oi.a<kotlin.Unit> r18, p308oi.a<kotlin.Unit> r19, p308oi.a<kotlin.Unit> r20, p308oi.a<kotlin.Unit> r21) {
            r17 = this;
            r0 = r17
            com.apple.android.music.settings2.model.b$a r1 = new com.apple.android.music.settings2.model.b$a
            r2 = 2132018145(0x7f1403e1, float:1.9674588E38)
            java.lang.String r3 = "getString(...)"
            java.lang.String r2 = J3.C.f(r0, r2, r3)
            com.apple.android.music.settings2.model.b$b$b r4 = new com.apple.android.music.settings2.model.b$b$b
            r5 = 2132020204(0x7f140bec, float:1.9678765E38)
            java.lang.String r5 = J3.C.f(r0, r5, r3)
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r11 = 510(0x1fe, float:7.15E-43)
            r10 = r18
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            com.apple.android.music.settings2.model.b$b$b r5 = new com.apple.android.music.settings2.model.b$b$b
            r6 = 2132018126(0x7f1403ce, float:1.967455E38)
            java.lang.String r6 = J3.C.f(r0, r6, r3)
            r10 = 0
            r7 = 0
            r8 = 0
            r12 = 510(0x1fe, float:7.15E-43)
            r11 = r19
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r6 = 2132017447(0x7f140127, float:1.9673173E38)
            java.lang.String r9 = J3.C.f(r0, r6, r3)
            Sa.N r8 = new Sa.N
            O2.e$a<java.lang.Boolean> r6 = p202ja.C5141t0.f60942d
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            r8.<init>(r6, r7)
            com.apple.android.music.settings2.model.b$b$i r7 = new com.apple.android.music.settings2.model.b$b$i
            r10 = 0
            r11 = 0
            r12 = 28
            r7.<init>(r8, r9, r10, r11, r12)
            com.apple.android.music.settings2.model.b$b$b r8 = new com.apple.android.music.settings2.model.b$b$b
            r6 = 2132018182(0x7f140406, float:1.9674663E38)
            java.lang.String r9 = J3.C.f(r0, r6, r3)
            r12 = 0
            r13 = 0
            r11 = 0
            r15 = 510(0x1fe, float:7.15E-43)
            r14 = r20
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            com.apple.android.music.settings2.model.b$b$b r9 = new com.apple.android.music.settings2.model.b$b$b
            r6 = 2132018113(0x7f1403c1, float:1.9674523E38)
            java.lang.String r10 = J3.C.f(r0, r6, r3)
            r14 = 0
            r11 = 0
            r12 = 0
            r16 = 510(0x1fe, float:7.15E-43)
            r15 = r21
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r0 = 5
            com.apple.android.music.settings2.model.b$b[] r0 = new com.apple.android.music.settings2.model.b.AbstractC0601b[r0]
            r3 = 0
            r0[r3] = r4
            r3 = 1
            r0[r3] = r5
            r3 = 2
            r0[r3] = r7
            r3 = 3
            r0[r3] = r8
            r3 = 4
            r0[r3] = r9
            java.util.List r0 = p042bi.o.t(r0)
            r3 = 58
            r4 = 0
            r1.<init>(r2, r0, r4, r3)
            return r1
    }

    public static /* synthetic */ kotlin.Unit h(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$21(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit i(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$7(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit j(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$28(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit k(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit l(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit m() {
            kotlin.Unit r0 = getPreferenceItems$lambda$10()
            return r0
    }

    public static /* synthetic */ kotlin.Unit n() {
            kotlin.Unit r0 = getPreferenceItems$lambda$18()
            return r0
    }

    public static /* synthetic */ kotlin.Unit o() {
            kotlin.Unit r0 = getPreferenceItems$lambda$22()
            return r0
    }

    public static /* synthetic */ kotlin.Unit p() {
            kotlin.Unit r0 = getPreferenceItems$lambda$20()
            return r0
    }

    public static /* synthetic */ kotlin.Unit q() {
            kotlin.Unit r0 = getPreferenceItems$lambda$19()
            return r0
    }

    public static /* synthetic */ kotlin.Unit r() {
            kotlin.Unit r0 = getPreferenceItems$lambda$24()
            return r0
    }

    public static /* synthetic */ kotlin.Unit s() {
            kotlin.Unit r0 = getPreferenceItems$lambda$2()
            return r0
    }

    public static /* synthetic */ kotlin.Unit t() {
            kotlin.Unit r0 = getPreferenceItems$lambda$30()
            return r0
    }

    public static /* synthetic */ kotlin.Unit u() {
            kotlin.Unit r0 = getPreferenceItems$lambda$9()
            return r0
    }

    public static /* synthetic */ kotlin.Unit v(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$16(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit w() {
            kotlin.Unit r0 = getPreferenceItems$lambda$8()
            return r0
    }

    public static /* synthetic */ kotlin.Unit x() {
            kotlin.Unit r0 = getPreferenceItems$lambda$29()
            return r0
    }

    public static /* synthetic */ kotlin.Unit y(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$13(r0)
            return r0
    }

    public static /* synthetic */ kotlin.Unit z(boolean r0) {
            kotlin.Unit r0 = getPreferenceItems$lambda$15(r0)
            return r0
    }

    public final void dismissSelectionDialog() {
            r1 = this;
            Qj.j0<Sa.x> r1 = r1._selectionDialog
            r0 = 0
            r1.setValue(r0)
            return
    }

    public final void dismissTextInputDialog() {
            r1 = this;
            Qj.j0<Sa.I> r1 = r1._textInputDialog
            r0 = 0
            r1.setValue(r0)
            return
    }

    public final java.util.List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<kotlin.Unit> r19, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r20, p308oi.a<kotlin.Unit> r21, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r22, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r23, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r24, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r25, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r26, p308oi.a<kotlin.Unit> r27, p308oi.a<kotlin.Unit> r28, p308oi.a<kotlin.Unit> r29, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r30, p308oi.a<kotlin.Unit> r31, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r32, p308oi.a<kotlin.Unit> r33, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r34, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r35, p308oi.a<kotlin.Unit> r36, p308oi.a<kotlin.Unit> r37, p308oi.a<kotlin.Unit> r38, p308oi.a<kotlin.Unit> r39, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r40, p308oi.a<kotlin.Unit> r41, p308oi.a<kotlin.Unit> r42, p308oi.a<kotlin.Unit> r43, p308oi.a<kotlin.Unit> r44, p308oi.a<kotlin.Unit> r45, p308oi.a<kotlin.Unit> r46, p308oi.l<? super java.lang.Boolean, kotlin.Unit> r47, p308oi.a<kotlin.Unit> r48, p308oi.a<kotlin.Unit> r49, com.apple.android.music.playback.preferences.MediaPlaybackPreferences.FlavorSelection r50, boolean r51, boolean r52, boolean r53, boolean r54, boolean r55, boolean r56, java.lang.String r57, java.lang.String r58) {
            r18 = this;
            r13 = r42
            r14 = r43
            r15 = r44
            r0 = r45
            r1 = r49
            java.lang.String r2 = "onChromecastAppIdClicked"
            r3 = r19
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onChromecastAllTypesToggled"
            r4 = r20
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "onAudioFlavorListClicked"
            r7 = r21
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "onRandomAudioFlavorToggled"
            r6 = r22
            kotlin.jvm.internal.l.g(r6, r2)
            java.lang.String r2 = "onBitStreamSwitchingToggled"
            r8 = r23
            kotlin.jvm.internal.l.g(r8, r2)
            java.lang.String r2 = "onHlsAlwaysToggled"
            r9 = r24
            kotlin.jvm.internal.l.g(r9, r2)
            java.lang.String r2 = "onDefaultBandwidthMeterToggled"
            r10 = r25
            kotlin.jvm.internal.l.g(r10, r2)
            java.lang.String r2 = "onExperimentalAdaptiveTrackToggled"
            r11 = r26
            kotlin.jvm.internal.l.g(r11, r2)
            java.lang.String r2 = "onKillMusicServiceClicked"
            r12 = r27
            kotlin.jvm.internal.l.g(r12, r2)
            java.lang.String r2 = "onInternalFeaturesClicked"
            r5 = r28
            kotlin.jvm.internal.l.g(r5, r2)
            java.lang.String r2 = "onDumpDbClicked"
            r3 = r29
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onPafFileToggled"
            r3 = r30
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onCaptureLogsClicked"
            r3 = r31
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onForceDataSaverToggled"
            r3 = r32
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onCrashAppleMusicClicked"
            r3 = r33
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onLibraryLoggerToggled"
            r3 = r34
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onLibraryAuditToggled"
            r3 = r35
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onDeveloperTokenClicked"
            r3 = r36
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onPrestoAppIdClicked"
            r3 = r37
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onIdmsEnvClicked"
            r3 = r38
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onAmsHeartbeatClicked"
            r3 = r39
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onCpuLoggingWhenBackgroundedToggled"
            r3 = r40
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onMockNearbyLocationClicked"
            r3 = r41
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "onWhatsNewClicked"
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "onInappBannerClicked"
            kotlin.jvm.internal.l.g(r14, r2)
            java.lang.String r2 = "onSonosUiClicked"
            kotlin.jvm.internal.l.g(r15, r2)
            java.lang.String r2 = "onConsumptionUiClicked"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "onJingleIpClicked"
            r13 = r46
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "onLeakCanaryToggled"
            r13 = r47
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "onGuidClicked"
            r13 = r48
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "onApnsEnvironmentClicked"
            kotlin.jvm.internal.l.g(r1, r2)
            java.lang.String r2 = "flavorSelection"
            r0 = r50
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "guid"
            r13 = r57
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "applicationUid"
            r13 = r58
            kotlin.jvm.internal.l.g(r13, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.apple.android.music.settings2.model.b$a r4 = r18.getChromecastCategory(r19, r20)
            r2.add(r4)
            r3 = r53
            r4 = r54
            r5 = r55
            r1 = r0
            r13 = r2
            r0 = r18
            r2 = r52
            com.apple.android.music.settings2.model.b$a r1 = r0.getPlaybackCategory(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.add(r1)
            r1 = r18
            r4 = r28
            r5 = r29
            r6 = r30
            r7 = r31
            r8 = r32
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
            r14 = r38
            r15 = r39
            r16 = r40
            r17 = r41
            r3 = r51
            r2 = r56
            r0 = r13
            r13 = r37
            com.apple.android.music.settings2.model.b$a r2 = r1.getForceValuesCategory(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r0.add(r2)
            r13 = r42
            r14 = r43
            r15 = r44
            r2 = r45
            com.apple.android.music.settings2.model.b$a r2 = r1.getShortcutsCategory(r13, r14, r15, r2)
            r0.add(r2)
            r2 = r49
            com.apple.android.music.settings2.model.b$a r2 = r1.getApnsCategory(r2)
            r0.add(r2)
            r22 = r46
            r23 = r47
            r24 = r48
            r20 = r57
            r21 = r58
            r19 = r1
            com.apple.android.music.settings2.model.b$a r1 = r19.getMiscellaneousCategory(r20, r21, r22, r23, r24)
            r0.add(r1)
            return r0
    }

    public final Qj.x0<O2.e> getPreferencesStateFlow() {
            r0 = this;
            Qj.x0<O2.e> r0 = r0.preferencesStateFlow
            return r0
    }

    public final Qj.x0<Sa.C2149x> getSelectionDialog() {
            r0 = this;
            Qj.x0<Sa.x> r0 = r0.selectionDialog
            return r0
    }

    public final p202ja.E0 getSettingsManager() {
            r0 = this;
            ja.E0 r0 = r0.settingsManager
            return r0
    }

    public final Qj.x0<Sa.I> getTextInputDialog() {
            r0 = this;
            Qj.x0<Sa.I> r0 = r0.textInputDialog
            return r0
    }

    public final void showSelectionDialog(Sa.EnumC2148w r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "selection"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "selected"
            kotlin.jvm.internal.l.g(r3, r0)
            Qj.j0<Sa.x> r1 = r1._selectionDialog
            Sa.x r0 = new Sa.x
            r0.<init>(r2, r3)
            r1.setValue(r0)
            return
    }

    public final void showTextInputDialog(Sa.H r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "textInput"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "initialValue"
            kotlin.jvm.internal.l.g(r3, r0)
            Qj.j0<Sa.I> r1 = r1._textInputDialog
            Sa.I r0 = new Sa.I
            r0.<init>(r2, r3)
            r1.setValue(r0)
            return
    }
}
