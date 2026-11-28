package com.apple.android.music.playback.queue;

import D9.k;
import F9.j;
import G6.i;
import I3.W;
import I6.S;
import I6.V;
import J4.C1431m1;
import J4.C1436n1;
import Kh.x;
import Oh.o;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.common.D0;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionChildrenSource;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.model.LibraryMediaItem;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p202ja.L0;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryItemPlaybackQueueItemProvider extends BaseLibraryPlaybackQueueItemProvider {
    private static final String TAG = "LibItmPlaybackQueue";
    private static final long serialVersionUID = 3;
    private String cloudAlbumId;
    private String cloudLibraryUniversalId;
    private String cloudPlaylistId;
    private String containerArtworkToken;
    private boolean containerPlayCountReported;
    private long currentPlaylistItemPersistentId;
    private Ah.b entityChangesDisposable;
    private int filterByContentType;
    private long filterById;
    private boolean filterOfflineContent;
    private boolean isCollaborative;
    private boolean isSmartPlaylist;
    private CollectionItemView item;
    private int itemContentType;
    private long itemPersistentId;
    private String itemStoreId;
    private String playlistGlobalId;
    private int postUpdatedIndex;
    private int preUpdatedIndex;
    private boolean queryOnlyLibraryItems;
    private volatile l queryResults;
    public static final Parcelable.Creator<LibraryItemPlaybackQueueItemProvider> CREATOR = new Parcelable.Creator<LibraryItemPlaybackQueueItemProvider>() { // from class: com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryItemPlaybackQueueItemProvider createFromParcel(Parcel parcel) {
            return new LibraryItemPlaybackQueueItemProvider(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryItemPlaybackQueueItemProvider[] newArray(int i10) {
            return new LibraryItemPlaybackQueueItemProvider[i10];
        }
    };
    private static final HashMap<Integer, CollectionItemView> parcelItemStore = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        CollectionItemView item;
        String playActivityFeatureName;
        String playlistVersionHash;
        String recommendationId;
        int startItemIndex = -1;
        int shuffleMode = 0;
        int globalShuffleMode = -1;
        boolean filterOfflineContent = false;
        int filterByContentType = 0;
        long filterById = 0;
        int insertionNotificationMode = 2;
        boolean isMirroringRemoteQueue = false;

        public Builder(CollectionItemView collectionItemView) {
            this.item = collectionItemView;
        }

        public PlaybackQueueItemProvider build() {
            return new LibraryItemPlaybackQueueItemProvider(this, 0);
        }

        public Builder filterByContentType(int i10) {
            this.filterByContentType = i10;
            return this;
        }

        public Builder filterById(long j10) {
            this.filterById = j10;
            return this;
        }

        public Builder filterOfflineContent(boolean z10) {
            this.filterOfflineContent = z10;
            return this;
        }

        public Builder globalShuffleMode(int i10) {
            this.globalShuffleMode = i10;
            return this;
        }

        public Builder isMirroringRemoteQueue(boolean z10) {
            this.isMirroringRemoteQueue = z10;
            return this;
        }

        public Builder playActivityFeatureName(String str) {
            this.playActivityFeatureName = str;
            return this;
        }

        public Builder playlistVersionHash(String str) {
            this.playlistVersionHash = str;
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
    public class UpdateItemMetadataTask implements Runnable {
        final long itemPersistentId;

        public UpdateItemMetadataTask(long j10) {
            this.itemPersistentId = j10;
        }

        @Override // java.lang.Runnable
        public void run() {
            long[] jArrI;
            if (LibraryItemPlaybackQueueItemProvider.this.queryResults == null || (jArrI = LibraryItemPlaybackQueueItemProvider.this.queryResults.i()) == null) {
                return;
            }
            int length = jArrI.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (jArrI[i10] == this.itemPersistentId) {
                    LibraryItemPlaybackQueueItemProvider.this.eventHandler.obtainMessage(4, i10, 0).sendToTarget();
                    if (LibraryItemPlaybackQueueItemProvider.this.itemContentType != 4) {
                        return;
                    }
                }
            }
        }
    }

    public /* synthetic */ LibraryItemPlaybackQueueItemProvider(Parcel parcel, int i10) {
        this(parcel);
    }

    private M6.d createItemInfo() {
        int i10 = this.itemContentType;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    long j10 = this.itemPersistentId;
                    if (j10 != 0) {
                        return new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, j10);
                    }
                    return !TextUtils.isEmpty(this.cloudLibraryUniversalId) ? M6.d.b(MediaLibrary.e.EntityTypeContainer, this.cloudLibraryUniversalId) : new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_STORE_CLOUD_ID, this.itemStoreId);
                }
                if (i10 != 5 && i10 != 26) {
                    if (i10 != 27 && i10 != 30 && i10 != 36) {
                        return null;
                    }
                }
            }
            long j11 = this.itemPersistentId;
            return j11 != 0 ? new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, j11) : new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_STORE_ID, Long.valueOf(this.itemStoreId).longValue());
        }
        long j12 = this.itemPersistentId;
        return j12 != 0 ? new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_PID, j12) : new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_STORE_ID, Long.valueOf(this.itemStoreId).longValue());
    }

    private void enrichMediaItemWithCatalogMetadata(CollectionItemView collectionItemView, LibraryMediaItem libraryMediaItem) {
        Map<String, Object> editorialVideos;
        String playbackStoreId = libraryMediaItem.getPlaybackStoreId();
        if (collectionItemView instanceof CollectionChildrenSource) {
            CollectionChildrenSource collectionChildrenSource = (CollectionChildrenSource) collectionItemView;
            if (collectionChildrenSource.getChildren().containsKey(playbackStoreId)) {
                CollectionItemView collectionItemView2 = collectionChildrenSource.getChildren().get(playbackStoreId);
                if (!(collectionItemView2 instanceof Song) || (editorialVideos = ((Song) collectionItemView2).getEditorialVideos()) == null || editorialVideos.isEmpty()) {
                    return;
                }
                StoreMediaItemConverter.applyEditorialVideo(libraryMediaItem, editorialVideos);
            }
        }
    }

    private Dh.e<? super Throwable> getErrorHandler() {
        return new j(4);
    }

    private int getItemPosition(int i10) {
        int i11 = this.preUpdatedIndex;
        int i12 = this.postUpdatedIndex;
        if (i11 != i12 && i11 != -1 && i12 != -1) {
            if (i10 == i11) {
                return i12;
            }
            if (i10 == i12) {
                return i11;
            }
        }
        return i10;
    }

    private int getParcelItemStoreSize() {
        CollectionItemView collectionItemView = this.item;
        if (collectionItemView instanceof CollectionChildrenSource) {
            return ((CollectionChildrenSource) collectionItemView).getChildren().size();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getErrorHandler$8(Throwable th2) throws Throwable {
        th2.getMessage();
        if (com.apple.android.medialibrary.library.a.d0() != null) {
            ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$listenForEntityChangeNotifications$1(p434v6.c cVar) throws Throwable {
        int i10 = cVar.f77403b;
        p434v6.d dVar = cVar.f77404c;
        Objects.toString(dVar);
        long j10 = cVar.f77402a;
        int i11 = cVar.f77403b;
        return (i11 == 4 && j10 == this.itemPersistentId && !this.isSmartPlaylist) || (i11 == 4 && j10 == this.itemPersistentId && dVar == p434v6.d.MUTATED_PLAYLIST) || i11 == 1 || i11 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listenForEntityChangeNotifications$3(p434v6.c cVar) throws Throwable {
        Objects.toString(cVar);
        onLibraryEntityChangedEvent(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onLibraryEntityChangedEvent$4(long j10, p434v6.c cVar, l lVar) throws Throwable {
        int iIndexAtPlaylistItemPersistentID;
        long j11 = this.currentPlaylistItemPersistentId;
        synchronized (lVar) {
            iIndexAtPlaylistItemPersistentID = !lVar.h() ? lVar.f37826b.get().indexAtPlaylistItemPersistentID(j11) : -1;
        }
        this.postUpdatedIndex = iIndexAtPlaylistItemPersistentID;
        PlaybackQueueItemProvider.Listener.ProviderItemsUpdate providerItemsUpdate = new PlaybackQueueItemProvider.Listener.ProviderItemsUpdate(this.preUpdatedIndex, iIndexAtPlaylistItemPersistentID);
        if (cVar.f77404c != p434v6.d.MUTATED_PLAYLIST) {
            handleQueryResults(lVar, 3, PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove.ordinal(), providerItemsUpdate);
            return;
        }
        this.eventHandler.obtainMessage(4, this.playbackQueueManager.getCurrentIndex(), 0).sendToTarget();
        handleQueryResults(lVar, 3, PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeUpdate.ordinal(), providerItemsUpdate);
        if (lVar instanceof com.apple.android.medialibrary.results.d) {
            CollectionItemView collectionItemView = ((com.apple.android.medialibrary.results.d) lVar).f37818f;
            if (collectionItemView instanceof Playlist) {
                Playlist playlist = (Playlist) collectionItemView;
                playlist.getCloudLibraryUniversalId();
                this.cloudLibraryUniversalId = playlist.getCloudLibraryUniversalId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$waitForQueryResults$0(l lVar) throws Throwable {
        handleQueryResults(lVar, 1);
        listenForEntityChangeNotifications();
    }

    private void onLibraryEntityChangedEvent(final p434v6.c cVar) {
        int currentIndex;
        CollectionItemView itemAtIndex;
        l lVar = this.queryResults;
        if (lVar == null || lVar.h()) {
            Objects.toString(lVar);
            return;
        }
        int i10 = cVar.f77403b;
        if (i10 == 1 || i10 == 2) {
            int iC = lVar.c(cVar.f77402a);
            if (iC >= 0) {
                this.eventHandler.obtainMessage(4, iC, 0).sendToTarget();
                return;
            }
            return;
        }
        if (i10 != 4 || (itemAtIndex = lVar.getItemAtIndex((currentIndex = this.playbackQueueManager.getCurrentIndex()))) == null) {
            return;
        }
        final long persistentId = itemAtIndex.getPlaylistItemPersistentId() == -1 ? itemAtIndex.getPersistentId() : itemAtIndex.getPlaylistItemPersistentId();
        if (persistentId != this.currentPlaylistItemPersistentId) {
            this.preUpdatedIndex = currentIndex;
            this.currentPlaylistItemPersistentId = persistentId;
        }
        if (cVar.f77404c == p434v6.d.MUTATED_PLAYLIST) {
            long j10 = cVar.f77407f;
            if (j10 > 0 && this.itemPersistentId != j10) {
                this.itemPersistentId = j10;
            }
        }
        performQuery(new Dh.e() { // from class: com.apple.android.music.playback.queue.d
            @Override // Dh.e
            public final void accept(Object obj) throws Throwable {
                this.f45797a.lambda$onLibraryEntityChangedEvent$4(persistentId, cVar, (l) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    private void performQuery(Dh.e<l> eVar) {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        N6.f.a aVar = new N6.f.a();
        N6.d dVar = new N6.d();
        aVar.f13181f = this.queryOnlyLibraryItems;
        aVar.c(N6.g.c.MediaTypeSong);
        aVar.f13182g = true;
        if (Oc.c.h().m()) {
            dVar.f13147a.setRestrictExplicitLyrics(true ^ L0.d());
            aVar.f13180e = dVar;
            aVar.f13156n = Oc.c.h().m();
        } else {
            aVar.b(N6.g.c.MediaTypeMusicVideo);
            aVar.b(N6.g.c.MediaTypeMovie);
            aVar.b(N6.g.c.MediaTypeTVShow);
        }
        if (this.filterOfflineContent) {
            aVar.f13178c = N6.g.a.Downloaded;
        }
        long j10 = this.filterById;
        if (j10 != 0 && this.filterByContentType == 7) {
            List itemInfoList = Collections.singletonList(new M6.d(MediaLibrary.e.EntityTypeComposer, M6.d.b.ID_TYPE_PID, j10));
            kotlin.jvm.internal.l.g(itemInfoList, "itemInfoList");
            aVar.f13159q = new M6.c(itemInfoList);
        }
        int i10 = this.itemContentType;
        if (i10 == 3) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).d(createItemInfo(), new N6.f(aVar)).j(new k(eVar, 4), getErrorHandler());
        } else if (i10 == 4) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).e(createItemInfo(), new N6.f(aVar)).j(new C1431m1(eVar, 4), getErrorHandler());
        } else if (i10 == 5 || i10 == 26) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).d(createItemInfo(), new N6.f(aVar)).j(new k(eVar, 4), getErrorHandler());
        } else {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).j0(Collections.singletonList(createItemInfo()), new N6.f(aVar)).j(new C1436n1(eVar), getErrorHandler());
        }
        p248lh.b bVarB = p248lh.b.b();
        if (bVarB.e(this)) {
            return;
        }
        bVarB.j(0, this, false);
    }

    public static void populateAlbumContainerIds(PlayActivityEventBuilder playActivityEventBuilder, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            playActivityEventBuilder.containerCloudAlbumId(str);
        }
        if (str2 != null) {
            try {
                long j10 = Long.parseLong(str2);
                if (j10 != 0) {
                    playActivityEventBuilder.containerAdamId(j10);
                }
            } catch (NumberFormatException e10) {
                e10.toString();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    public static PlayActivityEventBuilder populatePlayActivityForContainer(PlayerMediaItem playerMediaItem, PlayActivityEventBuilder playActivityEventBuilder, LibraryContainerItemInfo libraryContainerItemInfo) {
        int i10;
        long j10;
        LibraryMediaItem libraryMediaItem = (LibraryMediaItem) playerMediaItem;
        playActivityEventBuilder.itemCloudId(libraryMediaItem.getCloudId());
        boolean zShouldReportPlayActivity = libraryMediaItem.shouldReportPlayActivity();
        if ((playerMediaItem.getPlaybackEndpointType() == 1 || playerMediaItem.getPlaybackEndpointType() == 2) && ((i10 = playActivityEventBuilder.eventType) == 1 || i10 == 2)) {
            zShouldReportPlayActivity = true;
        }
        if (playActivityEventBuilder.eventType == 0) {
            playerMediaItem.getTitle();
            playerMediaItem.getSubscriptionStoreId();
            playerMediaItem.getPlaybackEndpointType();
            if (!zShouldReportPlayActivity) {
                playerMediaItem.getTitle();
                playActivityEventBuilder.itemType(9);
            }
        }
        if (!zShouldReportPlayActivity) {
            return playActivityEventBuilder;
        }
        String subscriptionStoreId = playerMediaItem.getSubscriptionStoreId();
        long j11 = 0;
        try {
            j10 = Long.parseLong(subscriptionStoreId);
        } catch (NumberFormatException e10) {
            e10.toString();
            j10 = 0;
        }
        if (!TextUtils.isEmpty(subscriptionStoreId)) {
            playActivityEventBuilder.itemSubscriptionId(j10);
        }
        long reportingAdamId = playerMediaItem.getReportingAdamId();
        if (reportingAdamId != 0) {
            playActivityEventBuilder.reportingAdamId(reportingAdamId);
        }
        LibraryMediaItem libraryMediaItem2 = (LibraryMediaItem) playerMediaItem;
        if (!libraryMediaItem2.inLibrary() && !TextUtils.isEmpty(subscriptionStoreId) && reportingAdamId == 0) {
            playActivityEventBuilder.reportingAdamId(j10);
        }
        int i11 = libraryContainerItemInfo.contentType;
        if (i11 == 3) {
            populateAlbumContainerIds(playActivityEventBuilder, libraryContainerItemInfo.cloudAlbumId, libraryContainerItemInfo.containerStoreId);
        } else if (i11 == 4) {
            playerMediaItem.getReportingAdamId();
            playActivityEventBuilder.playlistGlobalId(libraryContainerItemInfo.playlistGlobalId);
            String str = libraryContainerItemInfo.cloudPlaylistId;
            if (str != null) {
                try {
                    j11 = Long.parseLong(str);
                } catch (NumberFormatException e11) {
                    e11.toString();
                }
                playActivityEventBuilder.playlistCloudId(j11);
            }
            String str2 = libraryContainerItemInfo.cloudLibraryUniversalId;
            if (str2 != null) {
                playActivityEventBuilder.cloudLibraryUniversalId(str2);
            }
            playActivityEventBuilder.playlistVersionHash(libraryContainerItemInfo.playlistVersionHash);
        } else if (i11 == 5) {
            populateAlbumContainerIds(playActivityEventBuilder, libraryContainerItemInfo.cloudAlbumId, libraryContainerItemInfo.containerStoreId);
        }
        playActivityEventBuilder.debugInformation(UtilsKt.collectDebugInformation(libraryMediaItem2));
        return playActivityEventBuilder;
    }

    public static void updateContainerPlayCountIfNeeded(PlayActivityEventBuilder playActivityEventBuilder, int i10, long j10) {
        m mVarE;
        if (i10 == 4 && playActivityEventBuilder.eventType == 1 && j10 != 0) {
            M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, j10);
            MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
            if (mediaLibraryD0 != null) {
                com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
                if (aVar.z()) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar.f37778g;
                    S s10 = new S(((AtomicInteger) aVar.f37776e.f3194a).getAndIncrement(), "S", aVar);
                    s10.f7264f = sVMediaLibraryPtr;
                    s10.f7265g = dVar;
                    ExecutorService executorService = V.f7270e;
                    o oVar = Wh.a.f25060a;
                    Mh.o oVarL = s10.l(new Oh.d(executorService));
                    E6.a aVar2 = aVar.f37775d;
                    mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new i(s10, aVar2)), new G6.h(s10, aVar2)), new G6.j(s10, aVar2));
                } else {
                    mVarE = m.e(new A6.b("incrementItemPlayCount error, state = " + aVar.f37779h));
                }
                mVarE.j(new F9.c(), new D0().a());
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerArtworkToken() {
        return this.containerArtworkToken;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerCloudLibraryUniversalId() {
        int i10 = this.itemContentType;
        if (i10 != 3) {
            if (i10 == 4) {
                return this.cloudLibraryUniversalId;
            }
            if (i10 != 5) {
                return null;
            }
        }
        return this.cloudAlbumId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
        int i10 = this.itemContentType;
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            return this.itemPersistentId;
        }
        return 0L;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerStoreId() {
        int i10 = this.itemContentType;
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            return this.itemStoreId;
        }
        return null;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
        int i10 = this.itemContentType;
        if (i10 == 3) {
            return 1;
        }
        if (i10 != 4) {
            return i10 != 5 ? 0 : 1;
        }
        return 2;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getInsertionNotificationMode() {
        return this.insertionNotificationMode;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public PlayerMediaItem getItemAtIndex(int i10) {
        l lVar = this.queryResults;
        if (lVar == null) {
            return null;
        }
        int itemPosition = getItemPosition(i10);
        if (itemPosition < 0 || itemPosition >= lVar.getItemCount()) {
            lVar.getItemCount();
            return null;
        }
        CollectionItemView itemAtIndex = lVar.getItemAtIndex(itemPosition);
        if (!(itemAtIndex instanceof PlaybackItem)) {
            return null;
        }
        LibraryMediaItem libraryMediaItem = new LibraryMediaItem((PlaybackItem) itemAtIndex);
        enrichMediaItemWithCatalogMetadata(this.item, libraryMediaItem);
        return libraryMediaItem;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
        if (this.queryResults == null) {
            return 0;
        }
        return this.queryResults.getItemCount();
    }

    public void handleQueryResults(l lVar, int i10) {
        handleQueryResults(lVar, i10, 0, null);
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
        if (this.itemContentType == 4) {
            return this.isCollaborative;
        }
        return false;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isDynamic() {
        return false;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
        return !isDynamic();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
        Xh.b bVar = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37789s;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.getClass();
        Oh.b bVar2 = Wh.a.f25061b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar2, "scheduler is null");
        this.entityChangesDisposable = new Kh.e(new x(bVar, bVar2).f(new C2.f(this)), new F9.e(3)).j(new C2.h(this), Fh.a.f4432e);
    }

    public void onEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (this.queryResults == null) {
            return;
        }
        this.backgroundExecutorService.submit(new UpdateItemMetadataTask(setOfflineAvailableSuccessMLEvent.f3288b));
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        super.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        PlayerMediaItem itemAtIndex = getItemAtIndex(i10);
        if (itemAtIndex != null) {
            if (!this.containerPlayCountReported) {
                updateContainerPlayCountIfNeeded(playActivityEventBuilder, this.itemContentType, this.itemPersistentId);
            }
            if (playActivityEventBuilder.eventType == 0) {
                playActivityEventBuilder.isCollaborative(isCollaborative());
            }
            populatePlayActivityForContainer(itemAtIndex, playActivityEventBuilder, new LibraryContainerItemInfo(this.cloudAlbumId, this.cloudPlaylistId, this.cloudLibraryUniversalId, this.playlistGlobalId, this.isSmartPlaylist, getContainerStoreId(), this.itemContentType, this.playlistVersionHash));
        }
        this.containerPlayCountReported = true;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws Exception {
        if (!isSubscribedAndLoggedIn()) {
            throw new IOException(new IllegalStateException("The user is not subscribed or logged in"));
        }
        waitForMediaLibraryToBeAvailable();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        super.readExternal(objectInput);
        this.itemPersistentId = objectInput.readLong();
        this.itemStoreId = (String) objectInput.readObject();
        this.itemContentType = objectInput.readInt();
        this.queryOnlyLibraryItems = objectInput.readBoolean();
        this.filterOfflineContent = objectInput.readBoolean();
        this.filterByContentType = objectInput.readInt();
        this.filterById = objectInput.readLong();
        this.cloudAlbumId = (String) objectInput.readObject();
        this.cloudPlaylistId = (String) objectInput.readObject();
        this.cloudLibraryUniversalId = (String) objectInput.readObject();
        this.playlistGlobalId = (String) objectInput.readObject();
        this.isSmartPlaylist = objectInput.readBoolean();
        this.preUpdatedIndex = objectInput.readInt();
        this.postUpdatedIndex = objectInput.readInt();
        this.currentPlaylistItemPersistentId = objectInput.readLong();
        this.insertionNotificationMode = objectInput.readInt();
        this.item = (CollectionItemView) objectInput.readObject();
        this.isCollaborative = objectInput.readBoolean();
        this.containerArtworkToken = (String) objectInput.readObject();
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean z10) {
        super.release(z10);
        Ah.b bVar = this.entityChangesDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        if (this.queryResults != null) {
            this.queryResults.release();
            this.queryResults = null;
        }
        synchronized (LibraryItemPlaybackQueueItemProvider.class) {
            try {
                HashMap<Integer, CollectionItemView> map = parcelItemStore;
                if (map.containsKey(Integer.valueOf(this.f45792id))) {
                    map.size();
                    map.remove(Integer.valueOf(this.f45792id));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p248lh.b bVarB = p248lh.b.b();
        if (bVarB.e(this)) {
            bVarB.l(this);
        }
    }

    public String toString() {
        return String.format("LibraryItemPlaybackQueueItemProvider{itemPersistentId = %d, itemStoreId = %s, itemContentType = %d, startItemIndex = %d, filterOffline = %b}", Long.valueOf(this.itemPersistentId), this.itemStoreId, Integer.valueOf(this.itemContentType), Integer.valueOf(this.startItemIndex), Boolean.valueOf(this.filterOfflineContent));
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider
    public void waitForQueryResults() {
        performQuery(new W(this, 4));
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        objectOutput.writeLong(this.itemPersistentId);
        objectOutput.writeObject(this.itemStoreId);
        objectOutput.writeInt(this.itemContentType);
        objectOutput.writeBoolean(this.queryOnlyLibraryItems);
        objectOutput.writeBoolean(this.filterOfflineContent);
        objectOutput.writeInt(this.filterByContentType);
        objectOutput.writeLong(this.filterById);
        objectOutput.writeObject(this.cloudAlbumId);
        objectOutput.writeObject(this.cloudPlaylistId);
        objectOutput.writeObject(this.cloudLibraryUniversalId);
        objectOutput.writeObject(this.playlistGlobalId);
        objectOutput.writeBoolean(this.isSmartPlaylist);
        objectOutput.writeInt(this.preUpdatedIndex);
        objectOutput.writeInt(this.postUpdatedIndex);
        objectOutput.writeLong(this.currentPlaylistItemPersistentId);
        objectOutput.writeInt(this.insertionNotificationMode);
        objectOutput.writeObject(this.item);
        objectOutput.writeBoolean(this.isCollaborative);
        objectOutput.writeObject(this.containerArtworkToken);
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        HashMap<Integer, CollectionItemView> map;
        super.writeToParcel(parcel, i10);
        parcel.writeLong(this.itemPersistentId);
        parcel.writeString(this.itemStoreId);
        parcel.writeInt(this.itemContentType);
        parcel.writeByte(this.queryOnlyLibraryItems ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.filterOfflineContent ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.filterByContentType);
        parcel.writeLong(this.filterById);
        parcel.writeString(this.cloudAlbumId);
        parcel.writeString(this.cloudPlaylistId);
        parcel.writeString(this.cloudLibraryUniversalId);
        parcel.writeString(this.playlistGlobalId);
        parcel.writeByte(this.isSmartPlaylist ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.preUpdatedIndex);
        parcel.writeInt(this.postUpdatedIndex);
        parcel.writeLong(this.currentPlaylistItemPersistentId);
        parcel.writeInt(this.insertionNotificationMode);
        parcel.writeByte(this.isCollaborative ? (byte) 1 : (byte) 0);
        parcel.writeString(this.containerArtworkToken);
        synchronized (LibraryItemPlaybackQueueItemProvider.class) {
            map = parcelItemStore;
            map.put(Integer.valueOf(this.f45792id), this.item);
        }
        getParcelItemStoreSize();
        map.size();
    }

    public /* synthetic */ LibraryItemPlaybackQueueItemProvider(Builder builder, int i10) {
        this(builder);
    }

    public void handleQueryResults(l lVar, int i10, int i11, PlaybackQueueItemProvider.Listener.ProviderItemsUpdate providerItemsUpdate) {
        lVar.getItemCount();
        if (lVar.getItemCount() <= 0) {
            this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("Media library Error invalid queryResults"))).sendToTarget();
        } else {
            this.queryResults = lVar;
            this.eventHandler.obtainMessage(i10, i11, 0, providerItemsUpdate).sendToTarget();
        }
    }

    public LibraryItemPlaybackQueueItemProvider() {
    }

    private LibraryItemPlaybackQueueItemProvider(Builder builder) {
        this.itemPersistentId = builder.item.getPersistentId();
        this.itemContentType = builder.item.getContentType();
        this.itemStoreId = builder.item.getId();
        this.playlistVersionHash = builder.playlistVersionHash;
        CollectionItemView collectionItemView = builder.item;
        if (collectionItemView instanceof AlbumCollectionItem) {
            this.queryOnlyLibraryItems = true;
            this.cloudAlbumId = ((AlbumCollectionItem) collectionItemView).getCloudId();
            this.containerTitle = builder.item.getTitle();
        } else if (collectionItemView instanceof PlaylistCollectionItem) {
            PlaylistCollectionItem playlistCollectionItem = (PlaylistCollectionItem) collectionItemView;
            this.queryOnlyLibraryItems = false;
            if (collectionItemView instanceof Playlist) {
                Playlist playlist = (Playlist) collectionItemView;
                this.containerTitle = playlist.getTitle();
                if (playlist.isPublic() || playlist.isSubscribed()) {
                    this.playlistGlobalId = playlist.getId();
                }
                this.cloudLibraryUniversalId = playlist.getCloudLibraryUniversalId();
                this.cloudPlaylistId = playlist.getCloudId();
                this.isSmartPlaylist = playlist.isSmart();
                this.isCollaborative = playlist.isCollaborative();
                this.containerArtworkToken = playlist.getArtworkToken();
            }
            if (TextUtils.isEmpty(this.playlistVersionHash) && !TextUtils.isEmpty(playlistCollectionItem.getVersionHash())) {
                this.playlistVersionHash = playlistCollectionItem.getVersionHash();
            }
        }
        this.startItemIndex = builder.startItemIndex;
        this.shuffleMode = builder.shuffleMode;
        this.globalShuffleMode = builder.globalShuffleMode;
        this.filterOfflineContent = builder.filterOfflineContent;
        this.filterByContentType = builder.filterByContentType;
        this.filterById = builder.filterById;
        this.playActivityFeatureName = builder.playActivityFeatureName;
        this.recommendationId = builder.recommendationId;
        this.preUpdatedIndex = -1;
        this.postUpdatedIndex = -1;
        this.currentPlaylistItemPersistentId = -1L;
        this.containerPlayCountReported = false;
        this.insertionNotificationMode = builder.insertionNotificationMode;
        this.isMirroringRemoteQueue = builder.isMirroringRemoteQueue;
        this.item = builder.item;
    }

    private LibraryItemPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        this.itemPersistentId = parcel.readLong();
        this.itemStoreId = parcel.readString();
        this.itemContentType = parcel.readInt();
        this.queryOnlyLibraryItems = parcel.readByte() == 1;
        this.filterOfflineContent = parcel.readByte() == 1;
        this.filterByContentType = parcel.readInt();
        this.filterById = parcel.readLong();
        this.cloudAlbumId = parcel.readString();
        this.cloudPlaylistId = parcel.readString();
        this.cloudLibraryUniversalId = parcel.readString();
        this.playlistGlobalId = parcel.readString();
        this.isSmartPlaylist = parcel.readByte() == 1;
        this.preUpdatedIndex = parcel.readInt();
        this.postUpdatedIndex = parcel.readInt();
        this.currentPlaylistItemPersistentId = parcel.readLong();
        this.insertionNotificationMode = parcel.readInt();
        this.isCollaborative = parcel.readByte() == 1;
        this.containerArtworkToken = parcel.readString();
        synchronized (LibraryItemPlaybackQueueItemProvider.class) {
            try {
                HashMap<Integer, CollectionItemView> map = parcelItemStore;
                if (map.containsKey(Integer.valueOf(this.f45792id))) {
                    this.item = map.remove(Integer.valueOf(this.f45792id));
                    getParcelItemStoreSize();
                    map.size();
                } else {
                    map.size();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
