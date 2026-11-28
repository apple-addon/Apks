package J6;

import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f9178a = new c();

    public final synchronized b a(com.apple.android.medialibrary.results.l svQueryResults, int i10, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        r rVar;
        SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsNative sVPlaylistItemsQueryResultsNative;
        try {
            kotlin.jvm.internal.l.g(svQueryResults, "svQueryResults");
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            rVar = new r();
            if (!svQueryResults.h()) {
                SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef sVPlaylistItemsQueryResultsSRefCreate = SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef.create(svQueryResults.f37826b);
                Int64Vector.Int64VectorPtr playlistItemPersistentIDs = (sVPlaylistItemsQueryResultsSRefCreate == null || (sVPlaylistItemsQueryResultsNative = sVPlaylistItemsQueryResultsSRefCreate.get()) == null) ? null : sVPlaylistItemsQueryResultsNative.getPlaylistItemPersistentIDs();
                Int64Vector.Int64VectorPtr itemsPersistentIDs = svQueryResults.f37826b.get().getItemsPersistentIDs();
                kotlin.jvm.internal.l.f(itemsPersistentIDs, "getItemsPersistentIDs(...)");
                Int64Vector.Int64VectorPtr itemsSubscriptionStoreIDs = svQueryResults.f37826b.get().getItemsSubscriptionStoreIDs();
                kotlin.jvm.internal.l.f(itemsSubscriptionStoreIDs, "getItemsSubscriptionStoreIDs(...)");
                com.apple.android.medialibrary.results.d dVar = svQueryResults instanceof com.apple.android.medialibrary.results.d ? (com.apple.android.medialibrary.results.d) svQueryResults : null;
                CollectionItemView collectionItemView = dVar != null ? dVar.f37818f : null;
                Playlist playlist = collectionItemView instanceof Playlist ? (Playlist) collectionItemView : null;
                boolean zIsSmart = playlist != null ? playlist.isSmart() : false;
                if ((playlistItemPersistentIDs != null ? playlistItemPersistentIDs.get() : null) == null || itemsPersistentIDs.get() == null || itemsSubscriptionStoreIDs.get() == null || itemsSubscriptionStoreIDs.get().size() != itemsPersistentIDs.get().size()) {
                    throw new RuntimeException("pids != storeIds size");
                }
                int size = (int) itemsPersistentIDs.get().size();
                int i11 = 0;
                while (i11 < size) {
                    long j10 = i11;
                    String strValueOf = String.valueOf(itemsSubscriptionStoreIDs.get().get(j10));
                    Int64Vector.Int64VectorPtr int64VectorPtr = playlistItemPersistentIDs;
                    int i12 = size;
                    long j11 = itemsPersistentIDs.get().get(j10);
                    if (Long.parseLong(strValueOf) == 0) {
                        strValueOf = String.valueOf(j11);
                    }
                    rVar.b(true, strValueOf, j11);
                    arrayList2.add(strValueOf);
                    arrayList3.add(Long.valueOf(j11));
                    if (!z10 && !zIsSmart) {
                        arrayList.add(Long.valueOf(int64VectorPtr.get().get(j10)));
                    }
                    i11++;
                    playlistItemPersistentIDs = int64VectorPtr;
                    size = i12;
                }
                playlistItemPersistentIDs.deallocate();
                itemsPersistentIDs.deallocate();
                itemsSubscriptionStoreIDs.deallocate();
                int iMin = Math.min(arrayList2.size(), i10);
                for (int i13 = 0; i13 < iMin; i13++) {
                    arrayList4.add(svQueryResults.getItemAtIndex(i13));
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return new b(arrayList2, arrayList3, arrayList, arrayList4, rVar);
    }
}
