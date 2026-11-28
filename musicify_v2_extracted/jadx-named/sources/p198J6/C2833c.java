package p198J6;

import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVPlaylistItemsQueryResults;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Playlist;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: J6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2833c {

    /* JADX INFO: renamed from: a */
    public static final C2833c f9289a = new C2833c();

    /* JADX INFO: renamed from: a */
    public final synchronized C2832b m4685a(AbstractC10525l svQueryResults, int i10, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        C2848r c2848r;
        SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsNative sVPlaylistItemsQueryResultsNative;
        try {
            C19981l.m26525g(svQueryResults, "svQueryResults");
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            c2848r = new C2848r();
            if (!svQueryResults.m15162h()) {
                SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef sVPlaylistItemsQueryResultsSRefCreate = SVPlaylistItemsQueryResults.SVPlaylistItemsQueryResultsSRef.create(svQueryResults.f38421b);
                Int64Vector.Int64VectorPtr playlistItemPersistentIDs = (sVPlaylistItemsQueryResultsSRefCreate == null || (sVPlaylistItemsQueryResultsNative = sVPlaylistItemsQueryResultsSRefCreate.get()) == null) ? null : sVPlaylistItemsQueryResultsNative.getPlaylistItemPersistentIDs();
                Int64Vector.Int64VectorPtr itemsPersistentIDs = svQueryResults.f38421b.get().getItemsPersistentIDs();
                C19981l.m26524f(itemsPersistentIDs, "getItemsPersistentIDs(...)");
                Int64Vector.Int64VectorPtr itemsSubscriptionStoreIDs = svQueryResults.f38421b.get().getItemsSubscriptionStoreIDs();
                C19981l.m26524f(itemsSubscriptionStoreIDs, "getItemsSubscriptionStoreIDs(...)");
                C10517d c10517d = svQueryResults instanceof C10517d ? (C10517d) svQueryResults : null;
                CollectionItemView collectionItemView = c10517d != null ? c10517d.f38413f : null;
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
                    c2848r.m4698b(true, strValueOf, j11);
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
        return new C2832b(arrayList2, arrayList3, arrayList, arrayList4, c2848r);
    }
}
