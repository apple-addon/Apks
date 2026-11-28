package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.music.model.CollectionItemView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f7245j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<M6.d> f7247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<CollectionItemView> f7248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7249i;

    public L(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, List list, List list2, com.apple.android.medialibrary.library.a aVar, int i10) {
        super(i10, "L", aVar);
        this.f7246f = sVMediaLibraryPtr;
        this.f7247g = list;
        this.f7248h = list2;
        this.f7249i = true;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector();
        Iterator<M6.d> it = this.f7247g.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12307a);
        }
        Iterator<CollectionItemView> it2 = this.f7248h.iterator();
        while (it2.hasNext()) {
            lookupItemPtrVector.put(com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(it2.next()));
        }
        MediaChangeRequestResult.ChangeRequestResult entitiesLikeState = this.f7246f.get().setEntitiesLikeState(itemInfoVectorNative, lookupItemPtrVector, this.f7249i);
        com.apple.android.medialibrary.results.c cVar = new com.apple.android.medialibrary.results.c(entitiesLikeState);
        entitiesLikeState.deallocate();
        r(oVar, cVar, null);
    }
}
