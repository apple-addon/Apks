package com.apple.android.music.playback.player.mediasource;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.player.BaseMediaPlayerListener;
import com.apple.android.music.playback.player.MediaPlayer;
import com.apple.android.music.playback.player.PlaybackEventControl;
import com.apple.android.music.playback.player.PlayerMediaItemPositionProvider;
import com.apple.android.music.playback.player.datasource.PlayerDataSourceFactory;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueUpdate;
import com.apple.android.music.playback.util.ThreadUtils;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.appledrm.DrmManager;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p603dc.C18088c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackQueueMediaSource extends BaseMediaSource implements PlaybackQueueManager.Listener, MediaSourcePrepareListener {
    private static final String TAG = "QueueMediaSource";
    private final PlaybackAssetRequestManager assetRequestManager;
    private final PlayerDataSourceFactory dataSourceFactory;
    private final DrmManager drmManager;
    private final PlaybackEventControl eventControl;
    private PlayerMediaItemPositionProvider itemPositionProvider;
    private TransferListener mediaTransferListener;
    private Handler playbackHandler;
    private final PlaybackQueueManager playbackQueueManager;
    private int playbackState;
    private final MediaPlayer.ListenerDelegate playerListenerDelegate;
    private final MediaSourcePrepareListener sourcePrepareListener;
    private long prepareStartTimestampMs = SystemClock.elapsedRealtime();
    private final MediaPlayer.Listener playerListener = new MediaPlayerListenerImpl(this);
    private final Map<Long, MediaSourceHolder> sourceHolders = new HashMap();
    private final Map<Long, MediaSource.MediaSourceCaller> sourceCallers = new HashMap();
    private final Map<MediaPeriod, MediaSourceHolder> mediaSourceByMediaPeriod = new HashMap();
    private final Map<Long, Timeline> timelines = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static final class MediaSourceHolder {
        public final List<MediaPeriod> activeMediaPeriods = new ArrayList();
        public final MediaSource mediaSource;

        public MediaSourceHolder(MediaSource mediaSource) {
            this.mediaSource = mediaSource;
        }

        public void reset() {
            this.activeMediaPeriods.clear();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class MediaSourceUpstreamCallerListener implements SourceTimelineCaller.MediaSourceCallerListener {
        private final long queueId;
        private final WeakReference<PlaybackQueueMediaSource> queueMediaSourceRef;

        public MediaSourceUpstreamCallerListener(PlaybackQueueMediaSource playbackQueueMediaSource, long j10) {
            this.queueMediaSourceRef = new WeakReference<>(playbackQueueMediaSource);
            this.queueId = j10;
        }

        @Override // com.apple.android.music.playback.player.mediasource.SourceTimelineCaller.MediaSourceCallerListener
        public void onSourceInfoRefreshed(Timeline timeline) {
            PlaybackQueueMediaSource playbackQueueMediaSource = this.queueMediaSourceRef.get();
            if (playbackQueueMediaSource == null) {
                return;
            }
            playbackQueueMediaSource.refreshTimeline(this.queueId, timeline);
        }
    }

    public PlaybackQueueMediaSource(PlaybackQueueManager playbackQueueManager, PlayerDataSourceFactory playerDataSourceFactory, PlaybackAssetRequestManager playbackAssetRequestManager, PlayerMediaItemPositionProvider playerMediaItemPositionProvider, int i10, PlaybackEventControl playbackEventControl, MediaPlayer.ListenerDelegate listenerDelegate, MediaSourcePrepareListener mediaSourcePrepareListener, DrmManager drmManager) {
        this.playbackQueueManager = playbackQueueManager;
        this.dataSourceFactory = playerDataSourceFactory;
        this.assetRequestManager = playbackAssetRequestManager;
        this.itemPositionProvider = playerMediaItemPositionProvider;
        this.playbackState = i10;
        this.eventControl = playbackEventControl;
        this.playerListenerDelegate = listenerDelegate;
        this.sourcePrepareListener = mediaSourcePrepareListener;
        playbackQueueManager.addListener(this);
        this.drmManager = drmManager;
    }

    private MediaSource createMediaSource(PlayerMediaItem playerMediaItem, String str) {
        playerMediaItem.getSubscriptionStoreId();
        playerMediaItem.getTitle();
        return PlayerMediaSourceFactory.createMediaSource(playerMediaItem, this.dataSourceFactory, this.assetRequestManager, this.itemPositionProvider, this.eventControl, str, this.mediaTransferListener, this, this.drmManager);
    }

    private void createPlaybackHandler() {
        synchronized (this) {
            try {
                Looper looperMyLooper = Looper.myLooper();
                if (this.playbackHandler == null && looperMyLooper != null) {
                    this.playbackHandler = new Handler(looperMyLooper);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void destroyPlaybackHandler() {
        synchronized (this) {
            this.playbackHandler = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPlaybackQueueTimelineInvalidated$0(PlaybackQueueManager playbackQueueManager) {
        this.timelines.size();
        refreshSourceInfo(new PlaybackQueueTimeline(playbackQueueManager, this.timelines));
    }

    private void maybeReleaseSource(MediaSourceHolder mediaSourceHolder) {
        long jLongValue;
        if (mediaSourceHolder.activeMediaPeriods.isEmpty()) {
            Iterator<Map.Entry<Long, MediaSourceHolder>> it = this.sourceHolders.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    jLongValue = 0;
                    break;
                }
                Map.Entry<Long, MediaSourceHolder> next = it.next();
                if (next.getValue() == mediaSourceHolder) {
                    jLongValue = next.getKey().longValue();
                    break;
                }
            }
            MediaSource.MediaSourceCaller mediaSourceCaller = this.sourceCallers.get(Long.valueOf(jLongValue));
            if (mediaSourceCaller != null) {
                mediaSourceHolder.mediaSource.releaseSource(mediaSourceCaller);
            }
            this.sourceHolders.remove(Long.valueOf(jLongValue));
            this.sourceCallers.remove(Long.valueOf(jLongValue));
            this.timelines.remove(Long.valueOf(jLongValue));
        }
    }

    private void postOrRun(Runnable runnable) {
        synchronized (this) {
            try {
                Handler handler = this.playbackHandler;
                if (handler == null) {
                    return;
                }
                if (handler.getLooper() == Looper.myLooper()) {
                    runnable.run();
                } else {
                    this.playbackHandler.post(runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void prepareMediaSourceUpstream(PlayerQueueItem playerQueueItem) {
        if (playerQueueItem == null) {
            return;
        }
        long playbackQueueId = playerQueueItem.getPlaybackQueueId();
        MediaSourceHolder mediaSourceHolder = new MediaSourceHolder(createMediaSource(playerQueueItem.getItem(), this.playbackQueueManager.getFeatureNameAtIndex(this.playbackQueueManager.indexOfId(playbackQueueId))));
        this.itemPositionProvider = null;
        SourceTimelineCaller sourceTimelineCaller = new SourceTimelineCaller(new MediaSourceUpstreamCallerListener(this, playbackQueueId));
        mediaSourceHolder.mediaSource.prepareSource(sourceTimelineCaller, this.mediaTransferListener);
        this.sourceHolders.put(Long.valueOf(playbackQueueId), mediaSourceHolder);
        this.sourceCallers.put(Long.valueOf(playbackQueueId), sourceTimelineCaller);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshTimeline(long j10, Timeline timeline) {
        this.timelines.put(Long.valueOf(j10), timeline);
        refreshSourceInfo(new PlaybackQueueTimeline(this.playbackQueueManager, this.timelines));
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public MediaPeriod createPeriod(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j10) {
        try {
            Long l = (Long) mediaPeriodId.periodUid;
            long jLongValue = l.longValue();
            int iIndexOfId = this.playbackQueueManager.indexOfId(jLongValue);
            if (iIndexOfId < 0 || iIndexOfId >= this.playbackQueueManager.getItemCount()) {
                return new InvalidQueueItemMediaPeriod(iIndexOfId);
            }
            PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(iIndexOfId);
            MediaSourceHolder mediaSourceHolder = this.sourceHolders.get(l);
            if (mediaSourceHolder == null) {
                prepareMediaSourceUpstream(itemAtIndex);
                mediaSourceHolder = this.sourceHolders.get(l);
                if (mediaSourceHolder == null) {
                    return new InvalidQueueItemMediaPeriod(iIndexOfId);
                }
            }
            MediaPeriod mediaPeriodCreatePeriod = mediaSourceHolder.mediaSource.createPeriod(mediaPeriodId, allocator, j10);
            this.mediaSourceByMediaPeriod.put(mediaPeriodCreatePeriod, mediaSourceHolder);
            mediaSourceHolder.activeMediaPeriods.add(mediaPeriodCreatePeriod);
            PlayerQueueItem itemAtIndex2 = this.playbackQueueManager.getItemAtIndex(iIndexOfId);
            if (itemAtIndex2 != null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j11 = this.prepareStartTimestampMs;
                if (j11 != C16311C.TIME_UNSET) {
                    this.eventControl.startEvent(jLongValue, 1, j11);
                    this.prepareStartTimestampMs = C16311C.TIME_UNSET;
                }
                if (mediaPeriodCreatePeriod instanceof PlaybackAssetMediaPeriod) {
                    ((PlaybackAssetMediaPeriod) mediaPeriodCreatePeriod).setCreatedTime(jElapsedRealtime);
                    return mediaPeriodCreatePeriod;
                }
                this.eventControl.onPeriodCreated(jLongValue, itemAtIndex2.getItem(), jElapsedRealtime, this.playbackQueueManager.getFeatureNameAtIndex(iIndexOfId));
            }
            return mediaPeriodCreatePeriod;
        } catch (Exception e10) {
            e10.toString();
            return new InvalidQueueItemMediaPeriod(-1);
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void disableInternal() {
        for (Long l : this.sourceHolders.keySet()) {
            MediaSourceHolder mediaSourceHolder = this.sourceHolders.get(l);
            if (mediaSourceHolder != null) {
                mediaSourceHolder.mediaSource.disable(this.sourceCallers.get(l));
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void enableInternal() {
        for (Long l : this.sourceHolders.keySet()) {
            MediaSourceHolder mediaSourceHolder = this.sourceHolders.get(l);
            if (mediaSourceHolder != null) {
                mediaSourceHolder.mediaSource.enable(this.sourceCallers.get(l));
            }
        }
    }

    public Bundle getMediaPeriodAssetInfo(long j10) {
        MediaSourceHolder mediaSourceHolder = this.sourceHolders.get(Long.valueOf(j10));
        Bundle assetInfo = null;
        if (mediaSourceHolder != null) {
            for (MediaPeriod mediaPeriod : mediaSourceHolder.activeMediaPeriods) {
                if (mediaPeriod instanceof PlaybackAssetMediaPeriod) {
                    assetInfo = ((PlaybackAssetMediaPeriod) mediaPeriod).getAssetInfo();
                } else if (mediaPeriod instanceof PlayerHlsMediaPeriod) {
                    assetInfo = ((PlayerHlsMediaPeriod) mediaPeriod).getAssetInfo();
                } else if (mediaPeriod instanceof PlayerUrlStreamMediaPeriod) {
                    assetInfo = ((PlayerUrlStreamMediaPeriod) mediaPeriod).getAssetInfo();
                }
                if (assetInfo != null) {
                    break;
                }
            }
        }
        return assetInfo;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void maybeThrowSourceInfoRefreshError() throws IOException {
        Iterator<Long> it = this.sourceHolders.keySet().iterator();
        while (it.hasNext()) {
            MediaSourceHolder mediaSourceHolder = this.sourceHolders.get(it.next());
            if (mediaSourceHolder != null) {
                mediaSourceHolder.mediaSource.maybeThrowSourceInfoRefreshError();
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueTimelineInvalidated(final PlaybackQueueManager playbackQueueManager) {
        postOrRun(new Runnable() { // from class: com.apple.android.music.playback.player.mediasource.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f47017a.lambda$onPlaybackQueueTimelineInvalidated$0(playbackQueueManager);
            }
        });
    }

    @Override // com.apple.android.music.playback.player.mediasource.MediaSourcePrepareListener
    public void onSourcePrepared(long j10) {
        this.sourcePrepareListener.onSourcePrepared(j10);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void prepareSourceInternal(TransferListener transferListener) {
        long playbackQueueId;
        MediaSourceHolder mediaSourceHolder;
        createPlaybackHandler();
        this.mediaTransferListener = transferListener;
        this.playerListenerDelegate.addListener(this.playerListener);
        PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(this.playbackQueueManager.getCurrentIndex());
        if (itemAtIndex != null) {
            playbackQueueId = itemAtIndex.getPlaybackQueueId();
            mediaSourceHolder = this.sourceHolders.get(Long.valueOf(playbackQueueId));
        } else {
            playbackQueueId = 0;
            mediaSourceHolder = null;
        }
        if (mediaSourceHolder != null) {
            mediaSourceHolder.mediaSource.releaseSource(this.sourceCallers.get(Long.valueOf(playbackQueueId)));
        }
        prepareMediaSourceUpstream(itemAtIndex);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    public void releasePeriod(MediaPeriod mediaPeriod) {
        Objects.toString(mediaPeriod);
        MediaSourceHolder mediaSourceHolderRemove = this.mediaSourceByMediaPeriod.remove(mediaPeriod);
        if (mediaSourceHolderRemove == null) {
            Objects.toString(mediaPeriod);
            return;
        }
        mediaSourceHolderRemove.mediaSource.releasePeriod(mediaPeriod);
        mediaSourceHolderRemove.activeMediaPeriods.remove(mediaPeriod);
        maybeReleaseSource(mediaSourceHolderRemove);
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource
    public void releaseSourceInternal() {
        this.sourceHolders.size();
        destroyPlaybackHandler();
        ArrayList<MediaPeriod> arrayList = new ArrayList();
        for (Long l : this.sourceHolders.keySet()) {
            MediaSourceHolder mediaSourceHolder = this.sourceHolders.get(l);
            if (mediaSourceHolder == null) {
                C18088c.m24075b(ThreadUtils.INSTANCE.dumpAllThreads());
            } else {
                arrayList.addAll(mediaSourceHolder.activeMediaPeriods);
                MediaSource.MediaSourceCaller mediaSourceCaller = this.sourceCallers.get(l);
                if (mediaSourceCaller != null) {
                    mediaSourceHolder.mediaSource.releaseSource(mediaSourceCaller);
                }
                mediaSourceHolder.reset();
            }
        }
        for (MediaPeriod mediaPeriod : arrayList) {
            Objects.toString(mediaPeriod);
            releasePeriod(mediaPeriod);
        }
        this.sourceHolders.clear();
        this.sourceCallers.clear();
        this.mediaSourceByMediaPeriod.clear();
        this.mediaTransferListener = null;
        this.playbackQueueManager.removeListener(this);
        this.playerListenerDelegate.removeListener(this.playerListener);
    }

    public void setDiscontinuityReason(int i10) {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class MediaPlayerListenerImpl extends BaseMediaPlayerListener {
        private final WeakReference<PlaybackQueueMediaSource> mediaSourceRef;

        public MediaPlayerListenerImpl(PlaybackQueueMediaSource playbackQueueMediaSource) {
            this.mediaSourceRef = new WeakReference<>(playbackQueueMediaSource);
        }

        @Override // com.apple.android.music.playback.player.BaseMediaPlayerListener, com.apple.android.music.playback.player.MediaPlayer.Listener
        public void onPlaybackIndexChanged(MediaPlayer mediaPlayer, int i10, int i11) {
            PlaybackQueueMediaSource playbackQueueMediaSource;
            int unused = PlaybackQueueMediaSource.this.playbackState;
            if (PlaybackQueueMediaSource.this.playbackState == 1 && (playbackQueueMediaSource = this.mediaSourceRef.get()) != null && i11 >= 0) {
                playbackQueueMediaSource.playbackQueueManager.getItemCount();
            }
        }

        @Override // com.apple.android.music.playback.player.BaseMediaPlayerListener, com.apple.android.music.playback.player.MediaPlayer.Listener
        public void onPlaybackStateChanged(MediaPlayer mediaPlayer, int i10, int i11) {
            PlaybackQueueMediaSource.this.playbackState = i11;
            PlaybackQueueMediaSource playbackQueueMediaSource = this.mediaSourceRef.get();
            if (playbackQueueMediaSource == null) {
                return;
            }
            playbackQueueMediaSource.playbackQueueManager.getCurrentIndex();
        }

        @Override // com.apple.android.music.playback.player.MediaPlayer.Listener
        public void onPlaybackModeChanged(MediaPlayer mediaPlayer, PlaybackModeContainer playbackModeContainer) {
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackModeChange(PlaybackQueueManager playbackQueueManager, PlaybackModeContainer playbackModeContainer) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueChanged(PlaybackQueueManager playbackQueueManager, int i10) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueError(PlaybackQueueManager playbackQueueManager, Exception exc) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemMetadataChanged(PlaybackQueueManager playbackQueueManager, PlayerQueueItem playerQueueItem) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemsAdded(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueUpdated(PlaybackQueueManager playbackQueueManager, PlaybackQueueUpdate playbackQueueUpdate) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackRepeatModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackShuffleModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onReadyToAddContinuousProvider(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
    public void onPlaybackQueueItemProviderError(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider playbackQueueItemProvider, Exception exc) {
    }
}
