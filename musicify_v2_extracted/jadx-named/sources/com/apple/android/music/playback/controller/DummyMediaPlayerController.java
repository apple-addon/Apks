package com.apple.android.music.playback.controller;

import android.os.Handler;
import android.view.Surface;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.player.PlayerMediaItemPositionProvider;
import com.apple.android.music.playback.player.TimedTextOutput;
import com.apple.android.music.playback.queue.LookupType;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u0007H\u0016J(\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u0005H\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000eH\u0016J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\u0012\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010!\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0017H\u0016J \u0010\"\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\u00172\u0006\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020\u000eH\u0016J\u0010\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u000eH\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u000eH\u0016J\u0010\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000eH\u0016J\u0010\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u000eH\u0016J\u0010\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u000eH\u0016J\u0010\u00100\u001a\u00020\u00052\u0006\u00101\u001a\u000202H\u0016J\u0012\u00103\u001a\u00020\u00052\b\u00104\u001a\u0004\u0018\u000105H\u0016J\u001c\u00106\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u00020\u00052\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0012\u0010>\u001a\u00020\u00052\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u000eH\u0016J\u0010\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020\u0007H\u0016J\b\u0010E\u001a\u00020\u000eH\u0016J\b\u0010F\u001a\u00020\u000eH\u0016J\b\u0010G\u001a\u00020\u0017H\u0016J\b\u0010H\u001a\u00020\u0017H\u0016J\b\u0010I\u001a\u00020\u0017H\u0016J\b\u0010J\u001a\u00020\u0017H\u0016J\u000e\u0010K\u001a\b\u0012\u0004\u0012\u00020=0LH\u0016J\n\u0010M\u001a\u0004\u0018\u00010NH\u0016J\b\u0010O\u001a\u00020\u000eH\u0016J\b\u0010P\u001a\u00020\u000eH\u0016J\b\u0010Q\u001a\u00020\u000eH\u0016J\n\u0010R\u001a\u0004\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020\u0017H\u0016J\n\u0010U\u001a\u0004\u0018\u00010SH\u0016J\n\u0010V\u001a\u0004\u0018\u00010SH\u0016J\b\u0010W\u001a\u00020\u000eH\u0016J\b\u0010X\u001a\u00020\u000eH\u0016J\n\u0010Y\u001a\u0004\u0018\u00010SH\u0016J\b\u0010Z\u001a\u00020\u0007H\u0016J\u0010\u0010[\u001a\u00020\u00052\u0006\u0010\\\u001a\u00020\u000eH\u0016J\u000e\u0010]\u001a\b\u0012\u0004\u0012\u00020N0^H\u0016J\u000e\u0010_\u001a\b\u0012\u0004\u0012\u00020N0^H\u0016J\b\u0010`\u001a\u00020\u0007H\u0016J\b\u0010a\u001a\u000202H\u0016J\b\u0010b\u001a\u00020\u0007H\u0016J\b\u0010c\u001a\u00020\u000eH\u0016J\b\u0010d\u001a\u00020\u000eH\u0016J\b\u0010e\u001a\u00020\u000eH\u0016J\b\u0010f\u001a\u00020\u000eH\u0016J\b\u0010g\u001a\u00020\u000eH\u0016J\b\u0010h\u001a\u000202H\u0016J\b\u0010i\u001a\u00020\u000eH\u0016J\b\u0010j\u001a\u00020\u000eH\u0016J\b\u0010k\u001a\u00020\u000eH\u0016J\b\u0010l\u001a\u00020\u000eH\u0016J\b\u0010m\u001a\u000202H\u0016J\b\u0010n\u001a\u00020\u000eH\u0016J\b\u0010o\u001a\u00020\u0007H\u0016J\b\u0010p\u001a\u00020\u0007H\u0016J\b\u0010q\u001a\u00020\u0007H\u0016J\b\u0010r\u001a\u00020\u0007H\u0016J\b\u0010s\u001a\u00020\u0007H\u0016J\b\u0010t\u001a\u00020\u0007H\u0016J\b\u0010u\u001a\u00020\u0007H\u0016J\b\u0010v\u001a\u00020\u0007H\u0016J\b\u0010w\u001a\u00020\u0007H\u0016J\b\u0010x\u001a\u00020\u0007H\u0016J\b\u0010y\u001a\u00020\u0007H\u0016J\b\u0010z\u001a\u00020\u0007H\u0016J\b\u0010{\u001a\u00020\u0007H\u0016J\b\u0010|\u001a\u00020}H\u0016J\u0010\u0010~\u001a\u00020}2\u0006\u0010\u007f\u001a\u00020\u0017H\u0016J\f\u0010\u0080\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0016J\u0013\u0010\u0082\u0001\u001a\u00020\u00052\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\u0013\u0010\u0085\u0001\u001a\u00020\u00052\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0016J\t\u0010\u0086\u0001\u001a\u00020\u0005H\u0016J\t\u0010\u0087\u0001\u001a\u00020\u0005H\u0016J\u0012\u0010\u0088\u0001\u001a\u00020\u00052\u0007\u0010\u0089\u0001\u001a\u000202H\u0016¨\u0006\u008a\u0001"}, m26487d2 = {"Lcom/apple/android/music/playback/controller/DummyMediaPlayerController;", "Lcom/apple/android/music/playback/controller/MediaPlayerController;", "<init>", "()V", "restoreState", "", "requestLease", "", "block", "prepare", "queueProvider", "Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;", "playWhenReady", "playbackQueueInsertionType", "", "startPlaybackPosition", LookupType.PLAYBACK, "pause", "setPauseReason", "pauseReason", "stop", "seekToPosition", "position", "", "skipToPreviousItem", "skipToNextItem", "skipToQueueItemWithId", "playbackQueueId", "addQueueItems", "insertionType", "clearQueueSection", "removeProvider", "providerToRemove", "removeQueueItemWithId", "moveQueueItemWithId", "sourcePlaybackQueueId", "targetPlaybackQueueId", "moveTargetType", "setRepeatMode", "repeatMode", "setShuffleMode", "shuffleMode", "setCrossFadeState", "crossFadeState", "setCrossFadeDuration", "crossFadeDuration", "setVocalAttenuationMode", "vocalAttenuationState", "setVocalAttenuationLevel", "attenuationLevel", "", "setVideoOutputSurface", "videoOutputSurface", "Landroid/view/Surface;", "setTimedTextOutputHandler", "timedTextOutput", "Lcom/apple/android/music/playback/player/TimedTextOutput;", "handler", "Landroid/os/Handler;", "setTimedTextTrackSelection", "trackSelection", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "setItemPositionProvider", "itemPositionProvider", "Lcom/apple/android/music/playback/player/PlayerMediaItemPositionProvider;", "setRadioLikeState", "radioLikeState", "setContinuousPlaybackState", "enabled", "getContinuousPlaybackState", "getPlaybackState", "getCurrentPosition", "getSavedPlaybackPosition", "getBufferedPosition", "getDuration", "getAvailableTracks", "", "getCurrentItem", "Lcom/apple/android/music/playback/model/PlayerQueueItem;", "getPlaybackQueueIndex", "getPlaybackQueueItemCount", "getPlaybackQueueRepeatableItemCount", "getCurrentContainerStoreId", "", "getCurrentContainerPersistentId", "getContainerArtworkToken", "getCurrentContainerHashId", "getCurrentContainerType", "getCurrentContainerIndex", "getSourceContainerTitle", "getQueueHasMultipleContainers", "setQueueUpcomingItemsMaxCount", "maxCount", "getAllQueueItems", "", "getQueueItems", "isBuffering", "getPlaybackRate", "isLiveStream", "getRepeatMode", "getShuffleMode", "getCrossFadeMode", "getCrossFadeState", "getCrossFadeDuration", "getVocalAttenuationLevel", "getVocalAttenuationMode", "getVocalAttenuationState", "getVideoWidth", "getVideoHeight", "getVideoPixelAspectRatio", "getAudioVariant", "canSkipToNextItem", "canSkipToPreviousItem", "canSkipToQueueItem", "canSeek", "canSetRepeatMode", "canSetShuffleMode", "canSetContinuousPlaybackMode", "canSetCrossFadeMode", "canAppendToPlaybackQueue", "canPrependToPlaybackQueue", "canAddToQueueSection", "canEditPlaybackQueue", "canSetRadioLikeState", "getCurrentPlaybackFormat", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "getTargetedPlaybackFormat", "itemSubscriptionId", "getPlaybackStoreConfiguration", "Lcom/apple/android/music/playback/configuration/PlaybackStoreConfigurationProxy;", "addListener", "listener", "Lcom/apple/android/music/playback/controller/MediaPlayerController$Listener;", "removeListener", "setMediaAssetCacheUpdateWhenReady", "release", "setVolume", "newVolume", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DummyMediaPlayerController implements MediaPlayerController {
    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addListener(MediaPlayerController.Listener listener) {
        C19981l.m26525g(listener, "listener");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addQueueItems(PlaybackQueueItemProvider queueProvider, int insertionType) {
        C19981l.m26525g(queueProvider, "queueProvider");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAddToQueueSection() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAppendToPlaybackQueue() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canEditPlaybackQueue() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canPrependToPlaybackQueue() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSeek() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetContinuousPlaybackMode() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetCrossFadeMode() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetRadioLikeState() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetRepeatMode() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetShuffleMode() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToNextItem() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToPreviousItem() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToQueueItem() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public List<PlayerQueueItem> getAllQueueItems() {
        return new ArrayList();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getAudioVariant() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public Set<MediaPlayerTrackInfo> getAvailableTracks() {
        return new HashSet();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getBufferedPosition() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getContainerArtworkToken() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getContinuousPlaybackState() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeDuration() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeMode() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeState() {
        return 2;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getCurrentContainerHashId() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerIndex() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentContainerPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getCurrentContainerStoreId() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerType() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlayerQueueItem getCurrentItem() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlaybackFormat getCurrentPlaybackFormat() {
        return new PlaybackFormat.Builder().build();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentPosition() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getDuration() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueIndex() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueItemCount() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueRepeatableItemCount() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getPlaybackRate() {
        return 0.0f;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackState() {
        return 3;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean getQueueHasMultipleContainers() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public List<PlayerQueueItem> getQueueItems() {
        return new ArrayList();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getRepeatMode() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getSavedPlaybackPosition() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getShuffleMode() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getSourceContainerTitle() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlaybackFormat getTargetedPlaybackFormat(long itemSubscriptionId) {
        return new PlaybackFormat.Builder().build();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVideoHeight() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getVideoPixelAspectRatio() {
        return 0.0f;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVideoWidth() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getVocalAttenuationLevel() {
        return 0.0f;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVocalAttenuationMode() {
        return 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getVocalAttenuationState() {
        return 3;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isBuffering() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isLiveStream() {
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider queueProvider) {
        C19981l.m26525g(queueProvider, "queueProvider");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeListener(MediaPlayerController.Listener listener) {
        C19981l.m26525g(listener, "listener");
    }

    public void setVolume(float newVolume) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider queueProvider, int playbackQueueInsertionType, boolean playWhenReady) {
        C19981l.m26525g(queueProvider, "queueProvider");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public /* bridge */ /* synthetic */ void setVolume(Float f10) {
        setVolume(f10.floatValue());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider queueProvider, int playbackQueueInsertionType, boolean playWhenReady, int startPlaybackPosition) {
        C19981l.m26525g(queueProvider, "queueProvider");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider queueProvider, boolean playWhenReady) {
        C19981l.m26525g(queueProvider, "queueProvider");
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void clearQueueSection() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void pause() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void play() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void release() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setMediaAssetCacheUpdateWhenReady() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToNextItem() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToPreviousItem() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void stop() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeProvider(PlaybackQueueItemProvider providerToRemove) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeQueueItemWithId(long playbackQueueId) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void seekToPosition(long position) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setContinuousPlaybackState(boolean enabled) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeDuration(int crossFadeDuration) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeState(int crossFadeState) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setItemPositionProvider(PlayerMediaItemPositionProvider itemPositionProvider) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setPauseReason(int pauseReason) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setQueueUpcomingItemsMaxCount(int maxCount) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRadioLikeState(int radioLikeState) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRepeatMode(int repeatMode) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setShuffleMode(int shuffleMode) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextTrackSelection(MediaPlayerTrackInfo trackSelection) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVideoOutputSurface(Surface videoOutputSurface) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationLevel(float attenuationLevel) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationMode(int vocalAttenuationState) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToQueueItemWithId(long playbackQueueId) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void restoreState(boolean requestLease, boolean block) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextOutputHandler(TimedTextOutput timedTextOutput, Handler handler) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void moveQueueItemWithId(long sourcePlaybackQueueId, long targetPlaybackQueueId, int moveTargetType) {
    }
}
