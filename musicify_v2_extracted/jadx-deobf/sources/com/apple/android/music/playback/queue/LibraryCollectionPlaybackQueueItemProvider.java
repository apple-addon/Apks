package com.apple.android.music.playback.queue;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import kotlin.jvm.internal.C19981l;
import p006A6.C0085k;
import p017Ah.InterfaceC0136b;
import p046C2.C0476b;
import p046C2.C0477c;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25927m;
import p118F9.C1369o;
import p126Fh.C1434a;
import p134G4.C1513I;
import p134G4.C1517M;
import p174I3.C2193M;
import p195J3.C2452E;
import p195J3.C2454F;
import p195J3.C2460I;
import p230Kh.C3324e;
import p230Kh.C3343x;
import p259M6.C3650c;
import p259M6.C3651d;
import p280N6.C3913a;
import p280N6.C3916d;
import p280N6.C3918f;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p304Oa.EnumC4427d;
import p306Oc.C4446c;
import p311Oh.C4505b;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p712ja.C19388L0;
import p712ja.C19412Y;
import p753lh.C20390b;
import p911v6.C23672c;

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
    private volatile InterfaceC0136b cloudAlbumIdsDisposable;
    private InterfaceC0136b entityChangesDisposable;
    private List<C3651d> filterByEntities;
    private int filterContentType;
    private boolean filterFavoriteItems;
    private long filterId;
    private boolean filterOfflineContent;
    private int filterSubType;
    private volatile InterfaceC0136b prefetchCloudAlbumIdsDisposable;
    private volatile AbstractC10525l queryResults;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        private List<C3651d> filterByEntities;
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

        public Builder filterByEntities(List<C3651d> list) {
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
            long[] jArrM15163i;
            if (LibraryCollectionPlaybackQueueItemProvider.this.queryResults == null || (jArrM15163i = LibraryCollectionPlaybackQueueItemProvider.this.queryResults.m15163i()) == null) {
                return;
            }
            int length = jArrM15163i.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (jArrM15163i[i10] == this.itemPersistentId) {
                    LibraryCollectionPlaybackQueueItemProvider.this.eventHandler.obtainMessage(4, i10, 0).sendToTarget();
                    return;
                }
            }
        }
    }

    public /* synthetic */ LibraryCollectionPlaybackQueueItemProvider(Parcel parcel, int i10) {
        this(parcel);
    }

    private static C3651d albumItemInfoAt(AbstractC10525l abstractC10525l, int i10) {
        if (i10 < 0 || i10 >= abstractC10525l.getItemCount()) {
            return null;
        }
        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
        long collectionPersistentId = itemAtIndex == null ? 0L : itemAtIndex.getCollectionPersistentId();
        if (collectionPersistentId == 0) {
            return null;
        }
        return C1369o.m2311h(3, collectionPersistentId);
    }

    private List<C3651d> collectUnresolvedAlbumItemInfos(AbstractC10525l abstractC10525l) {
        C3651d c3651dM2311h;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (int i10 = 0; i10 < abstractC10525l.getItemCount() && !abstractC10525l.m15162h(); i10++) {
            CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
            long collectionPersistentId = itemAtIndex == null ? 0L : itemAtIndex.getCollectionPersistentId();
            if (collectionPersistentId != 0 && !this.cloudAlbumIdsByAlbumPid.containsKey(Long.valueOf(collectionPersistentId)) && hashSet.add(Long.valueOf(collectionPersistentId)) && (c3651dM2311h = C1369o.m2311h(3, collectionPersistentId)) != null) {
                arrayList.add(c3651dM2311h);
            }
        }
        return arrayList;
    }

    private InterfaceC3919g createQueryParams(C3918f.b collectionType) {
        int i10;
        C3918f.a aVar = new C3918f.a();
        C3924l c3924lCreateSortDescriptor = createSortDescriptor();
        if (C4446c.m6770h().m26787m()) {
            aVar.f13321n = true;
        }
        if (c3924lCreateSortDescriptor != null) {
            aVar.f13342a = c3924lCreateSortDescriptor;
        }
        if (collectionType != C3918f.b.CollectionTypeNone) {
            C19981l.m26525g(collectionType, "collectionType");
            aVar.f13322o = collectionType;
        }
        int i11 = this.filterContentType;
        if (i11 == 1 || i11 == 36) {
            aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        } else if (i11 == 2) {
            aVar.m5996c(InterfaceC3919g.c.MediaTypeMusicVideo);
        } else if (i11 == 27 || i11 == 26) {
            aVar.m5996c(InterfaceC3919g.c.MediaTypeTVShow);
        } else if (i11 == 30) {
            aVar.m5996c(InterfaceC3919g.c.MediaTypeMovie);
        } else if (i11 != 6 || (i10 = this.filterSubType) == 0) {
            if (i11 == 3 || i11 == 5) {
                aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
                aVar.f13326s = ContentTypeToMediaLibraryEntityType.mapContentTypeToEntityType(this.filterContentType).m15108e();
                aVar.f13323p = true;
            } else if (i11 == 8) {
                aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
                aVar.f13323p = true;
            } else {
                aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeMusicVideo);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeMovie);
                aVar.m5995b(InterfaceC3919g.c.MediaTypeTVShow);
            }
        } else if (i10 == 1) {
            aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        } else if (i10 == 2) {
            aVar.m5996c(InterfaceC3919g.c.MediaTypeMusicVideo);
        }
        if (this.filterOfflineContent) {
            aVar.f13344c = InterfaceC3919g.a.Downloaded;
        }
        aVar.f13351j = this.filterFavoriteItems;
        aVar.f13348g = true;
        List<C3651d> list = this.filterByEntities;
        if (list != null && !list.isEmpty()) {
            this.filterByEntities.size();
            int i12 = this.filterContentType;
            if (i12 == 3 || i12 == 5 || i12 == 6 || i12 == 7 || i12 == 8) {
                SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.filterByEntities.get(0).f12459a;
                if (sVItemInfoNativePtr == null || sVItemInfoNativePtr.isNull()) {
                    for (C3651d c3651d : this.filterByEntities) {
                        c3651d.getClass();
                        int[] iArr = C3651d.a.f12464a;
                        C3651d.b bVar = c3651d.f12461c;
                        int i13 = iArr[bVar.ordinal()];
                        MediaLibrary.EnumC10500e enumC10500e = c3651d.f12460b;
                        switch (i13) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                                new SVItemInfo.SVItemInfoNative();
                                c3651d.f12459a = SVItemInfo.SVItemInfoNative.create(enumC10500e.m15108e(), bVar.m5654e(), c3651d.f12462d);
                                break;
                            case 6:
                            case 7:
                                new SVItemInfo.SVItemInfoNative();
                                c3651d.f12459a = SVItemInfo.SVItemInfoNative.create(enumC10500e.m15108e(), bVar.m5654e(), c3651d.f12463e);
                                break;
                        }
                    }
                }
                aVar.f13342a = C3924l.m6016a(C3924l.a.BY_ENTITY_FILTER);
                aVar.f13324q = new C3650c(this.filterByEntities);
            }
        }
        return new C3918f(aVar);
    }

    private C3924l createSortDescriptor() {
        switch (this.filterContentType) {
            case 1:
                C3924l sortDescriptorForLibrarySection = getSortDescriptorForLibrarySection(LibrarySections.SONGS);
                if (sortDescriptorForLibrarySection == null) {
                    return C4446c.m6770h().m26787m() ? C3924l.m6016a(C3924l.a.BY_PLAYBACK_INFO) : C3924l.m6016a(C3924l.a.BY_TITLE);
                }
                return sortDescriptorForLibrarySection;
            case 2:
                C3924l sortDescriptorForLibrarySection2 = getSortDescriptorForLibrarySection(LibrarySections.MUSICVIDEOS);
                return sortDescriptorForLibrarySection2 == null ? C3924l.m6016a(C3924l.a.BY_TITLE) : sortDescriptorForLibrarySection2;
            case 3:
                C3924l sortDescriptorForLibrarySection3 = getSortDescriptorForLibrarySection(LibrarySections.ALBUMS);
                return sortDescriptorForLibrarySection3 == null ? C3924l.m6016a(C3924l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection3;
            case 4:
            default:
                return null;
            case 5:
                C3924l sortDescriptorForLibrarySection4 = getSortDescriptorForLibrarySection(LibrarySections.COMPILATIONS);
                return sortDescriptorForLibrarySection4 == null ? C3924l.m6016a(C3924l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection4;
            case 6:
                C3924l sortDescriptorForLibrarySection5 = getSortDescriptorForLibrarySection(LibrarySections.ARTISTS);
                return sortDescriptorForLibrarySection5 == null ? C3924l.m6016a(C3924l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection5;
            case 7:
                return C3924l.m6016a(C3924l.a.BY_ALBUM_NAME);
            case 8:
                C3924l sortDescriptorForLibrarySection6 = getSortDescriptorForLibrarySection(LibrarySections.GENRES);
                return sortDescriptorForLibrarySection6 == null ? C3924l.m6016a(C3924l.a.BY_ALBUM_NAME) : sortDescriptorForLibrarySection6;
        }
    }

    private static void disposeQuietly(InterfaceC0136b interfaceC0136b) {
        if (interfaceC0136b == null || interfaceC0136b.mo318e()) {
            return;
        }
        interfaceC0136b.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillCloudAlbumIds(AbstractC10525l abstractC10525l) {
        String cloudId;
        if (abstractC10525l == null) {
            return;
        }
        for (int i10 = 0; i10 < abstractC10525l.getItemCount(); i10++) {
            try {
                CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
                if ((itemAtIndex instanceof AlbumCollectionItem) && (cloudId = ((AlbumCollectionItem) itemAtIndex).getCloudId()) != null && !cloudId.isEmpty()) {
                    this.cloudAlbumIdsByAlbumPid.put(Long.valueOf(itemAtIndex.getPersistentId()), cloudId);
                }
            } finally {
                abstractC10525l.release();
            }
        }
    }

    private InterfaceC0873e<? super Throwable> getErrorHandler() {
        return new C2460I(4);
    }

    private static C3924l getSortDescriptorForLibrarySection(LibrarySections section) {
        C19412Y c19412y = C19412Y.f62180a;
        C19981l.m26525g(section, "section");
        C19412Y.f62180a.getClass();
        int iIntValue = ((Number) C19412Y.m25741j().m25679d(C19412Y.m25756z(section), -1)).intValue();
        if (iIntValue == EnumC4427d.BY_ARTIST.getPosition()) {
            return C3924l.m6016a(C3924l.a.BY_ARTIST_NAME);
        }
        if (iIntValue == EnumC4427d.BY_TITLE.getPosition()) {
            return (section == LibrarySections.SONGS || section == LibrarySections.MUSICVIDEOS) ? C3924l.m6016a(C3924l.a.BY_TITLE) : C3924l.m6016a(C3924l.a.BY_ALBUM_NAME);
        }
        if (iIntValue == EnumC4427d.BY_OLDEST_FIRST.getPosition()) {
            return new C3924l(C3924l.a.BY_DATE_RELEASED, C3924l.b.ASCENDING_ORDER);
        }
        if (iIntValue == EnumC4427d.BY_NEWEST_FIRST.getPosition()) {
            return new C3924l(C3924l.a.BY_DATE_RELEASED, C3924l.b.DESCENDING_ORDER);
        }
        if (iIntValue == EnumC4427d.BY_RECENTLY_ADDED.getPosition()) {
            return new C3924l(C3924l.a.BY_RECENTLY_ADDED, C3924l.b.DESCENDING_ORDER);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getErrorHandler$8(Throwable th2) throws Throwable {
        th2.getMessage();
        if (C10503a.m15114d0() != null) {
            ((C10503a) C10503a.m15114d0()).isReady();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean lambda$listenForEntityChangeNotifications$5(C23672c c23672c) throws Throwable {
        int i10 = c23672c.f79160b;
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$listenForEntityChangeNotifications$7(C23672c c23672c) throws Throwable {
        Objects.toString(c23672c);
        onLibraryEntityChangedEvent(c23672c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$prefetchRemainingCloudAlbumIds$3() {
        AbstractC10525l abstractC10525l = this.queryResults;
        if (abstractC10525l == null || abstractC10525l.m15162h()) {
            Objects.toString(abstractC10525l);
            return;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        List<C3651d> listCollectUnresolvedAlbumItemInfos = collectUnresolvedAlbumItemInfos(abstractC10525l);
        if (listCollectUnresolvedAlbumItemInfos.isEmpty()) {
            return;
        }
        listCollectUnresolvedAlbumItemInfos.size();
        disposeQuietly(this.prefetchCloudAlbumIdsDisposable);
        this.prefetchCloudAlbumIdsDisposable = queryCloudAlbumIds(mediaLibraryM15114d0, listCollectUnresolvedAlbumItemInfos).m32296l(C7482a.f25399c).m32295j(new C0085k(this), new C2452E(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveCloudAlbumIds$0(AbstractC10525l abstractC10525l) throws Throwable {
        try {
            fillCloudAlbumIds(abstractC10525l);
        } finally {
            notifyPreparedThenPrefetch();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resolveCloudAlbumIds$1(Throwable th2) throws Throwable {
        notifyPreparedThenPrefetch();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$waitForQueryResults$4(AbstractC10525l abstractC10525l) throws Throwable {
        handleQueryResults(abstractC10525l);
        listenForEntityChangeNotifications();
    }

    private void notifyPreparedThenPrefetch() {
        this.eventHandler.sendEmptyMessage(1);
        prefetchRemainingCloudAlbumIds();
    }

    private void onLibraryEntityChangedEvent(C23672c c23672c) {
        if (this.queryResults == null || this.queryResults.m15162h()) {
            Objects.toString(this.queryResults);
            return;
        }
        int i10 = c23672c.f79160b;
        if (i10 == 1 || i10 == 2) {
            int iMo15152c = this.queryResults.mo15152c(c23672c.f79159a);
            Objects.toString(c23672c.f79161c);
            if (iMo15152c >= 0) {
                this.eventHandler.obtainMessage(4, iMo15152c, 0).sendToTarget();
            }
        }
    }

    private void prefetchRemainingCloudAlbumIds() {
        this.backgroundExecutorService.submit(new RunnableC13570c(this, 0));
    }

    private static AbstractC25927m<AbstractC10525l> queryCloudAlbumIds(MediaLibrary mediaLibrary, List<C3651d> list) {
        return mediaLibrary.mo15064D(list, new C3913a.b().mo5990a());
    }

    private void resolveCloudAlbumIds(AbstractC10525l abstractC10525l) {
        if (getContainerType() != 1) {
            this.eventHandler.sendEmptyMessage(1);
            return;
        }
        int i10 = this.startItemIndex;
        if (i10 == -1) {
            i10 = 0;
        }
        C3651d c3651dAlbumItemInfoAt = albumItemInfoAt(abstractC10525l, i10);
        if (c3651dAlbumItemInfoAt == null) {
            notifyPreparedThenPrefetch();
            return;
        }
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            this.eventHandler.sendEmptyMessage(1);
        } else {
            disposeQuietly(this.cloudAlbumIdsDisposable);
            this.cloudAlbumIdsDisposable = queryCloudAlbumIds(mediaLibraryM15114d0, Collections.singletonList(c3651dAlbumItemInfoAt)).m32296l(C7482a.f25399c).m32295j(new C0476b(this, 6), new C0477c(this, 8));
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

    public void handleQueryResults(AbstractC10525l abstractC10525l) {
        abstractC10525l.getItemCount();
        if (abstractC10525l.getItemCount() <= 0) {
            this.eventHandler.obtainMessage(2, new IOException(new IllegalStateException("Media library Error invalid queryResults"))).sendToTarget();
        } else {
            this.queryResults = abstractC10525l;
            resolveCloudAlbumIds(abstractC10525l);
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
        C7846b c7846b = ((C10503a) C10503a.m15114d0()).f38383s;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c7846b.getClass();
        C4505b c4505b = C7482a.f25398b;
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(c4505b, "scheduler is null");
        this.entityChangesDisposable = new C3324e(new C3343x(c7846b, c4505b).m32276f(new C1513I(4)), new C2454F(4)).m32279j(new C1517M(this, 4), C1434a.f4452e);
    }

    public void onEvent(SetOfflineAvailableSuccessMLEvent setOfflineAvailableSuccessMLEvent) {
        if (this.queryResults == null) {
            return;
        }
        this.backgroundExecutorService.submit(new UpdateItemMetadataTask(setOfflineAvailableSuccessMLEvent.f3294b));
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    public void performQuery(InterfaceC0873e<AbstractC10525l> interfaceC0873e) throws IOException {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C3916d c3916d = new C3916d();
        C3918f.b bVar = C3918f.b.CollectionTypeNone;
        InterfaceC3919g interfaceC3919gCreateQueryParams = createQueryParams(bVar);
        if (C4446c.m6770h().m26787m()) {
            c3916d.f13312a.setRestrictExplicitLyrics(!C19388L0.m25697d());
            interfaceC3919gCreateQueryParams.mo6003f(c3916d);
        }
        int i10 = this.filterContentType;
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            if (!C4446c.m6770h().m26787m()) {
                interfaceC3919gCreateQueryParams = createQueryParams(bVar);
            }
            ((C10503a) mediaLibraryM15114d0).mo15084g(interfaceC3919gCreateQueryParams).m32295j(interfaceC0873e, getErrorHandler());
        } else if (i10 == 5) {
            ((C10503a) mediaLibraryM15114d0).mo15084g(createQueryParams(C3918f.b.CollectionTypeCompilation)).m32295j(interfaceC0873e, getErrorHandler());
        } else if (i10 == 6) {
            ((C10503a) mediaLibraryM15114d0).mo15088k(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbumArtist, C3651d.b.ID_TYPE_PID, this.filterId), createQueryParams(bVar)).m32295j(interfaceC0873e, getErrorHandler());
        } else if (i10 == 7) {
            ((C10503a) mediaLibraryM15114d0).m15128j0(Collections.singletonList(new C3651d(MediaLibrary.EnumC10500e.EntityTypeComposer, C3651d.b.ID_TYPE_PID, this.filterId)), createQueryParams(bVar)).m32295j(interfaceC0873e, getErrorHandler());
        } else if (i10 == 8) {
            ((C10503a) mediaLibraryM15114d0).m15128j0(Collections.singletonList(new C3651d(MediaLibrary.EnumC10500e.EntityTypeGenre, C3651d.b.ID_TYPE_PID, this.filterId)), createQueryParams(bVar)).m32295j(interfaceC0873e, getErrorHandler());
        } else if (i10 != 26) {
            if (i10 != 27 && i10 != 30 && i10 != 36) {
                throw new IOException(new IllegalStateException("Invalid filter content type"));
            }
            if (!C4446c.m6770h().m26787m()) {
                interfaceC3919gCreateQueryParams = createQueryParams(bVar);
            }
            ((C10503a) mediaLibraryM15114d0).mo15084g(interfaceC3919gCreateQueryParams).m32295j(interfaceC0873e, getErrorHandler());
        } else {
            ((C10503a) mediaLibraryM15114d0).mo15075Q(new C3651d(MediaLibrary.EnumC10500e.EntityTypeAlbum, C3651d.b.ID_TYPE_PID, this.filterId), createQueryParams(bVar)).m32295j(interfaceC0873e, getErrorHandler());
        }
        C20390b c20390bM26863b = C20390b.m26863b();
        if (c20390bM26863b.m26866e(this)) {
            return;
        }
        c20390bM26863b.m26871j(0, this, false);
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
        InterfaceC0136b interfaceC0136b = this.entityChangesDisposable;
        if (interfaceC0136b != null) {
            interfaceC0136b.dispose();
        }
        C20390b c20390bM26863b = C20390b.m26863b();
        if (c20390bM26863b.m26866e(this)) {
            c20390bM26863b.m26873l(this);
        }
    }

    public String toString() {
        return String.format("LibraryCollectionPlaybackQueueItemProvider{startIndex = %d, filterId = %d, filterContentType = %d, filterOffline = %b, filterFavoriteItems = %b}", Integer.valueOf(this.startItemIndex), Long.valueOf(this.filterId), Integer.valueOf(this.filterContentType), Boolean.valueOf(this.filterOfflineContent), Boolean.valueOf(this.filterFavoriteItems));
    }

    @Override // com.apple.android.music.playback.queue.BaseLibraryPlaybackQueueItemProvider
    public void waitForQueryResults() {
        try {
            performQuery(new C2193M(this));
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
        parcel.readList(this.filterByEntities, C3651d.class.getClassLoader());
        this.filterFavoriteItems = parcel.readByte() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prefetchRemainingCloudAlbumIds$2(Throwable th2) throws Throwable {
    }
}
