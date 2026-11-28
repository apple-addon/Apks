package com.apple.android.music.playback.queue;

import android.database.Cursor;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.C11762H;
import com.apple.android.music.model.Album;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.Work;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p138G8.C1592m;
import p292Nj.C4054H;
import p306Oc.C4446c;
import p507Y9.C7950a;
import p524Z6.C8241h;
import p524Z6.InterfaceC8239f;
import p567b9.C9892m;
import p603dc.C18086a;
import p712ja.C19388L0;
import p734kb.C19898l;
import p814p7.C21528a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ItemListPlaybackQueueItemProvider extends BasePlaybackQueueItemProvider {
    public static final Parcelable.Creator<ItemListPlaybackQueueItemProvider> CREATOR = new Parcelable.Creator<ItemListPlaybackQueueItemProvider>() { // from class: com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ItemListPlaybackQueueItemProvider createFromParcel(Parcel parcel) {
            return new ItemListPlaybackQueueItemProvider(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ItemListPlaybackQueueItemProvider[] newArray(int i10) {
            return new ItemListPlaybackQueueItemProvider[i10];
        }
    };
    private static final int MAX_NUM_OF_ITEMS = 100;
    private static final String TAG = "ItemListPlaybackQueue";
    private static final long serialVersionUID = 1;
    private String containerCloudLibraryUniversalId;
    private long containerPersistentId;
    private String containerStoreId;
    private int containerType;
    private C18086a coroutineScopeHolder;
    Map<String, Object> editorialVideos;
    private volatile Cursor itemCursor;
    private Vector<StoreMediaItem> items;
    private final PartialItemsControl partialItemsControl;
    int staticId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        String cloudId;
        private long containerPersistentId;
        private String containerStoreId;
        private String containerTitle;
        private int containerType;
        Map<String, Object> editorialVideos;
        private boolean isPartial;
        private List<PlaybackItem> items;
        String playActivityFeatureName;
        String playlistVersionHash;
        String recommendationId;
        private int insertionNotificationMode = 2;
        int startItemIndex = -1;
        int shuffleMode = 0;
        int globalShuffleMode = -1;
        boolean isMirroringRemoteQueue = false;
        int staticId = 0;

        public Builder album(Album album) {
            this.containerType = 1;
            this.containerStoreId = album.getId();
            this.containerPersistentId = album.getPersistentId();
            this.containerTitle = album.getTitle();
            this.recommendationId = album.getRecommendationId();
            this.playlistVersionHash = null;
            this.editorialVideos = album.getEditorialVideos();
            this.cloudId = album.getCloudId();
            List<String> childrenIds = album.getChildrenIds();
            Map<String, CollectionItemView> children = album.getChildren();
            this.items = new ArrayList(childrenIds.size());
            filterNonPlayableItems(childrenIds, children);
            return this;
        }

        public PlaybackQueueItemProvider build() {
            return new ItemListPlaybackQueueItemProvider(this, 0);
        }

        public Builder dataSource(InterfaceC8239f interfaceC8239f, CollectionItemView collectionItemView) {
            int i10;
            String str;
            String str2;
            String str3;
            String str4;
            this.containerType = 0;
            this.containerStoreId = null;
            this.containerPersistentId = 0L;
            this.containerTitle = null;
            this.recommendationId = null;
            this.playlistVersionHash = null;
            if (interfaceC8239f instanceof C21528a) {
                C21528a c21528a = (C21528a) interfaceC8239f;
                Bundle bundle = c21528a.f69803b;
                this.containerPersistentId = bundle != null ? bundle.getLong("medialibrary_pid", 0L) : 0L;
                Bundle bundle2 = c21528a.f69803b;
                if (bundle2 == null || (str = bundle2.getString("adamId", new String())) == null) {
                    str = new String();
                }
                this.containerStoreId = str;
                this.containerType = BasePlaybackQueueItemProvider.convertContainerTypeToMediaContainerType(bundle2 != null ? bundle2.getInt("intent_key_content_type") : 0);
                if (bundle2 == null || (str2 = bundle2.getString("titleOfPage", new String())) == null) {
                    str2 = new String();
                }
                this.containerTitle = str2;
                if (bundle2 == null || (str3 = bundle2.getString("intent_key_recommendation_id", new String())) == null) {
                    str3 = new String();
                }
                this.recommendationId = str3;
                if (bundle2 == null || (str4 = bundle2.getString("cloudVersionHash", new String())) == null) {
                    str4 = new String();
                }
                this.playlistVersionHash = str4;
            }
            if (interfaceC8239f instanceof C7950a) {
                this.isMirroringRemoteQueue = true;
            }
            int itemCount = interfaceC8239f.getItemCount();
            this.items = new ArrayList();
            if (interfaceC8239f.isGroupedCollectionItemDataSource()) {
                int i11 = 0;
                for (int i12 = 0; i12 < itemCount; i12++) {
                    List<CollectionItemView> groupedCollectionItemAtIndex = interfaceC8239f.getGroupedCollectionItemAtIndex(i12);
                    if (groupedCollectionItemAtIndex != null) {
                        for (CollectionItemView collectionItemView2 : groupedCollectionItemAtIndex) {
                            if (collectionItemView2 instanceof PlaybackItem) {
                                this.items.add((PlaybackItem) collectionItemView2);
                                if (collectionItemView2 == collectionItemView) {
                                    this.startItemIndex = i11;
                                }
                                i11++;
                            }
                        }
                    }
                }
                return this;
            }
            if (collectionItemView == null) {
                i10 = -1;
                break;
            }
            i10 = 0;
            while (true) {
                if (i10 >= itemCount) {
                    i10 = -1;
                    break;
                }
                CollectionItemView itemAtIndex = interfaceC8239f.getItemAtIndex(i10);
                if (itemAtIndex instanceof PlaybackItem) {
                    if (itemAtIndex == collectionItemView) {
                        break;
                    }
                } else if (itemAtIndex instanceof C8241h) {
                    ((C8241h) itemAtIndex).getClass();
                }
                i10++;
            }
            if (i10 == -1 && collectionItemView != null) {
                collectionItemView.toString();
                i10 = 0;
            }
            this.startItemIndex = i10;
            int iMax = Math.max(i10 - 50, 0);
            int iMin = Math.min(iMax + 100, itemCount);
            for (int i13 = iMax; i13 < iMin; i13++) {
                CollectionItemView itemAtIndex2 = interfaceC8239f.getItemAtIndex(i13);
                if (itemAtIndex2 instanceof PlaybackItem) {
                    this.items.add((PlaybackItem) itemAtIndex2);
                } else if (itemAtIndex2 instanceof C8241h) {
                    ((C8241h) itemAtIndex2).getClass();
                    this.items.add(null);
                }
            }
            this.startItemIndex -= iMax;
            return this;
        }

        public void filterNonPlayableItems(List<String> list, Map<String, CollectionItemView> map) {
            boolean zM26787m = C4446c.m6770h().m26787m();
            boolean zBooleanValue = ((Boolean) C19388L0.m25696a().m25679d(C19388L0.f62083c, Boolean.TRUE)).booleanValue();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                CollectionItemView collectionItemView = map.get(it.next());
                if ((collectionItemView instanceof PlaybackItem) && !(collectionItemView instanceof Work) && (!zM26787m || (collectionItemView.isAvailable() && (zBooleanValue || !collectionItemView.isExplicit())))) {
                    this.items.add((PlaybackItem) collectionItemView);
                }
            }
            list.size();
            this.items.size();
        }

        public Builder globalShuffleMode(int i10) {
            this.globalShuffleMode = i10;
            return this;
        }

        public Builder isMirroringRemoteQueue(boolean z10) {
            this.isMirroringRemoteQueue = z10;
            return this;
        }

        public Builder item(PlaybackItem playbackItem) {
            if (playbackItem.getContentType() == 27) {
                this.containerType = 5;
            } else {
                this.containerType = 0;
            }
            this.containerStoreId = null;
            this.containerPersistentId = 0L;
            this.containerTitle = null;
            this.recommendationId = playbackItem.getRecommendationId();
            this.playlistVersionHash = null;
            this.items = Collections.singletonList(playbackItem);
            return this;
        }

        public Builder playActivityFeatureName(String str) {
            this.playActivityFeatureName = str;
            return this;
        }

        public Builder playlist(Playlist playlist) {
            this.containerType = 2;
            this.containerStoreId = playlist.getId();
            this.containerPersistentId = playlist.getPersistentId();
            this.containerTitle = playlist.getTitle();
            this.recommendationId = playlist.getRecommendationId();
            this.playlistVersionHash = playlist.getVersionHash();
            this.editorialVideos = playlist.getEditorialVideos();
            this.cloudId = playlist.getCloudId();
            List<String> childrenIds = playlist.getChildrenIds();
            Map<String, CollectionItemView> children = playlist.getChildren();
            this.items = new ArrayList(childrenIds.size());
            filterNonPlayableItems(childrenIds, children);
            return this;
        }

        public Builder recommendationId(String str) {
            this.recommendationId = str;
            return this;
        }

        public Builder setContainerType(int i10) {
            this.containerType = i10;
            return this;
        }

        public Builder setInsertionNotificationMode(int i10) {
            this.insertionNotificationMode = i10;
            return this;
        }

        public Builder setIsPartial(boolean z10) {
            this.isPartial = z10;
            return this;
        }

        public Builder setStaticId(int i10) {
            this.staticId = i10;
            return this;
        }

        public Builder shuffleMode(int i10) {
            this.shuffleMode = i10;
            return this;
        }

        public Builder startItemIndex(int i10) {
            this.startItemIndex = i10;
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class PartialItemsControl {
        private InterfaceC0136b currentRequest;
        private final AtomicBoolean isPartial;

        public PartialItemsControl(ItemListPlaybackQueueItemProvider itemListPlaybackQueueItemProvider) {
            this(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$retrieveAll$0(Map map) throws Throwable {
            String unused = ItemListPlaybackQueueItemProvider.this.containerStoreId;
            CollectionItemView collectionItemView = (CollectionItemView) map.get(ItemListPlaybackQueueItemProvider.this.containerStoreId);
            if (collectionItemView instanceof Playlist) {
                ItemListPlaybackQueueItemProvider.this.setItems((Playlist) collectionItemView);
                ItemListPlaybackQueueItemProvider.this.updateDatabase();
                ItemListPlaybackQueueItemProvider.this.eventHandler.sendEmptyMessage(3);
            }
            this.isPartial.set(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$retrieveAll$1(Throwable th2) throws Throwable {
            this.isPartial.set(false);
        }

        public boolean isPartial() {
            return this.isPartial.get();
        }

        public void release() {
            InterfaceC0136b interfaceC0136b = this.currentRequest;
            if (interfaceC0136b != null && !interfaceC0136b.mo318e()) {
                this.currentRequest.dispose();
            }
            if (ItemListPlaybackQueueItemProvider.this.coroutineScopeHolder != null) {
                C4054H.m6144c(ItemListPlaybackQueueItemProvider.this.coroutineScopeHolder.f58234a, "Provider released", null);
            }
        }

        public void retrieveAll() {
            if (this.isPartial.get()) {
                List itemIds = Collections.singletonList(ItemListPlaybackQueueItemProvider.this.containerStoreId);
                C19981l.m26525g(itemIds, "itemIds");
                this.currentRequest = C19898l.m26355c(itemIds, LookupType.PLAYLIST_PRODUCT, 4).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.a
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) throws Throwable {
                        this.f47053a.lambda$retrieveAll$0((Map) obj);
                    }
                }, new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.b
                    @Override // p083Dh.InterfaceC0873e
                    public final void accept(Object obj) throws Throwable {
                        this.f47054a.lambda$retrieveAll$1((Throwable) obj);
                    }
                });
            }
        }

        public void setIsPartial(boolean z10) {
            this.isPartial.set(z10);
        }

        public PartialItemsControl(boolean z10) {
            this.isPartial = new AtomicBoolean(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class UpdateDatabaseTask implements Runnable {
        public /* synthetic */ UpdateDatabaseTask(ItemListPlaybackQueueItemProvider itemListPlaybackQueueItemProvider, int i10) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            ItemListPlaybackQueueItemProvider.this.updateDatabase();
        }

        private UpdateDatabaseTask() {
        }
    }

    public /* synthetic */ ItemListPlaybackQueueItemProvider(Parcel parcel, int i10) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$listenForEntityChangeNotifications$0(C11954v0 c11954v0) {
        int i10 = c11954v0.f42985b;
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
        if (itemAtIndex != null && itemAtIndex.getItem() != null) {
            String playbackStoreId = itemAtIndex.getItem().getPlaybackStoreId();
            String str = c11954v0.f42984a;
            if (playbackStoreId != null && itemAtIndex.getItem().getPlaybackStoreId().equals(str)) {
                this.eventHandler.obtainMessage(4, LocalPlaybackQueueManager.providerIndex(itemAtIndex.getPlaybackQueueId()), 0).sendToTarget();
                return null;
            }
            if (itemAtIndex.getItem().getPlaybackStoreId() == null) {
                Exception exc = new Exception("ItemListPlaybackQueue listenForEntityChangeNotifications(): no ID for currentItem during favorite event of " + itemAtIndex.getItem().getClass() + " item " + str);
                exc.toString();
                if (FirebaseCrashlytics.getInstance() != null) {
                    FirebaseCrashlytics.getInstance().recordException(exc);
                }
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerCloudLibraryUniversalId() {
        return this.containerCloudLibraryUniversalId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
        return this.containerPersistentId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerStoreId() {
        return this.containerStoreId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
        return this.containerType;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
        return this.insertionNotificationMode;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public PlayerMediaItem getItemAtIndex(int i10) {
        synchronized (this) {
            try {
                if (this.itemCursor != null && i10 >= 0 && i10 < this.itemCursor.getCount()) {
                    this.itemCursor.moveToPosition(i10);
                    return StoreMediaItemMapper.fromCursor(this.itemCursor);
                }
                Vector<StoreMediaItem> vector = this.items;
                if (vector != null && i10 >= 0 && i10 < vector.size()) {
                    return this.items.get(i10);
                }
                Objects.toString(this.itemCursor);
                if (this.itemCursor != null) {
                    this.itemCursor.getCount();
                }
                Objects.toString(this.items);
                Vector<StoreMediaItem> vector2 = this.items;
                if (vector2 != null) {
                    vector2.size();
                }
                return null;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
        synchronized (this) {
            try {
                if (this.itemCursor != null) {
                    return this.itemCursor.getCount();
                }
                Vector<StoreMediaItem> vector = this.items;
                if (vector != null) {
                    return vector.size();
                }
                return 0;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
        return false;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
        return !isDynamic();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isPartial() {
        return this.partialItemsControl.isPartial();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
        C18086a c18086a = this.coroutineScopeHolder;
        if (c18086a == null) {
            return;
        }
        C11762H.a.m15985a(c18086a.f58234a, new C9892m(this, 2));
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        super.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        PlayerMediaItem itemAtIndex = getItemAtIndex(i10);
        if (itemAtIndex != null) {
            String containerStoreId = getContainerStoreId();
            if (containerStoreId != null && !containerStoreId.isEmpty() && getContainerType() != 2) {
                playActivityEventBuilder.containerAdamId(Long.parseLong(containerStoreId));
            } else if (getContainerType() == 5) {
                String albumSubscriptionStoreId = itemAtIndex.getAlbumSubscriptionStoreId();
                if (albumSubscriptionStoreId != null) {
                    playActivityEventBuilder.containerAdamId(Long.parseLong(albumSubscriptionStoreId));
                }
            } else if (getContainerType() == 2) {
                playActivityEventBuilder.playlistGlobalId(containerStoreId);
            }
            String subscriptionStoreId = itemAtIndex.getSubscriptionStoreId();
            if (subscriptionStoreId == null || subscriptionStoreId.isEmpty()) {
                return;
            }
            playActivityEventBuilder.itemSubscriptionId(Long.parseLong(subscriptionStoreId));
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws Exception {
        boolean z10;
        StorePlaybackQueueItemProviderDao storePlaybackQueueItemProviderDao = new StorePlaybackQueueItemProviderDao(this.playbackQueueManager);
        Vector<StoreMediaItem> vector = this.items;
        int i10 = 0;
        boolean z11 = vector == null || vector.isEmpty();
        synchronized (this) {
            try {
                this.itemCursor = storePlaybackQueueItemProviderDao.queryItems(this);
                z10 = this.itemCursor == null || this.itemCursor.getCount() == 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11 && z10) {
            this.eventHandler.sendEmptyMessage(2);
            return;
        }
        if (z10) {
            if (this.itemCursor != null) {
                this.itemCursor.close();
                this.itemCursor = null;
            }
            this.backgroundExecutorService.submit(new UpdateDatabaseTask(this, i10));
        }
        this.eventHandler.sendEmptyMessage(1);
        this.partialItemsControl.retrieveAll();
        this.coroutineScopeHolder = new C18086a();
        listenForEntityChangeNotifications();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        super.readExternal(objectInput);
        this.containerType = objectInput.readInt();
        this.containerStoreId = (String) objectInput.readObject();
        this.containerPersistentId = objectInput.readLong();
        this.partialItemsControl.setIsPartial(objectInput.readBoolean());
        this.insertionNotificationMode = objectInput.readInt();
        this.editorialVideos = (Map) objectInput.readObject();
        this.containerCloudLibraryUniversalId = (String) objectInput.readObject();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean z10) {
        PlaybackQueueManager playbackQueueManager;
        super.release(z10);
        synchronized (this) {
            try {
                if (this.itemCursor != null) {
                    this.itemCursor.close();
                    this.itemCursor = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10 && (playbackQueueManager = this.playbackQueueManager) != null) {
            new StorePlaybackQueueItemProviderDao(playbackQueueManager).deleteItems(this);
        }
        this.partialItemsControl.release();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setId(int i10) {
        int i11 = this.staticId;
        if (i11 == 0) {
            super.setId(i10);
        } else {
            super.setId(i11);
        }
    }

    public void setItems(Playlist playlist) {
        synchronized (this) {
            try {
                List<String> childrenIds = playlist.getChildrenIds();
                Map<String, CollectionItemView> children = playlist.getChildren();
                int size = childrenIds.size();
                this.items = new Vector<>();
                for (int i10 = 0; i10 < size; i10++) {
                    CollectionItemView collectionItemView = children.get(childrenIds.get(i10));
                    if ((collectionItemView instanceof PlaybackItem) && !(collectionItemView instanceof Work)) {
                        StoreMediaItem storeMediaItemFromPlaybackItem = StoreMediaItemConverter.fromPlaybackItem((PlaybackItem) collectionItemView);
                        StoreMediaItemConverter.applyEditorialVideo(storeMediaItemFromPlaybackItem, this.editorialVideos);
                        this.items.add(storeMediaItemFromPlaybackItem);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ItemListPlaybackQueueItemProvider{containerPersistentId = ");
        sb2.append(this.containerPersistentId);
        sb2.append(", containerStoreId = ");
        sb2.append(this.containerStoreId);
        sb2.append(", containerType = ");
        return C1592m.m2677b(this.containerType, "}", sb2);
    }

    public void updateDatabase() {
        Vector<StoreMediaItem> vector = this.items;
        if (vector == null || vector.isEmpty()) {
            return;
        }
        this.items.size();
        StorePlaybackQueueItemProviderDao storePlaybackQueueItemProviderDao = new StorePlaybackQueueItemProviderDao(this.playbackQueueManager);
        storePlaybackQueueItemProviderDao.deleteItems(this);
        int iInsertItems = storePlaybackQueueItemProviderDao.insertItems(this, this.items);
        if (iInsertItems <= 0) {
            if (iInsertItems == -1) {
                this.items.size();
                this.eventHandler.sendEmptyMessage(2);
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                this.itemCursor = storePlaybackQueueItemProviderDao.queryItems(this);
                if (this.itemCursor != null) {
                    this.items = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        objectOutput.writeInt(this.containerType);
        objectOutput.writeObject(this.containerStoreId);
        objectOutput.writeLong(this.containerPersistentId);
        objectOutput.writeBoolean(this.partialItemsControl.isPartial());
        objectOutput.writeInt(this.insertionNotificationMode);
        objectOutput.writeObject(this.editorialVideos);
        objectOutput.writeObject(this.containerCloudLibraryUniversalId);
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.containerType);
        parcel.writeString(this.containerStoreId);
        parcel.writeLong(this.containerPersistentId);
        parcel.writeInt(this.partialItemsControl.isPartial() ? 1 : 0);
        parcel.writeInt(this.insertionNotificationMode);
        parcel.writeTypedList(this.items);
        parcel.writeMap(this.editorialVideos);
        parcel.writeString(this.containerCloudLibraryUniversalId);
    }

    public /* synthetic */ ItemListPlaybackQueueItemProvider(Builder builder, int i10) {
        this(builder);
    }

    public ItemListPlaybackQueueItemProvider() {
        this.partialItemsControl = new PartialItemsControl(this);
    }

    private ItemListPlaybackQueueItemProvider(Builder builder) {
        this.containerType = builder.containerType;
        this.containerStoreId = builder.containerStoreId;
        this.containerPersistentId = builder.containerPersistentId;
        this.containerTitle = builder.containerTitle;
        this.startItemIndex = builder.startItemIndex;
        this.shuffleMode = builder.shuffleMode;
        this.globalShuffleMode = builder.globalShuffleMode;
        this.playActivityFeatureName = builder.playActivityFeatureName;
        this.recommendationId = builder.recommendationId;
        this.playlistVersionHash = builder.playlistVersionHash;
        this.editorialVideos = builder.editorialVideos;
        String str = builder.cloudId;
        if (str != null && !str.isEmpty()) {
            this.containerCloudLibraryUniversalId = builder.cloudId;
        }
        this.partialItemsControl = new PartialItemsControl(builder.isPartial);
        this.items = new Vector<>();
        int size = builder.items.size();
        for (int i10 = 0; i10 < size; i10++) {
            StoreMediaItem storeMediaItemFromPlaybackItem = StoreMediaItemConverter.fromPlaybackItem((PlaybackItem) builder.items.get(i10));
            if (this.containerType == 1 && (storeMediaItemFromPlaybackItem.getEditorialVideos() == null || storeMediaItemFromPlaybackItem.getEditorialVideos().isEmpty())) {
                StoreMediaItemConverter.applyEditorialVideo(storeMediaItemFromPlaybackItem, builder.editorialVideos);
            }
            this.items.add(storeMediaItemFromPlaybackItem);
        }
        this.insertionNotificationMode = builder.insertionNotificationMode;
        this.isMirroringRemoteQueue = builder.isMirroringRemoteQueue;
        this.staticId = builder.staticId;
        this.items.size();
    }

    private ItemListPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        this.containerType = parcel.readInt();
        this.containerStoreId = parcel.readString();
        this.containerPersistentId = parcel.readLong();
        this.partialItemsControl = new PartialItemsControl(parcel.readInt() == 1);
        this.insertionNotificationMode = parcel.readInt();
        Vector<StoreMediaItem> vector = new Vector<>();
        this.items = vector;
        parcel.readTypedList(vector, StoreMediaItem.CREATOR);
        this.items.size();
        HashMap map = new HashMap();
        this.editorialVideos = map;
        parcel.readMap(map, ItemListPlaybackQueueItemProvider.class.getClassLoader());
        this.containerCloudLibraryUniversalId = parcel.readString();
    }
}
