package com.apple.android.music.playback;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0003()*B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\tJ\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\tJ\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0018\u00010\u001bR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\b\u0018\u00010\u001eR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer;", "Lia/a$a;", "Lia/a$c;", "Landroid/app/Application;", "applicationContext", "<init>", "(Landroid/app/Application;)V", "", "connectMediaBrowser", "()V", "LJ4/x;", "mediaBrowser", "onBrowserConnected", "(LJ4/x;)V", "", "timerLength", "setTimer", "(J)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "setTimerEndofEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "stopPlayback", "cleanup", "", "isSleepTimerSet", "()Z", "Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;", "timeBasedTimerListener", "Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;", "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;", "contentBasedTimerListener", "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;", "Lcom/apple/android/music/common/actionsheet/d0$a;", "currentlySelectedOption", "Lcom/apple/android/music/common/actionsheet/d0$a;", "getCurrentlySelectedOption", "()Lcom/apple/android/music/common/actionsheet/d0$a;", "setCurrentlySelectedOption", "(Lcom/apple/android/music/common/actionsheet/d0$a;)V", "Companion", "TimerMediaControllerListener", "PredefinedTimerListener", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SleepTimer implements p182ia.a.InterfaceC0705a, ia.a.c {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.SleepTimer.Companion Companion = null;
    private static android.content.Context appContext;
    private static volatile com.apple.android.music.playback.SleepTimer instance;
    private static boolean isSleepTimerSet;
    private static com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> onFinishLiveData;
    private static androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> onPlayerQueueLiveData;
    private static com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> onSleepTimerEndedLiveData;
    private static androidx.lifecycle.MutableLiveData<java.lang.Boolean> onSleepTimerSetLiveData;
    private static androidx.lifecycle.MutableLiveData<java.lang.Long> onTickLiveData;
    private static android.os.CountDownTimer timer;
    private com.apple.android.music.playback.SleepTimer.TimerMediaControllerListener contentBasedTimerListener;
    private com.apple.android.music.common.actionsheet.d0.a currentlySelectedOption;
    private com.apple.android.music.playback.SleepTimer.PredefinedTimerListener timeBasedTimerListener;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR \u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer$Companion;", "", "<init>", "()V", "instance", "Lcom/apple/android/music/playback/SleepTimer;", "appContext", "Landroid/content/Context;", "timer", "Landroid/os/CountDownTimer;", "isSleepTimerSet", "", "getInstance", "application", "Landroid/app/Application;", "onFinishLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getOnFinishLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "setOnFinishLiveData", "(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V", "onTickLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getOnTickLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setOnTickLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "onPlayerQueueLiveData", "Lkotlin/Pair;", "", "getOnPlayerQueueLiveData", "setOnPlayerQueueLiveData", "onSleepTimerSetLiveData", "getOnSleepTimerSetLiveData", "setOnSleepTimerSetLiveData", "onSleepTimerEndedLiveData", "getOnSleepTimerEndedLiveData", "setOnSleepTimerEndedLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.android.music.playback.SleepTimer getInstance(android.app.Application r3) {
                r2 = this;
                java.lang.String r0 = "application"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.SleepTimer r0 = com.apple.android.music.playback.SleepTimer.access$getInstance$cp()
                if (r0 != 0) goto L25
                monitor-enter(r2)
                com.apple.android.music.playback.SleepTimer.access$setAppContext$cp(r3)     // Catch: java.lang.Throwable -> L1f
                com.apple.android.music.playback.SleepTimer r0 = com.apple.android.music.playback.SleepTimer.access$getInstance$cp()     // Catch: java.lang.Throwable -> L1f
                if (r0 != 0) goto L21
                com.apple.android.music.playback.SleepTimer r0 = new com.apple.android.music.playback.SleepTimer     // Catch: java.lang.Throwable -> L1f
                r1 = 0
                r0.<init>(r3, r1)     // Catch: java.lang.Throwable -> L1f
                com.apple.android.music.playback.SleepTimer.access$connectMediaBrowser(r0)     // Catch: java.lang.Throwable -> L1f
                goto L21
            L1f:
                r3 = move-exception
                goto L23
            L21:
                monitor-exit(r2)
                goto L25
            L23:
                monitor-exit(r2)
                throw r3
            L25:
                com.apple.android.music.playback.SleepTimer.access$setInstance$cp(r0)
                com.apple.android.music.playback.SleepTimer r2 = com.apple.android.music.playback.SleepTimer.access$getInstance$cp()
                kotlin.jvm.internal.l.d(r2)
                return r2
        }

        public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> getOnFinishLiveData() {
                r0 = this;
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = com.apple.android.music.playback.SleepTimer.access$getOnFinishLiveData$cp()
                return r0
        }

        public final androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> getOnPlayerQueueLiveData() {
                r0 = this;
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.playback.SleepTimer.access$getOnPlayerQueueLiveData$cp()
                return r0
        }

        public final com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> getOnSleepTimerEndedLiveData() {
                r0 = this;
                com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = com.apple.android.music.playback.SleepTimer.access$getOnSleepTimerEndedLiveData$cp()
                return r0
        }

        public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getOnSleepTimerSetLiveData() {
                r0 = this;
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.playback.SleepTimer.access$getOnSleepTimerSetLiveData$cp()
                return r0
        }

        public final androidx.lifecycle.MutableLiveData<java.lang.Long> getOnTickLiveData() {
                r0 = this;
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.playback.SleepTimer.access$getOnTickLiveData$cp()
                return r0
        }

        public final void setOnFinishLiveData(com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.SleepTimer.access$setOnFinishLiveData$cp(r1)
                return
        }

        public final void setOnPlayerQueueLiveData(androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.SleepTimer.access$setOnPlayerQueueLiveData$cp(r1)
                return
        }

        public final void setOnSleepTimerEndedLiveData(com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.SleepTimer.access$setOnSleepTimerEndedLiveData$cp(r1)
                return
        }

        public final void setOnSleepTimerSetLiveData(androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.SleepTimer.access$setOnSleepTimerSetLiveData$cp(r1)
                return
        }

        public final void setOnTickLiveData(androidx.lifecycle.MutableLiveData<java.lang.Long> r1) {
                r0 = this;
                java.lang.String r0 = "<set-?>"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.SleepTimer.access$setOnTickLiveData$cp(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;", "Lz3/F$c;", "<init>", "(Lcom/apple/android/music/playback/SleepTimer;)V", "", "state", "", "onPlaybackStateChanged", "(I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class PredefinedTimerListener implements z3.F.c {
        final /* synthetic */ com.apple.android.music.playback.SleepTimer this$0;

        public PredefinedTimerListener(com.apple.android.music.playback.SleepTimer r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(p509z3.C7043f r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z3.F.a r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onCues(B3.c r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onCues(java.util.List r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(p509z3.C7052o r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int r1, boolean r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onEvents(p509z3.F r1, z3.F.b r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(p509z3.C7059w r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(p509z3.y r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMetadata(p509z3.z r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(p509z3.E r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public void onPlaybackStateChanged(int r2) {
                r1 = this;
                r0 = 1
                if (r2 != r0) goto L8
                com.apple.android.music.playback.SleepTimer r1 = r1.this$0
                r1.cleanup()
            L8:
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerError(p509z3.D r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(p509z3.D r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(p509z3.y r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z3.F.d r1, z3.F.d r2, int r3) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTimelineChanged(p509z3.M r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(p509z3.P r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTracksChanged(p509z3.Q r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(p509z3.W r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVolumeChanged(float r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010)R\"\u0010*\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u001dR\"\u0010/\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010\u001dR\u0014\u00103\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010+R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+¨\u00068"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;", "Lz3/F$c;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "playerQueueUpdateLiveData", "<init>", "(Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroidx/lifecycle/MutableLiveData;)V", "Lz3/y;", "metadata", "", "isContainerDifferent", "(Lz3/y;)Z", "populateNumTrackToPlayFromMeta", "(Lz3/y;)I", "LJ4/x;", "mediaBrowser", "populateNumTracksInAutoPlay", "(LJ4/x;)I", "Lz3/M;", "timeline", "reason", "", "onTimelineChanged", "(Lz3/M;I)V", "state", "onPlaybackStateChanged", "(I)V", "repeatMode", "onRepeatModeChanged", "onMediaMetadataChanged", "(Lz3/y;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/MutableLiveData;", "getPlayerQueueUpdateLiveData", "()Landroidx/lifecycle/MutableLiveData;", "numTracksToPlay", "I", "getNumTracksToPlay", "()I", "setNumTracksToPlay", "numTracksInAutoPlay", "getNumTracksInAutoPlay", "setNumTracksInAutoPlay", "", "TAG", "Ljava/lang/String;", "isLastTrackPlaying", "Z", "trackNum", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TimerMediaControllerListener implements z3.F.c {
        private final java.lang.String TAG;
        private com.apple.android.music.mediaapi.models.MediaEntity entity;
        private boolean isLastTrackPlaying;
        private int numTracksInAutoPlay;
        private int numTracksToPlay;
        private final androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> playerQueueUpdateLiveData;
        private int repeatMode;
        final /* synthetic */ com.apple.android.music.playback.SleepTimer this$0;
        private int trackNum;

        public TimerMediaControllerListener(com.apple.android.music.playback.SleepTimer r2, com.apple.android.music.mediaapi.models.MediaEntity r3, androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r4) {
                r1 = this;
                java.lang.String r0 = "playerQueueUpdateLiveData"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.this$0 = r2
                r1.<init>()
                r1.entity = r3
                r1.playerQueueUpdateLiveData = r4
                r2 = -1
                r1.numTracksToPlay = r2
                r1.numTracksInAutoPlay = r2
                java.lang.String r2 = "TimerCallback"
                r1.TAG = r2
                return
        }

        private final boolean isContainerDifferent(p509z3.y r6) {
                r5 = this;
                android.os.Bundle r0 = r6.f87167J
                r1 = 0
                if (r0 == 0) goto L10
                java.lang.String r2 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_PERSISTENT_ID"
                long r2 = r0.getLong(r2)
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
                goto L11
            L10:
                r0 = r1
            L11:
                android.os.Bundle r6 = r6.f87167J
                if (r6 == 0) goto L1c
                java.lang.String r2 = "com.apple.android.music.playback.metadata.CURRENT_CONTAINER_ID"
                java.lang.String r6 = r6.getString(r2)
                goto L1d
            L1c:
                r6 = r1
            L1d:
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.entity
                if (r2 == 0) goto L26
                java.lang.Long r2 = r2.getPersistentId()
                goto L27
            L26:
                r2 = r1
            L27:
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L3c
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.entity
                if (r2 == 0) goto L3c
                java.lang.Long r2 = r2.getPersistentId()
                if (r2 == 0) goto L3c
                boolean r0 = r2.equals(r0)
                if (r0 != r4) goto L3c
                return r3
            L3c:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r5.entity
                if (r0 == 0) goto L44
                java.lang.String r1 = r0.getId()
            L44:
                if (r1 == 0) goto L57
                com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.entity
                if (r5 == 0) goto L57
                java.lang.String r5 = r5.getId()
                if (r5 == 0) goto L57
                boolean r5 = r5.equals(r6)
                if (r5 != r4) goto L57
                return r3
            L57:
                return r4
        }

        private final int populateNumTrackToPlayFromMeta(p509z3.y r3) {
                r2 = this;
                java.lang.Integer r0 = r3.f87182o
                r1 = 0
                if (r0 == 0) goto La
                int r0 = r0.intValue()
                goto Lb
            La:
                r0 = r1
            Lb:
                r2.trackNum = r0
                java.lang.Integer r3 = r3.f87183p
                if (r3 == 0) goto L15
                int r1 = r3.intValue()
            L15:
                int r3 = r2.trackNum
                int r2 = r2.numTracksInAutoPlay
                int r1 = r1 - r3
                int r2 = r2 + (-1)
                int r1 = r1 - r2
                return r1
        }

        private final int populateNumTracksInAutoPlay(J4.C1483x r7) {
                r6 = this;
                int r6 = r7.f()
                int r6 = r6 + (-1)
                r0 = 0
                r1 = r0
            L8:
                r2 = -1
                if (r2 >= r6) goto L33
                z3.M r2 = r7.getCurrentTimeline()
                r3 = 0
                z3.M$d r5 = r7.f7994a
                z3.M$d r2 = r2.m(r6, r5, r3)
                z3.w r2 = r2.f86534c
                java.lang.String r3 = "getMediaItemAt(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                z3.y r2 = r2.f86992d
                android.os.Bundle r2 = r2.f87167J
                if (r2 == 0) goto L2b
                java.lang.String r3 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
                boolean r2 = r2.getBoolean(r3, r0)
                goto L2c
            L2b:
                r2 = r0
            L2c:
                if (r2 == 0) goto L33
                int r1 = r1 + 1
                int r6 = r6 + (-1)
                goto L8
            L33:
                return r1
        }

        public final com.apple.android.music.mediaapi.models.MediaEntity getEntity() {
                r0 = this;
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.entity
                return r0
        }

        public final int getNumTracksInAutoPlay() {
                r0 = this;
                int r0 = r0.numTracksInAutoPlay
                return r0
        }

        public final int getNumTracksToPlay() {
                r0 = this;
                int r0 = r0.numTracksToPlay
                return r0
        }

        public final androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> getPlayerQueueUpdateLiveData() {
                r0 = this;
                androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = r0.playerQueueUpdateLiveData
                return r0
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(p509z3.C7043f r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z3.F.a r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onCues(B3.c r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onCues(java.util.List r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(p509z3.C7052o r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int r1, boolean r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onEvents(p509z3.F r1, z3.F.b r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(p509z3.C7059w r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public void onMediaMetadataChanged(p509z3.y r10) {
                r9 = this;
                java.lang.String r0 = "metadata"
                kotlin.jvm.internal.l.g(r10, r0)
                android.os.Bundle r0 = r10.f87167J
                if (r0 != 0) goto La
                return
            La:
                int r1 = r9.populateNumTrackToPlayFromMeta(r10)
                r9.numTracksToPlay = r1
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r9.entity
                java.lang.String r2 = "com.apple.android.music.playback.metadata.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK"
                r3 = 0
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L20
                int r1 = r1.getContentType()
                if (r5 != r1) goto L20
                goto L2c
            L20:
                com.apple.android.music.mediaapi.models.MediaEntity r1 = r9.entity
                if (r1 == 0) goto L5f
                r6 = 27
                int r1 = r1.getContentType()
                if (r6 != r1) goto L5f
            L2c:
                androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r9.playerQueueUpdateLiveData
                kotlin.Pair r6 = new kotlin.Pair
                java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
                r6.<init>(r7, r8)
                r1.postValue(r6)
                com.apple.android.music.playback.SleepTimer r1 = r9.this$0
                J4.x r1 = r1.getMediaBrowser()
                if (r1 == 0) goto L4f
                z3.w r1 = r1.c()
                if (r1 == 0) goto L4f
                java.lang.String r1 = r1.f86989a
                goto L50
            L4f:
                r1 = r3
            L50:
                if (r0 == 0) goto L5d
                java.lang.String r6 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
                long r6 = r0.getLong(r6)
                java.lang.Long r6 = java.lang.Long.valueOf(r6)
                goto L8e
            L5d:
                r6 = r3
                goto L8e
            L5f:
                java.lang.Integer r1 = r10.f87182o
                if (r1 == 0) goto L68
                int r1 = r1.intValue()
                goto L69
            L68:
                r1 = r4
            L69:
                r9.trackNum = r1
                if (r0 == 0) goto L70
                r0.getBoolean(r2)
            L70:
                int r1 = r9.numTracksToPlay
                int r6 = r9.trackNum
                if (r1 < 0) goto L8c
                if (r6 <= 0) goto L8c
                androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r1 = r9.playerQueueUpdateLiveData
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                int r8 = r9.numTracksToPlay
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                r7.<init>(r6, r8)
                r1.postValue(r7)
            L8c:
                r1 = r3
                r6 = r1
            L8e:
                if (r0 == 0) goto L95
                boolean r0 = r0.getBoolean(r2, r4)
                goto L96
            L95:
                r0 = r4
            L96:
                if (r0 == 0) goto Lbe
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.entity
                if (r0 == 0) goto La5
                r2 = 3
                int r0 = r0.getContentType()
                if (r2 != r0) goto La5
                r0 = r5
                goto La6
            La5:
                r0 = r4
            La6:
                if (r0 != 0) goto Lb8
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.entity
                if (r0 == 0) goto Lb5
                r2 = 4
                int r0 = r0.getContentType()
                if (r2 != r0) goto Lb5
                r0 = r5
                goto Lb6
            Lb5:
                r0 = r4
            Lb6:
                if (r0 == 0) goto Lbe
            Lb8:
                com.apple.android.music.playback.SleepTimer r9 = r9.this$0
                r9.stopPlayback()
                return
            Lbe:
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r9.entity
                if (r0 == 0) goto Lca
                int r0 = r0.getContentType()
                if (r0 != r5) goto Lca
                r0 = r5
                goto Lcb
            Lca:
                r0 = r4
            Lcb:
                if (r0 == 0) goto L118
                boolean r10 = r9.isLastTrackPlaying
                if (r10 == 0) goto L115
                if (r1 == 0) goto Le3
                com.apple.android.music.mediaapi.models.MediaEntity r10 = r9.entity
                if (r10 == 0) goto Ldc
                java.lang.String r10 = r10.getId()
                goto Ldd
            Ldc:
                r10 = r3
            Ldd:
                boolean r10 = r1.equals(r10)
                if (r10 != 0) goto Lff
            Le3:
                if (r6 == 0) goto L100
                r0 = 0
                java.lang.Long r10 = java.lang.Long.valueOf(r0)
                boolean r10 = r6.equals(r10)
                if (r10 != 0) goto L100
                com.apple.android.music.mediaapi.models.MediaEntity r10 = r9.entity
                if (r10 == 0) goto Lf9
                java.lang.Long r3 = r10.getPersistentId()
            Lf9:
                boolean r10 = r6.equals(r3)
                if (r10 == 0) goto L100
            Lff:
                r4 = r5
            L100:
                if (r4 == 0) goto L10f
                int r10 = r9.repeatMode
                r0 = 2
                if (r10 == r0) goto L109
                if (r10 != r5) goto L142
            L109:
                com.apple.android.music.playback.SleepTimer r9 = r9.this$0
                r9.stopPlayback()
                return
            L10f:
                com.apple.android.music.playback.SleepTimer r9 = r9.this$0
                r9.stopPlayback()
                return
            L115:
                r9.isLastTrackPlaying = r5
                return
            L118:
                int r0 = r9.trackNum
                if (r0 != r5) goto L12b
                boolean r10 = r9.isLastTrackPlaying
                if (r10 == 0) goto L128
                r9.isLastTrackPlaying = r4
                com.apple.android.music.playback.SleepTimer r9 = r9.this$0
                r9.stopPlayback()
                return
            L128:
                r9.isLastTrackPlaying = r5
                return
            L12b:
                boolean r0 = r9.isContainerDifferent(r10)
                if (r0 == 0) goto L142
                com.apple.android.music.player.P r0 = com.apple.android.music.player.P.f46089a
                r0.getClass()
                com.apple.android.music.model.BaseContentItem r10 = com.apple.android.music.player.P.a(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r3 = C9.C1012e.i(r10)     // Catch: java.lang.Exception -> L13e
            L13e:
                if (r3 == 0) goto L142
                r9.entity = r3
            L142:
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMetadata(p509z3.z r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(p509z3.E r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public void onPlaybackStateChanged(int r2) {
                r1 = this;
                r0 = 1
                if (r2 != r0) goto Lb
                r2 = 0
                r1.isLastTrackPlaying = r2
                com.apple.android.music.playback.SleepTimer r1 = r1.this$0
                r1.cleanup()
            Lb:
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerError(p509z3.D r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(p509z3.D r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(p509z3.y r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        @java.lang.Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(z3.F.d r1, z3.F.d r2, int r3) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public void onRepeatModeChanged(int r1) {
                r0 = this;
                r0.repeatMode = r1
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int r1, int r2) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public void onTimelineChanged(p509z3.M r2, int r3) {
                r1 = this;
                java.lang.String r3 = "timeline"
                kotlin.jvm.internal.l.g(r2, r3)
                com.apple.android.music.playback.SleepTimer r2 = r1.this$0
                J4.x r2 = r2.getMediaBrowser()
                if (r2 == 0) goto L46
                int r2 = r1.populateNumTracksInAutoPlay(r2)
                r1.numTracksInAutoPlay = r2
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.entity
                if (r2 == 0) goto L1f
                r3 = 1
                int r2 = r2.getContentType()
                if (r3 != r2) goto L1f
                return
            L1f:
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r1.entity
                if (r2 == 0) goto L2c
                r3 = 27
                int r2 = r2.getContentType()
                if (r3 != r2) goto L2c
                return
            L2c:
                int r2 = r1.numTracksToPlay
                if (r2 < 0) goto L46
                androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r2 = r1.playerQueueUpdateLiveData
                kotlin.Pair r3 = new kotlin.Pair
                int r0 = r1.trackNum
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r1 = r1.numTracksToPlay
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r3.<init>(r0, r1)
                r2.postValue(r3)
            L46:
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(p509z3.P r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTracksChanged(p509z3.Q r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(p509z3.W r1) {
                r0 = this;
                return
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVolumeChanged(float r1) {
                r0 = this;
                return
        }

        public final void setEntity(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                r0 = this;
                r0.entity = r1
                return
        }

        public final void setNumTracksInAutoPlay(int r1) {
                r0 = this;
                r0.numTracksInAutoPlay = r1
                return
        }

        public final void setNumTracksToPlay(int r1) {
                r0 = this;
                r0.numTracksToPlay = r1
                return
        }
    }


    static {
            com.apple.android.music.playback.SleepTimer$Companion r0 = new com.apple.android.music.playback.SleepTimer$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.SleepTimer.Companion = r0
            r0 = 8
            com.apple.android.music.playback.SleepTimer.$stable = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.playback.SleepTimer.onFinishLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            com.apple.android.music.playback.SleepTimer.onTickLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            com.apple.android.music.playback.SleepTimer.onPlayerQueueLiveData = r0
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            com.apple.android.music.playback.SleepTimer.onSleepTimerSetLiveData = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable
            r0.<init>()
            com.apple.android.music.playback.SleepTimer.onSleepTimerEndedLiveData = r0
            return
    }

    private SleepTimer(android.app.Application r1) {
            r0 = this;
            r0.<init>()
            com.apple.android.music.common.actionsheet.d0$a r1 = com.apple.android.music.common.actionsheet.d0.a.TIMER_OFF
            r0.currentlySelectedOption = r1
            return
    }

    public /* synthetic */ SleepTimer(android.app.Application r1, kotlin.jvm.internal.C5263g r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ void access$connectMediaBrowser(com.apple.android.music.playback.SleepTimer r0) {
            r0.connectMediaBrowser()
            return
    }

    public static final /* synthetic */ com.apple.android.music.playback.SleepTimer access$getInstance$cp() {
            com.apple.android.music.playback.SleepTimer r0 = com.apple.android.music.playback.SleepTimer.instance
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.viewmodel.SingleLiveEventObservable access$getOnFinishLiveData$cp() {
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = com.apple.android.music.playback.SleepTimer.onFinishLiveData
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getOnPlayerQueueLiveData$cp() {
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = com.apple.android.music.playback.SleepTimer.onPlayerQueueLiveData
            return r0
    }

    public static final /* synthetic */ com.apple.android.music.viewmodel.SingleLiveEventObservable access$getOnSleepTimerEndedLiveData$cp() {
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r0 = com.apple.android.music.playback.SleepTimer.onSleepTimerEndedLiveData
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getOnSleepTimerSetLiveData$cp() {
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = com.apple.android.music.playback.SleepTimer.onSleepTimerSetLiveData
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getOnTickLiveData$cp() {
            androidx.lifecycle.MutableLiveData<java.lang.Long> r0 = com.apple.android.music.playback.SleepTimer.onTickLiveData
            return r0
    }

    public static final /* synthetic */ void access$setAppContext$cp(android.content.Context r0) {
            com.apple.android.music.playback.SleepTimer.appContext = r0
            return
    }

    public static final /* synthetic */ void access$setInstance$cp(com.apple.android.music.playback.SleepTimer r0) {
            com.apple.android.music.playback.SleepTimer.instance = r0
            return
    }

    public static final /* synthetic */ void access$setOnFinishLiveData$cp(com.apple.android.music.viewmodel.SingleLiveEventObservable r0) {
            com.apple.android.music.playback.SleepTimer.onFinishLiveData = r0
            return
    }

    public static final /* synthetic */ void access$setOnPlayerQueueLiveData$cp(androidx.lifecycle.MutableLiveData r0) {
            com.apple.android.music.playback.SleepTimer.onPlayerQueueLiveData = r0
            return
    }

    public static final /* synthetic */ void access$setOnSleepTimerEndedLiveData$cp(com.apple.android.music.viewmodel.SingleLiveEventObservable r0) {
            com.apple.android.music.playback.SleepTimer.onSleepTimerEndedLiveData = r0
            return
    }

    public static final /* synthetic */ void access$setOnSleepTimerSetLiveData$cp(androidx.lifecycle.MutableLiveData r0) {
            com.apple.android.music.playback.SleepTimer.onSleepTimerSetLiveData = r0
            return
    }

    public static final /* synthetic */ void access$setOnTickLiveData$cp(androidx.lifecycle.MutableLiveData r0) {
            com.apple.android.music.playback.SleepTimer.onTickLiveData = r0
            return
    }

    private final void connectMediaBrowser() {
            r2 = this;
            p182ia.a.a(r2)
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L18
            J4.B$b r0 = r0.f7996c
            boolean r0 = r0.k()
            r1 = 1
            if (r0 != r1) goto L18
            J4.x r0 = p182ia.a.f59746f
            if (r0 == 0) goto L17
            r2.onBrowserConnected(r0)
        L17:
            return
        L18:
            p182ia.a.b()
            return
    }

    public static final com.apple.android.music.playback.SleepTimer getInstance(android.app.Application r1) {
            com.apple.android.music.playback.SleepTimer$Companion r0 = com.apple.android.music.playback.SleepTimer.Companion
            com.apple.android.music.playback.SleepTimer r1 = r0.getInstance(r1)
            return r1
    }

    public final void cleanup() {
            r2 = this;
            android.os.CountDownTimer r0 = com.apple.android.music.playback.SleepTimer.timer
            J4.x r1 = r2.getMediaBrowser()
            java.util.Objects.toString(r0)
            java.util.Objects.toString(r1)
            android.os.CountDownTimer r0 = com.apple.android.music.playback.SleepTimer.timer
            r1 = 0
            if (r0 == 0) goto L18
            if (r0 == 0) goto L16
            r0.cancel()
        L16:
            com.apple.android.music.playback.SleepTimer.timer = r1
        L18:
            com.apple.android.music.playback.SleepTimer$PredefinedTimerListener r0 = r2.timeBasedTimerListener
            if (r0 == 0) goto L21
            com.apple.android.music.player.C3890e.G(r0)
            r2.timeBasedTimerListener = r1
        L21:
            com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener r0 = r2.contentBasedTimerListener
            if (r0 == 0) goto L2a
            com.apple.android.music.player.C3890e.G(r0)
            r2.contentBasedTimerListener = r1
        L2a:
            com.apple.android.music.common.actionsheet.d0$a r0 = com.apple.android.music.common.actionsheet.d0.a.TIMER_OFF
            r2.currentlySelectedOption = r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable<java.lang.Boolean> r2 = com.apple.android.music.playback.SleepTimer.onSleepTimerEndedLiveData
            boolean r0 = com.apple.android.music.playback.SleepTimer.isSleepTimerSet
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r2.postEvent(r0)
            r2 = 0
            com.apple.android.music.playback.SleepTimer.isSleepTimerSet = r2
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = com.apple.android.music.playback.SleepTimer.onSleepTimerSetLiveData
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.postValue(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Long> r2 = com.apple.android.music.playback.SleepTimer.onTickLiveData
            r2.setValue(r1)
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r2 = com.apple.android.music.playback.SleepTimer.onPlayerQueueLiveData
            r2.setValue(r1)
            return
    }

    public final com.apple.android.music.common.actionsheet.d0.a getCurrentlySelectedOption() {
            r0 = this;
            com.apple.android.music.common.actionsheet.d0$a r0 = r0.currentlySelectedOption
            return r0
    }

    @Override // ia.a.c
    public /* bridge */ /* synthetic */ J4.C1483x getMediaBrowser() {
            r0 = this;
            J4.x r0 = super.getMediaBrowser()
            return r0
    }

    public final boolean isSleepTimerSet() {
            r0 = this;
            boolean r0 = com.apple.android.music.playback.SleepTimer.isSleepTimerSet
            return r0
    }

    @Override // p182ia.a.InterfaceC0705a
    public void onBrowserConnected(J4.C1483x r1) {
            r0 = this;
            java.lang.String r0 = "mediaBrowser"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // p182ia.a.InterfaceC0705a
    public /* bridge */ /* synthetic */ void onConnectionFailed() {
            r0 = this;
            return
    }

    public final void setCurrentlySelectedOption(com.apple.android.music.common.actionsheet.d0.a r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.currentlySelectedOption = r2
            return
    }

    public final void setTimer(long r3) {
            r2 = this;
            boolean r0 = com.apple.android.music.playback.SleepTimer.isSleepTimerSet
            if (r0 == 0) goto L7
            r2.cleanup()
        L7:
            J4.x r0 = r2.getMediaBrowser()
            if (r0 == 0) goto L33
            J4.B$b r0 = r0.f7996c
            boolean r0 = r0.k()
            r1 = 1
            if (r0 != r1) goto L33
            com.apple.android.music.playback.SleepTimer$PredefinedTimerListener r0 = new com.apple.android.music.playback.SleepTimer$PredefinedTimerListener     // Catch: java.lang.Exception -> L20
            r0.<init>(r2)     // Catch: java.lang.Exception -> L20
            com.apple.android.music.player.C3890e.E(r0)     // Catch: java.lang.Exception -> L20
            r2.timeBasedTimerListener = r0     // Catch: java.lang.Exception -> L20
        L20:
            com.apple.android.music.playback.SleepTimer$setTimer$2 r0 = new com.apple.android.music.playback.SleepTimer$setTimer$2
            r0.<init>(r3, r2)
            com.apple.android.music.playback.SleepTimer.timer = r0
            r0.start()
            com.apple.android.music.playback.SleepTimer.isSleepTimerSet = r1
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = com.apple.android.music.playback.SleepTimer.onSleepTimerSetLiveData
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.postValue(r3)
        L33:
            return
    }

    public final void setTimerEndofEntity(com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r3 = this;
            boolean r0 = com.apple.android.music.playback.SleepTimer.isSleepTimerSet
            if (r0 == 0) goto L7
            r3.cleanup()
        L7:
            J4.x r0 = r3.getMediaBrowser()
            if (r0 == 0) goto L70
            J4.B$b r0 = r0.f7996c
            boolean r0 = r0.k()
            r1 = 1
            if (r0 != r1) goto L70
            com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener r0 = new com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener     // Catch: java.lang.Exception -> L70
            androidx.lifecycle.MutableLiveData<kotlin.Pair<java.lang.Integer, java.lang.Integer>> r2 = com.apple.android.music.playback.SleepTimer.onPlayerQueueLiveData     // Catch: java.lang.Exception -> L70
            r0.<init>(r3, r4, r2)     // Catch: java.lang.Exception -> L70
            com.apple.android.music.player.C3890e.E(r0)     // Catch: java.lang.Exception -> L70
            r3.contentBasedTimerListener = r0     // Catch: java.lang.Exception -> L70
            com.apple.android.music.playback.SleepTimer.isSleepTimerSet = r1     // Catch: java.lang.Exception -> L70
            J4.x r4 = r3.getMediaBrowser()     // Catch: java.lang.Exception -> L70
            if (r4 == 0) goto L65
            com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener r0 = r3.contentBasedTimerListener     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L3b
            z3.M r1 = r4.getCurrentTimeline()     // Catch: java.lang.Exception -> L70
            java.lang.String r2 = "getCurrentTimeline(...)"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Exception -> L70
            r2 = 0
            r0.onTimelineChanged(r1, r2)     // Catch: java.lang.Exception -> L70
        L3b:
            z3.w r0 = r4.c()     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L4f
            com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener r1 = r3.contentBasedTimerListener     // Catch: java.lang.Exception -> L70
            if (r1 == 0) goto L4f
            z3.y r0 = r0.f86992d     // Catch: java.lang.Exception -> L70
            java.lang.String r2 = "mediaMetadata"
            kotlin.jvm.internal.l.f(r0, r2)     // Catch: java.lang.Exception -> L70
            r1.onMediaMetadataChanged(r0)     // Catch: java.lang.Exception -> L70
        L4f:
            com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener r0 = r3.contentBasedTimerListener     // Catch: java.lang.Exception -> L70
            if (r0 == 0) goto L5a
            int r1 = r4.getPlaybackState()     // Catch: java.lang.Exception -> L70
            r0.onPlaybackStateChanged(r1)     // Catch: java.lang.Exception -> L70
        L5a:
            com.apple.android.music.playback.SleepTimer$TimerMediaControllerListener r3 = r3.contentBasedTimerListener     // Catch: java.lang.Exception -> L70
            if (r3 == 0) goto L65
            int r4 = r4.getRepeatMode()     // Catch: java.lang.Exception -> L70
            r3.onRepeatModeChanged(r4)     // Catch: java.lang.Exception -> L70
        L65:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = com.apple.android.music.playback.SleepTimer.onSleepTimerSetLiveData     // Catch: java.lang.Exception -> L70
            boolean r4 = com.apple.android.music.playback.SleepTimer.isSleepTimerSet     // Catch: java.lang.Exception -> L70
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Exception -> L70
            r3.postValue(r4)     // Catch: java.lang.Exception -> L70
        L70:
            return
    }

    public final void stopPlayback() {
            r4 = this;
            J4.x r0 = r4.getMediaBrowser()
            if (r0 != 0) goto La
            r4.cleanup()
            return
        La:
            java.lang.String r0 = "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON_ARGUMENT1"
            r1 = 1
            android.os.Bundle r0 = F9.f.b(r1, r0)
            J4.x r1 = r4.getMediaBrowser()
            if (r1 == 0) goto L21
            J4.r4 r2 = new J4.r4
            java.lang.String r3 = "com.apple.android.music.playback.command.COMMAND_SET_PAUSE_REASON"
            r2.<init>(r3, r0)
            r1.q0(r2, r0)
        L21:
            J4.x r0 = r4.getMediaBrowser()
            if (r0 == 0) goto L2a
            r0.pause()
        L2a:
            r4.cleanup()
            return
    }
}
