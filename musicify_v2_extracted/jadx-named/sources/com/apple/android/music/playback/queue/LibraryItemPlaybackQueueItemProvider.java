package com.apple.android.music.playback.queue;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.music.common.C11497D0;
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
import kotlin.jvm.internal.C19981l;
import p006A6.C0076b;
import p017Ah.InterfaceC0136b;
import p046C2.C0480f;
import p046C2.C0482h;
import p075D9.C0834k;
import p083Dh.InterfaceC0873e;
import p094E6.C1002a;
import p1000zh.AbstractC25927m;
import p118F9.C1357c;
import p118F9.C1359e;
import p118F9.C1364j;
import p126Fh.C1434a;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p174I3.C2202W;
import p177I6.AbstractC2287V;
import p177I6.C2284S;
import p196J4.C2742m1;
import p196J4.C2748n1;
import p230Kh.C3324e;
import p230Kh.C3343x;
import p259M6.C3650c;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p270Mh.C3761o;
import p280N6.C3916d;
import p280N6.C3918f;
import p280N6.InterfaceC3919g;
import p306Oc.C4446c;
import p311Oh.C4505b;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p712ja.C19388L0;
import p753lh.C20390b;
import p911v6.C23672c;
import p911v6.EnumC23673d;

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
    private InterfaceC0136b entityChangesDisposable;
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
    private volatile AbstractC10525l queryResults;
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
            long[] jArrM15163i;
            if (LibraryItemPlaybackQueueItemProvider.this.queryResults == null || (jArrM15163i = LibraryItemPlaybackQueueItemProvider.this.queryResults.m15163i()) == null) {
                return;
            }
            int length = jArrM15163i.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (jArrM15163i[i10] == this.itemPersistentId) {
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

    private C3651d createItemInfo() {
        int i10 = this.itemContentType;
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                if (i10 == 4) {
                    long j10 = this.itemPersistentId;
                    if (j10 != 0) {
                        return new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
                    }
                    return !TextUtils.isEmpty(this.cloudLibraryUniversalId) ? C3651d.m5647b(MediaLibrary.EnumC10500e.EntityTypeContainer, this.cloudLibraryUniversalId) : new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_STORE_CLOUD_ID, this.itemStoreId);
                }
                if (i10 != 5 && i10 != 26) {
                    if (i10 != 27 && i10 != 30 && i10 != 36) {
                        return null;
                    }
                }
            }
            long j11 = this.itemPersistentId;
            return j11 != 0 ? new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, j11) : new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_STORE_ID, Long.valueOf(this.itemStoreId).longValue());
        }
        long j12 = this.itemPersistentId;
        return j12 != 0 ? new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_PID, j12) : new C3651d(MediaLibrary.EnumC10500e.EntityTypeTrack, C3651d.b.ID_TYPE_STORE_ID, Long.valueOf(this.itemStoreId).longValue());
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

    private InterfaceC0873e<? super Throwable> getErrorHandler() {
        return new C1364j(4);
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
        if (C10503a.m15114d0() != null) {
            ((C10503a) C10503a.m15114d0()).isReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$listenForEntityChangeNotifications$1(C23672c c23672c) throws Throwable {
        int i10 = c23672c.f79160b;
        EnumC23673d enumC23673d = c23672c.f79161c;
        Objects.toString(enumC23673d);
        long j10 = c23672c.f79159a;
        int i11 = c23672c.f79160b;
        return (i11 == 4 && j10 == this.itemPersistentId && !this.isSmartPlaylist) || (i11 == 4 && j10 == this.itemPersistentId && enumC23673d == EnumC23673d.MUTATED_PLAYLIST) || i11 == 1 || i11 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listenForEntityChangeNotifications$3(C23672c c23672c) throws Throwable {
        Objects.toString(c23672c);
        onLibraryEntityChangedEvent(c23672c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onLibraryEntityChangedEvent$4(long j10, C23672c c23672c, AbstractC10525l abstractC10525l) throws Throwable {
        int iIndexAtPlaylistItemPersistentID;
        long j11 = this.currentPlaylistItemPersistentId;
        synchronized (abstractC10525l) {
            iIndexAtPlaylistItemPersistentID = !abstractC10525l.m15162h() ? abstractC10525l.f38421b.get().indexAtPlaylistItemPersistentID(j11) : -1;
        }
        this.postUpdatedIndex = iIndexAtPlaylistItemPersistentID;
        PlaybackQueueItemProvider.Listener.ProviderItemsUpdate providerItemsUpdate = new PlaybackQueueItemProvider.Listener.ProviderItemsUpdate(this.preUpdatedIndex, iIndexAtPlaylistItemPersistentID);
        if (c23672c.f79161c != EnumC23673d.MUTATED_PLAYLIST) {
            handleQueryResults(abstractC10525l, 3, PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeMove.ordinal(), providerItemsUpdate);
            return;
        }
        this.eventHandler.obtainMessage(4, this.playbackQueueManager.getCurrentIndex(), 0).sendToTarget();
        handleQueryResults(abstractC10525l, 3, PlaybackQueueItemProvider.Listener.ItemsChangeType.ItemChangeUpdate.ordinal(), providerItemsUpdate);
        if (abstractC10525l instanceof C10517d) {
            CollectionItemView collectionItemView = ((C10517d) abstractC10525l).f38413f;
            if (collectionItemView instanceof Playlist) {
                Playlist playlist = (Playlist) collectionItemView;
                playlist.getCloudLibraryUniversalId();
                this.cloudLibraryUniversalId = playlist.getCloudLibraryUniversalId();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$waitForQueryResults$0(AbstractC10525l abstractC10525l) throws Throwable {
        handleQueryResults(abstractC10525l, 1);
        listenForEntityChangeNotifications();
    }

    private void onLibraryEntityChangedEvent(final C23672c c23672c) {
        int currentIndex;
        CollectionItemView itemAtIndex;
        AbstractC10525l abstractC10525l = this.queryResults;
        if (abstractC10525l == null || abstractC10525l.m15162h()) {
            Objects.toString(abstractC10525l);
            return;
        }
        int i10 = c23672c.f79160b;
        if (i10 == 1 || i10 == 2) {
            int iMo15152c = abstractC10525l.mo15152c(c23672c.f79159a);
            if (iMo15152c >= 0) {
                this.eventHandler.obtainMessage(4, iMo15152c, 0).sendToTarget();
                return;
            }
            return;
        }
        if (i10 != 4 || (itemAtIndex = abstractC10525l.getItemAtIndex((currentIndex = this.playbackQueueManager.getCurrentIndex()))) == null) {
            return;
        }
        final long persistentId = itemAtIndex.getPlaylistItemPersistentId() == -1 ? itemAtIndex.getPersistentId() : itemAtIndex.getPlaylistItemPersistentId();
        if (persistentId != this.currentPlaylistItemPersistentId) {
            this.preUpdatedIndex = currentIndex;
            this.currentPlaylistItemPersistentId = persistentId;
        }
        if (c23672c.f79161c == EnumC23673d.MUTATED_PLAYLIST) {
            long j10 = c23672c.f79164f;
            if (j10 > 0 && this.itemPersistentId != j10) {
                this.itemPersistentId = j10;
            }
        }
        performQuery(new InterfaceC0873e() { // from class: com.apple.android.music.playback.queue.d
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) throws Throwable {
                this.f47057a.lambda$onLibraryEntityChangedEvent$4(persistentId, c23672c, (AbstractC10525l) obj);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    private void performQuery(InterfaceC0873e<AbstractC10525l> interfaceC0873e) {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C3918f.a aVar = new C3918f.a();
        C3916d c3916d = new C3916d();
        aVar.f13347f = this.queryOnlyLibraryItems;
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar.f13348g = true;
        if (C4446c.m6770h().m26787m()) {
            c3916d.f13312a.setRestrictExplicitLyrics(true ^ C19388L0.m25697d());
            aVar.f13346e = c3916d;
            aVar.f13321n = C4446c.m6770h().m26787m();
        } else {
            aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
            aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
            aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
        }
        if (this.filterOfflineContent) {
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
        }
        long j10 = this.filterById;
        if (j10 != 0 && this.filterByContentType == 7) {
            List itemInfoList = Collections.singletonList(new C3651d(MediaLibrary.EnumC10500e.EntityTypeComposer, C3651d.b.ID_TYPE_PID, j10));
            C19981l.m26525g(itemInfoList, "itemInfoList");
            aVar.f13324q = new C3650c(itemInfoList);
        }
        int i10 = this.itemContentType;
        if (i10 == 3) {
            ((C10503a) mediaLibraryM15114d0).mo15081d(createItemInfo(), new C3918f(aVar)).m32295j(new C0834k(interfaceC0873e, 4), getErrorHandler());
        } else if (i10 == 4) {
            ((C10503a) mediaLibraryM15114d0).mo15082e(createItemInfo(), new C3918f(aVar)).m32295j(new C2742m1(interfaceC0873e, 4), getErrorHandler());
        } else if (i10 == 5 || i10 == 26) {
            ((C10503a) mediaLibraryM15114d0).mo15081d(createItemInfo(), new C3918f(aVar)).m32295j(new C0834k(interfaceC0873e, 4), getErrorHandler());
        } else {
            ((C10503a) mediaLibraryM15114d0).m15128j0(Collections.singletonList(createItemInfo()), new C3918f(aVar)).m32295j(new C2748n1(interfaceC0873e), getErrorHandler());
        }
        C20390b c20390bM26863b = C20390b.m26863b();
        if (c20390bM26863b.m26866e(this)) {
            return;
        }
        c20390bM26863b.m26871j(0, this, false);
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
        AbstractC25927m abstractC25927mM32286e;
        if (i10 == 4 && playActivityEventBuilder.eventType == 1 && j10 != 0) {
            C3651d c3651d = new C3651d(MediaLibrary.EnumC10500e.EntityTypeContainer, C3651d.b.ID_TYPE_PID, j10);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo2673z()) {
                    SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = c10503a.f38371g;
                    C2284S c2284s = new C2284S(((AtomicInteger) c10503a.f38369e.f3199a).getAndIncrement(), "S", c10503a);
                    c2284s.f7339f = sVMediaLibraryPtr;
                    c2284s.f7340g = c3651d;
                    ExecutorService executorService = AbstractC2287V.f7345e;
                    C4518o c4518o = C7482a.f25397a;
                    C3761o c3761oM32296l = c2284s.m32296l(new C4507d(executorService));
                    C1002a c1002a = c10503a.f38368d;
                    abstractC25927mM32286e = new C3753g(new C3750d(new C3752f(c3761oM32296l, new C1570i(c2284s, c1002a)), new C1569h(c2284s, c1002a)), new C1571j(c2284s, c1002a));
                } else {
                    abstractC25927mM32286e = AbstractC25927m.m32286e(new C0076b("incrementItemPlayCount error, state = " + c10503a.f38372h));
                }
                abstractC25927mM32286e.m32295j(new C1357c(), new C11497D0().m15767a());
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
        AbstractC10525l abstractC10525l = this.queryResults;
        if (abstractC10525l == null) {
            return null;
        }
        int itemPosition = getItemPosition(i10);
        if (itemPosition < 0 || itemPosition >= abstractC10525l.getItemCount()) {
            abstractC10525l.getItemCount();
            return null;
        }
        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(itemPosition);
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

    public void handleQueryResults(AbstractC10525l abstractC10525l, int i10) {
        handleQueryResults(abstractC10525l, i10, 0, null);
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
        C7846b c7846b = ((C10503a) C10503a.m15114d0()).f38383s;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c7846b.getClass();
        C4505b c4505b = C7482a.f25398b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        this.entityChangesDisposable = new C3324e(new C3343x(c7846b, c4505b).m32276f(new C0480f(this)), new C1359e(3)).m32279j(new C0482h(this), C1434a.f4452e);
    }

    public void onEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (this.queryResults == null) {
            return;
        }
        this.backgroundExecutorService.submit(new UpdateItemMetadataTask(setOfflineAvailableSuccessMLEvent.f3294b));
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
        InterfaceC0136b interfaceC0136b = this.entityChangesDisposable;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        if (this.queryResults != null) {
            this.queryResults.release();
            this.queryResults = null;
        }
        synchronized (LibraryItemPlaybackQueueItemProvider.class) {
            try {
                HashMap<Integer, CollectionItemView> map = parcelItemStore;
                if (map.containsKey(Integer.valueOf(this.f47052id))) {
                    map.size();
                    map.remove(Integer.valueOf(this.f47052id));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C20390b c20390bM26863b = C20390b.m26863b();
        if (c20390bM26863b.m26866e(this)) {
            c20390bM26863b.m26873l(this);
        }
    }

    public String toString() {
        return String.format("LibraryItemPlaybackQueueItemProvider{itemPersistentId = %d, itemStoreId = %s, itemContentType = %d, startItemIndex = %d, filterOffline = %b}", Long.valueOf(this.itemPersistentId), this.itemStoreId, Integer.valueOf(this.itemContentType), Integer.valueOf(this.startItemIndex), Boolean.valueOf(this.filterOfflineContent));
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider
    public void waitForQueryResults() {
        performQuery(new C2202W(this, 4));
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
            map.put(Integer.valueOf(this.f47052id), this.item);
        }
        getParcelItemStoreSize();
        map.size();
    }

    public /* synthetic */ LibraryItemPlaybackQueueItemProvider(Builder builder, int i10) {
        this(builder);
    }

    public void handleQueryResults(AbstractC10525l abstractC10525l, int i10, int i11, PlaybackQueueItemProvider.Listener.ProviderItemsUpdate providerItemsUpdate) {
        abstractC10525l.getItemCount();
        if (abstractC10525l.getItemCount() <= 0) {
            this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("Media library Error invalid queryResults"))).sendToTarget();
        } else {
            this.queryResults = abstractC10525l;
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
                if (map.containsKey(Integer.valueOf(this.f47052id))) {
                    this.item = map.remove(Integer.valueOf(this.f47052id));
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
