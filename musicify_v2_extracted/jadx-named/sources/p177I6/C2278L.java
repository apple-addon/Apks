package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.music.model.CollectionItemView;
import java.util.Iterator;
import java.util.List;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2278L extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f7319j = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7320f;

    /* JADX INFO: renamed from: g */
    public final List<C3651d> f7321g;

    /* JADX INFO: renamed from: h */
    public final List<CollectionItemView> f7322h;

    /* JADX INFO: renamed from: i */
    public final boolean f7323i;

    public C2278L(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, List list, List list2, C10503a c10503a, int i10) {
        super(i10, "L", c10503a);
        this.f7320f = sVMediaLibraryPtr;
        this.f7321g = list;
        this.f7322h = list2;
        this.f7323i = true;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector();
        Iterator<C3651d> it = this.f7321g.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12459a);
        }
        Iterator<CollectionItemView> it2 = this.f7322h.iterator();
        while (it2.hasNext()) {
            lookupItemPtrVector.put(C10492a.m15057a(it2.next()));
        }
        MediaChangeRequestResult.ChangeRequestResult entitiesLikeState = this.f7320f.get().setEntitiesLikeState(itemInfoVectorNative, lookupItemPtrVector, this.f7323i);
        C10516c c10516c = new C10516c(entitiesLikeState);
        entitiesLikeState.deallocate();
        m1455r(interfaceC25929o, c10516c, null);
    }
}
