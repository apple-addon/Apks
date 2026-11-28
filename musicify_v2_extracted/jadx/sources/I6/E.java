package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static List<? extends CollectionItemView> f7225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static List<Long> f7226h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVPlaylistSessionNative.SVPlaylistSessionSRef f7227f;

    public E(SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef, com.apple.android.medialibrary.library.a aVar, int i10, List list, List list2) {
        super(i10, "E", aVar);
        this.f7227f = sVPlaylistSessionSRef;
        f7225g = list2;
        f7226h = list;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        LookupItem.LookupItemPtr lookupItemPtrA;
        List<Long> list = f7226h;
        if (list == null) {
            kotlin.jvm.internal.l.m("playlistItemPersistentIdsToSaveList");
            throw null;
        }
        boolean zIsEmpty = list.isEmpty();
        SVPlaylistSessionNative.SVPlaylistSessionSRef sVPlaylistSessionSRef = this.f7227f;
        if (zIsEmpty) {
            List<? extends CollectionItemView> list2 = f7225g;
            if (list2 == null) {
                kotlin.jvm.internal.l.m("playlistItemsToSaveList");
                throw null;
            }
            list2.size();
            ArrayList arrayList = new ArrayList();
            List<? extends CollectionItemView> list3 = f7225g;
            if (list3 == null) {
                kotlin.jvm.internal.l.m("playlistItemsToSaveList");
                throw null;
            }
            for (CollectionItemView collectionItemView : list3) {
                if (collectionItemView != null && (lookupItemPtrA = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(collectionItemView)) != null) {
                    arrayList.add(lookupItemPtrA);
                }
            }
            LookupItem.LookupItemPtr[] lookupItemPtrArr = (LookupItem.LookupItemPtr[]) arrayList.toArray(new LookupItem.LookupItemPtr[0]);
            LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, lookupItemPtrArr.length));
            sVPlaylistSessionSRef.get().setItemsToSave(lookupItemPtrVector);
            lookupItemPtrVector.deallocate();
            Iterator it = arrayList.iterator();
            kotlin.jvm.internal.l.f(it, "iterator(...)");
            while (it.hasNext()) {
                ((LookupItem.LookupItemPtr) it.next()).deallocate();
            }
        } else {
            List<Long> list4 = f7226h;
            if (list4 == null) {
                kotlin.jvm.internal.l.m("playlistItemPersistentIdsToSaveList");
                throw null;
            }
            sVPlaylistSessionSRef.get().setIdsToAdd(new Int64Vector.Int64VectorNative(list4), true);
        }
        System.currentTimeMillis();
        MediaChangeRequestResult.ChangeRequestResult changeRequestResultSave = sVPlaylistSessionSRef.get().save();
        System.currentTimeMillis();
        Thread.currentThread().getName();
        r(oVar, new com.apple.android.medialibrary.results.c(changeRequestResultSave), null);
    }
}
