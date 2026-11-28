package com.apple.android.music.playback.queue;

import Gj.l;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.LongSparseArray;
import android.util.LruCache;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import androidx.fragment.app.C2869q;
import androidx.fragment.app.r;
import com.apple.android.music.common.activity.C3442h;
import com.apple.android.music.playback.configurations.PlaybackStoreConfiguration;
import com.apple.android.music.playback.model.EmptyPlaybackQueueException;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.model.PlaybackQueueReplaceException;
import com.apple.android.music.playback.model.PlaybackSource;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.apple.android.music.playback.player.cache.MediaAssetCacheManager;
import com.apple.android.music.playback.player.metadata.MetadataHandler;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.queue.persistence.ProviderItemMapper;
import com.apple.android.music.playback.queue.persistence.QueueDatabaseHelper;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import com.apple.android.music.playback.util.HandlerUtil;
import com.apple.android.music.playback.util.LongArrayList;
import com.apple.android.music.playback.util.PlaybackUtil;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LocalPlaybackQueueManager implements PlaybackQueueManager, PlaybackQueueItemProvider.Listener, MetadataHandler.Listener, MediaPlayerContext.Listener, Handler.Callback, ThreadFactory {
    public static final int INVALIDATE_TO_KEEP_STATIC_PROVIDER_ID = 128;
    public static final int INVALIDATE_WHEN_AUDIO_QUALITY_CHANGES = 64;
    public static final int INVALIDATE_WHEN_AUTOPLAY_MODE_CHANGES = 16;
    public static final int INVALIDATE_WHEN_PROVIDER_UPDATES = 32;
    public static final int INVALIDATE_WHEN_REPEAT_MODE_CHANGES = 8;
    public static final int INVALIDATE_WITH_INSERT_ACTIONS = 4;
    public static final int INVALIDATE_WITH_MOVE_ACTIONS = 1;
    public static final int INVALIDATE_WITH_REMOVE_ACTIONS = 2;
    public static final int INVALIDATION_POLICY_ALL = 127;
    public static final int INVALIDATION_POLICY_NONE = 0;
    private static final long LOAD_CONDITION_TIMEOUT = 2000;
    private static final int MAX_CACHED_ITEMS = 256;
    private static final int MAX_UPCOMING_ITEMS = 100;
    private static final int MESSAGE_ADD_ITEMS = 1;
    private static final int MESSAGE_HANDLE_AUDIO_QUALITY_CHANGED = 28;
    private static final int MESSAGE_HANDLE_CONTENT_RESTRICTIONS_CHANGED = 8;
    private static final int MESSAGE_HANDLE_DYNAMIC_PROVIDER_ITEMS_UPDATE = 29;
    private static final int MESSAGE_LOAD_STATE = 9;
    private static final int MESSAGE_MOVE_ITEM = 3;
    private static final int MESSAGE_NOTIFY_ITEMS_ADDED = 15;
    private static final int MESSAGE_NOTIFY_ITEM_METADATA_CHANGED = 19;
    private static final int MESSAGE_NOTIFY_MODE_CHANGED = 27;
    private static final int MESSAGE_NOTIFY_PROVIDER_ERROR = 20;
    private static final int MESSAGE_NOTIFY_QUEUE_CHANGED = 13;
    private static final int MESSAGE_NOTIFY_QUEUE_ERROR = 21;
    private static final int MESSAGE_NOTIFY_QUEUE_UPDATED = 14;
    private static final int MESSAGE_NOTIFY_READY_TO_ADD_CONTINUOUS_PROVIDER = 22;
    private static final int MESSAGE_NOTIFY_REPEAT_MODE_CHANGED = 16;
    private static final int MESSAGE_NOTIFY_SHUFFLE_MODE_CHANGED = 17;
    private static final int MESSAGE_NOTIFY_TIMELINE_INVALIDATED = 18;
    private static final int MESSAGE_PREPARE_PROVIDER = 24;
    private static final int MESSAGE_REMOVE_ITEM = 2;
    private static final int MESSAGE_REMOVE_PROVIDER = 25;
    private static final int MESSAGE_RESET_PROVIDER_DATA = 23;
    private static final int MESSAGE_SAVE_ITEMS = 11;
    private static final int MESSAGE_SAVE_PROPERTIES = 10;
    private static final int MESSAGE_SET_CONTINUOUS_PLAYBACK_MODE = 26;
    private static final int MESSAGE_SET_RADIO_LIKE_STATE = 6;
    private static final int MESSAGE_SET_REPEAT_MODE = 4;
    private static final int MESSAGE_SET_SHUFFLE_MODE = 5;
    private static final int MESSAGE_UPDATE_PROVIDER_ITEMS = 7;
    private static final int MESSAGE_UPDATE_PROVIDER_METADATA = 12;
    private static final int QUEUE_ARRAY_CREATION_THRESHOLD = 100;
    private static final int STATIC_PROVIDER_ID_FOR_WRANGLER = 2147483646;
    private static final String TAG = "PlaybackQueueManager";
    private boolean accountFlagsRefreshed;
    private List<PlayerQueueItem> allItems;
    private PlaybackQueueItemProvider.CancellationContext autoPlayCancellationContext;
    private int continuousPlaybackMode;
    private int continuousPlaybackModeForNextQueue;
    private int currentIndex;
    private QueueDatabaseHelper databaseHelper;
    private final Handler eventHandler;
    private final int invalidationPolicy;
    private LruCache<Long, PlayerQueueItem> itemCache;
    private String lastAutoPlaySeededId;
    private volatile int lastInsertionType;
    private final Set<PlaybackQueueManager.Listener> listeners;
    private final ConditionVariable loadCondition;
    private LongSparseArray<Long> mappedIds;
    private int maxUpcomingItemsCount;
    private SparseArray<Pair<PlaybackQueueItemProvider, Integer>> pendingProviders;
    private final PlaybackQueuePersistenceHelper persistenceHelper;
    private final PlaybackStoreConfiguration playbackStoreConfig;
    private final MediaPlayerContext playerContext;
    private final Handler playerHandler;
    private final ExecutorService providerExecutorService;
    private final AtomicInteger providerIdGenerator;
    private SparseArray<PlaybackQueueItemProvider> providersById;
    private List<PlaybackQueueItemProvider> providersToRestore;
    private LongArrayList queueIds;
    private LongArrayList queueIdsBeforeShuffle;
    private Pair<Integer, Integer> queueSectionBeforeShuffle;
    private QueueSectionWindow queueSectionWindow;
    private UUID queueUUID;
    private int repeatMode;
    private int shuffleMode;
    private PlaybackQueueItemProvider softQueueProvider;
    private String sourceContainerTitle;
    private List<PlayerQueueItem> upcomingItems;
    private final Handler workHandler;
    private final HandlerThread workHandlerThread;

    public LocalPlaybackQueueManager(MediaPlayerContext mediaPlayerContext, Handler handler, Handler handler2) {
        this(mediaPlayerContext, handler, handler2, 127);
    }

    private void addItemsInternal(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        PlaybackQueueIndexGenerator sequentialPlaybackQueueIndexGenerator;
        int size;
        int endIndex;
        playbackQueueItemProvider.getId();
        playbackQueueItemProvider.getStartItemIndex();
        playbackQueueItemProvider.getItemCount();
        playbackQueueItemProvider.getInsertionNotificationMode();
        synchronized (this) {
            try {
                if (!canAddItems(i10)) {
                    playbackQueueItemProvider.release(true);
                    return;
                }
                int itemCount = playbackQueueItemProvider.getItemCount();
                if (itemCount == 0) {
                    playbackQueueItemProvider.release(true);
                    return;
                }
                int i11 = this.queueIds.size() == 0 ? 1 : i10;
                final AtomicInteger atomicInteger = new AtomicInteger();
                enumSparseArray(this.providersById, new p448w2.a() { // from class: com.apple.android.music.playback.queue.e
                    @Override // p448w2.a
                    public final void accept(Object obj) {
                        LocalPlaybackQueueManager.lambda$addItemsInternal$5(atomicInteger, (PlaybackQueueItemProvider) obj);
                    }
                });
                if (i11 == 1 && atomicInteger.get() > 1 && this.currentIndex < this.queueIds.size() - 1 && !playbackQueueItemProvider.isDynamic()) {
                    this.providersById.size();
                    this.queueIds.size();
                    playbackQueueItemProvider.isDynamic();
                    playbackQueueItemProvider.release(false);
                    this.eventHandler.obtainMessage(21, new PlaybackQueueReplaceException(playbackQueueItemProvider, (this.queueIds.size() - this.currentIndex) - 1)).sendToTarget();
                    return;
                }
                adjustProviderStartIndexIfNeeded(i11, playbackQueueItemProvider);
                int startItemIndex = playbackQueueItemProvider.getStartItemIndex();
                if (shouldShuffle(playbackQueueItemProvider, i11)) {
                    sequentialPlaybackQueueIndexGenerator = new ShuffledPlaybackQueueIndexGenerator(startItemIndex, itemCount);
                    startItemIndex = 0;
                } else {
                    sequentialPlaybackQueueIndexGenerator = new SequentialPlaybackQueueIndexGenerator(itemCount);
                }
                int iNextIndex = sequentialPlaybackQueueIndexGenerator.nextIndex();
                if (i11 == 1 || i11 == 5) {
                    int startItemIndex2 = playbackQueueItemProvider.getStartItemIndex() == -1 ? iNextIndex : playbackQueueItemProvider.getStartItemIndex();
                    if (!checkAssetAvailability(playbackQueueItemProvider, startItemIndex2)) {
                        Bundle bundleComposeAssetInfo = composeAssetInfo(playbackQueueItemProvider.getItemAtIndex(startItemIndex2));
                        playbackQueueItemProvider.release(true);
                        this.eventHandler.obtainMessage(20, Pair.create(playbackQueueItemProvider, new NetworkConnectionDeniedException("Network is unreachable with current settings", bundleComposeAssetInfo))).sendToTarget();
                        return;
                    }
                }
                if (i11 == 1 || i11 == 5 || i11 == 7) {
                    resetQueue(itemCount, i11, playbackQueueItemProvider.getId());
                }
                boolean z10 = i11 == 1 || i11 == 5 || i11 == 6;
                if (z10 || i11 == 7) {
                    this.softQueueProvider = playbackQueueItemProvider;
                }
                if (i11 == 2) {
                    size = this.queueIds.size();
                    for (int size2 = this.queueIds.size() - 1; size2 > 0; size2--) {
                        PlaybackQueueItemProvider playbackQueueItemProvider2 = this.providersById.get(providerId(this.queueIds.get(size2)));
                        if (playbackQueueItemProvider2 != null && playbackQueueItemProvider2.getContainerType() != 6) {
                            size = size2 + 1;
                            break;
                        }
                    }
                } else {
                    if (i11 == 3) {
                        endIndex = this.currentIndex;
                    } else if (i11 == 4 || i11 == 6) {
                        size = this.currentIndex;
                    } else if (i11 != 10) {
                        size = this.queueIds.size();
                    } else {
                        endIndex = this.queueSectionWindow.isEmpty() ? this.currentIndex : this.queueSectionWindow.getEndIndex();
                    }
                    size = endIndex + 1;
                }
                int iMax = Math.max(Math.min(size, this.queueIds.size()), 0);
                int id2 = playbackQueueItemProvider.getId();
                this.providersById.put(id2, playbackQueueItemProvider);
                LongArrayList longArrayList = this.queueIds;
                longArrayList.ensureCapacity(longArrayList.size() + itemCount);
                int i12 = iMax;
                while (iNextIndex != -1) {
                    this.queueIds.add(i12, queueId(id2, iNextIndex));
                    iNextIndex = sequentialPlaybackQueueIndexGenerator.nextIndex();
                    i12++;
                }
                if (i10 == 6) {
                    startItemIndex = startItemIndex == -1 ? iMax : startItemIndex + iMax;
                    itemCount = this.queueIds.size();
                }
                if (z10 || i11 == 7) {
                    this.currentIndex = adjustStartIndex(startItemIndex, itemCount);
                    if (playbackQueueItemProvider.getGlobalShuffleMode() != -1) {
                        this.shuffleMode = playbackQueueItemProvider.getGlobalShuffleMode();
                    }
                    this.queueSectionWindow.reset();
                    this.sourceContainerTitle = playbackQueueItemProvider.getContainerTitle();
                }
                if (shouldShuffle(playbackQueueItemProvider, i11)) {
                    LongArrayList longArrayList2 = this.queueIdsBeforeShuffle;
                    longArrayList2.ensureCapacity(longArrayList2.size() + itemCount);
                    SequentialPlaybackQueueIndexGenerator sequentialPlaybackQueueIndexGenerator2 = new SequentialPlaybackQueueIndexGenerator(itemCount);
                    int iNextIndex2 = sequentialPlaybackQueueIndexGenerator2.nextIndex();
                    int iMax2 = Math.max(Math.min(iMax, this.queueIdsBeforeShuffle.size()), 0);
                    while (iNextIndex2 != -1) {
                        this.queueIdsBeforeShuffle.add(iMax2, queueId(id2, iNextIndex2));
                        iNextIndex2 = sequentialPlaybackQueueIndexGenerator2.nextIndex();
                        iMax2++;
                    }
                }
                boolean z11 = i11 == 10 || i11 == 3;
                if (z11) {
                    this.queueSectionWindow.onItemsAdded(iMax, itemCount);
                    if (this.shuffleMode == 1) {
                        this.shuffleMode = 0;
                        this.softQueueProvider.setShuffleMode(0);
                        sendModeChangeMessage(Integer.valueOf(this.shuffleMode), null, null);
                        this.queueIdsBeforeShuffle = new LongArrayList();
                        this.queueSectionBeforeShuffle = new Pair<>(-1, -1);
                    }
                }
                this.allItems = null;
                if (iMax - this.currentIndex <= this.maxUpcomingItemsCount) {
                    this.upcomingItems = null;
                }
                PlayerMediaItem itemAtIndex = playbackQueueItemProvider.getItemAtIndex(0);
                int type = itemAtIndex != null ? itemAtIndex.getType() : 0;
                int insertionNotificationMode = playbackQueueItemProvider.getInsertionNotificationMode();
                this.eventHandler.obtainMessage(15, new PlaybackQueueItemsAdded.Builder().setInsertionType(i10).setContainerType(playbackQueueItemProvider.getContainerType()).setItemType(type).setInsertionNotificationMode(insertionNotificationMode).build()).sendToTarget();
                if (z10 || i11 == 7) {
                    if (i11 == 7) {
                        if ((this.invalidationPolicy & 4) != 0) {
                            this.eventHandler.obtainMessage(18).sendToTarget();
                        }
                        if (insertionNotificationMode == 2) {
                            this.eventHandler.obtainMessage(14, new PlaybackQueueItemsAdded.Builder().setInsertionType(i11).setContainerType(playbackQueueItemProvider.getContainerType()).setItemType(type).setIndex(iMax).setNumOfItems(itemCount).build()).sendToTarget();
                        }
                    } else if (insertionNotificationMode == 2) {
                        this.eventHandler.obtainMessage(13, i11, 0).sendToTarget();
                    }
                    sendAllModeChangedMessage();
                    if (i10 != 6 || atomicInteger.get() <= 0) {
                        setContinuousPlaybackInternal(true, true);
                    }
                } else {
                    if ((this.invalidationPolicy & 4) != 0) {
                        this.eventHandler.obtainMessage(18).sendToTarget();
                    }
                    if (insertionNotificationMode != 0) {
                        this.eventHandler.obtainMessage(14, new PlaybackQueueItemsAdded.Builder().setInsertionType(i11).setContainerType(playbackQueueItemProvider.getContainerType()).setItemType(type).setIndex(iMax).setNumOfItems(itemCount).build()).sendToTarget();
                    }
                }
                if (this.currentIndex == -1) {
                    this.eventHandler.obtainMessage(21, new EmptyPlaybackQueueException()).sendToTarget();
                }
                this.workHandler.removeMessages(11);
                this.workHandler.obtainMessage(11).sendToTarget();
                if (z10 || i11 == 7 || z11) {
                    this.workHandler.removeMessages(10);
                    this.workHandler.obtainMessage(10).sendToTarget();
                }
                this.queueIds.size();
                this.providersById.size();
                this.itemCache.size();
                validateState();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void adjustProviderStartIndexIfNeeded(int i10, PlaybackQueueItemProvider playbackQueueItemProvider) {
        playbackQueueItemProvider.getStartItemIndex();
        playbackQueueItemProvider.getShuffleMode();
        if (playbackQueueItemProvider.getShuffleMode() == 1) {
            return;
        }
        boolean z10 = i10 == 1 || i10 == 5;
        boolean z11 = playbackQueueItemProvider.getStartItemIndex() == -1;
        if (z10 && z11) {
            int itemCount = playbackQueueItemProvider.getItemCount();
            for (int i11 = 0; i11 < itemCount; i11++) {
                if (checkAssetAvailability(playbackQueueItemProvider, i11)) {
                    playbackQueueItemProvider.setStartItemIndex(i11);
                    break;
                }
            }
            playbackQueueItemProvider.getStartItemIndex();
        }
    }

    private int adjustStartIndex(int i10, int i11) {
        int i12 = i11 - 1;
        int iMin = Math.min(Math.max(0, i10), i12);
        int i13 = 0;
        while (!isItemAtIndexPlayable(iMin)) {
            if (i13 >= i11) {
                return -1;
            }
            iMin = iMin == i12 ? 0 : iMin + 1;
            i13++;
        }
        return iMin;
    }

    private LongArrayList applyPreShuffleOrder(int i10) {
        LongArrayList longArrayList = new LongArrayList(i10);
        for (int i11 = 0; i11 < this.queueIdsBeforeShuffle.size(); i11++) {
            long j10 = this.queueIdsBeforeShuffle.get(i11);
            if (this.queueIds.indexOf(j10) > -1) {
                longArrayList.add(j10);
            }
        }
        for (int i12 = 0; i12 < this.queueIds.size(); i12++) {
            int iProviderId = providerId(this.queueIds.get(i12));
            if (findProvider(longArrayList, iProviderId) == -1) {
                int size = findProviderBefore(iProviderId, this.queueIds) > -1 ? longArrayList.size() : 0;
                for (int i13 = 0; i13 < this.queueIds.size(); i13++) {
                    if (providerId(this.queueIds.get(i13)) == iProviderId) {
                        longArrayList.add(size, this.queueIds.get(i13));
                        size++;
                    }
                }
            }
        }
        return longArrayList;
    }

    private boolean checkAssetAvailability(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        String.format("checkAssetAvailability: index = %d", Integer.valueOf(i10));
        PlayerMediaItem itemAtIndex = playbackQueueItemProvider.getItemAtIndex(i10);
        if (itemAtIndex == null) {
            return false;
        }
        return this.playerContext.canMakeNetworkRequestWithCurrentConditions() || isPlayerMediaItemDownloaded(itemAtIndex) || isPlayerMediaItemCached(itemAtIndex);
    }

    private void clearDatabaseHelper() {
        try {
            this.databaseHelper.getWritableDatabase().delete(ProviderItemMapper.TABLE_NAME, null, null);
        } catch (Exception unused) {
            this.databaseHelper.close();
            this.playerContext.getApplicationContext().deleteDatabase(this.playerContext.getPlaybackQueueDatabaseName());
            this.databaseHelper = new QueueDatabaseHelper(this.playerContext);
        }
    }

    private Bundle composeAssetInfo(PlayerMediaItem playerMediaItem) {
        if (playerMediaItem == null) {
            return null;
        }
        String assetUrl = playerMediaItem.getAssetUrl();
        Bundle bundleD = F9.g.d("source", getAssetSource(playerMediaItem));
        if (assetUrl == null) {
            assetUrl = "";
        }
        bundleD.putString("url", assetUrl);
        bundleD.putString("id", playerMediaItem.getPlaybackStoreId());
        return bundleD;
    }

    private void didRefreshAccountFlags() {
        handleRefreshAccountFlags(this.playbackStoreConfig.getAutoplayAccountFlag());
    }

    private <T> void enumSparseArray(SparseArray<T> sparseArray, p448w2.a<T> aVar) {
        SparseArray<T> sparseArrayClone = sparseArray.clone();
        for (int i10 = 0; i10 < sparseArrayClone.size(); i10++) {
            aVar.accept(sparseArrayClone.get(sparseArrayClone.keyAt(i10)));
        }
    }

    private long findProvider(LongArrayList longArrayList, int i10) {
        for (int i11 = 0; i11 < longArrayList.size(); i11++) {
            long j10 = longArrayList.get(i11);
            if (providerId(j10) == i10) {
                return j10;
            }
        }
        return -1L;
    }

    private int findProviderBefore(int i10, LongArrayList longArrayList) {
        int iProviderId;
        int i11 = -1;
        int i12 = 0;
        while (i12 < longArrayList.size() && (iProviderId = providerId(longArrayList.get(i12))) != i10) {
            i12++;
            i11 = iProviderId;
        }
        return i11;
    }

    private String getAssetSource(PlayerMediaItem playerMediaItem) {
        return playerMediaItem != null ? playerMediaItem.getPlaybackSource() : PlaybackSource.UNKNOWN;
    }

    private int getSizeAcrossProviders() {
        int itemCount = 0;
        for (int i10 = 0; i10 < this.providersById.size(); i10++) {
            PlaybackQueueItemProvider playbackQueueItemProviderValueAt = this.providersById.valueAt(i10);
            itemCount += playbackQueueItemProviderValueAt.getItemCount() - (playbackQueueItemProviderValueAt instanceof BasePlaybackQueueItemProvider ? ((BasePlaybackQueueItemProvider) playbackQueueItemProviderValueAt).getRemovedTracksCount() : 0);
        }
        return itemCount;
    }

    private void handleAudioQualityChanged() {
        if ((this.invalidationPolicy & 64) != 0) {
            this.eventHandler.obtainMessage(18).sendToTarget();
        }
        this.eventHandler.obtainMessage(14, new PlaybackQueueUpdate(PlaybackQueueUpdate.UpdateType.ITEM_AUDIO_QUALITY_CHANGED)).sendToTarget();
    }

    private void handleContentRestrictionsChanged() {
        synchronized (this) {
            try {
                if (this.currentIndex == -1 && this.queueIds.size() == 0) {
                    return;
                }
                this.currentIndex = adjustStartIndex(this.currentIndex, this.queueIds.size());
                this.allItems = null;
                this.upcomingItems = null;
                this.eventHandler.obtainMessage(18).sendToTarget();
                this.eventHandler.obtainMessage(14, new PlaybackQueueUpdate()).sendToTarget();
                if (this.currentIndex == -1) {
                    this.eventHandler.obtainMessage(21, new EmptyPlaybackQueueException()).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void handleDynamicProviderItemsUpdated(PlaybackQueueItemProvider playbackQueueItemProvider) {
        synchronized (this) {
            try {
                int sizeAcrossProviders = getSizeAcrossProviders();
                int size = this.queueIds.size();
                int i10 = sizeAcrossProviders - size;
                if (i10 <= 0) {
                    return;
                }
                this.queueIds.ensureCapacity(sizeAcrossProviders);
                int itemCount = playbackQueueItemProvider.getItemCount() - i10;
                playbackQueueItemProvider.getItemCount();
                if (itemCount < 0) {
                    LongArrayList longArrayList = this.queueIds;
                    itemCount = providerIndex(longArrayList.get(longArrayList.size() - 1)) + 1;
                }
                SequentialPlaybackQueueIndexGenerator sequentialPlaybackQueueIndexGenerator = new SequentialPlaybackQueueIndexGenerator(itemCount, i10);
                int id2 = playbackQueueItemProvider.getId();
                int size2 = this.queueIds.size();
                int iNextIndex = sequentialPlaybackQueueIndexGenerator.nextIndex();
                while (iNextIndex != -1) {
                    this.queueIds.add(size2, queueId(id2, iNextIndex));
                    iNextIndex = sequentialPlaybackQueueIndexGenerator.nextIndex();
                    size2++;
                }
                validateState();
                notifyQueueItemsChanged(playbackQueueItemProvider.getInsertionNotificationMode() == 2 ? new PlaybackQueueItemsAdded.Builder().setInsertionType(2).setContainerType(3).setItemType(1).setIndex(size - 1).setNumOfItems(i10).build() : new PlaybackQueueUpdate());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void handleRefreshAccountFlags(boolean z10) {
        int i10 = this.continuousPlaybackMode;
        boolean z11 = (i10 == 2 || i10 == 3) && !z10;
        boolean z12 = i10 == 1 && z10;
        if (!z11) {
            if (z12) {
                this.continuousPlaybackModeForNextQueue = 2;
            }
        } else {
            PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
            if (playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() != 6) {
                setContinuousPlaybackInternal(false, false);
            } else {
                this.continuousPlaybackModeForNextQueue = 1;
            }
        }
    }

    private int indexOfMappedId(long j10) {
        int size = this.mappedIds.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.mappedIds.valueAt(i10).longValue() == j10) {
                return i10;
            }
        }
        return -1;
    }

    private boolean isCurrentIndexInSoftQueue() {
        int i10 = this.currentIndex;
        return i10 >= 0 && i10 < this.queueIds.size() && this.softQueueProvider != null && providerId(this.queueIds.get(this.currentIndex)) == this.softQueueProvider.getId();
    }

    private boolean isPlayableItem(PlayerQueueItem playerQueueItem) {
        if (playerQueueItem == null) {
            return false;
        }
        PlayerMediaItem item = playerQueueItem.getItem();
        boolean z10 = item.isPlayableContent() && this.playerContext.canPlayItemWithCurrentRestrictions(item);
        if (!playerQueueItem.getItem().isFromContinuousPlayback() || this.repeatMode == 0) {
            return z10;
        }
        return false;
    }

    private boolean isPlayerMediaItemCached(PlayerMediaItem playerMediaItem) {
        if (!this.playerContext.isAssetCacheEnabled() || !playerMediaItem.isCacheable()) {
            return false;
        }
        try {
            return MediaAssetCacheManager.isAssetCached(Long.parseLong(playerMediaItem.getPlaybackStoreId()));
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private boolean isPlayerMediaItemDownloaded(PlayerMediaItem playerMediaItem) {
        String downloadMediaAssetUrl = playerMediaItem.getDownloadMediaAssetUrl();
        boolean z10 = (downloadMediaAssetUrl == null || downloadMediaAssetUrl.isEmpty() || !PlaybackUtil.isReadableFile(Uri.parse(downloadMediaAssetUrl))) ? false : true;
        boolean zIsDownloadedAsset = playerMediaItem.isDownloadedAsset();
        String playbackStoreId = playerMediaItem.getPlaybackStoreId();
        StringBuilder sb2 = new StringBuilder("isPlayerMediaItemDownloaded: assetUrl = ");
        sb2.append(downloadMediaAssetUrl);
        sb2.append(" isReadable: ");
        sb2.append(z10);
        sb2.append(", isDownloaded: ");
        sb2.append(zIsDownloadedAsset);
        sb2.append(" , playbackID: ");
        sb2.append(playbackStoreId);
        return z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$addItemsInternal$5(AtomicInteger atomicInteger, PlaybackQueueItemProvider playbackQueueItemProvider) {
        atomicInteger.addAndGet((playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() != 6) ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$canSetContinuousPlaybackMode$4(AtomicBoolean atomicBoolean, PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() == 6) {
            return;
        }
        atomicBoolean.compareAndSet(true, !playbackQueueItemProvider.isDynamic());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$canSetRepeatMode$2(AtomicBoolean atomicBoolean, PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() == 6) {
            return;
        }
        atomicBoolean.compareAndSet(true, !playbackQueueItemProvider.isDynamic());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$canSetShuffleMode$3(AtomicBoolean atomicBoolean, PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() == 6) {
            return;
        }
        atomicBoolean.compareAndSet(true, !playbackQueueItemProvider.isDynamic());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getQueueHasMultipleContainers$1(AtomicInteger atomicInteger, PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() == 6 || playbackQueueItemProvider.getItemCount() <= 1) {
            return;
        }
        atomicInteger.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$refreshAccountFlags$0(Boolean bool) {
        this.accountFlagsRefreshed = bool.booleanValue();
        didRefreshAccountFlags();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setContinuousPlaybackInternal$6(PlaybackQueueItemProvider playbackQueueItemProvider) {
        Objects.toString(playbackQueueItemProvider);
        if (playbackQueueItemProvider == null || playbackQueueItemProvider.getContainerType() != 6) {
            return;
        }
        removeProviderInternal(playbackQueueItemProvider);
    }

    private void loadStateInternal() {
        this.persistenceHelper.loadState();
    }

    private void moveItemInternal(long j10, long j11, int i10) {
        if (j10 == j11) {
            return;
        }
        synchronized (this) {
            try {
                if (canEdit()) {
                    int iIndexOf = this.queueIds.indexOf(j10);
                    if (iIndexOf >= 0 && iIndexOf != this.currentIndex) {
                        int iIndexOf2 = this.queueIds.indexOf(j11);
                        if (iIndexOf2 >= 0 && iIndexOf2 != this.currentIndex) {
                            long jRemove = this.queueIds.remove(iIndexOf);
                            if (iIndexOf < iIndexOf2 && i10 == 2) {
                                iIndexOf2--;
                            }
                            this.queueIds.add(iIndexOf2, jRemove);
                            this.allItems = null;
                            int i11 = this.currentIndex;
                            if (iIndexOf > i11 || iIndexOf2 > i11) {
                                this.upcomingItems = null;
                            }
                            boolean zOnItemMoved = !this.queueSectionWindow.isEmpty() ? this.queueSectionWindow.onItemMoved(iIndexOf, iIndexOf2) : false;
                            if (zOnItemMoved) {
                                this.itemCache.remove(Long.valueOf(j10));
                            }
                            this.providersById.get(providerId(j10)).didMoveItem(providerIndex(j10));
                            if ((this.invalidationPolicy & 1) != 0) {
                                this.eventHandler.obtainMessage(18).sendToTarget();
                            }
                            this.eventHandler.obtainMessage(14, new PlaybackQueueItemMoved(iIndexOf, iIndexOf2)).sendToTarget();
                            this.workHandler.removeMessages(11);
                            this.workHandler.obtainMessage(11).sendToTarget();
                            if (zOnItemMoved) {
                                this.workHandler.removeMessages(10);
                                this.workHandler.obtainMessage(10).sendToTarget();
                            }
                            validateState();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private int nextItemIndexForIndexWithRepeatMode(int i10, int i11) throws Throwable {
        synchronized (this) {
            try {
                try {
                    return nextItemIndexForIndexWithRepeatMode(i10, i11, this.queueIds, this.providersById, this.itemCache);
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    private int nextProviderId() {
        if ((this.invalidationPolicy & 128) == 128) {
            return STATIC_PROVIDER_ID_FOR_WRANGLER;
        }
        this.providerIdGenerator.compareAndSet(2147483645, 0);
        return this.providerIdGenerator.incrementAndGet();
    }

    private void notifyQueueItemsChanged(PlaybackQueueUpdate playbackQueueUpdate) {
        this.allItems = null;
        if (this.queueIds.size() - this.currentIndex <= this.maxUpcomingItemsCount) {
            this.upcomingItems = null;
        }
        this.queueIds.size();
        if ((this.invalidationPolicy & 32) != 0) {
            this.eventHandler.obtainMessage(18).sendToTarget();
        }
        this.eventHandler.obtainMessage(14, playbackQueueUpdate).sendToTarget();
        this.workHandler.removeMessages(11);
        this.workHandler.obtainMessage(11).sendToTarget();
        this.queueIds.size();
    }

    private boolean onNewQueuePlayback(PlaybackQueueItemProvider.CancellationContext cancellationContext) {
        boolean zShouldAppendContinuousProvider = shouldAppendContinuousProvider();
        PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
        boolean z10 = playbackQueueItemProvider != null && playbackQueueItemProvider.getContainerType() == 6;
        if (zShouldAppendContinuousProvider && !z10) {
            this.eventHandler.obtainMessage(22, cancellationContext).sendToTarget();
            return true;
        }
        if (z10) {
            PlaybackQueueItemProvider playbackQueueItemProvider2 = this.softQueueProvider;
            playbackQueueItemProvider2.setCurrentIndex(playbackQueueItemProvider2.getCurrentIndex());
        }
        return false;
    }

    private void populateAllItems() {
        this.allItems = populateItems(new Range<>(-1, Integer.valueOf(Log.LOG_LEVEL_OFF)), this.queueIds, this.providersById, this.itemCache, this.maxUpcomingItemsCount);
    }

    private ArrayList<PlayerQueueItem> populateItems(Range<Integer> range, LongArrayList longArrayList, SparseArray<PlaybackQueueItemProvider> sparseArray, LruCache<Long, PlayerQueueItem> lruCache, int i10) {
        ArrayList<PlayerQueueItem> arrayList = new ArrayList<>();
        if (range == null) {
            return arrayList;
        }
        int iIntValue = ((Integer) range.getLower()).intValue();
        int iIntValue2 = ((Integer) range.getUpper()).intValue();
        System.currentTimeMillis();
        longArrayList.size();
        sparseArray.size();
        lruCache.size();
        int iNextItemIndexForIndexWithRepeatMode = nextItemIndexForIndexWithRepeatMode(iIntValue, 0, longArrayList, sparseArray, lruCache);
        while (iNextItemIndexForIndexWithRepeatMode != -1 && iNextItemIndexForIndexWithRepeatMode <= iIntValue2 && arrayList.size() < i10) {
            arrayList.add(getItemAtIndex(iNextItemIndexForIndexWithRepeatMode, longArrayList, sparseArray, lruCache));
            iNextItemIndexForIndexWithRepeatMode = nextItemIndexForIndexWithRepeatMode(iNextItemIndexForIndexWithRepeatMode, 0, longArrayList, sparseArray, lruCache);
        }
        arrayList.trimToSize();
        arrayList.size();
        System.currentTimeMillis();
        return arrayList;
    }

    private void populateUpcomingItems() {
        this.upcomingItems = populateItems(new Range<>(Integer.valueOf(this.currentIndex), Integer.valueOf(Log.LOG_LEVEL_OFF)), this.queueIds, this.providersById, this.itemCache, this.maxUpcomingItemsCount);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void prepareProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider r9, int r10) throws java.lang.Throwable {
        /*
            r8 = this;
            r9.getId()
            java.util.UUID r0 = r8.queueUUID
            java.util.Objects.toString(r0)
            int r0 = r9.getId()
            r1 = -1
            if (r0 != r1) goto L16
            int r0 = r8.nextProviderId()
            r9.setId(r0)
        L16:
            monitor-enter(r8)
            r0 = 1
            if (r10 == r0) goto L20
            r0 = 6
            if (r10 == r0) goto L20
            r0 = 5
            if (r10 != r0) goto L2b
        L20:
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r0 = r8.pendingProviders     // Catch: java.lang.Throwable -> L4f
            r0.clear()     // Catch: java.lang.Throwable -> L4f
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L4f
            r8.queueUUID = r0     // Catch: java.lang.Throwable -> L4f
        L2b:
            java.util.UUID r0 = r8.queueUUID     // Catch: java.lang.Throwable -> L4f
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L4f
            android.util.SparseArray<android.util.Pair<com.apple.android.music.playback.queue.PlaybackQueueItemProvider, java.lang.Integer>> r0 = r8.pendingProviders     // Catch: java.lang.Throwable -> L4f
            int r1 = r9.getId()     // Catch: java.lang.Throwable -> L4f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L4f
            android.util.Pair r10 = android.util.Pair.create(r9, r10)     // Catch: java.lang.Throwable -> L4f
            r0.put(r1, r10)     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L4f
            com.apple.android.music.playback.player.MediaPlayerContext r4 = r8.playerContext
            java.util.concurrent.ExecutorService r5 = r8.providerExecutorService
            android.os.Handler r6 = r8.workHandler
            r7 = r8
            r3 = r8
            r2 = r9
            r2.prepare(r3, r4, r5, r6, r7)
            return
        L4f:
            r0 = move-exception
            r3 = r8
        L51:
            r8 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L54
            throw r8
        L54:
            r0 = move-exception
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.playback.queue.LocalPlaybackQueueManager.prepareProvider(com.apple.android.music.playback.queue.PlaybackQueueItemProvider, int):void");
    }

    private int previousItemIndexForIndexAndRepeatMode(int i10, int i11) {
        synchronized (this) {
            try {
                if (i10 <= 0 && i11 == 0) {
                    return -1;
                }
                int size = this.queueIds.size();
                int i12 = i10 - 1;
                if (i11 != 0 && i12 < 0) {
                    i12 = size - 1;
                }
                PlayerQueueItem itemAtIndex = getItemAtIndex(i12);
                int i13 = 0;
                while (!isPlayableItem(itemAtIndex)) {
                    i13++;
                    if (i13 >= size) {
                        return -1;
                    }
                    i12--;
                    if (i11 != 0 && i12 < 0) {
                        i12 = size - 1;
                    }
                    if (i12 < 0) {
                        return -1;
                    }
                    itemAtIndex = getItemAtIndex(i12);
                }
                return i12;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static int providerId(long j10) {
        return (int) (j10 >> 32);
    }

    public static int providerIndex(long j10) {
        return (int) (j10 & 4294967295L);
    }

    private static long queueId(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    private long queueIdForNextOrPreviousProviderAfterIndex(int i10, boolean z10) {
        int iProviderId = providerId(this.queueIds.get(i10));
        while (i10 >= 0 && i10 < this.queueIds.size()) {
            long j10 = this.queueIds.get(i10);
            if (iProviderId != providerId(j10)) {
                return j10;
            }
            i10 = z10 ? i10 + 1 : i10 - 1;
        }
        return -1L;
    }

    private long queueIdForNextProviderAfterIndex(int i10) {
        return queueIdForNextOrPreviousProviderAfterIndex(i10, true);
    }

    private long queueIdForPreviousProviderAfterIndex(int i10) {
        return queueIdForNextOrPreviousProviderAfterIndex(i10, false);
    }

    private void refreshAccountFlags() {
        this.accountFlagsRefreshed = false;
        this.playbackStoreConfig.refreshAccountFlags(new l(this, 7));
    }

    private void removeItemInternal(long j10) {
        synchronized (this) {
            try {
                if (canEdit()) {
                    int iIndexOf = this.queueIds.indexOf(j10);
                    if (iIndexOf >= 0 && iIndexOf != this.currentIndex) {
                        this.queueIds.remove(iIndexOf);
                        this.itemCache.remove(Long.valueOf(j10));
                        this.allItems = null;
                        if (iIndexOf > this.currentIndex) {
                            this.upcomingItems = null;
                        }
                        boolean zOnItemIndexRemoved = this.queueSectionWindow.onItemIndexRemoved(iIndexOf);
                        int iProviderId = providerId(j10);
                        this.providersById.get(iProviderId).didRemoveItem(providerIndex(j10));
                        if ((this.invalidationPolicy & 2) != 0) {
                            this.eventHandler.obtainMessage(18).sendToTarget();
                        }
                        this.eventHandler.obtainMessage(14, new PlaybackQueueItemRemoved(iIndexOf)).sendToTarget();
                        this.workHandler.removeMessages(11);
                        this.workHandler.obtainMessage(11).sendToTarget();
                        if (zOnItemIndexRemoved) {
                            this.workHandler.removeMessages(10);
                            this.workHandler.obtainMessage(10).sendToTarget();
                        }
                        validateState();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void resetQueue(int i10, int i11, int i12) {
        this.workHandler.removeCallbacksAndMessages(null);
        this.playerHandler.removeCallbacksAndMessages(null);
        this.eventHandler.removeCallbacksAndMessages(null);
        if (i11 == 7) {
            long j10 = this.queueIds.get(this.currentIndex);
            long jQueueId = queueId(i12, 0);
            int iIndexOfMappedId = indexOfMappedId(j10);
            if (iIndexOfMappedId != -1) {
                this.mappedIds.setValueAt(iIndexOfMappedId, Long.valueOf(jQueueId));
            } else {
                this.mappedIds.put(j10, Long.valueOf(jQueueId));
            }
        } else {
            this.mappedIds.clear();
        }
        int size = this.providersById.size();
        for (int i13 = 0; i13 < size; i13++) {
            this.providersById.valueAt(i13).release(true);
        }
        this.providersById.clear();
        this.itemCache.evictAll();
        if (Math.abs(this.queueIds.size() - i10) <= 100) {
            this.queueIds.clear();
            this.queueIds.ensureCapacity(i10);
        } else {
            this.queueIds = new LongArrayList(i10);
        }
        this.allItems = null;
        this.upcomingItems = null;
        this.softQueueProvider = null;
        this.currentIndex = -1;
        this.queueSectionWindow.reset();
        validateState();
    }

    private void saveItemsInternal() {
        synchronized (this) {
            this.persistenceHelper.saveQueueItems();
        }
    }

    private void savePropertiesInternal() {
        synchronized (this) {
            this.persistenceHelper.saveQueueProperties();
        }
    }

    private void setContinuousPlaybackInternal(boolean z10) {
        setContinuousPlaybackInternal(z10, false);
    }

    private void setRadioLikeStateInternal(int i10, int i11) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        long j10 = this.queueIds.get(i10);
                        int iProviderId = providerId(j10);
                        int iProviderIndex = providerIndex(j10);
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(iProviderId);
                        if (playbackQueueItemProvider != null) {
                            playbackQueueItemProvider.setRadioLikeStateForIndex(iProviderIndex, i11);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void setRepeatModeInternal(int i10) {
        synchronized (this) {
            try {
                if (canSetRepeatMode() && i10 != this.repeatMode) {
                    this.repeatMode = i10;
                    if ((this.invalidationPolicy & 8) != 0) {
                        this.eventHandler.obtainMessage(18).sendToTarget();
                    }
                    sendModeChangeMessage(null, Integer.valueOf(i10), null);
                    this.workHandler.removeMessages(10);
                    this.workHandler.obtainMessage(10).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void setShuffleModeInternal(int i10, boolean z10) {
        long j10;
        synchronized (this) {
            try {
                int shuffleMode = getShuffleMode();
                if (!canSetShuffleMode() || i10 == shuffleMode) {
                    return;
                }
                this.shuffleMode = i10;
                this.softQueueProvider.setShuffleMode(i10);
                int i11 = this.currentIndex;
                if (i11 < 0 || i11 >= this.queueIds.size()) {
                    this.queueIds.size();
                    j10 = 0;
                } else {
                    j10 = this.queueIds.get(this.currentIndex);
                }
                PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
                boolean z11 = i10 == 1;
                this.providersById.size();
                int size = this.queueIds.size();
                playbackQueueItemProvider.getId();
                sendModeChangeMessage(Integer.valueOf(this.shuffleMode), null, null);
                if (!z10) {
                    dumpState(this.providersById, this.queueIds, this.queueIdsBeforeShuffle, this.currentIndex);
                    return;
                }
                LruCache<Long, PlayerQueueItem> lruCache = new LruCache<>(256);
                LongArrayList longArrayList = new LongArrayList(size);
                if (z11) {
                    this.queueIdsBeforeShuffle = this.queueIds.m24clone();
                    this.queueSectionBeforeShuffle = new Pair<>(Integer.valueOf(this.queueSectionWindow.getStartIndex()), Integer.valueOf(this.queueSectionWindow.getEndIndex()));
                    this.queueSectionWindow = new QueueSectionWindow();
                    int i12 = -1;
                    for (int i13 = 0; i13 < this.queueIds.size(); i13++) {
                        PlaybackQueueItemProvider playbackQueueItemProvider2 = this.providersById.get(providerId(this.queueIds.get(i13)));
                        if (playbackQueueItemProvider2 != null && playbackQueueItemProvider2.getContainerType() == 6) {
                            break;
                        }
                        i12 = i13;
                    }
                    PartialShufflePlaybackQueueIndexGenerator partialShufflePlaybackQueueIndexGenerator = new PartialShufflePlaybackQueueIndexGenerator(this.queueIds.indexOf(j10), size, i12 + 1);
                    int iNextIndex = partialShufflePlaybackQueueIndexGenerator.nextIndex();
                    int i14 = 0;
                    while (iNextIndex != -1) {
                        longArrayList.add(i14, this.queueIds.get(iNextIndex));
                        iNextIndex = partialShufflePlaybackQueueIndexGenerator.nextIndex();
                        i14++;
                    }
                } else {
                    longArrayList = applyPreShuffleOrder(size);
                    this.queueSectionWindow = new QueueSectionWindow(((Integer) this.queueSectionBeforeShuffle.first).intValue(), ((Integer) this.queueSectionBeforeShuffle.second).intValue());
                    this.queueIdsBeforeShuffle = new LongArrayList();
                    this.queueSectionBeforeShuffle = new Pair<>(-1, -1);
                }
                int i15 = this.currentIndex;
                for (int i16 = 0; i16 < longArrayList.size(); i16++) {
                    if (longArrayList.get(i16) == j10) {
                        i15 = i16;
                    }
                }
                if (!z11) {
                    boolean z12 = i15 == this.queueSectionWindow.getStartIndex() - 1;
                    if (this.queueSectionWindow.contains(i15) || z12) {
                        this.queueSectionWindow.onPlayingIndexChanged(Log.LOG_LEVEL_OFF, i15);
                    } else {
                        this.queueSectionWindow.reset();
                    }
                }
                LongArrayList longArrayList2 = longArrayList;
                updateUpcomingItems(populateItems(new Range<>(Integer.valueOf(i15), Integer.valueOf(Log.LOG_LEVEL_OFF)), longArrayList2, this.providersById, lruCache, this.maxUpcomingItemsCount), i15, longArrayList2, this.providersById, lruCache);
                this.allItems = null;
                validateState();
                dumpState(this.providersById, longArrayList2, this.queueIdsBeforeShuffle, i15);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private boolean shouldAppendContinuousProvider() {
        if (this.continuousPlaybackMode == 1) {
            return false;
        }
        boolean zCanSetContinuousPlaybackMode = canSetContinuousPlaybackMode();
        this.continuousPlaybackMode = zCanSetContinuousPlaybackMode ? 2 : 3;
        return zCanSetContinuousPlaybackMode;
    }

    private boolean shouldHandleCurrentPlaybackMove(PlaybackQueueItemProvider playbackQueueItemProvider) {
        boolean z10 = false;
        for (int i10 = 0; i10 < this.providersById.size(); i10++) {
            PlaybackQueueItemProvider playbackQueueItemProviderValueAt = this.providersById.valueAt(i10);
            if (playbackQueueItemProviderValueAt == null || playbackQueueItemProviderValueAt.getContainerType() != 6) {
                if (playbackQueueItemProviderValueAt != playbackQueueItemProvider) {
                    return false;
                }
                z10 = true;
            }
        }
        return z10;
    }

    private boolean shouldShuffle(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        if (playbackQueueItemProvider.isDynamic() || playbackQueueItemProvider.isMirroringRemoteQueue()) {
            return false;
        }
        if ((playbackQueueItemProvider.getGlobalShuffleMode() != -1 ? playbackQueueItemProvider.getGlobalShuffleMode() : this.shuffleMode) == 1) {
            return true;
        }
        return (i10 == 1 || i10 == 5 || i10 == 6) && playbackQueueItemProvider.getShuffleMode() == 1;
    }

    private void updateAutoPlayAccountFlags(boolean z10) {
        this.playbackStoreConfig.updateAutoPlayAccountFlags(z10);
    }

    private void updateProviderItemsInternal(Pair<PlaybackQueueItemProvider, PlaybackQueueItemProvider.Listener.ProviderItemsUpdate> pair, PlaybackQueueItemProvider.Listener.ItemsChangeType itemsChangeType) {
        boolean z10;
        int i10;
        synchronized (this) {
            try {
                PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) pair.first;
                PlaybackQueueItemProvider.Listener.ProviderItemsUpdate providerItemsUpdate = (PlaybackQueueItemProvider.Listener.ProviderItemsUpdate) pair.second;
                int sizeAcrossProviders = getSizeAcrossProviders();
                int size = this.queueIds.size();
                int i11 = sizeAcrossProviders - size;
                this.itemCache.size();
                this.itemCache.evictAll();
                if (itemsChangeType == PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove) {
                    validateState();
                    z10 = true;
                } else {
                    z10 = false;
                }
                int preUpdateIndex = providerItemsUpdate != null ? providerItemsUpdate.getPreUpdateIndex() : -1;
                int postUpdateIndex = providerItemsUpdate != null ? providerItemsUpdate.getPostUpdateIndex() : -1;
                if (i11 >= 0 || postUpdateIndex != -1 || preUpdateIndex == -1) {
                    i10 = 8;
                } else {
                    this.currentIndex = this.queueIds.size() == 0 ? -1 : Math.max(0, this.currentIndex - 1);
                    this.allItems = null;
                    this.upcomingItems = null;
                    z10 = true;
                    i10 = 2;
                }
                this.queueIds.ensureCapacity(sizeAcrossProviders);
                if (preUpdateIndex != -1 && postUpdateIndex != -1 && shouldHandleCurrentPlaybackMove(playbackQueueItemProvider)) {
                    int id2 = playbackQueueItemProvider.getId();
                    int i12 = 0;
                    for (int i13 = 0; i13 < playbackQueueItemProvider.getItemCount(); i13++) {
                        long jQueueId = queueId(id2, i13);
                        if (i12 >= this.queueIds.size() || providerId(this.queueIds.get(i12)) != id2) {
                            this.queueIds.add(i12, jQueueId);
                        } else {
                            this.queueIds.set(i12, jQueueId);
                        }
                        i12++;
                    }
                    if (preUpdateIndex != postUpdateIndex) {
                        long j10 = this.queueIds.get(preUpdateIndex);
                        LongArrayList longArrayList = this.queueIds;
                        longArrayList.set(preUpdateIndex, longArrayList.get(postUpdateIndex));
                        this.queueIds.set(postUpdateIndex, j10);
                    }
                    this.currentIndex = postUpdateIndex;
                    i10 = 9;
                }
                for (int size2 = this.queueIds.size() - 1; size2 >= 0; size2--) {
                    long j11 = this.queueIds.get(size2);
                    int iProviderId = providerId(j11);
                    int iProviderIndex = providerIndex(j11);
                    if (iProviderId == playbackQueueItemProvider.getId() && iProviderIndex >= playbackQueueItemProvider.getItemCount()) {
                        this.queueIds.remove(size2);
                        this.queueSectionWindow.onItemIndexRemoved(size2);
                    }
                }
                if (z10) {
                    notifyQueueItemsChanged(playbackQueueItemProvider.getInsertionNotificationMode() == 2 ? new PlaybackQueueItemsAdded.Builder().setInsertionType(i10).setContainerType(3).setItemType(1).setIndex(size - 1).setNumOfItems(i11).build() : new PlaybackQueueUpdate());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void updateProviderMetadata(int i10, int i11, List<MetadataItem> list) {
        PlaybackQueueItemProvider playbackQueueItemProvider;
        synchronized (this) {
            playbackQueueItemProvider = this.providersById.get(i10);
        }
        if (playbackQueueItemProvider != null) {
            playbackQueueItemProvider.updatePlaybackMetadataForIndex(i11, list);
        }
    }

    private void updateSoftQueueProviderAfterRemove(PlaybackQueueItemProvider playbackQueueItemProvider) {
        if (this.softQueueProvider.getId() != playbackQueueItemProvider.getId()) {
            return;
        }
        long jQueueIdForNextProviderAfterIndex = queueIdForNextProviderAfterIndex(this.currentIndex);
        if (jQueueIdForNextProviderAfterIndex != -1) {
            this.softQueueProvider.getId();
            this.softQueueProvider = this.providersById.get(providerId(jQueueIdForNextProviderAfterIndex));
            return;
        }
        long jQueueIdForPreviousProviderAfterIndex = queueIdForPreviousProviderAfterIndex(this.currentIndex);
        if (jQueueIdForPreviousProviderAfterIndex != -1) {
            this.softQueueProvider.getId();
            this.softQueueProvider = this.providersById.get(providerId(jQueueIdForPreviousProviderAfterIndex));
        } else {
            this.softQueueProvider.getId();
            this.softQueueProvider = null;
        }
    }

    private void updateUpcomingItems(ArrayList<PlayerQueueItem> arrayList, int i10, LongArrayList longArrayList, SparseArray<PlaybackQueueItemProvider> sparseArray, LruCache<Long, PlayerQueueItem> lruCache) {
        synchronized (this) {
            arrayList.size();
            this.upcomingItems = arrayList;
            this.currentIndex = i10;
            this.queueIds = longArrayList;
            this.providersById = sparseArray;
            this.itemCache.evictAll();
            this.itemCache = lruCache;
            this.eventHandler.obtainMessage(18).sendToTarget();
            PlaybackQueueUpdate playbackQueueUpdate = new PlaybackQueueUpdate();
            playbackQueueUpdate.setShuffleModeChanged(true);
            this.eventHandler.obtainMessage(14, playbackQueueUpdate).sendToTarget();
            this.workHandler.removeMessages(11);
            this.workHandler.obtainMessage(11).sendToTarget();
            this.workHandler.removeMessages(10);
            this.workHandler.obtainMessage(10).sendToTarget();
        }
    }

    private boolean validateQueueIdsArray(int i10, LongArrayList longArrayList, SparseArray<PlaybackQueueItemProvider> sparseArray) {
        int i11 = i10;
        boolean z10 = false;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = longArrayList.get(i12);
            if (sparseArray.get(providerId(j10)) == null) {
                Long.toHexString(j10);
                longArrayList.remove(i12);
                i11--;
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void addItems(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        this.lastInsertionType = i10;
        if (this.providerIdGenerator.get() < 0) {
            this.workHandler.obtainMessage(23).sendToTarget();
        }
        this.workHandler.obtainMessage(24, i10, 0, playbackQueueItemProvider).sendToTarget();
        if (this.accountFlagsRefreshed) {
            return;
        }
        refreshAccountFlags();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void addListener(PlaybackQueueManager.Listener listener) {
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canAddItems(int i10) {
        if (i10 != 1 && i10 != 5 && i10 != 6) {
            if (i10 == 10) {
                return !this.queueSectionWindow.isEmpty();
            }
            PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
            if (playbackQueueItemProvider != null && !playbackQueueItemProvider.canAddToPlaybackQueue(i10)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canEdit() {
        PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
        if (playbackQueueItemProvider == null) {
            return false;
        }
        return playbackQueueItemProvider.isEditable();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetContinuousPlaybackMode() {
        if (this.softQueueProvider != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(this.softQueueProvider != null);
            enumSparseArray(this.providersById, new r(atomicBoolean, 1));
            boolean z10 = false;
            for (int i10 = 0; i10 < this.softQueueProvider.getItemCount(); i10++) {
                PlayerMediaItem itemAtIndex = this.softQueueProvider.getItemAtIndex(i10);
                int type = itemAtIndex != null ? itemAtIndex.getType() : 0;
                z10 = type == 1 || type == 5;
                if (z10) {
                    break;
                }
            }
            if (atomicBoolean.get() && z10) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetRadioLikeStateForIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        long j10 = this.queueIds.get(i10);
                        int iProviderId = providerId(j10);
                        int iProviderIndex = providerIndex(j10);
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(iProviderId);
                        if (playbackQueueItemProvider != null) {
                            return playbackQueueItemProvider.canSetRadioLikeStateForIndex(iProviderIndex);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return false;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetRepeatMode() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(this.softQueueProvider != null);
        enumSparseArray(this.providersById, new p448w2.a() { // from class: com.apple.android.music.playback.queue.g
            @Override // p448w2.a
            public final void accept(Object obj) {
                LocalPlaybackQueueManager.lambda$canSetRepeatMode$2(atomicBoolean, (PlaybackQueueItemProvider) obj);
            }
        });
        return atomicBoolean.get();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean canSetShuffleMode() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(this.softQueueProvider != null);
        enumSparseArray(this.providersById, new C3442h(atomicBoolean, 1));
        return atomicBoolean.get();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int clampItemIndex(int i10) {
        synchronized (this) {
            try {
                int size = this.queueIds.size();
                if (i10 < 0) {
                    if (getRepeatMode() == 0) {
                        return 0;
                    }
                    return (i10 + size) % size;
                }
                if (i10 < size) {
                    return i10;
                }
                if (getRepeatMode() == 0) {
                    return size - 1;
                }
                return i10 % size;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void clearQueueSection() {
        synchronized (this) {
            try {
                if (this.queueSectionWindow.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int startIndex = this.queueSectionWindow.getStartIndex(); startIndex <= this.queueSectionWindow.getEndIndex(); startIndex++) {
                    arrayList.add(Long.valueOf(this.queueIds.get(startIndex)));
                }
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    removeItemInternal(((Long) arrayList.get(i10)).longValue());
                }
                this.queueSectionWindow.reset();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public List<PlayerQueueItem> getAllItems() {
        List<PlayerQueueItem> list;
        synchronized (this) {
            try {
                if (this.allItems == null) {
                    populateAllItems();
                }
                list = this.allItems;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return list;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getContainerArtworkToken() {
        PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
        if (playbackQueueItemProvider != null) {
            return playbackQueueItemProvider.getContainerArtworkToken();
        }
        return null;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getContainerCloudLibraryUniversalId(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(providerId(this.queueIds.get(i10)));
                        if (playbackQueueItemProvider == null) {
                            return null;
                        }
                        return playbackQueueItemProvider.getContainerCloudLibraryUniversalId();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getContainerHashIdAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(providerId(this.queueIds.get(i10)));
                        if (playbackQueueItemProvider == null) {
                            return null;
                        }
                        return playbackQueueItemProvider.getContainerHashId();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getContainerIndexAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        return providerIndex(this.queueIds.get(i10));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return -1;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public long getContainerPersistentIdAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(providerId(this.queueIds.get(i10)));
                        if (playbackQueueItemProvider == null) {
                            return 0L;
                        }
                        return playbackQueueItemProvider.getContainerPersistentId();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return 0L;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getContainerStoreIdAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(providerId(this.queueIds.get(i10)));
                        if (playbackQueueItemProvider == null) {
                            return null;
                        }
                        return playbackQueueItemProvider.getContainerStoreId();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getContainerTypeAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(providerId(this.queueIds.get(i10)));
                        if (playbackQueueItemProvider == null) {
                            return 0;
                        }
                        return playbackQueueItemProvider.getContainerType();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return 0;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getContinuousPlaybackMode() {
        return this.continuousPlaybackMode;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getCurrentIndex() {
        int i10;
        synchronized (this) {
            i10 = this.currentIndex;
        }
        return i10;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getFeatureNameAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(providerId(this.queueIds.get(i10)));
                        return playbackQueueItemProvider != null ? playbackQueueItemProvider.getFeatureName() : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public long getIdAtIndex(int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        return this.queueIds.get(i10);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return -1L;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public PlayerQueueItem getItemAtIndex(int i10) {
        PlayerQueueItem itemAtIndex;
        synchronized (this) {
            itemAtIndex = getItemAtIndex(i10, this.queueIds, this.providersById, this.itemCache);
        }
        return itemAtIndex;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getItemCount() {
        int size;
        synchronized (this) {
            size = this.queueIds.size();
        }
        return size;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public SQLiteDatabase getItemProviderWritableDatabase() throws SQLiteException {
        return this.databaseHelper.getWritableDatabase();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getLastInsertionType() {
        return this.lastInsertionType;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getPAFLastAutoPlaySeededId() {
        return this.lastAutoPlaySeededId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean getQueueHasMultipleContainers() {
        boolean z10;
        synchronized (this) {
            AtomicInteger atomicInteger = new AtomicInteger();
            enumSparseArray(this.providersById, new C2869q(atomicInteger, 1));
            z10 = true;
            if (atomicInteger.get() <= 1) {
                z10 = false;
            }
        }
        return z10;
    }

    public QueueSectionWindow getQueueSectionWindow() {
        return this.queueSectionWindow;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public UUID getQueueUUID() {
        return this.queueUUID;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getRepeatMode() {
        synchronized (this) {
            try {
                PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
                if (playbackQueueItemProvider != null && playbackQueueItemProvider.isDynamic()) {
                    return 0;
                }
                return this.repeatMode;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getRepeatableItemCount() {
        synchronized (this) {
            try {
                int size = 0;
                if (!canSetRepeatMode()) {
                    return 0;
                }
                if (this.continuousPlaybackMode != 2) {
                    return getItemCount();
                }
                PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
                if (playbackQueueItemProvider != null && playbackQueueItemProvider.getContainerType() == 6) {
                    return this.softQueueProvider.getStartItemIndex();
                }
                for (int size2 = this.queueIds.size() - 1; size2 >= 0; size2--) {
                    PlaybackQueueItemProvider playbackQueueItemProvider2 = this.providersById.get(providerId(this.queueIds.get(size2)));
                    if (playbackQueueItemProvider2 != null && playbackQueueItemProvider2.getContainerType() != 6) {
                        size = (this.queueIds.size() - 1) - size2;
                        break;
                    }
                }
                return this.queueIds.size() - size;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getShuffleMode() {
        synchronized (this) {
            try {
                PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
                if (playbackQueueItemProvider != null && playbackQueueItemProvider.isDynamic()) {
                    return 0;
                }
                if (!isCurrentIndexInSoftQueue() || this.softQueueProvider.getShuffleMode() == 0) {
                    return this.shuffleMode;
                }
                return this.softQueueProvider.getShuffleMode();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public String getSourceContainerTitle() {
        String str;
        synchronized (this) {
            str = this.sourceContainerTitle;
        }
        return str;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int getStartIndex() {
        int iAdjustStartIndex;
        synchronized (this) {
            iAdjustStartIndex = adjustStartIndex(0, this.queueIds.size());
        }
        return iAdjustStartIndex;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public List<PlayerQueueItem> getUpcomingItems() {
        List<PlayerQueueItem> list;
        synchronized (this) {
            try {
                if (this.upcomingItems == null) {
                    populateUpcomingItems();
                }
                list = this.upcomingItems;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return list;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws Throwable {
        switch (message.what) {
            case 1:
                addItemsInternal((PlaybackQueueItemProvider) message.obj, message.arg1);
                return true;
            case 2:
                removeItemInternal(HandlerUtil.unpackLongFromMessageArgs(message));
                return true;
            case 3:
                Pair pair = (Pair) message.obj;
                moveItemInternal(HandlerUtil.unpackLongFromMessageArgs(message), ((Long) pair.first).longValue(), ((Integer) pair.second).intValue());
                return true;
            case 4:
                setRepeatModeInternal(message.arg1);
                return true;
            case 5:
                setShuffleModeInternal(message.arg1, message.arg2 != 0);
                return true;
            case 6:
                setRadioLikeStateInternal(message.arg1, message.arg2);
                return true;
            case 7:
                updateProviderItemsInternal((Pair) message.obj, PlaybackQueueItemProvider.Listener.ItemsChangeType.values()[message.arg1]);
                return true;
            case 8:
                handleContentRestrictionsChanged();
                return true;
            case 9:
                loadStateInternal();
                return true;
            case 10:
                savePropertiesInternal();
                return true;
            case 11:
                saveItemsInternal();
                return true;
            case 12:
                updateProviderMetadata(message.arg1, message.arg2, (List) message.obj);
                return true;
            case 13:
                Iterator<PlaybackQueueManager.Listener> it = this.listeners.iterator();
                while (it.hasNext()) {
                    it.next().onPlaybackQueueChanged(this, message.arg1);
                }
                return true;
            case 14:
                Iterator<PlaybackQueueManager.Listener> it2 = this.listeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onPlaybackQueueUpdated(this, (PlaybackQueueUpdate) message.obj);
                }
                return true;
            case 15:
                Iterator<PlaybackQueueManager.Listener> it3 = this.listeners.iterator();
                while (it3.hasNext()) {
                    it3.next().onPlaybackQueueItemsAdded(this, (PlaybackQueueItemsAdded) message.obj);
                }
                return true;
            case 16:
                Iterator<PlaybackQueueManager.Listener> it4 = this.listeners.iterator();
                while (it4.hasNext()) {
                    it4.next().onPlaybackRepeatModeChanged(this, message.arg1);
                }
                return true;
            case 17:
                Iterator<PlaybackQueueManager.Listener> it5 = this.listeners.iterator();
                while (it5.hasNext()) {
                    it5.next().onPlaybackShuffleModeChanged(this, message.arg1);
                }
                return true;
            case 18:
                Iterator<PlaybackQueueManager.Listener> it6 = this.listeners.iterator();
                while (it6.hasNext()) {
                    it6.next().onPlaybackQueueTimelineInvalidated(this);
                }
                return true;
            case 19:
                Iterator<PlaybackQueueManager.Listener> it7 = this.listeners.iterator();
                while (it7.hasNext()) {
                    it7.next().onPlaybackQueueItemMetadataChanged(this, (PlayerQueueItem) message.obj);
                }
                return true;
            case 20:
                Pair pair2 = (Pair) message.obj;
                Iterator<PlaybackQueueManager.Listener> it8 = this.listeners.iterator();
                while (it8.hasNext()) {
                    it8.next().onPlaybackQueueItemProviderError(this, (PlaybackQueueItemProvider) pair2.first, (Exception) pair2.second);
                }
                return true;
            case 21:
                Exception exc = (Exception) message.obj;
                Iterator<PlaybackQueueManager.Listener> it9 = this.listeners.iterator();
                while (it9.hasNext()) {
                    it9.next().onPlaybackQueueError(this, exc);
                }
                return true;
            case 22:
                Iterator<PlaybackQueueManager.Listener> it10 = this.listeners.iterator();
                while (it10.hasNext()) {
                    it10.next().onReadyToAddContinuousProvider(this, (PlaybackQueueItemProvider.CancellationContext) message.obj);
                }
                return true;
            case 23:
                this.databaseHelper.deleteProviderData();
                this.providerIdGenerator.set(0);
                return true;
            case 24:
                prepareProvider((PlaybackQueueItemProvider) message.obj, message.arg1);
                return true;
            case 25:
                removeProviderInternal((PlaybackQueueItemProvider) message.obj);
                return true;
            case 26:
                setContinuousPlaybackInternal(message.arg1 != 0);
                return true;
            case 27:
                Iterator<PlaybackQueueManager.Listener> it11 = this.listeners.iterator();
                while (it11.hasNext()) {
                    it11.next().onPlaybackModeChange(this, (PlaybackModeContainer) message.obj);
                }
                return true;
            case 28:
                handleAudioQualityChanged();
                return true;
            case 29:
                handleDynamicProviderItemsUpdated((PlaybackQueueItemProvider) message.obj);
                return true;
            default:
                return false;
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int indexOfId(long j10) {
        int iIndexOf;
        synchronized (this) {
            iIndexOf = this.queueIds.indexOf(j10);
        }
        return iIndexOf;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public boolean isItemAtIndexPlayable(int i10) {
        boolean z10;
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 >= this.queueIds.size() || !isPlayableItem(getItemAtIndex(i10))) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void moveItemWithId(long j10, long j11, int i10) {
        Message messageObtainMessage = this.workHandler.obtainMessage(3);
        HandlerUtil.packLongIntoMessageArgs(messageObtainMessage, j10);
        messageObtainMessage.obj = Pair.create(Long.valueOf(j11), Integer.valueOf(i10));
        messageObtainMessage.sendToTarget();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new Thread(runnable, "PlaybackQueueManager:Executor");
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int nextItemIndexForIndex(int i10) {
        return nextItemIndexForIndexWithRepeatMode(i10, getRepeatMode());
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int nextPlaybackIndexForIndex(int i10) {
        synchronized (this) {
            try {
                if (getRepeatMode() == 1) {
                    return i10;
                }
                return nextItemIndexForIndex(i10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onAudioQualityChanged() {
        this.workHandler.obtainMessage(28).sendToTarget();
    }

    @Override // com.apple.android.music.playback.player.MediaPlayerContext.Listener
    public void onContentRestrictionsChanged() {
        this.workHandler.obtainMessage(8).sendToTarget();
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataHandler.Listener
    public void onPlaybackMetadataUpdated(List<MetadataItem> list) {
        synchronized (this) {
            long j10 = this.queueIds.get(this.currentIndex);
            this.workHandler.obtainMessage(12, providerId(j10), providerIndex(j10), list).sendToTarget();
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderError(PlaybackQueueItemProvider playbackQueueItemProvider, IOException iOException) {
        String.format("onProviderError() id: %d %s", Integer.valueOf(playbackQueueItemProvider.getId()), playbackQueueItemProvider);
        synchronized (this) {
            try {
                this.pendingProviders.remove(playbackQueueItemProvider.getId());
                if (this.providersToRestore.contains(playbackQueueItemProvider)) {
                    this.providersToRestore.remove(playbackQueueItemProvider);
                    playbackQueueItemProvider.getId();
                    this.providersToRestore.size();
                    if (this.providersToRestore.isEmpty()) {
                        this.currentIndex = -1;
                        this.repeatMode = 0;
                        this.continuousPlaybackMode = 1;
                        this.allItems = null;
                        this.upcomingItems = null;
                        this.eventHandler.obtainMessage(13, 1, 0).sendToTarget();
                        this.loadCondition.open();
                    }
                } else {
                    playbackQueueItemProvider.getId();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        playbackQueueItemProvider.release(true);
        this.eventHandler.obtainMessage(20, Pair.create(playbackQueueItemProvider, iOException)).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderItemMetadataChanged(PlaybackQueueItemProvider playbackQueueItemProvider, int i10) {
        synchronized (this) {
            try {
                long jQueueId = queueId(playbackQueueItemProvider.getId(), i10);
                int iIndexOf = this.queueIds.indexOf(jQueueId);
                if (iIndexOf == -1) {
                    return;
                }
                PlayerMediaItem itemAtIndex = playbackQueueItemProvider.getItemAtIndex(i10);
                if (itemAtIndex == null) {
                    return;
                }
                PlaybackQueueItem playbackQueueItem = new PlaybackQueueItem(itemAtIndex, jQueueId);
                this.itemCache.put(Long.valueOf(jQueueId), playbackQueueItem);
                if (iIndexOf != getCurrentIndex()) {
                    return;
                }
                this.eventHandler.obtainMessage(19, playbackQueueItem).sendToTarget();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderItemsChanged(PlaybackQueueItemProvider playbackQueueItemProvider, PlaybackQueueItemProvider.Listener.ItemsChangeType itemsChangeType, PlaybackQueueItemProvider.Listener.ProviderItemsUpdate providerItemsUpdate) {
        if (playbackQueueItemProvider.isDynamic()) {
            this.workHandler.obtainMessage(29, playbackQueueItemProvider).sendToTarget();
        } else {
            this.workHandler.obtainMessage(7, itemsChangeType.ordinal(), 0, Pair.create(playbackQueueItemProvider, providerItemsUpdate)).sendToTarget();
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider.Listener
    public void onProviderPrepared(PlaybackQueueItemProvider playbackQueueItemProvider) {
        playbackQueueItemProvider.getId();
        synchronized (this) {
            try {
                Pair<PlaybackQueueItemProvider, Integer> pair = this.pendingProviders.get(playbackQueueItemProvider.getId());
                if (pair != null) {
                    this.pendingProviders.remove(playbackQueueItemProvider.getId());
                    if (!playbackQueueItemProvider.cancellationContext().isCanceled()) {
                        this.workHandler.obtainMessage(1, ((Integer) pair.second).intValue(), 0, pair.first).sendToTarget();
                    }
                } else if (this.providersToRestore.contains(playbackQueueItemProvider)) {
                    this.providersToRestore.remove(playbackQueueItemProvider);
                    this.providersToRestore.size();
                    if (this.providersToRestore.isEmpty()) {
                        this.allItems = null;
                        this.upcomingItems = null;
                        this.currentIndex = adjustStartIndex(this.currentIndex, this.queueIds.size());
                        this.eventHandler.obtainMessage(13, 1, 0).sendToTarget();
                        this.loadCondition.open();
                        sendAllModeChangedMessage();
                    } else {
                        Iterator<PlaybackQueueItemProvider> it = this.providersToRestore.iterator();
                        while (it.hasNext()) {
                            it.next().getId();
                        }
                    }
                } else {
                    playbackQueueItemProvider.release(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void onStateLoadCompleted() throws Throwable {
        LocalPlaybackQueueManager localPlaybackQueueManager;
        synchronized (this) {
            try {
                int i10 = 0;
                if (this.providerIdGenerator.get() < 0) {
                    this.providerIdGenerator.set(0);
                }
                int size = this.providersById.size();
                while (i10 < size) {
                    PlaybackQueueItemProvider playbackQueueItemProviderValueAt = this.providersById.valueAt(i10);
                    playbackQueueItemProviderValueAt.getId();
                    this.providersToRestore.add(playbackQueueItemProviderValueAt);
                    localPlaybackQueueManager = this;
                    try {
                        playbackQueueItemProviderValueAt.prepare(localPlaybackQueueManager, this.playerContext, this.providerExecutorService, this.workHandler, this);
                        i10++;
                        this = localPlaybackQueueManager;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                LocalPlaybackQueueManager localPlaybackQueueManager2 = this;
                if (size == 0) {
                    localPlaybackQueueManager2.clearDatabaseHelper();
                    localPlaybackQueueManager2.loadCondition.open();
                }
            } catch (Throwable th3) {
                th = th3;
                localPlaybackQueueManager = this;
            }
        }
    }

    public void onStateLoadError(Exception exc) {
        synchronized (this) {
            this.queueIds = new LongArrayList();
            this.queueIdsBeforeShuffle = new LongArrayList();
            this.providersById = new SparseArray<>();
            this.providerIdGenerator.set(0);
            this.queueSectionWindow = new QueueSectionWindow();
            this.queueSectionBeforeShuffle = new Pair<>(-1, -1);
            this.currentIndex = -1;
            this.repeatMode = 0;
            this.shuffleMode = 0;
            this.continuousPlaybackMode = 1;
            clearDatabaseHelper();
            this.loadCondition.open();
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        synchronized (this) {
            if (i10 >= 0) {
                try {
                    if (i10 < this.queueIds.size()) {
                        long j10 = this.queueIds.get(i10);
                        int iProviderId = providerId(j10);
                        int iProviderIndex = providerIndex(j10);
                        PlaybackQueueItemProvider playbackQueueItemProvider = this.providersById.get(iProviderId);
                        if (playbackQueueItemProvider != null) {
                            playbackQueueItemProvider.populatePlayActivityEventForIndex(playActivityEventBuilder, iProviderIndex);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int previousItemIndexForIndex(int i10) {
        return previousItemIndexForIndexAndRepeatMode(i10, getRepeatMode());
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int previousPlaybackIndexForIndex(int i10) {
        return previousItemIndexForIndex(i10);
    }

    public void readQueueItems(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        int i10 = objectInputStream.readInt();
        LongArrayList longArrayList = new LongArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            longArrayList.add(objectInputStream.readLong());
        }
        longArrayList.size();
        int i12 = objectInputStream.readInt();
        SparseArray<PlaybackQueueItemProvider> sparseArray = new SparseArray<>(i12);
        for (int i13 = 0; i13 < i12; i13++) {
            PlaybackQueueItemProvider playbackQueueItemProvider = (PlaybackQueueItemProvider) objectInputStream.readObject();
            playbackQueueItemProvider.getId();
            sparseArray.put(playbackQueueItemProvider.getId(), playbackQueueItemProvider);
        }
        int i14 = objectInputStream.readInt();
        int i15 = objectInputStream.readInt();
        int i16 = objectInputStream.readInt();
        LongArrayList longArrayList2 = new LongArrayList(i16);
        for (int i17 = 0; i17 < i16; i17++) {
            longArrayList2.add(objectInputStream.readLong());
        }
        longArrayList2.size();
        if (validateQueueIdsArray(i10, longArrayList, sparseArray) | validateQueueIdsArray(i16, longArrayList2, sparseArray)) {
            dumpState(sparseArray, longArrayList, longArrayList2, this.currentIndex);
        }
        synchronized (this) {
            try {
                this.queueIds = longArrayList;
                this.queueIdsBeforeShuffle = longArrayList2;
                this.providersById = sparseArray;
                this.softQueueProvider = sparseArray.get(i14);
                this.providerIdGenerator.set(i15);
                if (this.upcomingItems != null) {
                    this.upcomingItems.size();
                    if (this.upcomingItems.size() == 0) {
                        this.upcomingItems = null;
                    }
                }
                validateState();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void readQueueProperties(ObjectInputStream objectInputStream) throws IOException {
        UUID uuidRandomUUID;
        QueueSectionWindow queueSectionWindow;
        String str;
        int i10 = objectInputStream.readInt();
        int i11 = objectInputStream.readInt();
        int i12 = objectInputStream.readInt();
        try {
            uuidRandomUUID = (UUID) objectInputStream.readObject();
        } catch (Exception unused) {
            uuidRandomUUID = UUID.randomUUID();
        }
        int i13 = objectInputStream.readInt();
        try {
            queueSectionWindow = (QueueSectionWindow) objectInputStream.readObject();
        } catch (ClassNotFoundException unused2) {
            queueSectionWindow = new QueueSectionWindow();
        }
        int i14 = objectInputStream.readInt();
        int i15 = objectInputStream.readInt();
        try {
            str = (String) objectInputStream.readObject();
        } catch (ClassNotFoundException unused3) {
            str = null;
        }
        synchronized (this) {
            Objects.toString(uuidRandomUUID);
            Objects.toString(queueSectionWindow);
            this.currentIndex = i10;
            this.repeatMode = i11;
            this.shuffleMode = i12;
            this.queueUUID = uuidRandomUUID;
            this.continuousPlaybackMode = i13;
            this.queueSectionWindow = queueSectionWindow;
            this.queueSectionBeforeShuffle = new Pair<>(Integer.valueOf(i14), Integer.valueOf(i15));
            this.sourceContainerTitle = str;
            sendAllModeChangedMessage();
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void release() {
        this.workHandler.removeCallbacksAndMessages(null);
        this.eventHandler.removeCallbacksAndMessages(null);
        this.playerHandler.removeCallbacksAndMessages(null);
        this.workHandlerThread.quitSafely();
        synchronized (this) {
            try {
                int size = this.providersById.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.providersById.valueAt(i10).release(false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.databaseHelper.close();
        this.playerContext.removeListener(this);
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void removeItemWithId(long j10) {
        Message messageObtainMessage = this.workHandler.obtainMessage(2);
        HandlerUtil.packLongIntoMessageArgs(messageObtainMessage, j10);
        messageObtainMessage.sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void removeListener(PlaybackQueueManager.Listener listener) {
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void removeProvider(PlaybackQueueItemProvider playbackQueueItemProvider) {
        this.workHandler.obtainMessage(25, playbackQueueItemProvider).sendToTarget();
    }

    public void removeProviderInternal(PlaybackQueueItemProvider playbackQueueItemProvider) {
        (playbackQueueItemProvider == null ? "null" : Integer.valueOf(playbackQueueItemProvider.getId())).toString();
        if (playbackQueueItemProvider != null) {
            playbackQueueItemProvider.toString();
        }
        if (playbackQueueItemProvider == null || this.providersById.get(playbackQueueItemProvider.getId()) == null) {
            (playbackQueueItemProvider != null ? Integer.valueOf(playbackQueueItemProvider.getId()) : "null").toString();
            return;
        }
        int i10 = 0;
        boolean zOnItemIndexRemoved = false;
        while (i10 < this.queueIds.size()) {
            long j10 = this.queueIds.get(i10);
            if (providerId(j10) == playbackQueueItemProvider.getId()) {
                this.itemCache.remove(Long.valueOf(j10));
                this.queueIds.remove(i10);
                zOnItemIndexRemoved |= this.queueSectionWindow.onItemIndexRemoved(i10);
                i10--;
            }
            i10++;
        }
        this.providersById.toString();
        this.allItems = null;
        this.upcomingItems = null;
        this.providersById.remove(playbackQueueItemProvider.getId());
        this.pendingProviders.remove(playbackQueueItemProvider.getId());
        PlaybackQueueItemProvider playbackQueueItemProvider2 = this.softQueueProvider;
        (playbackQueueItemProvider2 != null ? Integer.valueOf(playbackQueueItemProvider2.getId()) : "null").toString();
        this.providersById.toString();
        updateSoftQueueProviderAfterRemove(playbackQueueItemProvider);
        playbackQueueItemProvider.release(true);
        if ((this.invalidationPolicy & 2) != 0) {
            this.eventHandler.obtainMessage(18).sendToTarget();
        }
        if (zOnItemIndexRemoved) {
            this.workHandler.removeMessages(10);
            this.workHandler.obtainMessage(10).sendToTarget();
        }
        this.workHandler.removeMessages(11);
        this.workHandler.obtainMessage(11).sendToTarget();
        validateState();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void restoreState() {
        this.workHandler.obtainMessage(9).sendToTarget();
        this.loadCondition.close();
        this.loadCondition.block(2000L);
    }

    public void sendAllModeChangedMessage() {
        sendModeChangeMessage(Integer.valueOf(getShuffleMode()), Integer.valueOf(getRepeatMode()), Integer.valueOf(getContinuousPlaybackMode()));
    }

    public void sendModeChangeMessage(Integer num, Integer num2, Integer num3) {
        PlaybackModeContainer playbackModeContainer = new PlaybackModeContainer();
        playbackModeContainer.setShuffleMode(num);
        playbackModeContainer.setRepeatMode(num2);
        playbackModeContainer.setContinuousPlaybackMode(num3);
        this.eventHandler.obtainMessage(27, playbackModeContainer).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setContinuousPlaybackState(boolean z10) {
        this.workHandler.obtainMessage(26, z10 ? 1 : 0, 0).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setCurrentIndex(int i10) {
        synchronized (this) {
            try {
                if (this.currentIndex != i10 && i10 >= 0 && i10 < this.queueIds.size()) {
                    int i11 = this.currentIndex;
                    this.currentIndex = i10;
                    this.allItems = null;
                    this.upcomingItems = null;
                    PlaybackQueueItemProvider playbackQueueItemProvider = this.softQueueProvider;
                    if (playbackQueueItemProvider != null && (playbackQueueItemProvider.getContainerType() != 6 || !this.queueSectionWindow.isEmpty())) {
                        int endIndex = this.queueSectionWindow.getEndIndex();
                        if (this.queueSectionWindow.onPlayingIndexChanged(i11, this.currentIndex)) {
                            if (i11 >= 0 && i11 < this.queueIds.size()) {
                                this.itemCache.remove(Long.valueOf(this.queueIds.get(i11)));
                            }
                            while (true) {
                                i11++;
                                if (i11 > Math.min(endIndex, this.currentIndex)) {
                                    break;
                                }
                                if (i11 >= 0 && i11 < this.queueIds.size()) {
                                    Long.toHexString(this.queueIds.get(i11));
                                    this.itemCache.remove(Long.valueOf(this.queueIds.get(i11)));
                                }
                            }
                        }
                    }
                    if (i10 != -1) {
                        PlaybackQueueItemProvider playbackQueueItemProvider2 = this.providersById.get(providerId(this.queueIds.get(i10)));
                        PlaybackQueueItemProvider playbackQueueItemProvider3 = this.softQueueProvider;
                        if (playbackQueueItemProvider3 == null || playbackQueueItemProvider3.getId() != playbackQueueItemProvider2.getId()) {
                            PlaybackQueueItemProvider playbackQueueItemProvider4 = this.softQueueProvider;
                            (playbackQueueItemProvider4 == null ? "null" : Integer.valueOf(playbackQueueItemProvider4.getId())).toString();
                            playbackQueueItemProvider2.getId();
                            this.softQueueProvider = playbackQueueItemProvider2;
                        }
                    }
                    PlaybackQueueItemProvider playbackQueueItemProvider5 = this.softQueueProvider;
                    if (playbackQueueItemProvider5 != null && playbackQueueItemProvider5.isDynamic()) {
                        this.softQueueProvider.setCurrentIndex(this.currentIndex);
                    }
                    this.workHandler.removeMessages(10);
                    this.workHandler.obtainMessage(10).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setRadioLikeStateForIndex(int i10, int i11) {
        this.workHandler.obtainMessage(6, i10, i11).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setRepeatMode(int i10) {
        this.workHandler.obtainMessage(4, i10, 0).sendToTarget();
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setShuffleMode(int i10) {
        setShuffleMode(i10, true);
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setUpcomingItemsMaxCount(int i10) {
        this.maxUpcomingItemsCount = i10;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public int timelineIndexOfId(long j10) {
        synchronized (this) {
            try {
                Long l = this.mappedIds.get(j10);
                if (l != null) {
                    return indexOfId(l.longValue());
                }
                return indexOfId(j10);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void writeQueueItems(ObjectOutputStream objectOutputStream) throws IOException {
        synchronized (this) {
            try {
                int size = this.queueIds.size();
                objectOutputStream.writeInt(size);
                for (int i10 = 0; i10 < size; i10++) {
                    objectOutputStream.writeLong(this.queueIds.get(i10));
                }
                int size2 = this.providersById.size();
                objectOutputStream.writeInt(size2);
                for (int i11 = 0; i11 < size2; i11++) {
                    objectOutputStream.writeObject(this.providersById.valueAt(i11));
                }
                objectOutputStream.writeInt(this.softQueueProvider.getId());
                objectOutputStream.writeInt(this.providerIdGenerator.get());
                int size3 = this.queueIdsBeforeShuffle.size();
                objectOutputStream.writeInt(size3);
                for (int i12 = 0; i12 < size3; i12++) {
                    objectOutputStream.writeLong(this.queueIdsBeforeShuffle.get(i12));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void writeQueueProperties(ObjectOutputStream objectOutputStream) throws IOException {
        synchronized (this) {
            Objects.toString(this.queueUUID);
            Objects.toString(this.queueSectionWindow);
            objectOutputStream.writeInt(this.currentIndex);
            objectOutputStream.writeInt(this.repeatMode);
            objectOutputStream.writeInt(this.shuffleMode);
            objectOutputStream.writeObject(this.queueUUID);
            objectOutputStream.writeInt(this.continuousPlaybackMode);
            objectOutputStream.writeObject(this.queueSectionWindow);
            objectOutputStream.writeInt(((Integer) this.queueSectionBeforeShuffle.first).intValue());
            objectOutputStream.writeInt(((Integer) this.queueSectionBeforeShuffle.second).intValue());
            objectOutputStream.writeObject(this.sourceContainerTitle);
        }
    }

    public LocalPlaybackQueueManager(MediaPlayerContext mediaPlayerContext, Handler handler, Handler handler2, int i10) {
        this.lastInsertionType = 0;
        this.autoPlayCancellationContext = null;
        this.playerContext = mediaPlayerContext;
        this.playbackStoreConfig = mediaPlayerContext.getPlaybackStoreConfiguration();
        mediaPlayerContext.addListener(this);
        this.invalidationPolicy = i10;
        this.databaseHelper = new QueueDatabaseHelper(mediaPlayerContext);
        HandlerThread handlerThread = new HandlerThread("PlaybackQueueManager:Handler", 10);
        this.workHandlerThread = handlerThread;
        handlerThread.start();
        this.workHandler = new Handler(handlerThread.getLooper(), this);
        this.providerExecutorService = Executors.newCachedThreadPool(this);
        this.playerHandler = new Handler(handler.getLooper(), this);
        this.eventHandler = new Handler(handler2.getLooper(), this);
        this.listeners = new CopyOnWriteArraySet();
        this.providerIdGenerator = new AtomicInteger(-1);
        this.loadCondition = new ConditionVariable();
        this.queueIds = new LongArrayList();
        this.queueIdsBeforeShuffle = new LongArrayList();
        this.providersById = new SparseArray<>();
        this.itemCache = new LruCache<>(256);
        this.maxUpcomingItemsCount = 100;
        this.allItems = null;
        this.upcomingItems = null;
        this.currentIndex = -1;
        this.repeatMode = 0;
        this.shuffleMode = 0;
        this.continuousPlaybackMode = 1;
        this.persistenceHelper = new PlaybackQueuePersistenceHelper(mediaPlayerContext, this);
        this.pendingProviders = new SparseArray<>();
        this.providersToRestore = new ArrayList();
        this.mappedIds = new LongSparseArray<>(4);
        this.queueUUID = null;
        this.queueSectionWindow = new QueueSectionWindow();
        this.queueSectionBeforeShuffle = new Pair<>(-1, -1);
        refreshAccountFlags();
    }

    private void setContinuousPlaybackInternal(boolean z10, boolean z11) {
        int i10;
        synchronized (this) {
            try {
                int i11 = this.continuousPlaybackMode;
                boolean z12 = true;
                boolean z13 = (i11 == 1 || i11 == 3) && z10;
                int i12 = 2;
                boolean z14 = i11 == 2 && !z10;
                boolean z15 = z13 || z14;
                if (!z11) {
                    if (z15) {
                        if (!z10) {
                            i12 = 1;
                        }
                        this.continuousPlaybackMode = i12;
                    }
                    if (this.continuousPlaybackModeForNextQueue != 0) {
                        this.continuousPlaybackModeForNextQueue = 0;
                    }
                }
                if (z11 && (i10 = this.continuousPlaybackModeForNextQueue) != 0) {
                    this.continuousPlaybackMode = i10;
                    this.continuousPlaybackModeForNextQueue = 0;
                }
                if (z13 || z11) {
                    BasePlaybackQueueItemProvider.BaseCancellationContext baseCancellationContext = new BasePlaybackQueueItemProvider.BaseCancellationContext();
                    Objects.toString(this.autoPlayCancellationContext);
                    this.eventHandler.removeMessages(22);
                    boolean zOnNewQueuePlayback = onNewQueuePlayback(baseCancellationContext);
                    if (!z14 && (!z13 || !zOnNewQueuePlayback)) {
                        z12 = false;
                    }
                    if (zOnNewQueuePlayback) {
                        this.autoPlayCancellationContext = baseCancellationContext;
                    } else {
                        PlaybackQueueItemProvider.CancellationContext cancellationContext = this.autoPlayCancellationContext;
                        if (cancellationContext != null) {
                            cancellationContext.reset();
                        }
                    }
                    z15 = z12;
                    z12 = zOnNewQueuePlayback;
                } else if (z14) {
                    Object obj = this.autoPlayCancellationContext;
                    if (obj == null) {
                        obj = "null";
                    }
                    Objects.toString(obj);
                    PlaybackQueueItemProvider.CancellationContext cancellationContext2 = this.autoPlayCancellationContext;
                    if (cancellationContext2 != null) {
                        cancellationContext2.cancel();
                    }
                    this.eventHandler.removeMessages(22);
                    if (this.softQueueProvider.getContainerType() == 6) {
                        ArrayList arrayList = new ArrayList();
                        long idAtIndex = getIdAtIndex(getCurrentIndex());
                        for (int i13 = 0; i13 < this.queueIds.size(); i13++) {
                            long j10 = this.queueIds.get(i13);
                            if (this.softQueueProvider.getId() == providerId(j10) && j10 != idAtIndex) {
                                arrayList.add(Long.valueOf(j10));
                            }
                        }
                        for (int i14 = 0; i14 < arrayList.size(); i14++) {
                            removeItemInternal(((Long) arrayList.get(i14)).longValue());
                        }
                        setCurrentIndex(this.queueIds.indexOf(idAtIndex));
                    } else {
                        enumSparseArray(this.providersById, new p448w2.a() { // from class: com.apple.android.music.playback.queue.f
                            @Override // p448w2.a
                            public final void accept(Object obj2) {
                                this.f45801a.lambda$setContinuousPlaybackInternal$6((PlaybackQueueItemProvider) obj2);
                            }
                        });
                    }
                }
                if (z15) {
                    updateAutoPlayAccountFlags(z10);
                    if (z12) {
                        if ((this.invalidationPolicy & 16) != 0) {
                            this.eventHandler.obtainMessage(18).sendToTarget();
                        }
                        this.workHandler.removeMessages(10);
                        this.workHandler.obtainMessage(10).sendToTarget();
                        sendModeChangeMessage(null, null, Integer.valueOf(this.continuousPlaybackMode));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueManager
    public void setShuffleMode(int i10, boolean z10) {
        if (this.workHandler.hasMessages(5)) {
            return;
        }
        this.workHandler.obtainMessage(5, i10, z10 ? 1 : 0).sendToTarget();
    }

    private int nextItemIndexForIndexWithRepeatMode(int i10, int i11, LongArrayList longArrayList, SparseArray<PlaybackQueueItemProvider> sparseArray, LruCache<Long, PlayerQueueItem> lruCache) {
        if (i10 < -1 || (i10 >= longArrayList.size() - 1 && i11 == 0)) {
            return -1;
        }
        int size = longArrayList.size();
        int i12 = i10 + 1;
        if (i11 != 0 && i12 >= size) {
            i12 = 0;
        }
        PlayerQueueItem itemAtIndex = getItemAtIndex(i12, longArrayList, sparseArray, lruCache);
        int i13 = 0;
        while (!isPlayableItem(itemAtIndex)) {
            i13++;
            if (i13 >= size) {
                return -1;
            }
            i12++;
            if (i11 != 0 && i12 >= size) {
                i12 = 0;
            }
            if (i12 >= size) {
                return -1;
            }
            itemAtIndex = getItemAtIndex(i12);
        }
        return i12;
    }

    public PlayerQueueItem getItemAtIndex(int i10, LongArrayList longArrayList, SparseArray<PlaybackQueueItemProvider> sparseArray, LruCache<Long, PlayerQueueItem> lruCache) {
        PlayerMediaItem itemAtIndex;
        if (i10 >= 0 && i10 < longArrayList.size()) {
            long j10 = longArrayList.get(i10);
            PlayerQueueItem playerQueueItem = lruCache.get(Long.valueOf(j10));
            if (playerQueueItem != null) {
                return playerQueueItem;
            }
            PlaybackQueueItemProvider playbackQueueItemProvider = sparseArray.get(providerId(j10));
            if (playbackQueueItemProvider == null || (itemAtIndex = playbackQueueItemProvider.getItemAtIndex(providerIndex(j10))) == null) {
                return null;
            }
            PlaybackQueueItem playbackQueueItem = new PlaybackQueueItem(itemAtIndex, j10, this.queueSectionWindow.contains(i10));
            lruCache.put(Long.valueOf(j10), playbackQueueItem);
            return playbackQueueItem;
        }
        longArrayList.size();
        return null;
    }

    public void validateState() {
    }

    private void dumpState(SparseArray<PlaybackQueueItemProvider> sparseArray, LongArrayList longArrayList, LongArrayList longArrayList2, int i10) {
    }
}
