package com.apple.android.music.playback.queue;

import android.database.Cursor;
import android.os.Parcel;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MusicKitError;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao;
import com.apple.android.music.playback.queue.radio.parser.ResponseParser;
import com.apple.android.music.playback.queue.radio.source.AutoPlayQueueSourceImpl;
import com.apple.android.music.playback.queue.radio.source.RadioQueueSource;
import com.apple.android.music.playback.queue.radio.source.RadioQueueSourceImpl;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p292Nj.C4054H;
import p603dc.C18086a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseRadioPlaybackQueueItemProvider extends BasePlaybackQueueItemProvider implements GetTracksResponseConstants, RadioQueueSource.ConfigInformationProvider, RadioQueueSource.Listener {
    private static final String LOG_TAG = "BaseRadioItemProvider";
    private static final int MAX_RETRY_COUNT = 3;
    private static final int MIN_ITEMS_TO_MAINTAIN = 3;
    private static final long serialVersionUID = 3;
    private String containerId;
    private boolean continuePlayback;
    protected C18086a coroutineScopeHolder;
    private int currentIndex;
    private String deviceForwarded;
    protected int insertionNotificationMode;
    private boolean isLiveRadio;
    private boolean isMirroringRemoteQueue;
    private volatile Cursor itemCursor;
    private boolean match;
    private int maxQueueSizeInRequest;
    private int maxRetryCount;
    private int minItemsToMaintain;
    private boolean prepareCompleted;
    protected RadioQueueSource radioQueueSource;
    protected ResponseParser responseParser;
    protected StoreMediaItem sourceMediaItem;
    private RadioQueueSource.SourceType sourceType;
    private String stationHash;
    private String stationId;
    protected volatile RadioMediaItem streamItem;
    Map<String, Map<?, ?>> trackInfoById;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class Builder {
        protected String containerId;
        protected boolean continuePlayback;
        protected String imageUrl;
        protected boolean isLiveRadio;
        protected boolean isMediaKindVideo;
        protected boolean isPlaybackItem;
        protected String playActivityFeatureName;
        protected RadioQueueSource radioQueueSource;
        protected String recommendationId;
        protected StoreMediaItem sourceMediaItem;
        protected int startItemIndex;
        protected String stationHash;
        protected String stationId;
        protected String stationProviderName;
        protected String title;
        protected String url;
        protected int containerType = 0;
        protected int insertionNotificationMode = 2;
        protected boolean isMirroringRemoteQueue = false;
        protected int maxRetryCount = 3;

        public abstract BaseRadioPlaybackQueueItemProvider build();

        public Builder containerId(String str) {
            this.containerId = str;
            return this;
        }

        public Builder containerType(int i10) {
            this.containerType = i10;
            return this;
        }

        public Builder continuePlayback(boolean z10) {
            this.continuePlayback = z10;
            return this;
        }

        public Builder imageUrl(String str) {
            this.imageUrl = str;
            return this;
        }

        public Builder isLiveRadio(boolean z10) {
            this.isLiveRadio = z10;
            return this;
        }

        public Builder isMediaKindVideo(boolean z10) {
            this.isMediaKindVideo = z10;
            return this;
        }

        public Builder isMirroringRemoteQueue(boolean z10) {
            this.isMirroringRemoteQueue = z10;
            return this;
        }

        public Builder isPlaybackItem(boolean z10) {
            this.isPlaybackItem = z10;
            return this;
        }

        public Builder item(StoreMediaItem storeMediaItem) {
            this.sourceMediaItem = storeMediaItem;
            return this;
        }

        public Builder itemUrl(String str) {
            this.url = str;
            return this;
        }

        public Builder playActivityFeatureName(String str) {
            this.playActivityFeatureName = str;
            return this;
        }

        public Builder radioQueueSource(RadioQueueSource radioQueueSource) {
            this.radioQueueSource = radioQueueSource;
            return this;
        }

        public Builder recommendationId(String str) {
            this.recommendationId = str;
            return this;
        }

        public Builder setInsertionNotificationMode(int i10) {
            this.insertionNotificationMode = i10;
            return this;
        }

        public Builder setMaxRetryCount(int i10) {
            this.maxRetryCount = i10;
            return this;
        }

        public Builder setStartItemIndex(int i10) {
            this.startItemIndex = i10;
            return this;
        }

        public Builder stationHash(String str) {
            this.stationHash = str;
            return this;
        }

        public Builder stationId(String str) {
            this.stationId = str;
            return this;
        }

        public Builder stationProviderName(String str) {
            this.stationProviderName = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }
    }

    public BaseRadioPlaybackQueueItemProvider() {
        this.isMirroringRemoteQueue = false;
        this.trackInfoById = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [int] */
    private int getRemainingTracksCount(PlayerQueueItem playerQueueItem) {
        int iQueueItemIsFromProvider = queueItemIsFromProvider(playerQueueItem);
        for (PlayerQueueItem playerQueueItem2 : this.playbackQueueManager.getUpcomingItems()) {
            if (queueItemIsFromProvider(playerQueueItem2) && !playerQueueItem2.isInQueueSection()) {
                iQueueItemIsFromProvider++;
            }
        }
        return iQueueItemIsFromProvider;
    }

    private boolean queueItemIsFromProvider(PlayerQueueItem playerQueueItem) {
        return playerQueueItem != null && ((int) (playerQueueItem.getPlaybackQueueId() >> 32)) == this.f47052id;
    }

    private int reasonType() {
        int itemCount = getItemCount();
        if (itemCount == 0 || (itemCount == 1 && this.continuePlayback) || !(this.stationHash != null)) {
            return getInitialReasonType();
        }
        return 3;
    }

    private void submitFetchTracksTask() {
        boolean z10 = this instanceof AutoPlayPlaybackQueueItemProvider;
        boolean z11 = this.playbackQueueManager.getContinuousPlaybackMode() == 2;
        boolean z12 = this.radioQueueSource.getSourceType() == this.sourceType;
        if ((!z10 || z11) && z12) {
            this.radioQueueSource.fetchItemsIfNeeded();
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int i10) {
        return i10 == 1 || i10 == 5 || i10 == 6 || i10 == 7 || i10 == 3;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void didMoveItem(int i10) {
        submitFetchTracksTask();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void didRemoveItem(int i10) {
        super.didRemoveItem(i10);
        submitFetchTracksTask();
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public PlaybackQueueItemProvider.CancellationContext getCancellationContext() {
        return cancellationContext();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerHashId() {
        String str;
        synchronized (this) {
            str = this.stationHash;
        }
        return str;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public String getContainerId() {
        return this.containerId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerStoreId() {
        String str;
        synchronized (this) {
            str = this.stationId;
        }
        return str;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
        return 3;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getCurrentIndex() {
        return this.currentIndex;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public Cursor getCursor() {
        return this.itemCursor;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public String getDeviceForwarded() {
        return this.deviceForwarded;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getGlobalShuffleMode() {
        return -1;
    }

    public int getInitialReasonType() {
        return 1;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
        return this.insertionNotificationMode;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public PlayerMediaItem getItemAtIndex(int i10) {
        synchronized (this) {
            try {
                if (this.itemCursor == null) {
                    return null;
                }
                if (this.itemCursor.isClosed()) {
                    return null;
                }
                if (i10 >= 0 && i10 < this.itemCursor.getCount()) {
                    if (!this.itemCursor.moveToPosition(i10)) {
                        return null;
                    }
                    StoreMediaItem storeMediaItemFromCursor = StoreMediaItemMapper.fromCursor(this.itemCursor);
                    storeMediaItemFromCursor.setIsFromContinuousPlayback(isFromContinuousPlayback());
                    return storeMediaItemFromCursor;
                }
                Objects.toString(this.itemCursor);
                if (this.itemCursor != null) {
                    this.itemCursor.getCount();
                }
                return null;
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
        synchronized (this) {
            try {
                if (this.itemCursor == null) {
                    return 0;
                }
                return this.itemCursor.getCount();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getMaxRetryCount() {
        return this.maxRetryCount;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public MediaPlayerContext getMediaPlayerContext() {
        return this.playerContext;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getMinTracksToMaintain() {
        return minTracksToMaintain();
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getNumTracksToFetch() {
        int iMax;
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
        int remainingTracksCount = getRemainingTracksCount(itemAtIndex);
        synchronized (this) {
            if (itemAtIndex != null) {
                try {
                    if (itemAtIndex.getItem().isFromContinuousPlayback()) {
                        remainingTracksCount--;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            minTracksToMaintain();
            iMax = Math.max(0, minTracksToMaintain() - remainingTracksCount);
        }
        return iMax;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getReasonType() {
        return reasonType();
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getRequestMaxQueueSize() {
        return this.maxQueueSizeInRequest;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getShuffleMode() {
        return 0;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public String getStationHash() {
        return this.stationHash;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public String getStationId() {
        return this.stationId;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean hasStreamItem() {
        return this.streamItem != null;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
        return false;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean isContinuePlayback() {
        return this.continuePlayback;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isDynamic() {
        return true;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
        return !isDynamic();
    }

    public boolean isFromContinuousPlayback() {
        return false;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean isLiveRadio() {
        return this.isLiveRadio;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean isMatch() {
        return this.match;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isMirroringRemoteQueue() {
        return this.isMirroringRemoteQueue;
    }

    public int minTracksToMaintain() {
        return this.minItemsToMaintain;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void notifyMusickitError(MusicKitError musicKitError) {
        this.eventHandler.obtainMessage(2, createMusicKitError(musicKitError)).sendToTarget();
    }

    public void onItemsFetched(List<StoreMediaItem> list) {
        synchronized (this) {
            try {
                list.size();
                StorePlaybackQueueItemProviderDao storePlaybackQueueItemProviderDao = new StorePlaybackQueueItemProviderDao(this.playbackQueueManager);
                if (!list.isEmpty()) {
                    if (storePlaybackQueueItemProviderDao.insertItems(this, list, this.itemCursor != null ? this.itemCursor.getCount() : 0) == -1) {
                        list.size();
                        this.eventHandler.sendEmptyMessage(2);
                        return;
                    } else if (this.itemCursor != null) {
                        this.itemCursor.close();
                    }
                }
                this.itemCursor = storePlaybackQueueItemProviderDao.queryItems(this);
                if (this.itemCursor != null) {
                    this.itemCursor.getCount();
                }
                if (this.prepareCompleted && !list.isEmpty()) {
                    this.eventHandler.sendEmptyMessage(3);
                } else if (!this.prepareCompleted) {
                    this.prepareCompleted = true;
                    this.eventHandler.sendEmptyMessage(1);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onRadioStreamItemChanged(RadioMediaItem radioMediaItem) {
        synchronized (this) {
            this.streamItem = radioMediaItem;
            this.prepareCompleted = true;
            this.eventHandler.sendEmptyMessage(1);
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onSourceError(Exception exc) {
        this.eventHandler.obtainMessage(2, exc).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onStationHashChanged(String str) {
        synchronized (this) {
            this.stationHash = str;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onStationIdChanged(String str) {
        synchronized (this) {
            this.stationId = str;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onStationTrackInfoChanged(Map<String, ? extends Map<?, ?>> map) {
        synchronized (this) {
            this.trackInfoById = new HashMap(map);
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public PlaybackQueueManager playbackQueueManager() {
        return this.playbackQueueManager;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        long j10;
        String subscriptionStoreId;
        super.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        synchronized (this) {
            try {
                playActivityEventBuilder.stationHash(this.stationHash);
                playActivityEventBuilder.stationId(this.stationId);
                playActivityEventBuilder.itemType(1);
                PlayerMediaItem itemAtIndex = getItemAtIndex(i10);
                if (itemAtIndex == null || (subscriptionStoreId = itemAtIndex.getSubscriptionStoreId()) == null) {
                    j10 = 0;
                } else {
                    j10 = Long.parseLong(subscriptionStoreId);
                    if (this.trackInfoById.containsKey(subscriptionStoreId)) {
                        playActivityEventBuilder.trackInfo(this.trackInfoById.get(subscriptionStoreId));
                    }
                }
                playActivityEventBuilder.itemSubscriptionId(j10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws Exception {
        StoreMediaItem storeMediaItem;
        synchronized (this) {
            try {
                StorePlaybackQueueItemProviderDao storePlaybackQueueItemProviderDao = new StorePlaybackQueueItemProviderDao(this.playbackQueueManager);
                this.itemCursor = storePlaybackQueueItemProviderDao.queryItems(this);
                if (this.itemCursor != null && this.itemCursor.getCount() == 0 && (storeMediaItem = this.sourceMediaItem) != null) {
                    if (storePlaybackQueueItemProviderDao.insertItems(this, Collections.singletonList(storeMediaItem), 0) == -1) {
                        this.eventHandler.sendEmptyMessage(2);
                        return;
                    } else {
                        this.itemCursor.close();
                        this.itemCursor = storePlaybackQueueItemProviderDao.queryItems(this);
                    }
                }
                this.prepareCompleted = false;
                if (this.radioQueueSource == null) {
                    if (getInitialReasonType() == 6) {
                        this.radioQueueSource = new AutoPlayQueueSourceImpl(this, this.responseParser, this.backgroundExecutorService);
                    } else {
                        this.radioQueueSource = new RadioQueueSourceImpl(this, this.responseParser, this.backgroundExecutorService);
                    }
                }
                if (this.sourceType == null) {
                    this.sourceType = this.radioQueueSource.getSourceType();
                }
                this.radioQueueSource.addListener(this);
                this.radioQueueSource.getClass();
                Objects.toString(this.radioQueueSource.getSourceType());
                Objects.toString(this.sourceType);
                if (this.radioQueueSource.getSourceType() == this.sourceType && !this.isMirroringRemoteQueue) {
                    this.radioQueueSource.fetchItemsIfNeeded();
                }
                this.coroutineScopeHolder = new C18086a();
                listenForEntityChangeNotifications();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        super.readExternal(objectInput);
        synchronized (this) {
            this.stationId = (String) objectInput.readObject();
            this.stationHash = (String) objectInput.readObject();
            this.currentIndex = objectInput.readInt();
            this.trackInfoById = (HashMap) objectInput.readObject();
            this.minItemsToMaintain = objectInput.readInt();
            this.deviceForwarded = (String) objectInput.readObject();
            this.maxQueueSizeInRequest = objectInput.readInt();
            this.maxRetryCount = objectInput.readInt();
            this.insertionNotificationMode = objectInput.readInt();
            this.sourceType = RadioQueueSource.SourceType.values()[objectInput.readInt()];
            this.isMirroringRemoteQueue = objectInput.readBoolean();
            this.isLiveRadio = objectInput.readBoolean();
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean z10) {
        PlaybackQueueManager playbackQueueManager;
        synchronized (this) {
            try {
                super.release(z10);
                if (this.itemCursor != null) {
                    this.itemCursor.close();
                    this.itemCursor = null;
                }
                if (z10 && (playbackQueueManager = this.playbackQueueManager) != null) {
                    new StorePlaybackQueueItemProviderDao(playbackQueueManager).deleteItems(this);
                }
                RadioQueueSource radioQueueSource = this.radioQueueSource;
                if (radioQueueSource != null) {
                    radioQueueSource.release();
                }
                C18086a c18086a = this.coroutineScopeHolder;
                if (c18086a != null) {
                    C4054H.m6144c(c18086a.f58234a, "Provider released", null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setCurrentIndex(int i10) {
        synchronized (this) {
            this.currentIndex = i10;
            submitFetchTracksTask();
        }
    }

    public void setDeviceForwarded(String str) {
        synchronized (this) {
            this.deviceForwarded = str;
        }
    }

    public void setMaxQueueSizeInRequest(int i10) {
        synchronized (this) {
            this.maxQueueSizeInRequest = i10;
        }
    }

    public void setMinItemsToMaintain(int i10) {
        synchronized (this) {
            this.minItemsToMaintain = i10;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean shouldFetchMoreTracks() {
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        return shouldFetchMoreTracks(playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex()));
    }

    public String toString() {
        String str;
        synchronized (this) {
            str = "BaseRadioPlaybackQueueItemProvider {id = " + this.stationId + "}";
        }
        return str;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        synchronized (this) {
            try {
                objectOutput.writeObject(this.stationId);
                objectOutput.writeObject(this.stationHash);
                objectOutput.writeInt(this.currentIndex);
                objectOutput.writeObject(this.trackInfoById);
                objectOutput.writeInt(this.minItemsToMaintain);
                objectOutput.writeObject(this.deviceForwarded);
                objectOutput.writeInt(this.maxQueueSizeInRequest);
                objectOutput.writeInt(this.maxRetryCount);
                objectOutput.writeInt(this.insertionNotificationMode);
                RadioQueueSource.SourceType sourceType = this.sourceType;
                if (sourceType == null || sourceType == RadioQueueSource.SourceType.CAST) {
                    sourceType = RadioQueueSource.SourceType.LOCAL;
                }
                objectOutput.writeInt(sourceType.getValue());
                objectOutput.writeBoolean(this.isMirroringRemoteQueue);
                objectOutput.writeBoolean(this.isLiveRadio);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        synchronized (this) {
            try {
                parcel.writeString(this.stationId);
                parcel.writeInt(this.match ? 1 : 0);
                parcel.writeInt(this.continuePlayback ? 1 : 0);
                parcel.writeParcelable(this.sourceMediaItem, 0);
                parcel.writeInt(this.minItemsToMaintain);
                parcel.writeString(this.deviceForwarded);
                parcel.writeInt(this.maxQueueSizeInRequest);
                parcel.writeInt(this.maxRetryCount);
                parcel.writeInt(this.insertionNotificationMode);
                RadioQueueSource.SourceType sourceType = this.sourceType;
                parcel.writeInt(sourceType != null ? sourceType.getValue() : 0);
                parcel.writeInt(this.isMirroringRemoteQueue ? 1 : 0);
                parcel.writeInt(this.isLiveRadio ? 1 : 0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean shouldFetchMoreTracks(PlayerQueueItem playerQueueItem) {
        synchronized (this) {
            try {
                boolean z10 = true;
                if (this.itemCursor == null) {
                    return true;
                }
                if (getRemainingTracksCount(playerQueueItem) >= minTracksToMaintain()) {
                    z10 = false;
                }
                return z10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public BaseRadioPlaybackQueueItemProvider(Builder builder) {
        super(builder.startItemIndex);
        this.isMirroringRemoteQueue = false;
        this.stationId = builder.stationId;
        this.containerId = builder.containerId;
        this.containerTitle = builder.title;
        this.playActivityFeatureName = builder.playActivityFeatureName;
        this.recommendationId = builder.recommendationId;
        this.trackInfoById = new HashMap();
        int i10 = builder.containerType;
        this.match = i10 != 3;
        boolean z10 = i10 != 3 && builder.continuePlayback && builder.isPlaybackItem;
        this.continuePlayback = z10;
        if (z10) {
            this.sourceMediaItem = builder.sourceMediaItem;
        }
        this.maxRetryCount = builder.maxRetryCount;
        this.minItemsToMaintain = 3;
        this.maxQueueSizeInRequest = 0;
        this.prepareCompleted = false;
        RadioQueueSource radioQueueSource = builder.radioQueueSource;
        this.radioQueueSource = radioQueueSource;
        if (radioQueueSource != null) {
            this.sourceType = radioQueueSource.getSourceType();
        }
        this.insertionNotificationMode = builder.insertionNotificationMode;
        this.isMirroringRemoteQueue = builder.isMirroringRemoteQueue;
        this.stationHash = builder.stationHash;
        this.isLiveRadio = builder.isLiveRadio;
    }

    public BaseRadioPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        this.isMirroringRemoteQueue = false;
        this.stationId = parcel.readString();
        this.match = parcel.readInt() == 1;
        this.continuePlayback = parcel.readInt() == 1;
        this.sourceMediaItem = (StoreMediaItem) parcel.readParcelable(getClass().getClassLoader());
        this.trackInfoById = new HashMap();
        this.minItemsToMaintain = parcel.readInt();
        this.deviceForwarded = parcel.readString();
        this.maxQueueSizeInRequest = parcel.readInt();
        this.maxRetryCount = parcel.readInt();
        this.insertionNotificationMode = parcel.readInt();
        this.sourceType = RadioQueueSource.SourceType.values()[parcel.readInt()];
        this.isMirroringRemoteQueue = parcel.readInt() == 1;
        this.isLiveRadio = parcel.readInt() == 1;
    }
}
