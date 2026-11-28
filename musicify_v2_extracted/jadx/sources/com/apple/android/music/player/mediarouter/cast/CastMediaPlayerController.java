package com.apple.android.music.player.mediarouter.cast;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.playback.configuration.PlaybackStoreConfigurationProxy;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.MediaPlayerException;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.MediaPlayerContextFactory;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.player.PlayerMediaItemPositionProvider;
import com.apple.android.music.playback.player.TimedTextOutput;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LocalPlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackModeContainer;
import com.apple.android.music.playback.queue.PlaybackQueueItemMoved;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemRemoved;
import com.apple.android.music.playback.queue.PlaybackQueueItemsAdded;
import com.apple.android.music.playback.queue.PlaybackQueueManager;
import com.apple.android.music.playback.queue.PlaybackQueueUpdate;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import p202ja.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class CastMediaPlayerController implements MediaPlayerController, Handler.Callback, CastLocalClient {
    public static final int CAST_MAX_VOLUME = 20;
    private static final String DEVICE_FORWARDED = "chromecast";
    private static final int MESSAGE_INITIALIZATION = 40;
    private static final int MESSAGE_NOTIFY_CHROME_CAST_ERROR = 28;
    private static final int MESSAGE_NOTIFY_CURRENT_ITEM_CHANGED = 23;
    private static final int MESSAGE_NOTIFY_ITEM_ENDED = 24;
    private static final int MESSAGE_NOTIFY_MODE_CHANGE = 34;
    private static final int MESSAGE_NOTIFY_NEW_DEVICE_HAS_CONNECTED = 32;
    private static final int MESSAGE_NOTIFY_PLAYBACK_ENDS = 29;
    private static final int MESSAGE_NOTIFY_PLAYBACK_ERROR = 25;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_BUFFERING = 22;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATE_CHANGED = 21;
    private static final int MESSAGE_NOTIFY_PLAYBACK_STATUS_CHANGED = 30;
    private static final int MESSAGE_NOTIFY_QUEUE_CHANGED = 20;
    private static final int MESSAGE_NOTIFY_QUEUE_ITEMS_ADDED = 31;
    private static final int MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER = 33;
    private static final int MESSAGE_NOTIFY_REPEAT_MODE_CHANGE = 27;
    private static final int MESSAGE_NOTIFY_REQUIRES_QUEUE_OVERWRITE = 35;
    private static final int MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGE = 26;
    private static final int MESSAGE_RESTORE = 41;
    private static final int MESSAGE_RESTORE_FROM_REMOTE_QUEUE = 36;
    private static final int MIN_ITEMS_FOR_RADIO = 10;
    private static final String TAG = "CastMediaPlayerController";
    private CastLocalQueueListener castLocalQueueListener;
    private CastRemoteClient castRemoteClient;
    private final Handler controllerHandler;
    private final HandlerThread controllerHandlerThread;
    private final Set<MediaPlayerController.Listener> listeners;
    private int pauseReason;
    private int pendingProvidersCount = 0;
    private PlaybackQueueManager playbackQueueManager;
    private MediaPlayerContext playerContext;

    /* JADX INFO: renamed from: com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType;

        static {
            int[] iArr = new int[PlaybackQueueUpdate.UpdateType.values().length];
            $SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType = iArr;
            try {
                iArr[PlaybackQueueUpdate.UpdateType.ITEMS_UPDATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType[PlaybackQueueUpdate.UpdateType.ITEMS_ADDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType[PlaybackQueueUpdate.UpdateType.ITEM_MOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType[PlaybackQueueUpdate.UpdateType.ITEM_REMOVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class CastLocalQueueListener implements PlaybackQueueManager.Listener {
        private final String TAG_QUEUE_LISTENER;

        public /* synthetic */ CastLocalQueueListener(CastMediaPlayerController castMediaPlayerController, int i10) {
            this();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackModeChange(PlaybackQueueManager playbackQueueManager, PlaybackModeContainer playbackModeContainer) {
            if (playbackModeContainer.didShuffleModeChange()) {
                onPlaybackShuffleModeChanged(playbackQueueManager, playbackModeContainer.getShuffleMode());
            }
            if (playbackModeContainer.didRepeatModeChanged()) {
                onPlaybackRepeatModeChanged(playbackQueueManager, playbackModeContainer.getRepeatMode());
            }
            if (playbackModeContainer.didContinuousPlaybackModeChanged()) {
                CastMediaPlayerController.this.castRemoteClient.onContinuousPlaybackModeChanged(playbackModeContainer.getContinuousPlaybackMode());
            }
            CastMediaPlayerController.this.controllerHandler.obtainMessage(34, playbackModeContainer).sendToTarget();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            CastMediaPlayerController.this.castRemoteClient.replaceRemoteQueue(playbackQueueManager);
            CastMediaPlayerController.this.controllerHandler.sendEmptyMessage(20);
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueError(PlaybackQueueManager playbackQueueManager, Exception exc) {
            CastMediaPlayerController.this.controllerHandler.obtainMessage(25, exc).sendToTarget();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueItemProviderError(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider playbackQueueItemProvider, Exception exc) {
            CastMediaPlayerController.this.controllerHandler.obtainMessage(25, exc).sendToTarget();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueItemsAdded(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemsAdded playbackQueueItemsAdded) {
            playbackQueueItemsAdded.getInsertionType();
            playbackQueueItemsAdded.getContainerType();
            playbackQueueItemsAdded.getItemType();
            playbackQueueItemsAdded.getInsertionNotificationMode();
            if (CastMediaPlayerController.this.pendingProvidersCount == 1) {
                CastMediaPlayerController castMediaPlayerController = CastMediaPlayerController.this;
                castMediaPlayerController.notifyCurrentItemChanged(-1, castMediaPlayerController.castRemoteClient.getCurrentQueueIndex());
                CastMediaPlayerController castMediaPlayerController2 = CastMediaPlayerController.this;
                castMediaPlayerController2.notifyPlaybackStateChanged(0, castMediaPlayerController2.castRemoteClient.getCurrentPlaybackState());
            }
            if (CastMediaPlayerController.this.isRestoringFromRemoteQueueInProgress()) {
                CastMediaPlayerController.this.pendingProvidersCount--;
            }
            CastMediaPlayerController.this.controllerHandler.obtainMessage(31, playbackQueueItemsAdded).sendToTarget();
            if (playbackQueueItemsAdded.getContainerType() == 6) {
                CastMediaPlayerController.this.controllerHandler.sendEmptyMessage(20);
            }
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueTimelineInvalidated(PlaybackQueueManager playbackQueueManager) {
            CastMediaPlayerController.this.castRemoteClient.clearRemoteQueue();
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueUpdated(PlaybackQueueManager playbackQueueManager, PlaybackQueueUpdate playbackQueueUpdate) {
            Objects.toString(playbackQueueUpdate.updateType());
            int i10 = AnonymousClass1.$SwitchMap$com$apple$android$music$playback$queue$PlaybackQueueUpdate$UpdateType[playbackQueueUpdate.updateType().ordinal()];
            if (i10 == 1) {
                CastMediaPlayerController.this.handleItemsUpdated(playbackQueueUpdate);
            } else if (i10 == 2) {
                CastMediaPlayerController.this.handleItemsAdded(playbackQueueUpdate);
            } else if (i10 == 3) {
                CastMediaPlayerController.this.handleItemMoved(playbackQueueUpdate);
            } else if (i10 == 4) {
                CastMediaPlayerController.this.handleItemRemoved(playbackQueueUpdate);
            }
            CastMediaPlayerController.this.controllerHandler.sendEmptyMessage(20);
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackRepeatModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            CastMediaPlayerController.this.castRemoteClient.setRepeatMode(playbackQueueManager.getRepeatMode());
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackShuffleModeChanged(PlaybackQueueManager playbackQueueManager, int i10) {
            CastMediaPlayerController.this.castRemoteClient.setShuffleMode(i10);
            CastMediaPlayerController.this.controllerHandler.sendEmptyMessage(26);
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onReadyToAddContinuousProvider(PlaybackQueueManager playbackQueueManager, PlaybackQueueItemProvider.CancellationContext cancellationContext) {
            CastMediaPlayerController.this.controllerHandler.obtainMessage(33, cancellationContext).sendToTarget();
        }

        private CastLocalQueueListener() {
            this.TAG_QUEUE_LISTENER = "CastLocalQueueListener";
        }

        @Override // com.apple.android.music.playback.queue.PlaybackQueueManager.Listener
        public void onPlaybackQueueItemMetadataChanged(PlaybackQueueManager playbackQueueManager, PlayerQueueItem playerQueueItem) {
        }
    }

    public CastMediaPlayerController(Handler handler, JSONObject jSONObject) {
        HandlerThread handlerThread = new HandlerThread("MediaPlayerController:Handler", 2);
        this.controllerHandlerThread = handlerThread;
        handlerThread.start();
        Handler handler2 = new Handler(handlerThread.getLooper(), this);
        this.controllerHandler = handler2;
        this.listeners = new CopyOnWriteArraySet();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        MediaPlayerContext mediaPlayerContextCreatePlayerContext = MediaPlayerContextFactory.createPlayerContext();
        this.playerContext = mediaPlayerContextCreatePlayerContext;
        this.playbackQueueManager = new LocalPlaybackQueueManager(mediaPlayerContextCreatePlayerContext, handler2, handler, 0);
        CastLocalQueueListener castLocalQueueListener = new CastLocalQueueListener(this, 0);
        this.castLocalQueueListener = castLocalQueueListener;
        this.playbackQueueManager.addListener(castLocalQueueListener);
        this.castRemoteClient = new CastRemoteClient(contextA, jSONObject, this, new CastErrorHandler(), new MusicTokenProvider());
        this.pauseReason = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleItemMoved(PlaybackQueueUpdate playbackQueueUpdate) {
        PlaybackQueueItemMoved playbackQueueItemMoved = (PlaybackQueueItemMoved) playbackQueueUpdate;
        playbackQueueItemMoved.getFromIndex();
        playbackQueueItemMoved.getToIndex();
        this.castRemoteClient.moveItemInRemoteQueue(this.playbackQueueManager, playbackQueueItemMoved.getFromIndex(), playbackQueueItemMoved.getToIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleItemRemoved(PlaybackQueueUpdate playbackQueueUpdate) {
        PlaybackQueueItemRemoved playbackQueueItemRemoved = (PlaybackQueueItemRemoved) playbackQueueUpdate;
        playbackQueueItemRemoved.getItemIndex();
        this.castRemoteClient.removeItemFromRemoteQueue(this.playbackQueueManager, playbackQueueItemRemoved.getItemIndex());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleItemsAdded(PlaybackQueueUpdate playbackQueueUpdate) {
        PlaybackQueueItemsAdded playbackQueueItemsAdded = (PlaybackQueueItemsAdded) playbackQueueUpdate;
        playbackQueueItemsAdded.getIndex();
        playbackQueueItemsAdded.getNumOfItems();
        this.castRemoteClient.addItemsToRemoteQueue(this.playbackQueueManager, playbackQueueItemsAdded.getIndex(), playbackQueueItemsAdded.getNumOfItems());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleItemsUpdated(PlaybackQueueUpdate playbackQueueUpdate) {
        if (playbackQueueUpdate.isShuffleModeChanged()) {
            int currentPlaybackState = this.castRemoteClient.getCurrentPlaybackState();
            this.castRemoteClient.replaceRemoteQueue(this.playbackQueueManager, currentPlaybackState != 0 ? this.castRemoteClient.getCurrentPosition() : 0L, currentPlaybackState == 1);
        }
    }

    private boolean isHlsLiveRadio() {
        PlayerMediaItem item;
        PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(0);
        return itemAtIndex != null && (item = itemAtIndex.getItem()) != null && (item instanceof RadioMediaItem) && item.isLiveRadio() && ((RadioMediaItem) item).getStreamType() == PlayerRadioMediaItem.StreamType.HLS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRestoringFromRemoteQueueInProgress() {
        return this.pendingProvidersCount > 0;
    }

    private void restoreInternal() {
        this.playbackQueueManager.restoreState();
        this.listeners.size();
        Iterator<MediaPlayerController.Listener> it = this.listeners.iterator();
        while (it.hasNext()) {
            it.next().onPlayerStateRestored(this);
        }
    }

    private void startRestoringFromRemoteQueue(PlaybackQueueItemProvider playbackQueueItemProvider) {
        this.pendingProvidersCount++;
        prepare(playbackQueueItemProvider);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addListener(MediaPlayerController.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void addQueueItems(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        this.playbackQueueManager.addItems(playbackQueueItemProvider, i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAddToQueueSection() {
        return this.playbackQueueManager.canAddItems(10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canAppendToPlaybackQueue() {
        return this.playbackQueueManager.canAddItems(2);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canEditPlaybackQueue() {
        return this.playbackQueueManager.canEdit();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canPrependToPlaybackQueue() {
        return this.playbackQueueManager.canAddItems(3);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSeek() {
        return this.castRemoteClient.canSeek();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetContinuousPlaybackMode() {
        return this.playbackQueueManager.canSetContinuousPlaybackMode();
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
        return this.playbackQueueManager.canSetRepeatMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSetShuffleMode() {
        return this.playbackQueueManager.canSetShuffleMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToNextItem() {
        return this.playbackQueueManager.nextItemIndexForIndex(this.playbackQueueManager.getCurrentIndex()) != -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToPreviousItem() {
        return this.playbackQueueManager.getCurrentIndex() > 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean canSkipToQueueItem() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x0058  */
    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public boolean checkIsCurrentContentSupported(boolean z10) {
        PlayerQueueItem currentItem = getCurrentItem();
        int i10 = 1;
        if (currentItem != null) {
            PlayerMediaItem item = currentItem.getItem();
            int type = item.getType();
            boolean z11 = type == 2;
            boolean z12 = type == 4 || type == 6 || type == 3 || type == 7;
            boolean zIsLiveRadio = item.isLiveRadio();
            if (zIsLiveRadio && (item instanceof RadioMediaItem)) {
                RadioMediaItem radioMediaItem = (RadioMediaItem) item;
                boolean zIsAppleMusicLiveRadio = LiveRadioConstants.isAppleMusicLiveRadio(item.getPlaybackStoreId());
                boolean zIsWidevineEncrypted = radioMediaItem.isWidevineEncrypted();
                if (!zIsAppleMusicLiveRadio && !zIsWidevineEncrypted) {
                    if (z11) {
                        if (z10) {
                            if (!z11) {
                                if (zIsLiveRadio) {
                                    i10 = 2;
                                } else {
                                    i10 = 3;
                                }
                            }
                            this.controllerHandler.obtainMessage(25, new CastPlaybackNotSupportedException(i10)).sendToTarget();
                        }
                        return false;
                    }
                    if (z10) {
                        if (!z11) {
                            if (zIsLiveRadio) {
                                i10 = 2;
                            } else {
                                i10 = 3;
                            }
                        }
                        this.controllerHandler.obtainMessage(25, new CastPlaybackNotSupportedException(i10)).sendToTarget();
                    }
                    return false;
                }
            } else if ((z11 || z12) && !B.a()) {
                if (z10) {
                    if (!z11) {
                        if (zIsLiveRadio) {
                            i10 = 2;
                        } else {
                            i10 = 3;
                        }
                    }
                    this.controllerHandler.obtainMessage(25, new CastPlaybackNotSupportedException(i10)).sendToTarget();
                }
                return false;
            }
        }
        return true;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void clearQueueSection() {
        this.playbackQueueManager.clearQueueSection();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public List<PlayerQueueItem> getAllQueueItems() {
        return this.playbackQueueManager.getAllItems();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getAudioVariant() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public Set<MediaPlayerTrackInfo> getAvailableTracks() {
        return Collections.EMPTY_SET;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getBufferedPosition() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getContainerArtworkToken() {
        return this.playbackQueueManager.getContainerArtworkToken();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getContinuousPlaybackState() {
        return this.playbackQueueManager.getContinuousPlaybackMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeDuration() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeMode() {
        return -1;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCrossFadeState() {
        return 2;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getCurrentContainerHashId() {
        return this.playbackQueueManager.getContainerHashIdAtIndex(getPlaybackQueueIndex());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerIndex() {
        return this.playbackQueueManager.getContainerIndexAtIndex(getPlaybackQueueIndex());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentContainerPersistentId() {
        return this.playbackQueueManager.getContainerPersistentIdAtIndex(getPlaybackQueueIndex());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getCurrentContainerStoreId() {
        return this.playbackQueueManager.getContainerStoreIdAtIndex(getPlaybackQueueIndex());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getCurrentContainerType() {
        return this.playbackQueueManager.getContainerTypeAtIndex(getPlaybackQueueIndex());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlayerQueueItem getCurrentItem() {
        return this.playbackQueueManager.getItemAtIndex(getPlaybackQueueIndex());
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlaybackFormat getCurrentPlaybackFormat() {
        return null;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getCurrentPosition() {
        return this.castRemoteClient.getCurrentPosition();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getDuration() {
        if (getCurrentItem() != null) {
            return getCurrentItem().getItem().getDuration();
        }
        return 0L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueIndex() {
        return this.castRemoteClient.getCurrentQueueIndex();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueItemCount() {
        return this.playbackQueueManager.getItemCount();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public PlaybackQueueManager getPlaybackQueueManager() {
        return this.playbackQueueManager;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackQueueRepeatableItemCount() {
        return this.playbackQueueManager.getRepeatableItemCount();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public float getPlaybackRate() {
        return 1.0f;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getPlaybackState() {
        return this.castRemoteClient.getCurrentPlaybackState();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlaybackStoreConfigurationProxy getPlaybackStoreConfiguration() {
        return PlaybackStoreConfigurationProxy.INSTANCE.with(this.playerContext);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean getQueueHasMultipleContainers() {
        return this.playbackQueueManager.getQueueHasMultipleContainers();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public List<PlayerQueueItem> getQueueItems() {
        return this.playbackQueueManager.getUpcomingItems();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getRepeatMode() {
        return this.castRemoteClient.getRepeatMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public long getSavedPlaybackPosition() {
        return -1L;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public int getShuffleMode() {
        return this.castRemoteClient.getShuffleMode();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public String getSourceContainerTitle() {
        return this.playbackQueueManager.getSourceContainerTitle();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public PlaybackFormat getTargetedPlaybackFormat(long j10) {
        return null;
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
        return 2;
    }

    public int getVolume() {
        CastRemoteClient castRemoteClient = this.castRemoteClient;
        if (castRemoteClient != null) {
            return Math.round(castRemoteClient.getVolume() * 20.0f);
        }
        return 0;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Set<MediaPlayerController.Listener> set = this.listeners;
        if (set != null) {
            int i10 = message.what;
            set.size();
        }
        int i11 = message.what;
        if (i11 != 40) {
            if (i11 != 41) {
                switch (i11) {
                    case 20:
                        List<PlayerQueueItem> upcomingItems = this.playbackQueueManager.getUpcomingItems();
                        upcomingItems.size();
                        Iterator<MediaPlayerController.Listener> it = this.listeners.iterator();
                        while (it.hasNext()) {
                            it.next().onPlaybackQueueChanged(this, upcomingItems);
                        }
                        return true;
                    case 21:
                        Iterator<MediaPlayerController.Listener> it2 = this.listeners.iterator();
                        while (it2.hasNext()) {
                            it2.next().onPlaybackStateChanged(this, message.arg1, message.arg2);
                        }
                        return true;
                    case 22:
                        Iterator<MediaPlayerController.Listener> it3 = this.listeners.iterator();
                        while (it3.hasNext()) {
                            it3.next().onBufferingStateChanged(this, this.castRemoteClient.isBuffering());
                        }
                        return true;
                    case 23:
                        int i12 = message.arg1;
                        int i13 = message.arg2;
                        PlayerQueueItem itemAtIndex = this.playbackQueueManager.getItemAtIndex(i12);
                        PlayerQueueItem itemAtIndex2 = this.playbackQueueManager.getItemAtIndex(i13);
                        this.playbackQueueManager.setCurrentIndex(i13);
                        List<PlayerQueueItem> upcomingItems2 = this.playbackQueueManager.getUpcomingItems();
                        for (MediaPlayerController.Listener listener : this.listeners) {
                            listener.onCurrentItemChanged(this, itemAtIndex, itemAtIndex2);
                            listener.onPlaybackQueueChanged(this, upcomingItems2);
                        }
                        return true;
                    case 24:
                        PlayerQueueItem currentItem = getCurrentItem();
                        currentItem.getItem().getTitle();
                        Iterator<MediaPlayerController.Listener> it4 = this.listeners.iterator();
                        while (it4.hasNext()) {
                            it4.next().onItemEnded(this, currentItem, this.castRemoteClient.getCurrentPosition());
                        }
                        return true;
                    case 25:
                        MediaPlayerException mediaPlayerException = new MediaPlayerException(3, (Throwable) message.obj);
                        Iterator<MediaPlayerController.Listener> it5 = this.listeners.iterator();
                        while (it5.hasNext()) {
                            it5.next().onPlaybackError(this, mediaPlayerException);
                        }
                        return true;
                    case 26:
                        getShuffleMode();
                        Iterator<MediaPlayerController.Listener> it6 = this.listeners.iterator();
                        while (it6.hasNext()) {
                            it6.next().onPlaybackShuffleModeChanged(this, getShuffleMode());
                        }
                        return true;
                    case 27:
                        getRepeatMode();
                        Iterator<MediaPlayerController.Listener> it7 = this.listeners.iterator();
                        while (it7.hasNext()) {
                            it7.next().onPlaybackRepeatModeChanged(this, getRepeatMode());
                        }
                        return true;
                    case 28:
                        MediaPlayerException mediaPlayerException2 = new MediaPlayerException(5, (Throwable) message.obj);
                        Iterator<MediaPlayerController.Listener> it8 = this.listeners.iterator();
                        while (it8.hasNext()) {
                            it8.next().onPlaybackError(this, mediaPlayerException2);
                        }
                        return true;
                    case 29:
                        if (getRepeatMode() == 2) {
                            int iNextItemIndexForIndex = this.playbackQueueManager.nextItemIndexForIndex(this.playbackQueueManager.getCurrentIndex());
                            if (iNextItemIndexForIndex != -1) {
                                PlayerQueueItem currentItem2 = getCurrentItem();
                                currentItem2.getItem().getTitle();
                                this.playbackQueueManager.setCurrentIndex(iNextItemIndexForIndex);
                                PlayerQueueItem currentItem3 = getCurrentItem();
                                currentItem3.getItem().getTitle();
                                List<PlayerQueueItem> upcomingItems3 = this.playbackQueueManager.getUpcomingItems();
                                for (MediaPlayerController.Listener listener2 : this.listeners) {
                                    listener2.onCurrentItemChanged(this, currentItem2, currentItem3);
                                    listener2.onPlaybackQueueChanged(this, upcomingItems3);
                                }
                                this.castRemoteClient.setPlayWhenReady(true);
                                this.playbackQueueManager.getCurrentIndex();
                                this.castRemoteClient.replaceRemoteQueue(this.playbackQueueManager);
                            }
                        }
                        return true;
                    case 30:
                        Iterator<MediaPlayerController.Listener> it9 = this.listeners.iterator();
                        while (it9.hasNext()) {
                            it9.next().onPlaybackStateUpdated(this);
                        }
                        return true;
                    case 31:
                        Iterator<MediaPlayerController.Listener> it10 = this.listeners.iterator();
                        while (it10.hasNext()) {
                            it10.next().onPlaybackQueueItemsAdded(this, (PlaybackQueueItemsAdded) message.obj);
                        }
                        return true;
                    case 32:
                        MediaPlayerException mediaPlayerException3 = new MediaPlayerException(7, (Throwable) message.obj);
                        Iterator<MediaPlayerController.Listener> it11 = this.listeners.iterator();
                        while (it11.hasNext()) {
                            it11.next().onPlaybackError(this, mediaPlayerException3);
                        }
                        return true;
                    case 33:
                        Iterator<MediaPlayerController.Listener> it12 = this.listeners.iterator();
                        while (it12.hasNext()) {
                            it12.next().onReadyToAddContinuousProvider(this, (PlaybackQueueItemProvider.CancellationContext) message.obj);
                        }
                        return true;
                    case 34:
                        Iterator<MediaPlayerController.Listener> it13 = this.listeners.iterator();
                        while (it13.hasNext()) {
                            it13.next().onPlaybackModeChanged(this, (PlaybackModeContainer) message.obj);
                        }
                        return true;
                    case 35:
                        MediaPlayerException mediaPlayerException4 = new MediaPlayerException(9, (Throwable) message.obj);
                        Iterator<MediaPlayerController.Listener> it14 = this.listeners.iterator();
                        while (it14.hasNext()) {
                            it14.next().onPlaybackError(this, mediaPlayerException4);
                        }
                        return true;
                    case 36:
                        startRestoringFromRemoteQueue((PlaybackQueueItemProvider) message.obj);
                        return true;
                    default:
                        return false;
                }
            }
            restoreInternal();
        }
        return true;
    }

    public boolean isAssistantQueue() {
        return this.castRemoteClient.isAssistantQueue();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isBuffering() {
        return this.castRemoteClient.isBuffering();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public boolean isLiveStream() {
        return isHlsLiveRadio();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public boolean isLiveStreaming() {
        return isLiveStream();
    }

    public boolean isMute() {
        CastRemoteClient castRemoteClient = this.castRemoteClient;
        if (castRemoteClient != null) {
            return castRemoteClient.isMute();
        }
        return false;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void moveQueueItemWithId(long j10, long j11, int i10) {
        this.playbackQueueManager.moveItemWithId(j10, j11, i10);
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyBuffering() {
        this.controllerHandler.sendEmptyMessage(22);
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyCurrentItemChanged(int i10, int i11) {
        this.controllerHandler.obtainMessage(23, i10, i11).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyError(int i10, String str) {
        this.controllerHandler.obtainMessage(28, new CastRemoteErrorException(str, i10)).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyInitComplete() {
        this.controllerHandler.obtainMessage(41).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyPlaybackStateChanged(int i10, int i11) {
        this.controllerHandler.obtainMessage(21, i10, i11).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyPlaybackStatusUpdated() {
        this.controllerHandler.obtainMessage(30).sendToTarget();
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void notifyRequiresQueueOverwrite() {
        this.controllerHandler.obtainMessage(35).sendToTarget();
    }

    public void onSessionSuspended() {
        this.castRemoteClient.onSessionSuspended();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void pause() {
        if (this.pauseReason == 0) {
            this.castRemoteClient.pause();
        } else {
            this.castRemoteClient.stop();
            this.pauseReason = 0;
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void play() {
        this.castRemoteClient.play();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider) {
        prepare(playbackQueueItemProvider, false);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void release() {
        this.castRemoteClient.release();
        this.playbackQueueManager.removeListener(this.castLocalQueueListener);
        this.playbackQueueManager.release();
        this.listeners.clear();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeListener(MediaPlayerController.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeProvider(PlaybackQueueItemProvider playbackQueueItemProvider) {
        playbackQueueItemProvider.getId();
        this.playbackQueueManager.removeProvider(playbackQueueItemProvider);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void removeQueueItemWithId(long j10) {
        this.playbackQueueManager.removeItemWithId(j10);
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastLocalClient
    public void restoreFromRemoteQueue(PlaybackQueueItemProvider playbackQueueItemProvider) {
        this.controllerHandler.obtainMessage(36, playbackQueueItemProvider).sendToTarget();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void restoreState(boolean z10, boolean z11) {
        this.controllerHandler.sendEmptyMessage(41);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void seekToPosition(long j10) {
        this.castRemoteClient.seekToPosition(j10);
    }

    public void sendBag() {
        this.castRemoteClient.sendBag();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setContinuousPlaybackState(boolean z10) {
        this.playbackQueueManager.setContinuousPlaybackState(z10);
        this.castRemoteClient.setContinuousPlayback(z10);
    }

    public void setLyricsDisplayed(boolean z10) {
        this.castRemoteClient.setLyricsDisplayed(z10);
    }

    public void setMute(boolean z10) {
        CastRemoteClient castRemoteClient = this.castRemoteClient;
        if (castRemoteClient != null) {
            castRemoteClient.setMute(z10);
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setPauseReason(int i10) {
        this.pauseReason = i10;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setQueueUpcomingItemsMaxCount(int i10) {
        this.playbackQueueManager.setUpcomingItemsMaxCount(i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRepeatMode(int i10) {
        this.playbackQueueManager.setRepeatMode(i10);
        this.castRemoteClient.setRepeatMode(i10);
        this.controllerHandler.sendEmptyMessage(27);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setShuffleMode(int i10) {
        this.playbackQueueManager.setShuffleMode(i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVolume(Float f10) {
        CastRemoteClient castRemoteClient = this.castRemoteClient;
        if (castRemoteClient != null) {
            castRemoteClient.setVolume(f10.floatValue());
        }
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToNextItem() {
        this.castRemoteClient.skipToNextItem();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToPreviousItem() {
        this.castRemoteClient.skipToPreviousItem();
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void skipToQueueItemWithId(long j10) {
        this.playbackQueueManager.indexOfId(j10);
        int iIndexOfId = this.playbackQueueManager.indexOfId(j10);
        this.playbackQueueManager.setCurrentIndex(iIndexOfId);
        this.castRemoteClient.skipToItemAtIndex(iIndexOfId);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void stop() {
        this.castRemoteClient.stop();
        this.pauseReason = 0;
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider, boolean z10) {
        prepare(playbackQueueItemProvider, 1, z10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider, int i10, boolean z10) {
        prepare(playbackQueueItemProvider, i10, z10, -1);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void prepare(PlaybackQueueItemProvider playbackQueueItemProvider, int i10, boolean z10, int i11) {
        if (playbackQueueItemProvider.getContainerType() == 3) {
            BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProvider = (BaseRadioPlaybackQueueItemProvider) playbackQueueItemProvider;
            baseRadioPlaybackQueueItemProvider.setMinItemsToMaintain(10);
            baseRadioPlaybackQueueItemProvider.setDeviceForwarded(DEVICE_FORWARDED);
            i10 = 1;
        }
        if (playbackQueueItemProvider.getContainerType() == 6) {
            i10 = 2;
        }
        this.castRemoteClient.setPlayWhenReady(z10);
        this.playbackQueueManager.addItems(playbackQueueItemProvider, i10);
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setMediaAssetCacheUpdateWhenReady() {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeDuration(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setCrossFadeState(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setItemPositionProvider(PlayerMediaItemPositionProvider playerMediaItemPositionProvider) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setRadioLikeState(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextTrackSelection(MediaPlayerTrackInfo mediaPlayerTrackInfo) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVideoOutputSurface(Surface surface) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationLevel(float f10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setVocalAttenuationMode(int i10) {
    }

    @Override // com.apple.android.music.playback.controller.MediaPlayerController
    public void setTimedTextOutputHandler(TimedTextOutput timedTextOutput, Handler handler) {
    }
}
