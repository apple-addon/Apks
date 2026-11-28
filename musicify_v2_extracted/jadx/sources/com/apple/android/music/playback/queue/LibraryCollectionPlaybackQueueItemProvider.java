package com.apple.android.music.playback.queue;

import A6.k;
import F9.o;
import G4.M;
import J3.E;
import J3.F;
import J3.I;
import Kh.x;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.data.storeplatform.ContentTypeToMediaLibraryEntityType;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.model.LibraryMediaItem;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import p202ja.L0;
import p202ja.Y;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryCollectionPlaybackQueueItemProvider extends BaseLibraryPlaybackQueueItemProvider {
    public static final Parcelable.Creator<LibraryCollectionPlaybackQueueItemProvider> CREATOR = new Parcelable.Creator<LibraryCollectionPlaybackQueueItemProvider>() { // from class: com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryCollectionPlaybackQueueItemProvider createFromParcel(Parcel parcel) {
            return new LibraryCollectionPlaybackQueueItemProvider(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryCollectionPlaybackQueueItemProvider[] newArray(int i10) {
            return new LibraryCollectionPlaybackQueueItemProvider[i10];
        }
    };
    private static final String TAG = "LibColPlaybackQueue";
    private static final long serialVersionUID = 2;
    private final Map<Long, String> cloudAlbumIdsByAlbumPid;
    private volatile Ah.b cloudAlbumIdsDisposable;
    private Ah.b entityChangesDisposable;
    private List<M6.d> filterByEntities;
    private int filterContentType;
    private boolean filterFavoriteItems;
    private long filterId;
    private boolean filterOfflineContent;
    private int filterSubType;
    private volatile Ah.b prefetchCloudAlbumIdsDisposable;
    private volatile l queryResults;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private List<M6.d> filterByEntities;
        private final int filterContentType;
        private final long filterId;
        String playActivityFeatureName;
        private int filterSubType = 0;
        private boolean filterOfflineContent = false;
        int startItemIndex = -1;
        int shuffleMode = 0;
        private boolean filterFavoriteItems = false;

        public Builder(int i10, long j10) {
            this.filterContentType = i10;
            this.filterId = j10;
        }

        public PlaybackQueueItemProvider build() {
            return new LibraryCollectionPlaybackQueueItemProvider(this, 0);
        }

        public Builder filterByEntities(List<M6.d> list) {
            this.filterByEntities = list;
            return this;
        }

        public Builder filterFavoriteItems(boolean z10) {
            this.filterFavoriteItems = z10;
            return this;
        }

        public Builder filterOfflineContent(boolean z10) {
            this.filterOfflineContent = z10;
            return this;
        }

        public Builder filterSubType(int i10) {
            this.filterSubType = i10;
            return this;
        }

        public Builder playActivityFeatureName(String str) {
            this.playActivityFeatureName = str;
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
            if (LibraryCollectionPlaybackQueueItemProvider.this.queryResults == null || (jArrI = LibraryCollectionPlaybackQueueItemProvider.this.queryResults.i()) == null) {
                return;
            }
            int length = jArrI.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (jArrI[i10] == this.itemPersistentId) {
                    LibraryCollectionPlaybackQueueItemProvider.this.eventHandler.obtainMessage(4, i10, 0).sendToTarget();
                    return;
                }
            }
        }
    }

    public /* synthetic */ LibraryCollectionPlaybackQueueItemProvider(Parcel parcel, int i10) {
        this(parcel);
    }

    private static M6.d albumItemInfoAt(l lVar, int i10) {
        if (i10 < 0 || i10 >= lVar.getItemCount()) {
            return null;
        }
        CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
        long collectionPersistentId = itemAtIndex == null ? 0L : itemAtIndex.getCollectionPersistentId();
        if (collectionPersistentId == 0) {
            return null;
        }
        return o.h(3, collectionPersistentId);
    }

    private List<M6.d> collectUnresolvedAlbumItemInfos(l lVar) {
        M6.d dVarH;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < lVar.getItemCount() && !lVar.h(); i10++) {
            CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
            long collectionPersistentId = itemAtIndex == null ? 0L : itemAtIndex.getCollectionPersistentId();
            if (collectionPersistentId != 0 && !this.cloudAlbumIdsByAlbumPid.containsKey(Long.valueOf(collectionPersistentId)) && hashSet.add(Long.valueOf(collectionPersistentId)) && (dVarH = o.h(3, collectionPersistentId)) != null) {
                arrayList.add(dVarH);
            }
        }
        return arrayList;
    }

    private N6.g createQueryParams(N6.f.b collectionType) {
        int i10;
        N6.f.a aVar = new N6.f.a();
        N6.l lVarCreateSortDescriptor = createSortDescriptor();
        if (Oc.c.h().m()) {
            aVar.f13156n = true;
        }
        if (lVarCreateSortDescriptor != null) {
            aVar.f13176a = lVarCreateSortDescriptor;
        }
        if (collectionType != N6.f.b.CollectionTypeNone) {
            kotlin.jvm.internal.l.g(collectionType, "collectionType");
            aVar.f13157o = collectionType;
        }
        int i11 = this.filterContentType;
        if (i11 == 1 || i11 == 36) {
            aVar.c(N6.g.c.MediaTypeSong);
        } else if (i11 == 2) {
            aVar.c(N6.g.c.MediaTypeMusicVideo);
        } else if (i11 == 27 || i11 == 26) {
            aVar.c(N6.g.c.MediaTypeTVShow);
        } else if (i11 == 30) {
            aVar.c(N6.g.c.MediaTypeMovie);
        } else if (i11 != 6 || (i10 = this.filterSubType) == 0) {
            if (i11 == 3 || i11 == 5) {
                aVar.c(N6.g.c.MediaTypeSong);
                aVar.b(N6.g.c.MediaTypeMusicVideo);
                aVar.f13161s = ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(this.filterContentType).e();
                aVar.f13158p = true;
            } else if (i11 == 8) {
                aVar.c(N6.g.c.MediaTypeSong);
                aVar.b(N6.g.c.MediaTypeMusicVideo);
                aVar.f13158p = true;
            } else {
                aVar.c(N6.g.c.MediaTypeSong);
                aVar.b(N6.g.c.MediaTypeMusicVideo);
                aVar.b(N6.g.c.MediaTypeMovie);
                aVar.b(N6.g.c.MediaTypeTVShow);
            }
        } else if (i10 == 1) {
            aVar.c(N6.g.c.MediaTypeSong);
        } else if (i10 == 2) {
            aVar.c(N6.g.c.MediaTypeMusicVideo);
        }
        if (this.filterOfflineContent) {
            aVar.f13178c = N6.g.a.Downloaded;
        }
        aVar.f13185j = this.filterFavoriteItems;
        aVar.f13182g = true;
        List<M6.d> list = this.filterByEntities;
        if (list != null && !list.isEmpty()) {
            this.filterByEntities.size();
            int i12 = this.filterContentType;
            if (i12 == 3 || i12 == 5 || i12 == 6 || i12 == 7 || i12 == 8) {
                SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.filterByEntities.get(0).f12307a;
                if (sVItemInfoNativePtr == null || sVItemInfoNativePtr.isNull()) {
                    for (M6.d dVar : this.filterByEntities) {
                        dVar.getClass();
                        int[] iArr = M6.d.a.f12312a;
                        M6.d.b bVar = dVar.f12309c;
                        int i13 = iArr[bVar.ordinal()];
                        MediaLibrary.e eVar = dVar.f12308b;
                        switch (i13) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                new SVItemInfo.SVItemInfoNative();
                                dVar.f12307a = SVItemInfo.SVItemInfoNative.create(eVar.e(), bVar.e(), dVar.f12310d);
                                break;
                            case 6:
                            case 7:
                                new SVItemInfo.SVItemInfoNative();
                                dVar.f12307a = SVItemInfo.SVItemInfoNative.create(eVar.e(), bVar.e(), dVar.f12311e);
                                break;
                        }
                    }
                }
                aVar.f13176a = N6.l.a(N6.l.a.BY_ENTITY_FILTER);
                aVar.f13159q = new M6.c(this.filterByEntities);
            }
        }
        return new N6.f(aVar);
    }

    private N6.l createSortDescriptor() {
        switch (this.filterContentType) {
            case 1:
                N6.l sortDescriptorForLibrarySection = getSortDescriptorForLibrarySection(LibrarySections.SONGS);
                if (sortDescriptorForLibrarySection == null) {
                    return Oc.c.h().m() ? N6.l.a(N6.l.a.BY_PLAYBACK_INFO) : N6.l.a(N6.l.a.BY_TITLE);
                }
                return sortDescriptorForLibrarySection;
            case 2:
                N6.l sortDescriptorForLibrarySection2 = getSortDescriptorForLibrarySection(LibrarySections.MUSICVIDEOS);
                return sortDescriptorForLibrarySection2 == null ? N6.l.a(N6.l.a.BY_TITLE) : sortDescriptorForLibrarySection2;
            case 3:
                N6.l sortDescriptorForLibrarySection3 = getSortDescriptorForLibrarySection(LibrarySections.ALBUMS);
                return sortDescriptorForLibrarySection3 == null ? N6.l.a(N6.l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection3;
            case 4:
            default:
                return null;
            case 5:
                N6.l sortDescriptorForLibrarySection4 = getSortDescriptorForLibrarySection(LibrarySections.COMPILATIONS);
                return sortDescriptorForLibrarySection4 == null ? N6.l.a(N6.l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection4;
            case 6:
                N6.l sortDescriptorForLibrarySection5 = getSortDescriptorForLibrarySection(LibrarySections.ARTISTS);
                return sortDescriptorForLibrarySection5 == null ? N6.l.a(N6.l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection5;
            case 7:
                return N6.l.a(N6.l.a.BY_ALBUM_NAME);
            case 8:
                N6.l sortDescriptorForLibrarySection6 = getSortDescriptorForLibrarySection(LibrarySections.GENRES);
                return sortDescriptorForLibrarySection6 == null ? N6.l.a(N6.l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection6;
        }
    }

    private static void disposeQuietly(Ah.b bVar) {
        if (bVar == null || bVar.e()) {
            return;
        }
        bVar.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillCloudAlbumIds(l lVar) {
        String cloudId;
        if (lVar == null) {
            return;
        }
        for (int i10 = 0; i10 < lVar.getItemCount(); i10++) {
            try {
                CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
                if ((itemAtIndex instanceof AlbumCollectionItem) && (cloudId = ((AlbumCollectionItem) itemAtIndex).getCloudId()) != null && !cloudId.isEmpty()) {
                    this.cloudAlbumIdsByAlbumPid.put(Long.valueOf(itemAtIndex.getPersistentId()), cloudId);
                }
            } finally {
                lVar.release();
            }
        }
    }

    private Dh.e<? super Throwable> getErrorHandler() {
        return new I(4);
    }

    private static N6.l getSortDescriptorForLibrarySection(LibrarySections section) {
        Y y10 = Y.f60604a;
        kotlin.jvm.internal.l.g(section, "section");
        Y.f60604a.getClass();
        int iIntValue = ((Number) Y.j().d(Y.z(section), -1)).intValue();
        if (iIntValue == Oa.d.BY_ARTIST.getPosition()) {
            return N6.l.a(N6.l.a.BY_ARTIST_NAME);
        }
        if (iIntValue == Oa.d.BY_TITLE.getPosition()) {
            return (section == LibrarySections.SONGS || section == LibrarySections.MUSICVIDEOS) ? N6.l.a(N6.l.a.BY_TITLE) : N6.l.a(N6.l.a.BY_ALBUM_NAME);
        }
        if (iIntValue == Oa.d.BY_OLDEST_FIRST.getPosition()) {
            return new N6.l(N6.l.a.BY_DATE_RELEASED, N6.l.b.ASCENDING_ORDER);
        }
        if (iIntValue == Oa.d.BY_NEWEST_FIRST.getPosition()) {
            return new N6.l(N6.l.a.BY_DATE_RELEASED, N6.l.b.DESCENDING_ORDER);
        }
        if (iIntValue == Oa.d.BY_RECENTLY_ADDED.getPosition()) {
            return new N6.l(N6.l.a.BY_RECENTLY_ADDED, N6.l.b.DESCENDING_ORDER);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getErrorHandler$8(Throwable th2) throws Throwable {
        th2.getMessage();
        if (com.apple.android.medialibrary.library.a.d0() != null) {
            ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$listenForEntityChangeNotifications$5(p434v6.c cVar) throws Throwable {
        int i10 = cVar.f77403b;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listenForEntityChangeNotifications$7(p434v6.c cVar) throws Throwable {
        Objects.toString(cVar);
        onLibraryEntityChangedEvent(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$prefetchRemainingCloudAlbumIds$3() {
        l lVar = this.queryResults;
        if (lVar == null || lVar.h()) {
            Objects.toString(lVar);
            return;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        List<M6.d> listCollectUnresolvedAlbumItemInfos = collectUnresolvedAlbumItemInfos(lVar);
        if (listCollectUnresolvedAlbumItemInfos.isEmpty()) {
            return;
        }
        listCollectUnresolvedAlbumItemInfos.size();
        disposeQuietly(this.prefetchCloudAlbumIdsDisposable);
        this.prefetchCloudAlbumIdsDisposable = queryCloudAlbumIds(mediaLibraryD0, listCollectUnresolvedAlbumItemInfos).l(Wh.a.f25062c).j(new k(this), new E(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveCloudAlbumIds$0(l lVar) throws Throwable {
        try {
            fillCloudAlbumIds(lVar);
        } finally {
            notifyPreparedThenPrefetch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveCloudAlbumIds$1(Throwable th2) throws Throwable {
        notifyPreparedThenPrefetch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$waitForQueryResults$4(l lVar) throws Throwable {
        handleQueryResults(lVar);
        listenForEntityChangeNotifications();
    }

    private void notifyPreparedThenPrefetch() {
        this.eventHandler.sendEmptyMessage(1);
        prefetchRemainingCloudAlbumIds();
    }

    private void onLibraryEntityChangedEvent(p434v6.c cVar) {
        if (this.queryResults == null || this.queryResults.h()) {
            Objects.toString(this.queryResults);
            return;
        }
        int i10 = cVar.f77403b;
        if (i10 == 1 || i10 == 2) {
            int iC = this.queryResults.c(cVar.f77402a);
            Objects.toString(cVar.f77404c);
            if (iC >= 0) {
                this.eventHandler.obtainMessage(4, iC, 0).sendToTarget();
            }
        }
    }

    private void prefetchRemainingCloudAlbumIds() {
        this.backgroundExecutorService.submit(new c(this, 0));
    }

    private static m<l> queryCloudAlbumIds(MediaLibrary mediaLibrary, List<M6.d> list) {
        return mediaLibrary.D(list, new N6.a.b().a());
    }

    private void resolveCloudAlbumIds(l lVar) {
        if (getContainerType() != 1) {
            this.eventHandler.sendEmptyMessage(1);
            return;
        }
        int i10 = this.startItemIndex;
        if (i10 == -1) {
            i10 = 0;
        }
        M6.d dVarAlbumItemInfoAt = albumItemInfoAt(lVar, i10);
        if (dVarAlbumItemInfoAt == null) {
            notifyPreparedThenPrefetch();
            return;
        }
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            this.eventHandler.sendEmptyMessage(1);
        } else {
            disposeQuietly(this.cloudAlbumIdsDisposable);
            this.cloudAlbumIdsDisposable = queryCloudAlbumIds(mediaLibraryD0, Collections.singletonList(dVarAlbumItemInfoAt)).l(Wh.a.f25062c).j(new C2.b(this, 6), new C2.c(this, 8));
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
        return 0L;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerStoreId() {
        return null;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
        int i10 = this.filterContentType;
        if (i10 == 3) {
            return 1;
        }
        if (i10 != 4) {
            return (i10 == 5 || i10 == 6 || i10 == 8) ? 1 : 0;
        }
        return 2;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public PlayerMediaItem getItemAtIndex(int i10) {
        if (this.queryResults == null) {
            return null;
        }
        int itemCount = this.queryResults.getItemCount();
        if (i10 >= 0 && i10 < itemCount) {
            CollectionItemView itemAtIndex = this.queryResults.getItemAtIndex(i10);
            if (itemAtIndex instanceof PlaybackItem) {
                return new LibraryMediaItem((PlaybackItem) itemAtIndex);
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
        if (this.queryResults == null) {
            return 0;
        }
        return this.queryResults.getItemCount();
    }

    public void handleQueryResults(l lVar) {
        lVar.getItemCount();
        if (lVar.getItemCount() <= 0) {
            this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("Media library Error invalid queryResults"))).sendToTarget();
        } else {
            this.queryResults = lVar;
            resolveCloudAlbumIds(lVar);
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

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
        Xh.b bVar = ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37789s;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.getClass();
        Oh.b bVar2 = Wh.a.f25061b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(bVar2, "scheduler is null");
        this.entityChangesDisposable = new Kh.e(new x(bVar, bVar2).f(new G4.I(4)), new F(4)).j(new M(this, 4), Fh.a.f4432e);
    }

    public void onEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (this.queryResults == null) {
            return;
        }
        this.backgroundExecutorService.submit(new UpdateItemMetadataTask(setOfflineAvailableSuccessMLEvent.f3288b));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    public void performQuery(Dh.e<l> eVar) throws IOException {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        N6.d dVar = new N6.d();
        N6.f.b bVar = N6.f.b.CollectionTypeNone;
        N6.g gVarCreateQueryParams = createQueryParams(bVar);
        if (Oc.c.h().m()) {
            dVar.f13147a.setRestrictExplicitLyrics(!L0.d());
            gVarCreateQueryParams.f(dVar);
        }
        int i10 = this.filterContentType;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            if (!Oc.c.h().m()) {
                gVarCreateQueryParams = createQueryParams(bVar);
            }
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(gVarCreateQueryParams).j(eVar, getErrorHandler());
        } else if (i10 == 5) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(createQueryParams(N6.f.b.CollectionTypeCompilation)).j(eVar, getErrorHandler());
        } else if (i10 == 6) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).k(new M6.d(MediaLibrary.e.EntityTypeAlbumArtist, M6.d.b.ID_TYPE_PID, this.filterId), createQueryParams(bVar)).j(eVar, getErrorHandler());
        } else if (i10 == 7) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).j0(Collections.singletonList(new M6.d(MediaLibrary.e.EntityTypeComposer, M6.d.b.ID_TYPE_PID, this.filterId)), createQueryParams(bVar)).j(eVar, getErrorHandler());
        } else if (i10 == 8) {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).j0(Collections.singletonList(new M6.d(MediaLibrary.e.EntityTypeGenre, M6.d.b.ID_TYPE_PID, this.filterId)), createQueryParams(bVar)).j(eVar, getErrorHandler());
        } else if (i10 != 26) {
            if (i10 != 27 && i10 != 30 && i10 != 36) {
                throw new IOException(new IllegalStateException("Invalid filter content type"));
            }
            if (!Oc.c.h().m()) {
                gVarCreateQueryParams = createQueryParams(bVar);
            }
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).g(gVarCreateQueryParams).j(eVar, getErrorHandler());
        } else {
            ((com.apple.android.medialibrary.library.a) mediaLibraryD0).Q(new M6.d(MediaLibrary.e.EntityTypeAlbum, M6.d.b.ID_TYPE_PID, this.filterId), createQueryParams(bVar)).j(eVar, getErrorHandler());
        }
        p248lh.b bVarB = p248lh.b.b();
        if (bVarB.e(this)) {
            return;
        }
        bVarB.j(0, this, false);
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        super.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        PlayerMediaItem itemAtIndex = getItemAtIndex(i10);
        if (itemAtIndex != null) {
            if (itemAtIndex.getSubscriptionStoreId() != null) {
                itemAtIndex.getSubscriptionStoreId().isEmpty();
            }
            LibraryMediaItem libraryMediaItem = (LibraryMediaItem) itemAtIndex;
            boolean zShouldReportPlayActivity = libraryMediaItem.shouldReportPlayActivity();
            if (playActivityEventBuilder.eventType == 0) {
                itemAtIndex.getTitle();
                itemAtIndex.getSubscriptionStoreId();
                itemAtIndex.getPlaybackEndpointType();
                if (!zShouldReportPlayActivity) {
                    playActivityEventBuilder.itemType(9);
                }
                playActivityEventBuilder.isCollaborative(isCollaborative());
            }
            String subscriptionStoreId = itemAtIndex.getSubscriptionStoreId();
            if (subscriptionStoreId != null) {
                playActivityEventBuilder.itemSubscriptionId(Long.parseLong(subscriptionStoreId));
            }
            long reportingAdamId = itemAtIndex.getReportingAdamId();
            if (zShouldReportPlayActivity && reportingAdamId != 0) {
                playActivityEventBuilder.reportingAdamId(reportingAdamId);
            }
            boolean zInLibrary = libraryMediaItem.inLibrary();
            if (!zInLibrary && subscriptionStoreId != null && !subscriptionStoreId.isEmpty() && reportingAdamId == 0) {
                playActivityEventBuilder.reportingAdamId(Long.parseLong(subscriptionStoreId));
            }
            playActivityEventBuilder.itemCloudId(libraryMediaItem.getCloudId());
            if (itemAtIndex.getType() == 4) {
                playActivityEventBuilder.containerType(5);
                LibraryItemPlaybackQueueItemProvider.populateAlbumContainerIds(playActivityEventBuilder, null, itemAtIndex.getAlbumSubscriptionStoreId());
            } else if (getContainerType() == 1) {
                LibraryItemPlaybackQueueItemProvider.populateAlbumContainerIds(playActivityEventBuilder, zInLibrary ? this.cloudAlbumIdsByAlbumPid.get(Long.valueOf(libraryMediaItem.getCollectionPersistentId())) : null, itemAtIndex.getAlbumSubscriptionStoreId());
            } else {
                getContainerType();
                getContainerStoreId();
            }
            if (zShouldReportPlayActivity) {
                playActivityEventBuilder.debugInformation(UtilsKt.collectDebugInformation(this.queryResults, i10));
            }
        }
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
        this.filterContentType = objectInput.readInt();
        this.filterSubType = objectInput.readInt();
        this.filterId = objectInput.readLong();
        this.filterOfflineContent = objectInput.readBoolean();
        this.filterFavoriteItems = objectInput.readBoolean();
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean z10) {
        super.release(z10);
        if (this.queryResults != null) {
            this.queryResults.release();
            this.queryResults = null;
        }
        disposeQuietly(this.cloudAlbumIdsDisposable);
        this.cloudAlbumIdsDisposable = null;
        disposeQuietly(this.prefetchCloudAlbumIdsDisposable);
        this.prefetchCloudAlbumIdsDisposable = null;
        this.cloudAlbumIdsByAlbumPid.clear();
        Ah.b bVar = this.entityChangesDisposable;
        if (bVar != null) {
            bVar.dispose();
        }
        p248lh.b bVarB = p248lh.b.b();
        if (bVarB.e(this)) {
            bVarB.l(this);
        }
    }

    public String toString() {
        return String.format("LibraryCollectionPlaybackQueueItemProvider{startIndex = %d, filterId = %d, filterContentType = %d, filterOffline = %b, filterFavoriteItems = %b}", Integer.valueOf(this.startItemIndex), Long.valueOf(this.filterId), Integer.valueOf(this.filterContentType), Boolean.valueOf(this.filterOfflineContent), Boolean.valueOf(this.filterFavoriteItems));
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider
    public void waitForQueryResults() {
        try {
            performQuery(new I3.M(this));
        } catch (Exception e10) {
            this.eventHandler.obtainMessage(2, e10).sendToTarget();
        }
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        objectOutput.writeInt(this.filterContentType);
        objectOutput.writeInt(this.filterSubType);
        objectOutput.writeLong(this.filterId);
        objectOutput.writeBoolean(this.filterOfflineContent);
        objectOutput.writeBoolean(this.filterFavoriteItems);
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.filterContentType);
        parcel.writeInt(this.filterSubType);
        parcel.writeLong(this.filterId);
        parcel.writeByte(this.filterOfflineContent ? (byte) 1 : (byte) 0);
        parcel.writeList(this.filterByEntities);
        parcel.writeByte(this.filterFavoriteItems ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ LibraryCollectionPlaybackQueueItemProvider(Builder builder, int i10) {
        this(builder);
    }

    public LibraryCollectionPlaybackQueueItemProvider() {
        this.filterByEntities = new ArrayList();
        this.cloudAlbumIdsByAlbumPid = new ConcurrentHashMap();
    }

    private LibraryCollectionPlaybackQueueItemProvider(Builder builder) {
        this.filterByEntities = new ArrayList();
        this.cloudAlbumIdsByAlbumPid = new ConcurrentHashMap();
        this.filterContentType = builder.filterContentType;
        this.filterSubType = builder.filterSubType;
        this.filterId = builder.filterId;
        this.filterOfflineContent = builder.filterOfflineContent;
        this.shuffleMode = builder.shuffleMode;
        this.startItemIndex = builder.startItemIndex;
        this.playActivityFeatureName = builder.playActivityFeatureName;
        this.filterByEntities = builder.filterByEntities;
        this.filterFavoriteItems = builder.filterFavoriteItems;
    }

    private LibraryCollectionPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        this.filterByEntities = new ArrayList();
        this.cloudAlbumIdsByAlbumPid = new ConcurrentHashMap();
        this.filterContentType = parcel.readInt();
        this.filterSubType = parcel.readInt();
        this.filterId = parcel.readLong();
        this.filterOfflineContent = parcel.readByte() == 1;
        parcel.readList(this.filterByEntities, M6.d.class.getClassLoader());
        this.filterFavoriteItems = parcel.readByte() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prefetchRemainingCloudAlbumIds$2(Throwable th2) throws Throwable {
    }
}
