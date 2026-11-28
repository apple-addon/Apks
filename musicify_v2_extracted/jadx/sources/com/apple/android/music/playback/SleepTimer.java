package com.apple.android.music.playback;

import B3.c;
import F9.f;
import J4.C1483x;
import J4.r4;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.CountDownTimer;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.actionsheet.d0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p182ia.a;
import p509z3.C7043f;
import p509z3.C7052o;
import p509z3.C7059w;
import p509z3.D;
import p509z3.E;
import p509z3.F;
import p509z3.M;
import p509z3.P;
import p509z3.Q;
import p509z3.W;
import p509z3.y;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0003()*B\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0007¢\u0006\u0004\b\u0016\u0010\tJ\r\u0010\u0017\u001a\u00020\u0007¢\u0006\u0004\b\u0017\u0010\tJ\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001c\u001a\b\u0018\u00010\u001bR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\b\u0018\u00010\u001eR\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer;", "Lia/a$a;", "Lia/a$c;", "Landroid/app/Application;", "applicationContext", "<init>", "(Landroid/app/Application;)V", "", "connectMediaBrowser", "()V", "LJ4/x;", "mediaBrowser", "onBrowserConnected", "(LJ4/x;)V", "", "timerLength", "setTimer", "(J)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "setTimerEndofEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "stopPlayback", "cleanup", "", "isSleepTimerSet", "()Z", "Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;", "timeBasedTimerListener", "Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;", "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;", "contentBasedTimerListener", "Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;", "Lcom/apple/android/music/common/actionsheet/d0$a;", "currentlySelectedOption", "Lcom/apple/android/music/common/actionsheet/d0$a;", "getCurrentlySelectedOption", "()Lcom/apple/android/music/common/actionsheet/d0$a;", "setCurrentlySelectedOption", "(Lcom/apple/android/music/common/actionsheet/d0$a;)V", "Companion", "TimerMediaControllerListener", "PredefinedTimerListener", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SleepTimer implements a.InterfaceC0705a, a.c {
    private static Context appContext;
    private static volatile SleepTimer instance;
    private static boolean isSleepTimerSet;
    private static CountDownTimer timer;
    private TimerMediaControllerListener contentBasedTimerListener;
    private d0.a currentlySelectedOption;
    private PredefinedTimerListener timeBasedTimerListener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static SingleLiveEventObservable<Boolean> onFinishLiveData = new SingleLiveEventObservable<>();
    private static MutableLiveData<Long> onTickLiveData = new MutableLiveData<>();
    private static MutableLiveData<Pair<Integer, Integer>> onPlayerQueueLiveData = new MutableLiveData<>();
    private static MutableLiveData<Boolean> onSleepTimerSetLiveData = new MutableLiveData<>();
    private static SingleLiveEventObservable<Boolean> onSleepTimerEndedLiveData = new SingleLiveEventObservable<>();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0019\"\u0004\b \u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR \u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer$Companion;", "", "<init>", "()V", "instance", "Lcom/apple/android/music/playback/SleepTimer;", "appContext", "Landroid/content/Context;", "timer", "Landroid/os/CountDownTimer;", "isSleepTimerSet", "", "getInstance", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "onFinishLiveData", "Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "getOnFinishLiveData", "()Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;", "setOnFinishLiveData", "(Lcom/apple/android/music/viewmodel/SingleLiveEventObservable;)V", "onTickLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getOnTickLiveData", "()Landroidx/lifecycle/MutableLiveData;", "setOnTickLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "onPlayerQueueLiveData", "Lkotlin/Pair;", "", "getOnPlayerQueueLiveData", "setOnPlayerQueueLiveData", "onSleepTimerSetLiveData", "getOnSleepTimerSetLiveData", "setOnSleepTimerSetLiveData", "onSleepTimerEndedLiveData", "getOnSleepTimerEndedLiveData", "setOnSleepTimerEndedLiveData", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final SleepTimer getInstance(Application application) {
            l.g(application, "application");
            SleepTimer sleepTimer = SleepTimer.instance;
            if (sleepTimer == null) {
                synchronized (this) {
                    SleepTimer.appContext = application;
                    sleepTimer = SleepTimer.instance;
                    if (sleepTimer == null) {
                        sleepTimer = new SleepTimer(application, null);
                        sleepTimer.connectMediaBrowser();
                    }
                }
            }
            SleepTimer.instance = sleepTimer;
            SleepTimer sleepTimer2 = SleepTimer.instance;
            l.d(sleepTimer2);
            return sleepTimer2;
        }

        public final SingleLiveEventObservable<Boolean> getOnFinishLiveData() {
            return SleepTimer.onFinishLiveData;
        }

        public final MutableLiveData<Pair<Integer, Integer>> getOnPlayerQueueLiveData() {
            return SleepTimer.onPlayerQueueLiveData;
        }

        public final SingleLiveEventObservable<Boolean> getOnSleepTimerEndedLiveData() {
            return SleepTimer.onSleepTimerEndedLiveData;
        }

        public final MutableLiveData<Boolean> getOnSleepTimerSetLiveData() {
            return SleepTimer.onSleepTimerSetLiveData;
        }

        public final MutableLiveData<Long> getOnTickLiveData() {
            return SleepTimer.onTickLiveData;
        }

        public final void setOnFinishLiveData(SingleLiveEventObservable<Boolean> singleLiveEventObservable) {
            l.g(singleLiveEventObservable, "<set-?>");
            SleepTimer.onFinishLiveData = singleLiveEventObservable;
        }

        public final void setOnPlayerQueueLiveData(MutableLiveData<Pair<Integer, Integer>> mutableLiveData) {
            l.g(mutableLiveData, "<set-?>");
            SleepTimer.onPlayerQueueLiveData = mutableLiveData;
        }

        public final void setOnSleepTimerEndedLiveData(SingleLiveEventObservable<Boolean> singleLiveEventObservable) {
            l.g(singleLiveEventObservable, "<set-?>");
            SleepTimer.onSleepTimerEndedLiveData = singleLiveEventObservable;
        }

        public final void setOnSleepTimerSetLiveData(MutableLiveData<Boolean> mutableLiveData) {
            l.g(mutableLiveData, "<set-?>");
            SleepTimer.onSleepTimerSetLiveData = mutableLiveData;
        }

        public final void setOnTickLiveData(MutableLiveData<Long> mutableLiveData) {
            l.g(mutableLiveData, "<set-?>");
            SleepTimer.onTickLiveData = mutableLiveData;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer$PredefinedTimerListener;", "Lz3/F$c;", "<init>", "(Lcom/apple/android/music/playback/SleepTimer;)V", "", "state", "", "onPlaybackStateChanged", "(I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class PredefinedTimerListener implements F.c {
        public PredefinedTimerListener() {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onCues(c cVar) {
        }

        @Override // z3.F.c
        public void onPlaybackStateChanged(int state) {
            if (state == 1) {
                SleepTimer.this.cleanup();
            }
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(F.d dVar, F.d dVar2, int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C7043f c7043f) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(F.a aVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C7052o c7052o) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMediaMetadataChanged(y yVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMetadata(z zVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(E e10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerError(D d10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(D d10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(y yVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(P p8) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTracksChanged(Q q2) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(W w) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onEvents(F f10, F.b bVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(C7059w c7059w, int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTimelineChanged(M m10, int i10) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010!R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R+\u0010\u0007\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010)R\"\u0010*\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u001dR\"\u0010/\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010-\"\u0004\b1\u0010\u001dR\u0014\u00103\u001a\u0002028\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00105\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010+R\u0016\u0010\u001e\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+¨\u00068"}, d2 = {"Lcom/apple/android/music/playback/SleepTimer$TimerMediaControllerListener;", "Lz3/F$c;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "entity", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Pair;", "", "playerQueueUpdateLiveData", "<init>", "(Lcom/apple/android/music/playback/SleepTimer;Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroidx/lifecycle/MutableLiveData;)V", "Lz3/y;", TtmlNode.TAG_METADATA, "", "isContainerDifferent", "(Lz3/y;)Z", "populateNumTrackToPlayFromMeta", "(Lz3/y;)I", "LJ4/x;", "mediaBrowser", "populateNumTracksInAutoPlay", "(LJ4/x;)I", "Lz3/M;", "timeline", "reason", "", "onTimelineChanged", "(Lz3/M;I)V", "state", "onPlaybackStateChanged", "(I)V", "repeatMode", "onRepeatModeChanged", "onMediaMetadataChanged", "(Lz3/y;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEntity", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/MutableLiveData;", "getPlayerQueueUpdateLiveData", "()Landroidx/lifecycle/MutableLiveData;", "numTracksToPlay", "I", "getNumTracksToPlay", "()I", "setNumTracksToPlay", "numTracksInAutoPlay", "getNumTracksInAutoPlay", "setNumTracksInAutoPlay", "", "TAG", "Ljava/lang/String;", "isLastTrackPlaying", "Z", "trackNum", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class TimerMediaControllerListener implements F.c {
        private final String TAG;
        private MediaEntity entity;
        private boolean isLastTrackPlaying;
        private int numTracksInAutoPlay;
        private int numTracksToPlay;
        private final MutableLiveData<Pair<Integer, Integer>> playerQueueUpdateLiveData;
        private int repeatMode;
        final /* synthetic */ SleepTimer this$0;
        private int trackNum;

        public TimerMediaControllerListener(SleepTimer sleepTimer, MediaEntity mediaEntity, MutableLiveData<Pair<Integer, Integer>> playerQueueUpdateLiveData) {
            l.g(playerQueueUpdateLiveData, "playerQueueUpdateLiveData");
            this.this$0 = sleepTimer;
            this.entity = mediaEntity;
            this.playerQueueUpdateLiveData = playerQueueUpdateLiveData;
            this.numTracksToPlay = -1;
            this.numTracksInAutoPlay = -1;
            this.TAG = "TimerCallback";
        }

        private final boolean isContainerDifferent(y metadata) {
            MediaEntity mediaEntity;
            String id2;
            MediaEntity mediaEntity2;
            Long persistentId;
            Bundle bundle = metadata.f87167J;
            Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_PERSISTENT_ID)) : null;
            Bundle bundle2 = metadata.f87167J;
            String string = bundle2 != null ? bundle2.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID) : null;
            MediaEntity mediaEntity3 = this.entity;
            if ((mediaEntity3 != null ? mediaEntity3.getPersistentId() : null) != null && (mediaEntity2 = this.entity) != null && (persistentId = mediaEntity2.getPersistentId()) != null && persistentId.equals(lValueOf)) {
                return false;
            }
            MediaEntity mediaEntity4 = this.entity;
            return (mediaEntity4 != null ? mediaEntity4.getId() : null) == null || (mediaEntity = this.entity) == null || (id2 = mediaEntity.getId()) == null || !id2.equals(string);
        }

        private final int populateNumTrackToPlayFromMeta(y metadata) {
            Integer num = metadata.f87182o;
            this.trackNum = num != null ? num.intValue() : 0;
            Integer num2 = metadata.f87183p;
            return ((num2 != null ? num2.intValue() : 0) - this.trackNum) - (this.numTracksInAutoPlay - 1);
        }

        private final int populateNumTracksInAutoPlay(C1483x mediaBrowser) {
            int i10 = 0;
            for (int iF = mediaBrowser.f() - 1; -1 < iF; iF--) {
                C7059w c7059w = mediaBrowser.getCurrentTimeline().m(iF, mediaBrowser.f7994a, 0L).f86534c;
                l.f(c7059w, "getMediaItemAt(...)");
                Bundle bundle = c7059w.f86992d.f87167J;
                if (!(bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK, false) : false)) {
                    break;
                }
                i10++;
            }
            return i10;
        }

        public final MediaEntity getEntity() {
            return this.entity;
        }

        public final int getNumTracksInAutoPlay() {
            return this.numTracksInAutoPlay;
        }

        public final int getNumTracksToPlay() {
            return this.numTracksToPlay;
        }

        public final MutableLiveData<Pair<Integer, Integer>> getPlayerQueueUpdateLiveData() {
            return this.playerQueueUpdateLiveData;
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onCues(c cVar) {
        }

        /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
        /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
        /* JADX WARN: Code duplicated, block: B:79:0x00ff  */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00b6, code lost:
        
            if ((r0 != null && 4 == r0.getContentType()) != false) goto L53;
         */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // z3.F.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onMediaMetadataChanged(p509z3.y r10) {
            /*
                Method dump skipped, instruction units count: 323
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.playback.SleepTimer.TimerMediaControllerListener.onMediaMetadataChanged(z3.y):void");
        }

        @Override // z3.F.c
        public void onPlaybackStateChanged(int state) {
            if (state == 1) {
                this.isLastTrackPlaying = false;
                this.this$0.cleanup();
            }
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
        }

        @Override // z3.F.c
        public void onRepeatModeChanged(int repeatMode) {
            this.repeatMode = repeatMode;
        }

        @Override // z3.F.c
        public void onTimelineChanged(M timeline, int reason) {
            l.g(timeline, "timeline");
            C1483x mediaBrowser = this.this$0.getMediaBrowser();
            if (mediaBrowser != null) {
                this.numTracksInAutoPlay = populateNumTracksInAutoPlay(mediaBrowser);
                MediaEntity mediaEntity = this.entity;
                if (mediaEntity == null || 1 != mediaEntity.getContentType()) {
                    MediaEntity mediaEntity2 = this.entity;
                    if ((mediaEntity2 == null || 27 != mediaEntity2.getContentType()) && this.numTracksToPlay >= 0) {
                        this.playerQueueUpdateLiveData.postValue(new Pair<>(Integer.valueOf(this.trackNum), Integer.valueOf(this.numTracksToPlay)));
                    }
                }
            }
        }

        public final void setEntity(MediaEntity mediaEntity) {
            this.entity = mediaEntity;
        }

        public final void setNumTracksInAutoPlay(int i10) {
            this.numTracksInAutoPlay = i10;
        }

        public final void setNumTracksToPlay(int i10) {
            this.numTracksToPlay = i10;
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onCues(List list) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPositionDiscontinuity(F.d dVar, F.d dVar2, int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C7043f c7043f) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(F.a aVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C7052o c7052o) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z10) {
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMetadata(z zVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(E e10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerError(D d10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayerErrorChanged(D d10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(y yVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(P p8) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onTracksChanged(Q q2) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVideoSizeChanged(W w) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onVolumeChanged(float f10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onEvents(F f10, F.b bVar) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onMediaItemTransition(C7059w c7059w, int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z10, int i10) {
        }

        @Override // z3.F.c
        @Deprecated
        public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z10, int i10) {
        }

        @Override // z3.F.c
        public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
        }
    }

    public /* synthetic */ SleepTimer(Application application, C5263g c5263g) {
        this(application);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connectMediaBrowser() {
        a.a(this);
        C1483x c1483x = a.f59746f;
        if (c1483x == null || !c1483x.f7996c.k()) {
            a.b();
            return;
        }
        C1483x c1483x2 = a.f59746f;
        if (c1483x2 != null) {
            onBrowserConnected(c1483x2);
        }
    }

    public static final SleepTimer getInstance(Application application) {
        return INSTANCE.getInstance(application);
    }

    public final void cleanup() {
        CountDownTimer countDownTimer = timer;
        C1483x mediaBrowser = getMediaBrowser();
        Objects.toString(countDownTimer);
        Objects.toString(mediaBrowser);
        CountDownTimer countDownTimer2 = timer;
        if (countDownTimer2 != null) {
            if (countDownTimer2 != null) {
                countDownTimer2.cancel();
            }
            timer = null;
        }
        PredefinedTimerListener predefinedTimerListener = this.timeBasedTimerListener;
        if (predefinedTimerListener != null) {
            C3890e.G(predefinedTimerListener);
            this.timeBasedTimerListener = null;
        }
        TimerMediaControllerListener timerMediaControllerListener = this.contentBasedTimerListener;
        if (timerMediaControllerListener != null) {
            C3890e.G(timerMediaControllerListener);
            this.contentBasedTimerListener = null;
        }
        this.currentlySelectedOption = d0.a.TIMER_OFF;
        onSleepTimerEndedLiveData.postEvent(Boolean.valueOf(isSleepTimerSet));
        isSleepTimerSet = false;
        onSleepTimerSetLiveData.postValue(false);
        onTickLiveData.setValue(null);
        onPlayerQueueLiveData.setValue(null);
    }

    public final d0.a getCurrentlySelectedOption() {
        return this.currentlySelectedOption;
    }

    @Override // ia.a.c
    public /* bridge */ /* synthetic */ C1483x getMediaBrowser() {
        return super.getMediaBrowser();
    }

    public final boolean isSleepTimerSet() {
        return isSleepTimerSet;
    }

    @Override // p182ia.a.InterfaceC0705a
    public void onBrowserConnected(C1483x mediaBrowser) {
        l.g(mediaBrowser, "mediaBrowser");
    }

    public final void setCurrentlySelectedOption(d0.a aVar) {
        l.g(aVar, "<set-?>");
        this.currentlySelectedOption = aVar;
    }

    public final void setTimer(long timerLength) {
        if (isSleepTimerSet) {
            cleanup();
        }
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || !mediaBrowser.f7996c.k()) {
            return;
        }
        try {
            PredefinedTimerListener predefinedTimerListener = new PredefinedTimerListener();
            C3890e.E(predefinedTimerListener);
            this.timeBasedTimerListener = predefinedTimerListener;
        } catch (Exception unused) {
        }
        CountDownTimer countDownTimer = new CountDownTimer(timerLength) { // from class: com.apple.android.music.playback.SleepTimer.setTimer.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                SleepTimer.INSTANCE.getOnFinishLiveData().postEvent(Boolean.TRUE);
                this.stopPlayback();
            }

            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                SleepTimer.INSTANCE.getOnTickLiveData().postValue(Long.valueOf(millisUntilFinished));
            }
        };
        timer = countDownTimer;
        countDownTimer.start();
        isSleepTimerSet = true;
        onSleepTimerSetLiveData.postValue(Boolean.TRUE);
    }

    public final void setTimerEndofEntity(MediaEntity entity) {
        TimerMediaControllerListener timerMediaControllerListener;
        if (isSleepTimerSet) {
            cleanup();
        }
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || !mediaBrowser.f7996c.k()) {
            return;
        }
        try {
            TimerMediaControllerListener timerMediaControllerListener2 = new TimerMediaControllerListener(this, entity, onPlayerQueueLiveData);
            C3890e.E(timerMediaControllerListener2);
            this.contentBasedTimerListener = timerMediaControllerListener2;
            isSleepTimerSet = true;
            C1483x mediaBrowser2 = getMediaBrowser();
            if (mediaBrowser2 != null) {
                TimerMediaControllerListener timerMediaControllerListener3 = this.contentBasedTimerListener;
                if (timerMediaControllerListener3 != null) {
                    M currentTimeline = mediaBrowser2.getCurrentTimeline();
                    l.f(currentTimeline, "getCurrentTimeline(...)");
                    timerMediaControllerListener3.onTimelineChanged(currentTimeline, 0);
                }
                C7059w c7059wC = mediaBrowser2.c();
                if (c7059wC != null && (timerMediaControllerListener = this.contentBasedTimerListener) != null) {
                    y mediaMetadata = c7059wC.f86992d;
                    l.f(mediaMetadata, "mediaMetadata");
                    timerMediaControllerListener.onMediaMetadataChanged(mediaMetadata);
                }
                TimerMediaControllerListener timerMediaControllerListener4 = this.contentBasedTimerListener;
                if (timerMediaControllerListener4 != null) {
                    timerMediaControllerListener4.onPlaybackStateChanged(mediaBrowser2.getPlaybackState());
                }
                TimerMediaControllerListener timerMediaControllerListener5 = this.contentBasedTimerListener;
                if (timerMediaControllerListener5 != null) {
                    timerMediaControllerListener5.onRepeatModeChanged(mediaBrowser2.getRepeatMode());
                }
            }
            onSleepTimerSetLiveData.postValue(Boolean.valueOf(isSleepTimerSet));
        } catch (Exception unused) {
        }
    }

    public final void stopPlayback() {
        if (getMediaBrowser() == null) {
            cleanup();
            return;
        }
        Bundle bundleB = f.b(1, MediaSessionConstants.COMMAND_SET_PAUSE_REASON_ARGUMENT1);
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.q0(new r4(MediaSessionConstants.COMMAND_SET_PAUSE_REASON, bundleB), bundleB);
        }
        C1483x mediaBrowser2 = getMediaBrowser();
        if (mediaBrowser2 != null) {
            mediaBrowser2.pause();
        }
        cleanup();
    }

    private SleepTimer(Application application) {
        this.currentlySelectedOption = d0.a.TIMER_OFF;
    }

    @Override // p182ia.a.InterfaceC0705a
    public /* bridge */ /* synthetic */ void onConnectionFailed() {
    }
}
