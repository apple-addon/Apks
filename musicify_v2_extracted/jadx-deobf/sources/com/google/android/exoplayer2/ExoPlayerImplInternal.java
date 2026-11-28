package com.google.android.exoplayer2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.HandlerWrapper;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Supplier;
import p195J3.C2446B;
import p195J3.C2495e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ExoPlayerImplInternal implements Handler.Callback, MediaPeriod.Callback, TrackSelector.InvalidationListener, MediaSource.MediaSourceCaller, DefaultMediaClock.PlaybackParameterListener, PlayerMessage.Sender {
    private static final int ACTIVE_INTERVAL_MS = 10;
    private static final int IDLE_INTERVAL_MS = 1000;
    private static final int MSG_DO_SOME_WORK = 2;
    private static final int MSG_INVALIDATE_NON_PLAYING_PERIOD_QUEUE = 51;
    private static final int MSG_INVALIDATE_PERIOD_QUEUE = 50;
    private static final int MSG_PERIOD_PREPARED = 9;
    public static final int MSG_PLAYBACK_INFO_CHANGED = 0;
    public static final int MSG_PLAYBACK_PARAMETERS_CHANGED = 1;
    private static final int MSG_PLAYBACK_PARAMETERS_CHANGED_INTERNAL = 17;
    private static final int MSG_PREPARE = 0;
    private static final int MSG_REFRESH_SOURCE_INFO = 8;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 15;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 16;
    private static final int MSG_SET_FOREGROUND_MODE = 14;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_REPEAT_MODE = 12;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 13;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 10;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 11;
    private static final String TAG = "ExoPlayerImplInternal";
    private final AudioFadeControl audioFadeControl;
    private final long backBufferDurationUs;
    private final BandwidthMeter bandwidthMeter;
    private final Clock clock;
    private boolean deliverPendingMessageAtStartPositionRequired;
    private final TrackSelectorResult emptyTrackSelectorResult;
    private Renderer[] enabledRenderers;
    private final Handler eventHandler;
    private boolean foregroundMode;
    private final HandlerWrapper handler;
    private final HandlerThread internalPlaybackThread;
    private final LoadControl loadControl;
    private final DefaultMediaClock mediaClock;
    private MediaSource mediaSource;
    private int nextPendingMessageIndex;
    private SeekPosition pendingInitialSeekPosition;
    private final ArrayList<PendingMessageInfo> pendingMessages;
    private int pendingPrepareCount;
    private final Timeline.Period period;
    private boolean playWhenReady;
    private PlaybackInfo playbackInfo;
    private boolean rebuffering;
    private boolean released;
    private final RendererCapabilities[] rendererCapabilities;
    private long rendererPositionUs;
    private final Renderer[] renderers;
    private int repeatMode;
    private final boolean retainBackBufferFromKeyframe;
    private boolean shouldContinueLoading;
    private boolean shouldDisplayFadeInMetadata;
    private boolean shouldStartCrossFade;
    private boolean shuffleModeEnabled;
    private final TrackSelector trackSelector;
    private final Timeline.Window window;
    long DEFAULT_RELEASE_TIMEOUT_MS = 500;
    private final long CROSSFADE_DURATION = 10000000;
    private final int CROSSFADE_MODE = 3;
    private final int CROSSFADE_LOGBASE = 2;
    private final int CROSSFADE_POWBASE = 10;
    private final MediaPeriodQueue queue = new MediaPeriodQueue();
    private SeekParameters seekParameters = SeekParameters.DEFAULT;
    private final PlaybackInfoUpdate playbackInfoUpdate = new PlaybackInfoUpdate();

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaSourceRefreshInfo {
        public final MediaSource source;
        public final Timeline timeline;

        public MediaSourceRefreshInfo(MediaSource mediaSource, Timeline timeline) {
            this.source = mediaSource;
            this.timeline = timeline;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {
        public final PlayerMessage message;
        public int resolvedPeriodIndex;
        public long resolvedPeriodTimeUs;
        public Object resolvedPeriodUid;

        public PendingMessageInfo(PlayerMessage playerMessage) {
            this.message = playerMessage;
        }

        public void setResolvedPosition(int i10, long j10, Object obj) {
            this.resolvedPeriodIndex = i10;
            this.resolvedPeriodTimeUs = j10;
            this.resolvedPeriodUid = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(PendingMessageInfo pendingMessageInfo) {
            Object obj = this.resolvedPeriodUid;
            if ((obj == null) != (pendingMessageInfo.resolvedPeriodUid == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i10 = this.resolvedPeriodIndex - pendingMessageInfo.resolvedPeriodIndex;
            return i10 != 0 ? i10 : Util.compareLong(this.resolvedPeriodTimeUs, pendingMessageInfo.resolvedPeriodTimeUs);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class PlaybackInfoUpdate {
        private int discontinuityReason;
        private PlaybackInfo lastPlaybackInfo;
        private int operationAcks;
        private boolean positionDiscontinuity;

        private PlaybackInfoUpdate() {
        }

        public boolean hasPendingUpdate(PlaybackInfo playbackInfo) {
            if (playbackInfo != this.lastPlaybackInfo) {
                StringBuilder sb2 = new StringBuilder("hasPendingUpdate() oldState: ");
                PlaybackInfo playbackInfo2 = this.lastPlaybackInfo;
                sb2.append(playbackInfo2 != null ? Integer.valueOf(playbackInfo2.playbackState) : "null");
                sb2.append(" newState: ");
                sb2.append(playbackInfo.playbackState);
                Log.m20250d(ExoPlayerImplInternal.TAG, sb2.toString());
            }
            if (this.operationAcks > 0) {
                Log.m20250d(ExoPlayerImplInternal.TAG, "hasPendingUpdate() operationAcks: " + this.operationAcks);
            }
            if (this.positionDiscontinuity) {
                Log.m20250d(ExoPlayerImplInternal.TAG, "hasPendingUpdate() positionDiscontinuity: " + this.positionDiscontinuity);
            }
            return playbackInfo != this.lastPlaybackInfo || this.operationAcks > 0 || this.positionDiscontinuity;
        }

        public void incrementPendingOperationAcks(int i10) {
            this.operationAcks += i10;
        }

        public void reset(PlaybackInfo playbackInfo) {
            this.lastPlaybackInfo = playbackInfo;
            this.operationAcks = 0;
            this.positionDiscontinuity = false;
        }

        public void setPositionDiscontinuity(int i10) {
            if (this.positionDiscontinuity && this.discontinuityReason != 4) {
                Assertions.checkArgument(i10 == 4);
            } else {
                this.positionDiscontinuity = true;
                this.discontinuityReason = i10;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class SeekPosition {
        public final Timeline timeline;
        public final int windowIndex;
        public final long windowPositionUs;

        public SeekPosition(Timeline timeline, int i10, long j10) {
            this.timeline = timeline;
            this.windowIndex = i10;
            this.windowPositionUs = j10;
        }
    }

    public ExoPlayerImplInternal(Renderer[] rendererArr, TrackSelector trackSelector, TrackSelectorResult trackSelectorResult, LoadControl loadControl, AudioFadeControl audioFadeControl, BandwidthMeter bandwidthMeter, boolean z10, int i10, boolean z11, Handler handler, Clock clock) {
        this.renderers = rendererArr;
        this.trackSelector = trackSelector;
        this.emptyTrackSelectorResult = trackSelectorResult;
        this.loadControl = loadControl;
        this.audioFadeControl = audioFadeControl;
        this.bandwidthMeter = bandwidthMeter;
        this.playWhenReady = z10;
        this.repeatMode = i10;
        this.shuffleModeEnabled = z11;
        this.eventHandler = handler;
        this.clock = clock;
        this.backBufferDurationUs = loadControl.getBackBufferDurationUs();
        this.retainBackBufferFromKeyframe = loadControl.retainBackBufferFromKeyframe();
        this.playbackInfo = PlaybackInfo.createDummy(C16311C.TIME_UNSET, trackSelectorResult);
        this.rendererCapabilities = new RendererCapabilities[rendererArr.length];
        for (int i11 = 0; i11 < rendererArr.length; i11++) {
            rendererArr[i11].setIndex(i11);
            this.rendererCapabilities[i11] = rendererArr[i11].getCapabilities();
        }
        this.mediaClock = new DefaultMediaClock(this, clock);
        this.pendingMessages = new ArrayList<>();
        this.enabledRenderers = new Renderer[0];
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        trackSelector.init(this, bandwidthMeter);
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.internalPlaybackThread = handlerThread;
        handlerThread.start();
        this.handler = clock.createHandler(handlerThread.getLooper(), this);
        this.deliverPendingMessageAtStartPositionRequired = true;
        this.shouldStartCrossFade = false;
        this.shouldDisplayFadeInMetadata = false;
    }

    private PlaybackInfo copyWithNewPosition(MediaSource.MediaPeriodId mediaPeriodId, long j10, long j11) {
        this.deliverPendingMessageAtStartPositionRequired = true;
        return this.playbackInfo.copyWithNewPosition(mediaPeriodId, j10, j11, getTotalBufferedDurationUs());
    }

    private void deliverMessage(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.isCanceled()) {
            return;
        }
        try {
            playerMessage.getTarget().handleMessage(playerMessage.getType(), playerMessage.getPayload());
        } finally {
            playerMessage.markAsProcessed(true);
        }
    }

    private void disableRenderer(Renderer renderer) throws ExoPlaybackException {
        Log.m20250d(TAG, "disableRenderer() renderer: ".concat(renderer.getClass().getSimpleName()));
        this.mediaClock.onRendererDisabled(renderer);
        ensureStopped(renderer);
        renderer.disable();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0150  */
    /* JADX WARN: Code duplicated, block: B:84:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0121 A[LOOP:1: B:85:0x011f->B:86:0x0121, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x0148 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x011c, please report this as an issue */
    private void doSomeWork() throws ExoPlaybackException, IOException {
        boolean z10;
        boolean z11;
        int i10;
        int i11;
        long jUptimeMillis = this.clock.uptimeMillis();
        updatePeriods();
        int i12 = this.playbackInfo.playbackState;
        if (i12 == 1 || i12 == 4) {
            this.handler.removeMessages(2);
            return;
        }
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        if (playingPeriod == null) {
            scheduleNextWork(jUptimeMillis, 10L);
            return;
        }
        TraceUtil.beginSection("doSomeWork");
        updatePlaybackPositions();
        if (playingPeriod.prepared) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            playingPeriod.mediaPeriod.discardBuffer(this.playbackInfo.positionUs - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
            boolean z12 = true;
            boolean z13 = true;
            int i13 = 0;
            while (true) {
                Renderer[] rendererArr = this.renderers;
                if (i13 >= rendererArr.length) {
                    break;
                }
                Renderer renderer = rendererArr[i13];
                if (renderer.getState() != 0) {
                    renderer.render(this.rendererPositionUs, jElapsedRealtime);
                    z12 = z12 && renderer.isEnded();
                    boolean z14 = playingPeriod.sampleStreams[i13] != renderer.getStream();
                    boolean z15 = z14 || (!z14 && playingPeriod.getNext() != null && renderer.hasReadStreamToEnd()) || renderer.isReady() || renderer.isEnded();
                    z13 = z13 && z15;
                    if (!z15) {
                        renderer.maybeThrowStreamError();
                    }
                }
                i13++;
            }
            z10 = z12;
            z11 = z13;
        } else {
            playingPeriod.mediaPeriod.maybeThrowPrepareError();
            z10 = true;
            z11 = true;
        }
        long j10 = playingPeriod.info.durationUs;
        if (z10 && playingPeriod.prepared && ((j10 == C16311C.TIME_UNSET || j10 <= this.playbackInfo.positionUs) && playingPeriod.info.isFinal)) {
            setState(4);
            stopRenderers();
        } else {
            if (this.playbackInfo.playbackState != 2 || !shouldTransitionToReadyState(z11)) {
                if (this.playbackInfo.playbackState == 3 && (this.enabledRenderers.length != 0 ? !z11 : !isTimelineReady())) {
                    this.rebuffering = this.playWhenReady;
                    i10 = 2;
                    setState(2);
                    stopRenderers();
                }
                if (this.playbackInfo.playbackState == i10) {
                    for (Renderer renderer2 : this.enabledRenderers) {
                        renderer2.maybeThrowStreamError();
                    }
                }
                if ((!this.playWhenReady && this.playbackInfo.playbackState == 3) || (i11 = this.playbackInfo.playbackState) == 2) {
                    scheduleNextWork(jUptimeMillis, 10L);
                } else if (this.enabledRenderers.length != 0 || i11 == 4) {
                    this.handler.removeMessages(2);
                } else {
                    scheduleNextWork(jUptimeMillis, 1000L);
                }
                TraceUtil.endSection();
            }
            setState(3);
            if (this.playWhenReady) {
                startRenderers();
            }
        }
        i10 = 2;
        if (this.playbackInfo.playbackState == i10) {
            while (i < r5) {
                renderer2.maybeThrowStreamError();
            }
        }
        if (!this.playWhenReady) {
            if (this.enabledRenderers.length != 0) {
                this.handler.removeMessages(2);
            } else {
                this.handler.removeMessages(2);
            }
        } else if (this.enabledRenderers.length != 0) {
            this.handler.removeMessages(2);
        } else {
            this.handler.removeMessages(2);
        }
        TraceUtil.endSection();
    }

    private void enableRenderer(MediaPeriodHolder mediaPeriodHolder, int i10, boolean z10, int i11) throws ExoPlaybackException {
        Renderer renderer = this.renderers[i10];
        this.enabledRenderers[i11] = renderer;
        if (renderer.getState() != 0) {
            Log.m20250d(TAG, "enableRenderer() idx: " + i10 + " wasEnabled: " + z10 + " enabledRendererIdx: " + i11 + " currentState: " + renderer.getState());
            this.mediaClock.onRendererEnabled(renderer);
            return;
        }
        Log.m20250d(TAG, "enableRenderer() idx: " + i10 + " wasEnabled: " + z10 + " enabledRendererIdx: " + i11);
        TrackSelectorResult trackSelectorResult = mediaPeriodHolder.getTrackSelectorResult();
        RendererConfiguration rendererConfiguration = trackSelectorResult.rendererConfigurations[i10];
        Format[] formats = getFormats(trackSelectorResult.selections.get(i10));
        boolean z11 = this.playWhenReady && this.playbackInfo.playbackState == 3;
        boolean z12 = !z10 && z11;
        SampleStream sampleStream = mediaPeriodHolder.sampleStreams[i10];
        Object obj = mediaPeriodHolder.uid;
        renderer.enable(rendererConfiguration, formats, sampleStream, obj instanceof Long ? ((Long) obj).longValue() : 0L, this.rendererPositionUs, z12, mediaPeriodHolder.getRendererOffset());
        this.mediaClock.onRendererEnabled(renderer);
        if (z11) {
            renderer.start();
        }
    }

    private void enableRenderers(MediaPeriodHolder mediaPeriodHolder, boolean[] zArr, int i10) throws ExoPlaybackException {
        Log.m20250d(TAG, "enableRenderers() IN totalEnabledRendererCount: " + i10);
        this.enabledRenderers = new Renderer[i10];
        TrackSelectorResult trackSelectorResult = mediaPeriodHolder.getTrackSelectorResult();
        for (int i11 = 0; i11 < this.renderers.length; i11++) {
            if (!trackSelectorResult.isRendererEnabled(i11) && this.renderers[i11].getState() == 0) {
                Log.m20250d(TAG, "enableRenderers() calling reset on DISABLED rendererIdx: " + i11);
                this.renderers[i11].getMediaClock();
                this.renderers[i11].reset();
            }
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.renderers.length; i13++) {
            if (trackSelectorResult.isRendererEnabled(i13)) {
                StringBuilder sbM3981c = C2495e.m3981c(i13, "enableRenderers() ENABLING rendererIdx: ", " wasEnabled: ");
                sbM3981c.append(zArr[i13]);
                Log.m20250d(TAG, sbM3981c.toString());
                int i14 = i12 + 1;
                enableRenderer(mediaPeriodHolder, i13, zArr[i13], i12);
                if (this.renderers[i13].getTrackType() == 1) {
                    mediaPeriodHolder.setRendererIdx(i13);
                }
                i12 = i14;
            }
        }
        Log.m20250d(TAG, "enableRenderers() OUT enabledRendererCount: " + i12);
    }

    private void ensureStopped(Renderer renderer) throws ExoPlaybackException {
        if (renderer.getState() == 2) {
            renderer.stop();
        }
    }

    private String getExoPlaybackExceptionMessage(ExoPlaybackException exoPlaybackException) {
        if (exoPlaybackException.type != 1) {
            return "Playback error.";
        }
        return "Renderer error: index=" + exoPlaybackException.rendererIndex + ", type=" + Util.getTrackTypeString(this.renderers[exoPlaybackException.rendererIndex].getTrackType()) + ", format=" + exoPlaybackException.rendererFormat + ", rendererSupport=" + RendererCapabilities.getFormatSupportString(exoPlaybackException.rendererFormatSupport);
    }

    private static Format[] getFormats(TrackSelection trackSelection) {
        int length = trackSelection != null ? trackSelection.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i10 = 0; i10 < length; i10++) {
            formatArr[i10] = trackSelection.getFormat(i10);
        }
        return formatArr;
    }

    private long getMaxRendererReadPositionUs() {
        MediaPeriodHolder readingPeriod = this.queue.getReadingPeriod();
        if (readingPeriod == null) {
            return 0L;
        }
        long rendererOffset = readingPeriod.getRendererOffset();
        if (!readingPeriod.prepared) {
            return rendererOffset;
        }
        int i10 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                return rendererOffset;
            }
            if (rendererArr[i10].getState() != 0 && this.renderers[i10].getStream() == readingPeriod.sampleStreams[i10]) {
                long readingPositionUs = this.renderers[i10].getReadingPositionUs();
                if (readingPositionUs == Long.MIN_VALUE) {
                    return Long.MIN_VALUE;
                }
                rendererOffset = Math.max(readingPositionUs, rendererOffset);
            }
            i10++;
        }
    }

    private Pair<Object, Long> getPeriodPosition(Timeline timeline, int i10, long j10) {
        return timeline.getPeriodPosition(this.window, this.period, i10, j10);
    }

    private long getTotalBufferedDurationUs() {
        return getTotalBufferedDurationUs(this.playbackInfo.bufferedPositionUs);
    }

    private void handleContinueLoadingRequested(MediaPeriod mediaPeriod) {
        if (this.queue.isLoading(mediaPeriod)) {
            this.queue.reevaluateBuffer(this.rendererPositionUs);
            maybeContinueLoading();
        }
    }

    private void handleLoadingMediaPeriodChanged(boolean z10) {
        MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
        MediaSource.MediaPeriodId mediaPeriodId = loadingPeriod == null ? this.playbackInfo.periodId : loadingPeriod.info.f53898id;
        boolean zEquals = this.playbackInfo.loadingMediaPeriodId.equals(mediaPeriodId);
        if (!zEquals) {
            this.playbackInfo = this.playbackInfo.copyWithLoadingMediaPeriodId(mediaPeriodId);
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        playbackInfo.bufferedPositionUs = loadingPeriod == null ? playbackInfo.positionUs : loadingPeriod.getBufferedPositionUs();
        this.playbackInfo.totalBufferedDurationUs = getTotalBufferedDurationUs();
        if ((!zEquals || z10) && loadingPeriod != null && loadingPeriod.prepared) {
            updateLoadControlTrackSelection(loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
        }
    }

    private void handlePeriodPrepared(MediaPeriod mediaPeriod) throws ExoPlaybackException {
        Log.m20250d(TAG, "handlePeriodPrepared() called with: mediaPeriod = [" + mediaPeriod + "]");
        if (this.queue.isLoading(mediaPeriod)) {
            MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
            Log.m20250d(TAG, "handlePeriodPrepared() IN periodUid: " + loadingPeriod.uid);
            loadingPeriod.handlePrepared(this.mediaClock.getPlaybackParameters().speed, this.playbackInfo.timeline);
            updateLoadControlTrackSelection(loadingPeriod.getTrackGroups(), loadingPeriod.getTrackSelectorResult());
            if (loadingPeriod == this.queue.getPlayingPeriod()) {
                resetRendererPosition(loadingPeriod.info.startPositionUs);
                updatePlayingPeriodRenderers(null, true);
            }
            maybeContinueLoading();
            Log.m20250d(TAG, "handlePeriodPrepare() OUT periodUid: " + loadingPeriod.uid);
        }
    }

    private void handlePlaybackParameters(PlaybackParameters playbackParameters, boolean z10) throws ExoPlaybackException {
        this.eventHandler.obtainMessage(1, z10 ? 1 : 0, 0, playbackParameters).sendToTarget();
        updateTrackSelectionPlaybackSpeed(playbackParameters.speed);
        for (Renderer renderer : this.renderers) {
            if (renderer != null) {
                renderer.setOperatingRate(playbackParameters.speed);
            }
        }
    }

    private void handleSourceInfoRefreshEndedPlayback() {
        if (this.playbackInfo.playbackState != 1) {
            setState(4);
        }
        resetInternal(false, false, true, false, true);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Code duplicated, block: B:49:0x0119 A[LOOP:0: B:49:0x0119->B:63:0x0119, LOOP_START, PHI: r12
      0x0119: PHI (r12v19 com.google.android.exoplayer2.MediaPeriodHolder) = (r12v17 com.google.android.exoplayer2.MediaPeriodHolder), (r12v20 com.google.android.exoplayer2.MediaPeriodHolder) binds: [B:48:0x0117, B:63:0x0119] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:56:0x013e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141  */
    /* JADX WARN: Code duplicated, block: B:62:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0119 A[SYNTHETIC] */
    private void handleSourceInfoRefreshed(MediaSourceRefreshInfo mediaSourceRefreshInfo) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId;
        long jLongValue;
        long jLongValue2;
        MediaSource.MediaPeriodId mediaPeriodIdResolveMediaPeriodIdForAds;
        MediaPeriodHolder playingPeriod;
        long j10;
        ExoPlayerImplInternal exoPlayerImplInternal;
        if (mediaSourceRefreshInfo.source != this.mediaSource) {
            return;
        }
        this.playbackInfoUpdate.incrementPendingOperationAcks(this.pendingPrepareCount);
        this.pendingPrepareCount = 0;
        Timeline timeline = this.playbackInfo.timeline;
        Timeline timeline2 = mediaSourceRefreshInfo.timeline;
        this.queue.setTimeline(timeline2);
        this.playbackInfo = this.playbackInfo.copyWithTimeline(timeline2);
        resolvePendingMessagePositions();
        MediaSource.MediaPeriodId mediaPeriodId2 = this.playbackInfo.periodId;
        long j11 = mediaPeriodId2.isAd() ? this.playbackInfo.contentPositionUs : this.playbackInfo.positionUs;
        SeekPosition seekPosition = this.pendingInitialSeekPosition;
        if (seekPosition == null) {
            if (j11 == C16311C.TIME_UNSET && !timeline2.isEmpty()) {
                Pair<Object, Long> periodPosition = getPeriodPosition(timeline2, timeline2.getFirstWindowIndex(this.shuffleModeEnabled), C16311C.TIME_UNSET);
                MediaSource.MediaPeriodId mediaPeriodIdResolveMediaPeriodIdForAds2 = this.queue.resolveMediaPeriodIdForAds(periodPosition.first, ((Long) periodPosition.second).longValue());
                jLongValue = !mediaPeriodIdResolveMediaPeriodIdForAds2.isAd() ? ((Long) periodPosition.second).longValue() : j11;
                mediaPeriodId = mediaPeriodIdResolveMediaPeriodIdForAds2;
            } else if (timeline2.getIndexOfPeriod(mediaPeriodId2.periodUid) == -1) {
                Object objResolveSubsequentPeriod = resolveSubsequentPeriod(mediaPeriodId2.periodUid, timeline, timeline2);
                if (objResolveSubsequentPeriod == null) {
                    handleSourceInfoRefreshEndedPlayback();
                    return;
                } else {
                    Pair<Object, Long> periodPosition2 = getPeriodPosition(timeline2, timeline2.getPeriodByUid(objResolveSubsequentPeriod, this.period).windowIndex, C16311C.TIME_UNSET);
                    jLongValue2 = ((Long) periodPosition2.second).longValue();
                    mediaPeriodIdResolveMediaPeriodIdForAds = this.queue.resolveMediaPeriodIdForAds(periodPosition2.first, jLongValue2);
                }
            } else {
                MediaSource.MediaPeriodId mediaPeriodIdResolveMediaPeriodIdForAds3 = this.queue.resolveMediaPeriodIdForAds(this.playbackInfo.periodId.periodUid, j11);
                if (!this.playbackInfo.periodId.isAd() && !mediaPeriodIdResolveMediaPeriodIdForAds3.isAd()) {
                    mediaPeriodIdResolveMediaPeriodIdForAds3 = this.playbackInfo.periodId;
                }
                mediaPeriodId = mediaPeriodIdResolveMediaPeriodIdForAds3;
                jLongValue = j11;
            }
            if (this.playbackInfo.periodId.equals(mediaPeriodId) || j11 != jLongValue) {
                playingPeriod = this.queue.getPlayingPeriod();
                if (playingPeriod != null) {
                    while (playingPeriod.getNext() != null) {
                        playingPeriod = playingPeriod.getNext();
                        if (playingPeriod.info.f53898id.equals(mediaPeriodId)) {
                            playingPeriod.info = this.queue.getUpdatedMediaPeriodInfo(playingPeriod.info);
                        }
                    }
                }
                if (mediaPeriodId.isAd()) {
                    j10 = 0;
                } else {
                    j10 = jLongValue;
                }
                exoPlayerImplInternal = this;
                exoPlayerImplInternal.playbackInfo = exoPlayerImplInternal.copyWithNewPosition(mediaPeriodId, seekToPeriodPosition(mediaPeriodId, j10), jLongValue);
            } else {
                if (!this.queue.updateQueuedPeriods(this.rendererPositionUs, getMaxRendererReadPositionUs())) {
                    seekToCurrentPosition(false);
                }
                exoPlayerImplInternal = this;
            }
            exoPlayerImplInternal.handleLoadingMediaPeriodChanged(false);
        }
        Pair<Object, Long> pairResolveSeekPosition = resolveSeekPosition(seekPosition, true);
        this.pendingInitialSeekPosition = null;
        if (pairResolveSeekPosition == null) {
            handleSourceInfoRefreshEndedPlayback();
            return;
        } else {
            jLongValue2 = ((Long) pairResolveSeekPosition.second).longValue();
            mediaPeriodIdResolveMediaPeriodIdForAds = this.queue.resolveMediaPeriodIdForAds(pairResolveSeekPosition.first, jLongValue2);
        }
        mediaPeriodId = mediaPeriodIdResolveMediaPeriodIdForAds;
        jLongValue = jLongValue2;
        if (this.playbackInfo.periodId.equals(mediaPeriodId)) {
            playingPeriod = this.queue.getPlayingPeriod();
            if (playingPeriod != null) {
                while (playingPeriod.getNext() != null) {
                    playingPeriod = playingPeriod.getNext();
                    if (playingPeriod.info.f53898id.equals(mediaPeriodId)) {
                        playingPeriod.info = this.queue.getUpdatedMediaPeriodInfo(playingPeriod.info);
                    }
                }
            }
            if (mediaPeriodId.isAd()) {
                j10 = 0;
            } else {
                j10 = jLongValue;
            }
            exoPlayerImplInternal = this;
            exoPlayerImplInternal.playbackInfo = exoPlayerImplInternal.copyWithNewPosition(mediaPeriodId, seekToPeriodPosition(mediaPeriodId, j10), jLongValue);
        } else {
            playingPeriod = this.queue.getPlayingPeriod();
            if (playingPeriod != null) {
                while (playingPeriod.getNext() != null) {
                    playingPeriod = playingPeriod.getNext();
                    if (playingPeriod.info.f53898id.equals(mediaPeriodId)) {
                        playingPeriod.info = this.queue.getUpdatedMediaPeriodInfo(playingPeriod.info);
                    }
                }
            }
            if (mediaPeriodId.isAd()) {
                j10 = 0;
            } else {
                j10 = jLongValue;
            }
            exoPlayerImplInternal = this;
            exoPlayerImplInternal.playbackInfo = exoPlayerImplInternal.copyWithNewPosition(mediaPeriodId, seekToPeriodPosition(mediaPeriodId, j10), jLongValue);
        }
        exoPlayerImplInternal.handleLoadingMediaPeriodChanged(false);
    }

    private boolean hasReadingPeriodFinishedReading() {
        MediaPeriodHolder readingPeriod = this.queue.getReadingPeriod();
        if (!readingPeriod.prepared) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                return true;
            }
            Renderer renderer = rendererArr[i10];
            SampleStream sampleStream = readingPeriod.sampleStreams[i10];
            if (renderer.getStream() != sampleStream || (sampleStream != null && !renderer.hasReadStreamToEnd())) {
                return false;
            }
            i10++;
        }
    }

    private void invalidateMediaPeriodQueueInternal() throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.queue.getPlayingPeriod() == null ? null : this.queue.getPlayingPeriod().info.f53898id;
        StringBuilder sb2 = new StringBuilder("invalidateMediaPeriodQueueInternal() periodUid: ");
        sb2.append(mediaPeriodId != null ? mediaPeriodId.periodUid : null);
        Log.m20250d(TAG, sb2.toString());
        if (mediaPeriodId == null) {
            return;
        }
        if (this.playWhenReady) {
            stopRenderers();
        }
        this.queue.resetCaching();
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        while (playingPeriod != null) {
            if (mediaPeriodId.equals(playingPeriod.info.f53898id) && playingPeriod.prepared) {
                this.queue.removeAfter(playingPeriod);
                break;
            }
            playingPeriod = this.queue.advancePlayingPeriod();
        }
        if (this.playWhenReady) {
            startRenderers();
        }
        this.handler.sendEmptyMessage(2);
    }

    private void invalidateNonPlayingMediaPeriodQueueInternal() {
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        MediaSource.MediaPeriodId mediaPeriodId = playingPeriod == null ? null : playingPeriod.info.f53898id;
        StringBuilder sb2 = new StringBuilder("invalidateNonPlayingMediaPeriodQueueInternal() periodUid: ");
        sb2.append(mediaPeriodId == null ? "null" : mediaPeriodId.periodUid);
        Log.m20250d(TAG, sb2.toString());
        if (mediaPeriodId == null) {
            return;
        }
        MediaPeriodHolder playingPeriod2 = this.queue.getPlayingPeriod();
        while (playingPeriod2 != null) {
            if (mediaPeriodId.equals(playingPeriod2.info.f53898id) && playingPeriod2.prepared) {
                this.queue.removeAfter(playingPeriod2);
                break;
            }
            playingPeriod2 = this.queue.advancePlayingPeriod();
        }
        this.handler.sendEmptyMessage(2);
    }

    private boolean isLoadingPossible() {
        MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
        return (loadingPeriod == null || loadingPeriod.getNextLoadPositionUs() == Long.MIN_VALUE) ? false : true;
    }

    private boolean isTimelineReady() {
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        long j10 = playingPeriod.info.durationUs;
        if (playingPeriod.prepared) {
            return j10 == C16311C.TIME_UNSET || this.playbackInfo.positionUs < j10;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendMessageToTargetThread$0(PlayerMessage playerMessage) {
        try {
            deliverMessage(playerMessage);
        } catch (ExoPlaybackException e10) {
            Log.m20253e(TAG, "Unexpected error delivering message on external thread.", e10);
            throw new RuntimeException(e10);
        }
    }

    private void maybeContinueLoading() {
        boolean zShouldContinueLoading = shouldContinueLoading();
        this.shouldContinueLoading = zShouldContinueLoading;
        if (zShouldContinueLoading) {
            this.queue.getLoadingPeriod().continueLoading(this.rendererPositionUs);
        }
        updateIsLoading();
    }

    private void maybeNotifyPlaybackInfoChanged() {
        if (this.playbackInfoUpdate.hasPendingUpdate(this.playbackInfo)) {
            this.eventHandler.obtainMessage(0, this.playbackInfoUpdate.operationAcks, this.playbackInfoUpdate.positionDiscontinuity ? this.playbackInfoUpdate.discontinuityReason : -1, this.playbackInfo).sendToTarget();
            this.playbackInfoUpdate.reset(this.playbackInfo);
        }
    }

    private void maybeReleaseFadeOutPeriod(boolean z10) throws ExoPlaybackException {
        if (!shouldReleaseFadeOutPeriod(z10)) {
            return;
        }
        this.shouldDisplayFadeInMetadata = false;
        this.shouldStartCrossFade = false;
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        MediaPeriodHolder previous = playingPeriod.getPrevious();
        Log.m20250d(TAG, "maybeReleaseFadeOutPeriod()  prevPlayingPeriodUid: " + previous.uid + " playingPeriodUid: " + playingPeriod.uid);
        previous.release();
        boolean[] zArr = new boolean[this.renderers.length];
        int i10 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                this.audioFadeControl.reset();
                return;
            }
            Renderer renderer = rendererArr[i10];
            zArr[i10] = renderer.getState() != 0;
            Log.m20250d(TAG, "maybeReleaseFadeOutPeriod() renderer: " + renderer.getClass().getSimpleName() + " state: " + renderer.getState() + " wasEnabled: " + zArr[i10] + " isEnabledInTrackSelection: " + previous.getTrackSelectorResult().isRendererEnabled(i10));
            if (zArr[i10] && !playingPeriod.getTrackSelectorResult().isRendererEnabled(i10)) {
                disableRenderer(renderer);
            }
            i10++;
        }
    }

    private void maybeThrowSourceInfoRefreshError() throws IOException {
        if (this.queue.getLoadingPeriod() != null) {
            for (Renderer renderer : this.enabledRenderers) {
                if (!renderer.hasReadStreamToEnd()) {
                    return;
                }
            }
        }
        this.mediaSource.maybeThrowSourceInfoRefreshError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0041, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0078, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void maybeTriggerPendingMessages(long j10, long j11) throws ExoPlaybackException {
        if (this.pendingMessages.isEmpty() || this.playbackInfo.periodId.isAd()) {
            return;
        }
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.startPositionUs == j10 && this.deliverPendingMessageAtStartPositionRequired) {
            j10--;
        }
        this.deliverPendingMessageAtStartPositionRequired = false;
        int indexOfPeriod = playbackInfo.timeline.getIndexOfPeriod(playbackInfo.periodId.periodUid);
        int i10 = this.nextPendingMessageIndex;
        if (i10 > 0) {
            PendingMessageInfo pendingMessageInfo = this.pendingMessages.get(i10 - 1);
            while (pendingMessageInfo != null) {
                int i11 = pendingMessageInfo.resolvedPeriodIndex;
                if (i11 <= indexOfPeriod && (i11 != indexOfPeriod || pendingMessageInfo.resolvedPeriodTimeUs <= j10)) {
                    break;
                }
                int i12 = this.nextPendingMessageIndex;
                int i13 = i12 - 1;
                this.nextPendingMessageIndex = i13;
                pendingMessageInfo = i13 > 0 ? this.pendingMessages.get(i12 - 2) : null;
            }
            if (this.nextPendingMessageIndex < this.pendingMessages.size()) {
                PendingMessageInfo pendingMessageInfo2 = this.pendingMessages.get(this.nextPendingMessageIndex);
                while (pendingMessageInfo2 != null && pendingMessageInfo2.resolvedPeriodUid != null) {
                    int i14 = pendingMessageInfo2.resolvedPeriodIndex;
                    if (i14 >= indexOfPeriod && (i14 != indexOfPeriod || pendingMessageInfo2.resolvedPeriodTimeUs > j10)) {
                        break;
                    }
                    int i15 = this.nextPendingMessageIndex + 1;
                    this.nextPendingMessageIndex = i15;
                    pendingMessageInfo2 = i15 < this.pendingMessages.size() ? this.pendingMessages.get(this.nextPendingMessageIndex) : null;
                }
                while (pendingMessageInfo2 != null && pendingMessageInfo2.resolvedPeriodUid != null && pendingMessageInfo2.resolvedPeriodIndex == indexOfPeriod) {
                    long j12 = pendingMessageInfo2.resolvedPeriodTimeUs;
                    if (j12 <= j10 || j12 > j11) {
                        return;
                    }
                    try {
                        sendMessageToTarget(pendingMessageInfo2.message);
                        if (pendingMessageInfo2.message.getDeleteAfterDelivery() || pendingMessageInfo2.message.isCanceled()) {
                            this.pendingMessages.remove(this.nextPendingMessageIndex);
                        } else {
                            this.nextPendingMessageIndex++;
                        }
                        pendingMessageInfo2 = this.nextPendingMessageIndex < this.pendingMessages.size() ? this.pendingMessages.get(this.nextPendingMessageIndex) : null;
                    } catch (Throwable th2) {
                        if (pendingMessageInfo2.message.getDeleteAfterDelivery() || pendingMessageInfo2.message.isCanceled()) {
                            this.pendingMessages.remove(this.nextPendingMessageIndex);
                        } else {
                            this.nextPendingMessageIndex++;
                        }
                        throw th2;
                    }
                }
            }
        }
    }

    private void maybeUpdateCachingPeriod() {
        MediaPeriodInfo nextCachingMediaPeriodInfo;
        if (this.playWhenReady) {
            MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
            MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
            MediaPeriodHolder cachingPeriod = this.queue.getCachingPeriod();
            if (loadingPeriod == null || playingPeriod == null || loadingPeriod != playingPeriod) {
                return;
            }
            if ((!loadingPeriod.prepared && loadingPeriod.info.isFinal) || loadingPeriod.info.durationUs == C16311C.TIME_UNSET || (nextCachingMediaPeriodInfo = this.queue.getNextCachingMediaPeriodInfo()) == null) {
                return;
            }
            Object obj = this.playbackInfo.timeline.getPeriodByUid(nextCachingMediaPeriodInfo.f53898id.periodUid, this.period).uid;
            if ((cachingPeriod == null || !cachingPeriod.uid.equals(obj)) && this.loadControl.shouldPrepareNextPeriodForCaching(nextCachingMediaPeriodInfo.f53898id, playingPeriod.mediaPeriod)) {
                MediaPeriodHolder mediaPeriodHolderEnqueueNextCachingMediaPeriodHolder = this.queue.enqueueNextCachingMediaPeriodHolder(this.renderers, this.rendererCapabilities, this.trackSelector, this.loadControl.getAllocator(), this.mediaSource, nextCachingMediaPeriodInfo, this.emptyTrackSelectorResult);
                Log.m20250d(TAG, "maybeUpdateCachingPeriod() periodUid: " + mediaPeriodHolderEnqueueNextCachingMediaPeriodHolder.uid);
                mediaPeriodHolderEnqueueNextCachingMediaPeriodHolder.mediaPeriod.setCachePeriod(true);
                mediaPeriodHolderEnqueueNextCachingMediaPeriodHolder.mediaPeriod.prepare(this, nextCachingMediaPeriodInfo.startPositionUs);
            }
        }
    }

    private void maybeUpdateFadeInPeriod() throws ExoPlaybackException {
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        if (playingPeriod == null || !this.audioFadeControl.isCrossFadeEnabled()) {
            return;
        }
        this.audioFadeControl.maybeDoFadeOut(playingPeriod, this.rendererPositionUs);
        if (!this.audioFadeControl.isCrossFadeInProgress()) {
            if (this.audioFadeControl.canFadeBetweenPeriods(playingPeriod, playingPeriod.getNext()) && this.audioFadeControl.maybeStartCrossFading(playingPeriod, playingPeriod.getNext(), this.rendererPositionUs)) {
                this.shouldStartCrossFade = true;
                MediaPeriodHolder next = playingPeriod.getNext();
                updateFadeInPeriodRenderers(next);
                this.audioFadeControl.prepareForCrossFade(playingPeriod, next);
                return;
            }
            return;
        }
        if (this.audioFadeControl.getFadePhase() == AudioFadeControl.FadePhase.FADE_OUT) {
            this.audioFadeControl.doCrossFade(playingPeriod, playingPeriod.getNext(), this.rendererPositionUs);
        } else if (this.audioFadeControl.getFadePhase() == AudioFadeControl.FadePhase.FADE_IN) {
            this.audioFadeControl.doCrossFade(playingPeriod.getPrevious(), playingPeriod, this.rendererPositionUs);
        }
    }

    private void maybeUpdateFadeOutPeriod() throws ExoPlaybackException {
        if (shouldAdvanceFadeInPeriod()) {
            MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
            MediaPeriodHolder mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing = this.queue.advancePlayingPeriodWithoutReleasing();
            updatePlayingPeriodRenderers(playingPeriod, false);
            MediaPeriodHolder playingPeriod2 = this.queue.getPlayingPeriod();
            long jSyncAndGetPositionUs = this.mediaClock.syncAndGetPositionUs(false);
            Log.m20250d(TAG, "maybeUpdateFadeOutPeriod() BEFORE  oldPlayingPeriodUid: " + playingPeriod.uid + " newPlayingPeriodUid: " + playingPeriod2.uid + " startPosition: " + mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info.startPositionUs + " endPositionUs: " + mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info.endPositionUs + " contentPosition: " + mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info.contentPositionUs + " startPositionRT: " + playingPeriod2.getStartPositionRendererTime() + " rendererOffset: " + playingPeriod2.getRendererOffset() + " rendererPositionUs: " + jSyncAndGetPositionUs + " rendererPosition: " + playingPeriod2.toPeriodTime(jSyncAndGetPositionUs));
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info;
            this.playbackInfo = copyWithNewPosition(mediaPeriodInfo.f53898id, mediaPeriodInfo.startPositionUs, mediaPeriodInfo.contentPositionUs);
            this.playbackInfoUpdate.setPositionDiscontinuity(playingPeriod.info.isLastInTimelinePeriod ? 0 : 3);
            updatePlaybackPositions();
            Log.m20250d(TAG, "maybeUpdateFadeOutPeriod() AFTER  oldPlayingPeriodUid: " + playingPeriod.uid + " newPlayingPeriodUid: " + playingPeriod2.uid + " startPosition: " + mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info.startPositionUs + " endPositionUs: " + mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info.endPositionUs + " contentPosition: " + mediaPeriodHolderAdvancePlayingPeriodWithoutReleasing.info.contentPositionUs + " startPositionRT: " + playingPeriod2.getStartPositionRendererTime() + " rendererOffset: " + playingPeriod2.getRendererOffset() + " rendererPositionUs: " + this.rendererPositionUs + " position: " + this.playbackInfo.positionUs);
            maybeNotifyPlaybackInfoChanged();
        }
    }

    private void maybeUpdateLoadingPeriod() throws ExoPlaybackException, IOException {
        this.queue.reevaluateBuffer(this.rendererPositionUs);
        if (this.queue.shouldLoadNextMediaPeriod() && shouldLoadNextMediaPeriodWithCrossFade()) {
            MediaPeriodInfo nextMediaPeriodInfo = this.queue.getNextMediaPeriodInfo(this.rendererPositionUs, this.playbackInfo);
            if (nextMediaPeriodInfo == null) {
                maybeThrowSourceInfoRefreshError();
            } else {
                Log.m20250d(TAG, "maybeUpdateLoadingPeriod() IN nextPeriodUid: " + nextMediaPeriodInfo.f53898id.periodUid);
                MediaPeriodHolder mediaPeriodHolderEnqueueNextMediaPeriodHolder = this.queue.enqueueNextMediaPeriodHolder(this.rendererCapabilities, this.trackSelector, this.loadControl.getAllocator(), this.mediaSource, nextMediaPeriodInfo, this.emptyTrackSelectorResult);
                mediaPeriodHolderEnqueueNextMediaPeriodHolder.mediaPeriod.prepare(this, nextMediaPeriodInfo.startPositionUs);
                if (this.queue.getPlayingPeriod() == mediaPeriodHolderEnqueueNextMediaPeriodHolder) {
                    resetRendererPosition(mediaPeriodHolderEnqueueNextMediaPeriodHolder.getStartPositionRendererTime());
                }
                handleLoadingMediaPeriodChanged(false);
                Log.m20250d(TAG, "maybeUpdateLoadingPeriod() OUT nextPeriodUid: " + nextMediaPeriodInfo.f53898id.periodUid);
            }
        }
        if (!this.shouldContinueLoading) {
            maybeContinueLoading();
        } else {
            this.shouldContinueLoading = isLoadingPossible();
            updateIsLoading();
        }
    }

    private void maybeUpdatePlayingPeriod() throws ExoPlaybackException {
        boolean z10 = false;
        while (this.shouldAdvancePlayingPeriod()) {
            if (z10) {
                this.maybeNotifyPlaybackInfoChanged();
            }
            MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
            if (playingPeriod == this.queue.getReadingPeriod()) {
                this.setAllRendererStreamsFinal();
            }
            MediaPeriodHolder mediaPeriodHolderAdvancePlayingPeriod = this.queue.advancePlayingPeriod();
            this.shouldStartCrossFade = false;
            Log.m20250d(TAG, "maybeUpdatePlayingPeriod() oldPlayingPeriodUid: " + playingPeriod.uid + " newPlayingPeriodUid: " + mediaPeriodHolderAdvancePlayingPeriod.uid);
            this.updatePlayingPeriodRenderers(playingPeriod, true);
            Log.m20250d(TAG, "maybeUpdatePlayingPeriod() newPlayingPeriodUid: " + mediaPeriodHolderAdvancePlayingPeriod.uid + " crossfadeState: " + this.audioFadeControl.getFadePhase() + " startPosition: " + mediaPeriodHolderAdvancePlayingPeriod.info.startPositionUs + " contentPosition: " + mediaPeriodHolderAdvancePlayingPeriod.info.contentPositionUs + " rendererPosition: " + this.queue.getPlayingPeriod().toPeriodTime(this.mediaClock.syncAndGetPositionUs(false)));
            MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolderAdvancePlayingPeriod.info;
            ExoPlayerImplInternal exoPlayerImplInternal = this;
            exoPlayerImplInternal.playbackInfo = exoPlayerImplInternal.copyWithNewPosition(mediaPeriodInfo.f53898id, mediaPeriodInfo.startPositionUs, mediaPeriodInfo.contentPositionUs);
            exoPlayerImplInternal.playbackInfoUpdate.setPositionDiscontinuity(playingPeriod.info.isLastInTimelinePeriod ? 0 : 3);
            exoPlayerImplInternal.updatePlaybackPositions();
            z10 = true;
            this = exoPlayerImplInternal;
        }
    }

    private void maybeUpdateReadingPeriod() throws ExoPlaybackException {
        MediaPeriodHolder readingPeriod = this.queue.getReadingPeriod();
        if (readingPeriod == null) {
            return;
        }
        int i10 = 0;
        if (readingPeriod.getNext() == null) {
            if (!readingPeriod.info.isFinal) {
                return;
            }
            while (true) {
                Renderer[] rendererArr = this.renderers;
                if (i10 >= rendererArr.length) {
                    return;
                }
                Renderer renderer = rendererArr[i10];
                SampleStream sampleStream = readingPeriod.sampleStreams[i10];
                if (sampleStream != null && renderer.getStream() == sampleStream && renderer.hasReadStreamToEnd()) {
                    renderer.setCurrentStreamFinal();
                }
                i10++;
            }
        } else {
            if ((!hasReadingPeriodFinishedReading() && !this.shouldStartCrossFade) || !readingPeriod.getNext().prepared) {
                return;
            }
            TrackSelectorResult trackSelectorResult = readingPeriod.getTrackSelectorResult();
            Log.m20250d(TAG, "maybeUpdateReadingPeriod() oldPeriodUid: " + readingPeriod.uid);
            MediaPeriodHolder mediaPeriodHolderAdvanceReadingPeriod = this.queue.advanceReadingPeriod();
            TrackSelectorResult trackSelectorResult2 = mediaPeriodHolderAdvanceReadingPeriod.getTrackSelectorResult();
            Log.m20250d(TAG, "maybeUpdateReadingPeriod() newPeriodUid: " + mediaPeriodHolderAdvanceReadingPeriod.uid);
            if (mediaPeriodHolderAdvanceReadingPeriod.mediaPeriod.readDiscontinuity() != C16311C.TIME_UNSET) {
                setAllRendererStreamsFinal();
                return;
            }
            int i11 = 0;
            while (true) {
                Renderer[] rendererArr2 = this.renderers;
                if (i11 >= rendererArr2.length) {
                    return;
                }
                Renderer renderer2 = rendererArr2[i11];
                boolean zIsRendererEnabled = trackSelectorResult.isRendererEnabled(i11);
                StringBuilder sbM3981c = C2495e.m3981c(i11, "maybeUpdateReadingPeriod() oldTrackSelectorResult rendererIdx: ", " name: ");
                sbM3981c.append(renderer2.getClass().getSimpleName());
                sbM3981c.append(" wasEnabled: ");
                sbM3981c.append(zIsRendererEnabled);
                sbM3981c.append(" isFinal: ");
                sbM3981c.append(renderer2.isCurrentStreamFinal());
                Log.m20250d(TAG, sbM3981c.toString());
                if (zIsRendererEnabled && !renderer2.isCurrentStreamFinal()) {
                    TrackSelection trackSelection = trackSelectorResult2.selections.get(i11);
                    boolean zIsRendererEnabled2 = trackSelectorResult2.isRendererEnabled(i11);
                    boolean z10 = this.rendererCapabilities[i11].getTrackType() == 6;
                    RendererConfiguration rendererConfiguration = trackSelectorResult.rendererConfigurations[i11];
                    RendererConfiguration rendererConfiguration2 = trackSelectorResult2.rendererConfigurations[i11];
                    if (zIsRendererEnabled2 && rendererConfiguration2.equals(rendererConfiguration) && !z10) {
                        StringBuilder sbM3981c2 = C2495e.m3981c(i11, "maybeUpdateReadingPeriod() re-using rendererIdx: ", " name: ");
                        sbM3981c2.append(renderer2.getClass().getSimpleName());
                        sbM3981c2.append(" for periodUid: ");
                        sbM3981c2.append(mediaPeriodHolderAdvanceReadingPeriod.uid);
                        Log.m20250d(TAG, sbM3981c2.toString());
                        renderer2.replaceStream(getFormats(trackSelection), mediaPeriodHolderAdvanceReadingPeriod.sampleStreams[i11], mediaPeriodHolderAdvanceReadingPeriod.getRendererOffset());
                    } else {
                        renderer2.setCurrentStreamFinal();
                    }
                }
                i11++;
            }
        }
    }

    private void notifyTrackSelectionDiscontinuity() {
        for (MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (TrackSelection trackSelection : playingPeriod.getTrackSelectorResult().selections.getAll()) {
                if (trackSelection != null) {
                    trackSelection.onDiscontinuity();
                }
            }
        }
    }

    private void prepareInternal(MediaSource mediaSource, boolean z10, boolean z11) {
        this.pendingPrepareCount++;
        resetInternal(false, true, z10, z11, true);
        this.loadControl.onPrepared();
        this.mediaSource = mediaSource;
        setState(2);
        mediaSource.prepareSource(this, this.bandwidthMeter.getTransferListener());
        this.handler.sendEmptyMessage(2);
    }

    private void releaseInternal() {
        resetInternal(true, true, true, true, false);
        this.loadControl.onReleased();
        setState(1);
        this.internalPlaybackThread.quit();
        synchronized (this) {
            this.released = true;
            notifyAll();
        }
    }

    private void reselectTracksInternal() throws ExoPlaybackException {
        Log.m20250d(TAG, "reselectTracksInternal() IN");
        float f10 = this.mediaClock.getPlaybackParameters().speed;
        MediaPeriodHolder readingPeriod = this.queue.getReadingPeriod();
        boolean z10 = true;
        for (MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod(); playingPeriod != null && playingPeriod.prepared; playingPeriod = playingPeriod.getNext()) {
            TrackSelectorResult trackSelectorResultSelectTracks = playingPeriod.selectTracks(f10, this.playbackInfo.timeline);
            if (!trackSelectorResultSelectTracks.isEquivalent(playingPeriod.getTrackSelectorResult())) {
                if (z10) {
                    MediaPeriodHolder playingPeriod2 = this.queue.getPlayingPeriod();
                    boolean zRemoveAfter = this.queue.removeAfter(playingPeriod2);
                    boolean[] zArr = new boolean[this.renderers.length];
                    long jApplyTrackSelection = playingPeriod2.applyTrackSelection(trackSelectorResultSelectTracks, this.playbackInfo.positionUs, zRemoveAfter, zArr);
                    PlaybackInfo playbackInfo = this.playbackInfo;
                    if (playbackInfo.playbackState != 4 && jApplyTrackSelection != playbackInfo.positionUs) {
                        PlaybackInfo playbackInfo2 = this.playbackInfo;
                        this.playbackInfo = copyWithNewPosition(playbackInfo2.periodId, jApplyTrackSelection, playbackInfo2.contentPositionUs);
                        this.playbackInfoUpdate.setPositionDiscontinuity(4);
                        resetRendererPosition(jApplyTrackSelection);
                    }
                    boolean[] zArr2 = new boolean[this.renderers.length];
                    int i10 = 0;
                    int i11 = 0;
                    while (true) {
                        Renderer[] rendererArr = this.renderers;
                        if (i10 >= rendererArr.length) {
                            break;
                        }
                        Renderer renderer = rendererArr[i10];
                        boolean z11 = renderer.getState() != 0;
                        zArr2[i10] = z11;
                        SampleStream sampleStream = playingPeriod2.sampleStreams[i10];
                        if (sampleStream != null) {
                            i11++;
                        }
                        if (z11) {
                            if (sampleStream != renderer.getStream()) {
                                disableRenderer(renderer);
                            } else if (zArr[i10]) {
                                renderer.resetPosition(this.rendererPositionUs);
                            }
                        }
                        i10++;
                    }
                    this.playbackInfo = this.playbackInfo.copyWithTrackInfo(playingPeriod2.getTrackGroups(), playingPeriod2.getTrackSelectorResult());
                    enableRenderers(this.queue.getPlayingPeriod(), zArr2, i11);
                } else {
                    this.queue.removeAfter(playingPeriod);
                    if (playingPeriod.prepared) {
                        playingPeriod.applyTrackSelection(trackSelectorResultSelectTracks, Math.max(playingPeriod.info.startPositionUs, playingPeriod.toPeriodTime(this.rendererPositionUs)), false);
                    }
                }
                handleLoadingMediaPeriodChanged(true);
                if (this.playbackInfo.playbackState != 4) {
                    maybeContinueLoading();
                    updatePlaybackPositions();
                    this.handler.sendEmptyMessage(2);
                }
                Log.m20250d(TAG, "reselectTracksInternal() OUT");
                return;
            }
            if (playingPeriod == readingPeriod) {
                z10 = false;
            }
        }
    }

    private void resetInternal(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        MediaSource mediaSource;
        boolean z15 = z12;
        Log.m20250d(TAG, "resetInternal() resetRenderers: " + z10 + " releaseMediaSource: " + z11 + " resetPosition: " + z15 + " resetState: " + z13 + " resetError: " + z14);
        this.handler.removeMessages(2);
        this.rebuffering = false;
        this.mediaClock.stop();
        this.rendererPositionUs = 0L;
        Renderer[] rendererArr = this.enabledRenderers;
        int length = rendererArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            try {
                disableRenderer(rendererArr[i10]);
            } catch (ExoPlaybackException | RuntimeException e10) {
                Log.m20253e(TAG, "Disable failed.", e10);
            }
        }
        if (z10) {
            for (Renderer renderer : this.renderers) {
                try {
                    renderer.reset();
                } catch (RuntimeException e11) {
                    Log.m20253e(TAG, "Reset failed.", e11);
                }
            }
        }
        this.enabledRenderers = new Renderer[0];
        this.queue.resetCaching();
        if (z15) {
            this.pendingInitialSeekPosition = null;
        } else if (z13) {
            if (this.pendingInitialSeekPosition == null && !this.playbackInfo.timeline.isEmpty()) {
                PlaybackInfo playbackInfo = this.playbackInfo;
                playbackInfo.timeline.getPeriodByUid(playbackInfo.periodId.periodUid, this.period);
                this.pendingInitialSeekPosition = new SeekPosition(Timeline.EMPTY, this.period.windowIndex, this.period.getPositionInWindowUs() + this.playbackInfo.positionUs);
            }
            z15 = true;
        }
        try {
            this.audioFadeControl.reset();
        } catch (ExoPlaybackException e12) {
            e12.printStackTrace();
        }
        this.queue.clear(!z13);
        this.shouldContinueLoading = false;
        if (z13) {
            this.queue.setTimeline(Timeline.EMPTY);
            Iterator<PendingMessageInfo> it = this.pendingMessages.iterator();
            while (it.hasNext()) {
                it.next().message.markAsProcessed(false);
            }
            this.pendingMessages.clear();
            this.nextPendingMessageIndex = 0;
        }
        MediaSource.MediaPeriodId dummyFirstMediaPeriodId = z15 ? this.playbackInfo.getDummyFirstMediaPeriodId(this.shuffleModeEnabled, this.window, this.period) : this.playbackInfo.periodId;
        long j10 = C16311C.TIME_UNSET;
        long j11 = z15 ? -9223372036854775807L : this.playbackInfo.positionUs;
        if (!z15) {
            j10 = this.playbackInfo.contentPositionUs;
        }
        Timeline timeline = z13 ? Timeline.EMPTY : this.playbackInfo.timeline;
        PlaybackInfo playbackInfo2 = this.playbackInfo;
        this.playbackInfo = new PlaybackInfo(timeline, dummyFirstMediaPeriodId, j11, j10, playbackInfo2.playbackState, z14 ? null : playbackInfo2.playbackError, false, z13 ? TrackGroupArray.EMPTY : playbackInfo2.trackGroups, z13 ? this.emptyTrackSelectorResult : playbackInfo2.trackSelectorResult, dummyFirstMediaPeriodId, j11, 0L, j11);
        if (!z11 || (mediaSource = this.mediaSource) == null) {
            return;
        }
        mediaSource.releaseSource(this);
        this.mediaSource = null;
    }

    private void resetRendererPosition(long j10) throws ExoPlaybackException {
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        if (playingPeriod != null) {
            j10 = playingPeriod.toRendererTime(j10);
        }
        this.rendererPositionUs = j10;
        this.mediaClock.resetPosition(j10);
        for (Renderer renderer : this.enabledRenderers) {
            renderer.resetPosition(this.rendererPositionUs);
        }
        notifyTrackSelectionDiscontinuity();
    }

    private boolean resolvePendingMessagePosition(PendingMessageInfo pendingMessageInfo) {
        Object obj = pendingMessageInfo.resolvedPeriodUid;
        if (obj == null) {
            Pair<Object, Long> pairResolveSeekPosition = resolveSeekPosition(new SeekPosition(pendingMessageInfo.message.getTimeline(), pendingMessageInfo.message.getWindowIndex(), C16311C.msToUs(pendingMessageInfo.message.getPositionMs())), false);
            if (pairResolveSeekPosition == null) {
                return false;
            }
            pendingMessageInfo.setResolvedPosition(this.playbackInfo.timeline.getIndexOfPeriod(pairResolveSeekPosition.first), ((Long) pairResolveSeekPosition.second).longValue(), pairResolveSeekPosition.first);
            return true;
        }
        int indexOfPeriod = this.playbackInfo.timeline.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        pendingMessageInfo.resolvedPeriodIndex = indexOfPeriod;
        return true;
    }

    private void resolvePendingMessagePositions() {
        for (int size = this.pendingMessages.size() - 1; size >= 0; size--) {
            if (!resolvePendingMessagePosition(this.pendingMessages.get(size))) {
                this.pendingMessages.get(size).message.markAsProcessed(false);
                this.pendingMessages.remove(size);
            }
        }
        Collections.sort(this.pendingMessages);
    }

    private Pair<Object, Long> resolveSeekPosition(SeekPosition seekPosition, boolean z10) {
        Object objResolveSubsequentPeriod;
        Timeline timeline = this.playbackInfo.timeline;
        Timeline timeline2 = seekPosition.timeline;
        if (timeline.isEmpty()) {
            return null;
        }
        Timeline timeline3 = timeline2.isEmpty() ? timeline : timeline2;
        try {
            Pair<Object, Long> periodPosition = timeline3.getPeriodPosition(this.window, this.period, seekPosition.windowIndex, seekPosition.windowPositionUs);
            if (timeline == timeline3 || timeline.getIndexOfPeriod(periodPosition.first) != -1) {
                return periodPosition;
            }
            if (z10 && (objResolveSubsequentPeriod = resolveSubsequentPeriod(periodPosition.first, timeline3, timeline)) != null) {
                return getPeriodPosition(timeline, timeline.getPeriodByUid(objResolveSubsequentPeriod, this.period).windowIndex, C16311C.TIME_UNSET);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    private Object resolveSubsequentPeriod(Object obj, Timeline timeline, Timeline timeline2) {
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        int periodCount = timeline.getPeriodCount();
        int i10 = 0;
        int nextPeriodIndex = indexOfPeriod;
        int indexOfPeriod2 = -1;
        while (i10 < periodCount && indexOfPeriod2 == -1) {
            Timeline timeline3 = timeline;
            nextPeriodIndex = timeline3.getNextPeriodIndex(nextPeriodIndex, this.period, this.window, this.repeatMode, this.shuffleModeEnabled);
            if (nextPeriodIndex == -1) {
                break;
            }
            indexOfPeriod2 = timeline2.getIndexOfPeriod(timeline3.getUidOfPeriod(nextPeriodIndex));
            i10++;
            timeline = timeline3;
        }
        if (indexOfPeriod2 == -1) {
            return null;
        }
        return timeline2.getUidOfPeriod(indexOfPeriod2);
    }

    private void scheduleNextWork(long j10, long j11) {
        this.handler.removeMessages(2);
        this.handler.sendEmptyMessageAtTime(2, j10 + j11);
    }

    private void seekToCurrentPosition(boolean z10) throws ExoPlaybackException {
        MediaSource.MediaPeriodId mediaPeriodId = this.queue.getPlayingPeriod().info.f53898id;
        long jSeekToPeriodPosition = seekToPeriodPosition(mediaPeriodId, this.playbackInfo.positionUs, true);
        if (jSeekToPeriodPosition != this.playbackInfo.positionUs) {
            this.playbackInfo = copyWithNewPosition(mediaPeriodId, jSeekToPeriodPosition, this.playbackInfo.contentPositionUs);
            if (z10) {
                this.playbackInfoUpdate.setPositionDiscontinuity(4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x0122 A[PHI: r15
      0x0122: PHI (r15v9 int) = (r15v28 int), (r15v18 int) binds: [B:72:0x0160, B:50:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v5, types: [int] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.google.android.exoplayer2.ExoPlayerImplInternal] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [com.google.android.exoplayer2.source.MediaSource$MediaPeriodId] */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.google.android.exoplayer2.ExoPlayerImplInternal$PlaybackInfoUpdate] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v3, types: [long] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void seekToInternal(SeekPosition seekPosition) throws Throwable {
        long jLongValue;
        long j10;
        boolean z10;
        MediaSource.MediaPeriodId mediaPeriodId;
        long j11;
        long j12;
        boolean z11;
        long j13;
        int i10;
        ?? r15;
        ?? r10;
        ?? r11;
        float f10;
        ?? r12;
        int i11;
        int i12;
        int i13;
        boolean z12;
        long jSeekToPeriodPosition;
        int i14;
        long j14;
        int i15;
        long adjustedSeekPositionUs;
        Log.m20250d(TAG, "seekToInternal() seekPosition: " + seekPosition.windowPositionUs);
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        Pair<Object, Long> pairResolveSeekPosition = resolveSeekPosition(seekPosition, true);
        long j15 = C16311C.TIME_UNSET;
        if (pairResolveSeekPosition == null) {
            MediaSource.MediaPeriodId dummyFirstMediaPeriodId = this.playbackInfo.getDummyFirstMediaPeriodId(this.shuffleModeEnabled, this.window, this.period);
            Log.m20250d(TAG, "seekToInternal() seekPosition: " + seekPosition.windowPositionUs + " NOT RESOLVED");
            mediaPeriodId = dummyFirstMediaPeriodId;
            z11 = true;
            j11 = -9223372036854775807L;
            j12 = -9223372036854775807L;
            j13 = 0;
        } else {
            Object obj = pairResolveSeekPosition.first;
            long jLongValue2 = ((Long) pairResolveSeekPosition.second).longValue();
            MediaSource.MediaPeriodId mediaPeriodIdResolveMediaPeriodIdForAds = this.queue.resolveMediaPeriodIdForAds(obj, jLongValue2);
            if (mediaPeriodIdResolveMediaPeriodIdForAds.isAd()) {
                z10 = true;
                jLongValue = 0;
                j10 = 0;
            } else {
                jLongValue = ((Long) pairResolveSeekPosition.second).longValue();
                j10 = 0;
                j10 = 0;
                z10 = seekPosition.windowPositionUs == C16311C.TIME_UNSET;
            }
            Log.m20250d(TAG, "seekToInternal() RESOLVED periodUid: " + mediaPeriodIdResolveMediaPeriodIdForAds.periodUid + " periodPosition: " + jLongValue);
            mediaPeriodId = mediaPeriodIdResolveMediaPeriodIdForAds;
            j11 = jLongValue;
            j12 = jLongValue2;
            z11 = z10;
            j13 = j10;
        }
        ?? r13 = 2;
        try {
            MediaSource mediaSource = this.mediaSource;
            try {
                if (mediaSource != null && this.pendingPrepareCount <= 0) {
                    if (j11 == C16311C.TIME_UNSET) {
                        setState(4);
                        i15 = 2;
                        j15 = j11;
                        try {
                            resetInternal(false, false, true, false, true);
                            i11 = i15;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        j15 = j11;
                        try {
                            if (mediaPeriodId.equals(this.playbackInfo.periodId)) {
                                MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
                                if (playingPeriod != null) {
                                    try {
                                        if (!playingPeriod.prepared || j15 == j13) {
                                            adjustedSeekPositionUs = j15;
                                        } else {
                                            adjustedSeekPositionUs = playingPeriod.mediaPeriod.getAdjustedSeekPositionUs(j15, this.seekParameters);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i15 = 2;
                                    }
                                } else {
                                    adjustedSeekPositionUs = j15;
                                }
                                long j16 = adjustedSeekPositionUs;
                                try {
                                    if (C16311C.usToMs(adjustedSeekPositionUs) == C16311C.usToMs(this.playbackInfo.positionUs)) {
                                        i12 = 2;
                                        this.playbackInfo = copyWithNewPosition(mediaPeriodId, this.playbackInfo.positionUs, j12);
                                        if (z11) {
                                            this.playbackInfoUpdate.setPositionDiscontinuity(i12);
                                        }
                                    } else {
                                        i14 = 2;
                                        j14 = j16;
                                    }
                                    maybeReleaseFadeOutPeriod(true);
                                    this.audioFadeControl.reset();
                                    this.shouldStartCrossFade = false;
                                    this.shouldDisplayFadeInMetadata = false;
                                } catch (Throwable th4) {
                                    th = th4;
                                    r13 = mediaPeriodId;
                                    r12 = j12;
                                    f10 = 2.8E-45f;
                                    j11 = j15;
                                    r11 = r13;
                                    r10 = r12;
                                    r15 = f10;
                                    this.playbackInfo = copyWithNewPosition(r11, j11, r10);
                                    if (z11) {
                                        this.playbackInfoUpdate.setPositionDiscontinuity(r15);
                                    }
                                    maybeReleaseFadeOutPeriod(true);
                                    this.audioFadeControl.reset();
                                    this.shouldStartCrossFade = false;
                                    this.shouldDisplayFadeInMetadata = false;
                                    throw th;
                                }
                            }
                            i14 = 2;
                            j14 = j15;
                            mediaPeriodId = mediaPeriodId;
                            j12 = j12;
                            jSeekToPeriodPosition = seekToPeriodPosition(mediaPeriodId, j14);
                            z12 = (z11 ? 1 : 0) | (j15 != jSeekToPeriodPosition);
                            i13 = i14;
                            this.playbackInfo = copyWithNewPosition(mediaPeriodId, jSeekToPeriodPosition, j12);
                            i12 = i13;
                            if (z12) {
                                this.playbackInfoUpdate.setPositionDiscontinuity(i12);
                            }
                            maybeReleaseFadeOutPeriod(true);
                            this.audioFadeControl.reset();
                            this.shouldStartCrossFade = false;
                            this.shouldDisplayFadeInMetadata = false;
                        } catch (Throwable th5) {
                            th = th5;
                            f10 = 2.8E-45f;
                            r13 = mediaPeriodId;
                            r12 = j12;
                        }
                    }
                    j11 = j15;
                    i10 = i15;
                    r11 = mediaPeriodId;
                    r10 = j12;
                    r15 = i10;
                    this.playbackInfo = copyWithNewPosition(r11, j11, r10);
                    if (z11) {
                        this.playbackInfoUpdate.setPositionDiscontinuity(r15);
                    }
                    maybeReleaseFadeOutPeriod(true);
                    this.audioFadeControl.reset();
                    this.shouldStartCrossFade = false;
                    this.shouldDisplayFadeInMetadata = false;
                    throw th;
                }
                i11 = 2;
                j15 = j11;
                this.pendingInitialSeekPosition = seekPosition;
                jSeekToPeriodPosition = j15;
                z12 = z11;
                i13 = i11;
                this.playbackInfo = copyWithNewPosition(mediaPeriodId, jSeekToPeriodPosition, j12);
                i12 = i13;
                if (z12) {
                    this.playbackInfoUpdate.setPositionDiscontinuity(i12);
                }
                maybeReleaseFadeOutPeriod(true);
                this.audioFadeControl.reset();
                this.shouldStartCrossFade = false;
                this.shouldDisplayFadeInMetadata = false;
            } catch (Throwable th6) {
                th = th6;
                r12 = mediaSource;
                f10 = j13;
            }
        } catch (Throwable th7) {
            th = th7;
            i10 = 2;
        }
    }

    private long seekToPeriodPosition(MediaSource.MediaPeriodId mediaPeriodId, long j10) throws ExoPlaybackException {
        return seekToPeriodPosition(mediaPeriodId, j10, this.queue.getPlayingPeriod() != this.queue.getReadingPeriod());
    }

    private void sendMessageInternal(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.getPositionMs() == C16311C.TIME_UNSET) {
            sendMessageToTarget(playerMessage);
            return;
        }
        if (this.mediaSource == null || this.pendingPrepareCount > 0) {
            this.pendingMessages.add(new PendingMessageInfo(playerMessage));
            return;
        }
        PendingMessageInfo pendingMessageInfo = new PendingMessageInfo(playerMessage);
        if (!resolvePendingMessagePosition(pendingMessageInfo)) {
            playerMessage.markAsProcessed(false);
        } else {
            this.pendingMessages.add(pendingMessageInfo);
            Collections.sort(this.pendingMessages);
        }
    }

    private void sendMessageToTarget(PlayerMessage playerMessage) throws ExoPlaybackException {
        if (playerMessage.getHandler().getLooper() != this.handler.getLooper()) {
            this.handler.obtainMessage(16, playerMessage).sendToTarget();
            return;
        }
        deliverMessage(playerMessage);
        int i10 = this.playbackInfo.playbackState;
        if (i10 == 3 || i10 == 2) {
            this.handler.sendEmptyMessage(2);
        }
    }

    private void sendMessageToTargetThread(final PlayerMessage playerMessage) {
        Handler handler = playerMessage.getHandler();
        if (handler.getLooper().getThread().isAlive()) {
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53965a.lambda$sendMessageToTargetThread$0(playerMessage);
                }
            });
        } else {
            Log.m20256w("TAG", "Trying to send message on a dead thread.");
            playerMessage.markAsProcessed(false);
        }
    }

    private void sendPlaybackParametersChangedInternal(PlaybackParameters playbackParameters, boolean z10) {
        this.handler.obtainMessage(17, z10 ? 1 : 0, 0, playbackParameters).sendToTarget();
    }

    private void setAllRendererStreamsFinal() {
        for (Renderer renderer : this.renderers) {
            if (renderer.getStream() != null) {
                renderer.setCurrentStreamFinal();
            }
        }
    }

    private void setForegroundModeInternal(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.foregroundMode != z10) {
            this.foregroundMode = z10;
            if (!z10) {
                for (Renderer renderer : this.renderers) {
                    if (renderer.getState() == 0) {
                        renderer.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private void setPlayWhenReadyInternal(boolean z10) throws ExoPlaybackException {
        this.rebuffering = false;
        this.playWhenReady = z10;
        if (!z10) {
            stopRenderers();
            updatePlaybackPositions();
            return;
        }
        int i10 = this.playbackInfo.playbackState;
        if (i10 == 3) {
            startRenderers();
            this.handler.sendEmptyMessage(2);
        } else if (i10 == 2) {
            this.handler.sendEmptyMessage(2);
        }
    }

    private void setPlaybackParametersInternal(PlaybackParameters playbackParameters) {
        this.mediaClock.setPlaybackParameters(playbackParameters);
        sendPlaybackParametersChangedInternal(this.mediaClock.getPlaybackParameters(), true);
    }

    private void setRepeatModeInternal(int i10) throws ExoPlaybackException {
        this.repeatMode = i10;
        if (!this.queue.updateRepeatMode(i10)) {
            seekToCurrentPosition(true);
        }
        handleLoadingMediaPeriodChanged(false);
    }

    private void setSeekParametersInternal(SeekParameters seekParameters) {
        this.seekParameters = seekParameters;
    }

    private void setShuffleModeEnabledInternal(boolean z10) throws ExoPlaybackException {
        this.shuffleModeEnabled = z10;
        if (!this.queue.updateShuffleModeEnabled(z10)) {
            seekToCurrentPosition(true);
        }
        handleLoadingMediaPeriodChanged(false);
    }

    private void setState(int i10) {
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.playbackState != i10) {
            this.playbackInfo = playbackInfo.copyWithPlaybackState(i10);
        }
    }

    private boolean shouldAdvanceFadeInPeriod() {
        MediaPeriodHolder playingPeriod;
        MediaPeriodHolder next;
        if (!this.playWhenReady || !this.audioFadeControl.isCrossFadeEnabled() || !this.audioFadeControl.isCrossFadeInProgress() || (playingPeriod = this.queue.getPlayingPeriod()) == null || (next = playingPeriod.getNext()) == null) {
            return false;
        }
        AudioFadeControl.FadePhase crossFadePhase = this.audioFadeControl.getFadePhase();
        if (this.shouldDisplayFadeInMetadata) {
            return false;
        }
        if (crossFadePhase != AudioFadeControl.FadePhase.FADE_IN && crossFadePhase != AudioFadeControl.FadePhase.COMPLETED) {
            return false;
        }
        this.shouldDisplayFadeInMetadata = true;
        Log.m20250d(TAG, "shouldAdvanceFadeInPeriod() playingPeriodHolderUid: " + playingPeriod.uid + " newPlayingPeriodUid: " + next.uid);
        return true;
    }

    private boolean shouldAdvancePlayingPeriod() {
        MediaPeriodHolder playingPeriod;
        MediaPeriodHolder next;
        if (!this.playWhenReady || (playingPeriod = this.queue.getPlayingPeriod()) == null || (next = playingPeriod.getNext()) == null) {
            return false;
        }
        if ((playingPeriod == this.queue.getReadingPeriod() && !hasReadingPeriodFinishedReading()) || this.rendererPositionUs < next.getStartPositionRendererTime()) {
            return false;
        }
        if (this.audioFadeControl.isCrossFadeEnabled() && this.audioFadeControl.isCrossFadeInProgress()) {
            return false;
        }
        long startPositionRendererTime = next.getStartPositionRendererTime();
        StringBuilder sb2 = new StringBuilder("shouldAdvancePlayingPeriod() TRUE rendererPositionUs: ");
        sb2.append(this.rendererPositionUs);
        C2446B.m3849c(sb2, " nextPlayingPeriodStartTime: ", startPositionRendererTime, " deltaTime: ");
        sb2.append(Math.abs(startPositionRendererTime - this.rendererPositionUs));
        Log.m20250d(TAG, sb2.toString());
        return true;
    }

    private boolean shouldContinueLoading() {
        if (!isLoadingPossible()) {
            return false;
        }
        long totalBufferedDurationUs = getTotalBufferedDurationUs(this.queue.getLoadingPeriod().getNextLoadPositionUs());
        float f10 = this.mediaClock.getPlaybackParameters().speed;
        this.loadControl.setBufferAheadPeriods(this.queue.getLoadingPeriod().mediaPeriod.continueLoadNext() ? this.queue.getBufferAheadPeriods() : -1);
        return this.loadControl.shouldContinueLoading(totalBufferedDurationUs, f10);
    }

    private boolean shouldLoadNextMediaPeriodWithCrossFade() {
        if (!this.audioFadeControl.isCrossFadeEnabled()) {
            Log.m20250d(TAG, "shouldLoadNextMediaPeriodWithCrossFade() should Load Next MediaPeriod because crossfade disabled.");
            return true;
        }
        int length = this.queue.getLength();
        if (!this.audioFadeControl.isCrossFadeInProgress()) {
            if (length >= 2) {
                return false;
            }
            Log.m20250d(TAG, "shouldLoadNextMediaPeriodWithCrossFade() should Load Next MediaPeriod because queue length = " + length);
            return true;
        }
        Log.m20252e(TAG, "shouldLoadNextMediaPeriodWithCrossFade() InProgress phase: " + this.audioFadeControl.getFadePhase() + " queueSize: " + length + " can't load a new period");
        return false;
    }

    private boolean shouldReleaseFadeOutPeriod(boolean z10) {
        MediaPeriodHolder playingPeriod;
        if (this.playWhenReady && this.audioFadeControl.isCrossFadeEnabled() && this.audioFadeControl.isCrossFadeInProgress() && (playingPeriod = this.queue.getPlayingPeriod()) != null && playingPeriod.getPrevious() != null && this.shouldDisplayFadeInMetadata) {
            return z10 || this.audioFadeControl.getFadePhase() == AudioFadeControl.FadePhase.COMPLETED;
        }
        return false;
    }

    private boolean shouldTransitionToReadyState(boolean z10) {
        if (this.enabledRenderers.length == 0) {
            return isTimelineReady();
        }
        if (!z10) {
            return false;
        }
        if (!this.playbackInfo.isLoading) {
            return true;
        }
        MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
        return (loadingPeriod.isFullyBuffered() && loadingPeriod.info.isFinal) || this.loadControl.shouldStartPlayback(getTotalBufferedDurationUs(), this.mediaClock.getPlaybackParameters().speed, this.rebuffering);
    }

    private void startRenderers() throws ExoPlaybackException {
        this.rebuffering = false;
        this.mediaClock.start();
        for (Renderer renderer : this.enabledRenderers) {
            renderer.start();
        }
        if (this.audioFadeControl.isCrossFadeInProgress()) {
            this.audioFadeControl.resumeFadeOut();
        }
    }

    private void stopInternal(boolean z10, boolean z11, boolean z12) {
        resetInternal(z10 || !this.foregroundMode, true, z11, z11, z11);
        this.playbackInfoUpdate.incrementPendingOperationAcks(this.pendingPrepareCount + (z12 ? 1 : 0));
        this.pendingPrepareCount = 0;
        this.loadControl.onStopped();
        setState(1);
    }

    private void stopRenderers() throws ExoPlaybackException {
        Log.m20250d(TAG, "stopRenderers()");
        this.mediaClock.stop();
        for (Renderer renderer : this.enabledRenderers) {
            ensureStopped(renderer);
        }
        if (this.audioFadeControl.isCrossFadeInProgress()) {
            this.audioFadeControl.pauseFadeOut();
        }
    }

    private void updateFadeInPeriodRenderers(MediaPeriodHolder mediaPeriodHolder) throws ExoPlaybackException {
        StringBuilder sb2 = new StringBuilder("updateFadeInPeriodRenderers() IN fadeInPeriodHolder: ");
        sb2.append(mediaPeriodHolder != null ? mediaPeriodHolder.uid : "null");
        Log.m20250d(TAG, sb2.toString());
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        if (playingPeriod == null || mediaPeriodHolder == playingPeriod) {
            Log.m20250d(TAG, "updateFadeInPeriodRenderers() NULL or same fadeIn and playing");
            return;
        }
        boolean[] zArr = new boolean[this.renderers.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                enableRenderers(mediaPeriodHolder, zArr, i11);
                Log.m20250d(TAG, "updateFadeInPeriodRenderers() OUT enabledRendererCount: " + i11);
                return;
            }
            Renderer renderer = rendererArr[i10];
            zArr[i10] = renderer.getState() != 0;
            boolean zIsRendererEnabled = mediaPeriodHolder.getTrackSelectorResult().isRendererEnabled(i10);
            StringBuilder sbM3981c = C2495e.m3981c(i10, "updateFadeInPeriodRenderers() idx: ", " renderer: ");
            sbM3981c.append(renderer.getClass().getSimpleName());
            sbM3981c.append(" state: ");
            sbM3981c.append(renderer.getState());
            sbM3981c.append(" wasEnabled: ");
            sbM3981c.append(zArr[i10]);
            sbM3981c.append(" isEnabledInTrackSelection: ");
            sbM3981c.append(zIsRendererEnabled);
            Log.m20250d(TAG, sbM3981c.toString());
            if (zIsRendererEnabled) {
                i11++;
                if (renderer.getTrackType() == 1) {
                    mediaPeriodHolder.setRendererIdx(i10);
                }
            }
            i10++;
        }
    }

    private void updateIsLoading() {
        MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
        boolean z10 = this.shouldContinueLoading || (loadingPeriod != null && loadingPeriod.mediaPeriod.isLoading());
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (z10 != playbackInfo.isLoading) {
            this.playbackInfo = playbackInfo.copyWithIsLoading(z10);
        }
    }

    private void updateLoadControlTrackSelection(TrackGroupArray trackGroupArray, TrackSelectorResult trackSelectorResult) {
        this.loadControl.onTracksSelected(this.renderers, trackGroupArray, trackSelectorResult.selections);
    }

    private void updatePeriods() throws ExoPlaybackException, IOException {
        MediaSource mediaSource = this.mediaSource;
        if (mediaSource == null) {
            return;
        }
        if (this.pendingPrepareCount > 0) {
            mediaSource.maybeThrowSourceInfoRefreshError();
            return;
        }
        maybeUpdateLoadingPeriod();
        maybeUpdateCachingPeriod();
        maybeUpdateReadingPeriod();
        maybeUpdateFadeInPeriod();
        maybeUpdateFadeOutPeriod();
        maybeReleaseFadeOutPeriod(false);
        maybeUpdatePlayingPeriod();
    }

    private void updatePlaybackPositions() throws ExoPlaybackException {
        ExoPlayerImplInternal exoPlayerImplInternal;
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        if (playingPeriod == null) {
            return;
        }
        long discontinuity = playingPeriod.prepared ? playingPeriod.mediaPeriod.readDiscontinuity() : -9223372036854775807L;
        if (discontinuity != C16311C.TIME_UNSET) {
            resetRendererPosition(discontinuity);
            if (discontinuity != this.playbackInfo.positionUs) {
                PlaybackInfo playbackInfo = this.playbackInfo;
                exoPlayerImplInternal = this;
                exoPlayerImplInternal.playbackInfo = exoPlayerImplInternal.copyWithNewPosition(playbackInfo.periodId, discontinuity, playbackInfo.contentPositionUs);
                exoPlayerImplInternal.playbackInfoUpdate.setPositionDiscontinuity(4);
            } else {
                exoPlayerImplInternal = this;
            }
        } else {
            exoPlayerImplInternal = this;
            long jSyncAndGetPositionUs = exoPlayerImplInternal.mediaClock.syncAndGetPositionUs(playingPeriod != exoPlayerImplInternal.queue.getReadingPeriod());
            exoPlayerImplInternal.rendererPositionUs = jSyncAndGetPositionUs;
            long periodTime = playingPeriod.toPeriodTime(jSyncAndGetPositionUs);
            exoPlayerImplInternal.maybeTriggerPendingMessages(exoPlayerImplInternal.playbackInfo.positionUs, periodTime);
            exoPlayerImplInternal.playbackInfo.positionUs = periodTime;
        }
        exoPlayerImplInternal.playbackInfo.bufferedPositionUs = exoPlayerImplInternal.queue.getLoadingPeriod().getBufferedPositionUs();
        exoPlayerImplInternal.playbackInfo.totalBufferedDurationUs = exoPlayerImplInternal.getTotalBufferedDurationUs();
    }

    private void updatePlayingPeriodRenderers(MediaPeriodHolder mediaPeriodHolder, boolean z10) throws ExoPlaybackException {
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        StringBuilder sb2 = new StringBuilder("updatePlayingPeriodRenderers() IN oldPeriodHolder: ");
        sb2.append(mediaPeriodHolder != null ? mediaPeriodHolder.uid : "null");
        sb2.append(" newPlayingPeriodHolder: ");
        sb2.append(playingPeriod != null ? playingPeriod.uid : "null");
        sb2.append(" disableOldRenderers: ");
        sb2.append(z10);
        Log.m20250d(TAG, sb2.toString());
        if (playingPeriod == null || mediaPeriodHolder == playingPeriod) {
            Log.m20250d(TAG, "updatePlayingPeriodRenderers() NULL or same New and Old");
            return;
        }
        boolean[] zArr = new boolean[this.renderers.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            Renderer[] rendererArr = this.renderers;
            if (i10 >= rendererArr.length) {
                this.playbackInfo = this.playbackInfo.copyWithTrackInfo(playingPeriod.getTrackGroups(), playingPeriod.getTrackSelectorResult());
                enableRenderers(this.queue.getPlayingPeriod(), zArr, i11);
                Log.m20250d(TAG, "updatePlayingPeriodRenderers() OUT enabledRendererCount: " + i11);
                return;
            }
            Renderer renderer = rendererArr[i10];
            zArr[i10] = renderer.getState() != 0;
            Log.m20250d(TAG, "updatePlayingPeriodRenderers() renderer: " + renderer.getClass().getSimpleName() + " state: " + renderer.getState() + " wasEnabled: " + zArr[i10] + " isEnabledInTrackSelection: " + playingPeriod.getTrackSelectorResult().isRendererEnabled(i10));
            if (playingPeriod.getTrackSelectorResult().isRendererEnabled(i10)) {
                i11++;
            }
            if (zArr[i10] && (!playingPeriod.getTrackSelectorResult().isRendererEnabled(i10) || (renderer.isCurrentStreamFinal() && (mediaPeriodHolder == null || renderer.getStream() == mediaPeriodHolder.sampleStreams[i10])))) {
                if (z10) {
                    disableRenderer(renderer);
                } else {
                    this.mediaClock.onRendererDisabled(renderer);
                }
            }
            i10++;
        }
    }

    private void updateTrackSelectionPlaybackSpeed(float f10) {
        for (MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod(); playingPeriod != null; playingPeriod = playingPeriod.getNext()) {
            for (TrackSelection trackSelection : playingPeriod.getTrackSelectorResult().selections.getAll()) {
                if (trackSelection != null) {
                    trackSelection.onPlaybackSpeed(f10);
                }
            }
        }
    }

    private synchronized void waitUninterruptibly(Supplier<Boolean> supplier, long j10) {
        long jElapsedRealtime = this.clock.elapsedRealtime() + j10;
        boolean z10 = false;
        while (!supplier.get().booleanValue() && j10 > 0) {
            try {
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jElapsedRealtime - this.clock.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public long getCurrentPositionExact() {
        try {
            updatePlaybackPositions();
        } catch (Exception e10) {
            Log.m20257w(TAG, "Failed to update playback position ", e10);
        }
        return this.playbackInfo.positionUs;
    }

    public Looper getPlaybackLooper() {
        return this.internalPlaybackThread.getLooper();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            int i10 = message.what;
            if (i10 == 50) {
                invalidateMediaPeriodQueueInternal();
            } else if (i10 != 51) {
                switch (i10) {
                    case 0:
                        prepareInternal((MediaSource) message.obj, message.arg1 != 0, message.arg2 != 0);
                        break;
                    case 1:
                        setPlayWhenReadyInternal(message.arg1 != 0);
                        break;
                    case 2:
                        doSomeWork();
                        break;
                    case 3:
                        seekToInternal((SeekPosition) message.obj);
                        break;
                    case 4:
                        setPlaybackParametersInternal((PlaybackParameters) message.obj);
                        break;
                    case 5:
                        setSeekParametersInternal((SeekParameters) message.obj);
                        break;
                    case 6:
                        stopInternal(false, message.arg1 != 0, true);
                        break;
                    case 7:
                        releaseInternal();
                        return true;
                    case 8:
                        handleSourceInfoRefreshed((MediaSourceRefreshInfo) message.obj);
                        break;
                    case 9:
                        handlePeriodPrepared((MediaPeriod) message.obj);
                        break;
                    case 10:
                        handleContinueLoadingRequested((MediaPeriod) message.obj);
                        break;
                    case 11:
                        reselectTracksInternal();
                        break;
                    case 12:
                        setRepeatModeInternal(message.arg1);
                        break;
                    case 13:
                        setShuffleModeEnabledInternal(message.arg1 != 0);
                        break;
                    case 14:
                        setForegroundModeInternal(message.arg1 != 0, (AtomicBoolean) message.obj);
                        break;
                    case 15:
                        sendMessageInternal((PlayerMessage) message.obj);
                        break;
                    case 16:
                        sendMessageToTargetThread((PlayerMessage) message.obj);
                        break;
                    case 17:
                        handlePlaybackParameters((PlaybackParameters) message.obj, message.arg1 != 0);
                        break;
                    default:
                        return false;
                }
            } else {
                invalidateNonPlayingMediaPeriodQueueInternal();
            }
            maybeNotifyPlaybackInfoChanged();
        } catch (ExoPlaybackException e10) {
            Log.m20253e(TAG, getExoPlaybackExceptionMessage(e10), e10);
            stopInternal(true, false, false);
            this.playbackInfo = this.playbackInfo.copyWithPlaybackError(e10);
            maybeNotifyPlaybackInfoChanged();
        } catch (IOException e11) {
            Log.m20253e(TAG, "Source error.", e11);
            stopInternal(false, false, false);
            this.playbackInfo = this.playbackInfo.copyWithPlaybackError(ExoPlaybackException.createForSource(e11));
            maybeNotifyPlaybackInfoChanged();
        } catch (OutOfMemoryError | RuntimeException e12) {
            Log.m20253e(TAG, "Internal runtime error.", e12);
            ExoPlaybackException exoPlaybackExceptionCreateForOutOfMemoryError = e12 instanceof OutOfMemoryError ? ExoPlaybackException.createForOutOfMemoryError((OutOfMemoryError) e12) : ExoPlaybackException.createForUnexpected((RuntimeException) e12);
            stopInternal(true, false, false);
            this.playbackInfo = this.playbackInfo.copyWithPlaybackError(exoPlaybackExceptionCreateForOutOfMemoryError);
            maybeNotifyPlaybackInfoChanged();
        }
        return true;
    }

    public void invalidateMediaPeriodQueue() {
        this.handler.obtainMessage(50).sendToTarget();
    }

    public void invalidateNonPlayingMediaPeriodQueue() {
        this.handler.obtainMessage(51).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.DefaultMediaClock.PlaybackParameterListener
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        sendPlaybackParametersChangedInternal(playbackParameters, false);
    }

    @Override // com.google.android.exoplayer2.source.MediaPeriod.Callback
    public void onPrepared(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(9, mediaPeriod).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource.MediaSourceCaller
    public void onSourceInfoRefreshed(MediaSource mediaSource, Timeline timeline) {
        this.handler.obtainMessage(8, new MediaSourceRefreshInfo(mediaSource, timeline)).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.trackselection.TrackSelector.InvalidationListener
    public void onTrackSelectionsInvalidated() {
        this.handler.sendEmptyMessage(11);
    }

    public void prepare(MediaSource mediaSource, boolean z10, boolean z11) {
        this.handler.obtainMessage(0, z10 ? 1 : 0, z11 ? 1 : 0, mediaSource).sendToTarget();
    }

    public synchronized void release() {
        if (!this.released && this.internalPlaybackThread.isAlive()) {
            this.handler.sendEmptyMessage(7);
            boolean z10 = false;
            while (!this.released) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void seekTo(Timeline timeline, int i10, long j10) {
        this.handler.obtainMessage(3, new SeekPosition(timeline, i10, j10)).sendToTarget();
    }

    @Override // com.google.android.exoplayer2.PlayerMessage.Sender
    public synchronized void sendMessage(PlayerMessage playerMessage) {
        if (!this.released && this.internalPlaybackThread.isAlive()) {
            this.handler.obtainMessage(15, playerMessage).sendToTarget();
            return;
        }
        Log.m20256w(TAG, "Ignoring messages sent after release.");
        playerMessage.markAsProcessed(false);
    }

    public synchronized boolean setForegroundMode(boolean z10) {
        if (!this.released && this.internalPlaybackThread.isAlive()) {
            boolean z11 = false;
            if (z10) {
                this.handler.obtainMessage(14, 1, 0).sendToTarget();
                return true;
            }
            final AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.handler.obtainMessage(14, 0, 0, atomicBoolean).sendToTarget();
            waitUninterruptibly(new Supplier() { // from class: com.google.android.exoplayer2.p
                @Override // java.util.function.Supplier
                public final Object get() {
                    return Boolean.valueOf(atomicBoolean.get());
                }
            }, this.DEFAULT_RELEASE_TIMEOUT_MS);
            while (!atomicBoolean.get()) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z11 = true;
                }
            }
            if (z11) {
                Thread.currentThread().interrupt();
            }
            return atomicBoolean.get();
        }
        return true;
    }

    public void setPlayWhenReady(boolean z10) {
        this.handler.obtainMessage(1, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.handler.obtainMessage(4, playbackParameters).sendToTarget();
    }

    public void setRepeatMode(int i10) {
        this.handler.obtainMessage(12, i10, 0).sendToTarget();
    }

    public void setSeekParameters(SeekParameters seekParameters) {
        this.handler.obtainMessage(5, seekParameters).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z10) {
        this.handler.obtainMessage(13, z10 ? 1 : 0, 0).sendToTarget();
    }

    public void stop(boolean z10) {
        this.handler.obtainMessage(6, z10 ? 1 : 0, 0).sendToTarget();
    }

    private long getTotalBufferedDurationUs(long j10) {
        MediaPeriodHolder loadingPeriod = this.queue.getLoadingPeriod();
        if (loadingPeriod == null) {
            return 0L;
        }
        return Math.max(0L, j10 - loadingPeriod.toPeriodTime(this.rendererPositionUs));
    }

    @Override // com.google.android.exoplayer2.source.SequenceableLoader.Callback
    public void onContinueLoadingRequested(MediaPeriod mediaPeriod) {
        this.handler.obtainMessage(10, mediaPeriod).sendToTarget();
    }

    private long seekToPeriodPosition(MediaSource.MediaPeriodId mediaPeriodId, long j10, boolean z10) throws ExoPlaybackException {
        Log.m20250d(TAG, "seekToPeriodPosition() periodUid: " + mediaPeriodId.periodUid + " position: " + j10 + " forceDisableRenderers: " + z10);
        stopRenderers();
        this.rebuffering = false;
        PlaybackInfo playbackInfo = this.playbackInfo;
        if (playbackInfo.playbackState != 1 && !playbackInfo.timeline.isEmpty()) {
            setState(2);
        }
        this.queue.resetCaching();
        MediaPeriodHolder playingPeriod = this.queue.getPlayingPeriod();
        MediaPeriodHolder mediaPeriodHolderAdvancePlayingPeriod = playingPeriod;
        while (mediaPeriodHolderAdvancePlayingPeriod != null) {
            if (mediaPeriodId.equals(mediaPeriodHolderAdvancePlayingPeriod.info.f53898id) && mediaPeriodHolderAdvancePlayingPeriod.prepared) {
                this.queue.removeAfter(mediaPeriodHolderAdvancePlayingPeriod);
                break;
            }
            mediaPeriodHolderAdvancePlayingPeriod = this.queue.advancePlayingPeriod();
        }
        if (z10 || playingPeriod != mediaPeriodHolderAdvancePlayingPeriod || (mediaPeriodHolderAdvancePlayingPeriod != null && mediaPeriodHolderAdvancePlayingPeriod.toRendererTime(j10) < 0)) {
            for (Renderer renderer : this.enabledRenderers) {
                disableRenderer(renderer);
            }
            this.enabledRenderers = new Renderer[0];
            Log.m20250d(TAG, "seekToPeriodPosition() oldPlayingPeriodHolder IS NULL");
            if (mediaPeriodHolderAdvancePlayingPeriod != null) {
                mediaPeriodHolderAdvancePlayingPeriod.setRendererOffset(0L);
            }
            playingPeriod = null;
        }
        if (mediaPeriodHolderAdvancePlayingPeriod != null) {
            updatePlayingPeriodRenderers(playingPeriod, true);
            if (mediaPeriodHolderAdvancePlayingPeriod.hasEnabledTracks) {
                j10 = mediaPeriodHolderAdvancePlayingPeriod.mediaPeriod.seekToUs(j10);
                mediaPeriodHolderAdvancePlayingPeriod.mediaPeriod.discardBuffer(j10 - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
            }
            resetRendererPosition(j10);
            maybeContinueLoading();
        } else {
            this.queue.clear(true);
            this.playbackInfo = this.playbackInfo.copyWithTrackInfo(TrackGroupArray.EMPTY, this.emptyTrackSelectorResult);
            resetRendererPosition(j10);
        }
        handleLoadingMediaPeriodChanged(false);
        this.handler.sendEmptyMessage(2);
        return j10;
    }
}
