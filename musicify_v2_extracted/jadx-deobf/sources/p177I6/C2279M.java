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

/* JADX INFO: renamed from: I6.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2279M extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f7324i = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7325f;

    /* JADX INFO: renamed from: g */
    public final List<C3651d> f7326g;

    /* JADX INFO: renamed from: h */
    public final List<CollectionItemView> f7327h;

    public C2279M(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, List list, List list2, C10503a c10503a, int i10) {
        super(i10, "M", c10503a);
        this.f7325f = sVMediaLibraryPtr;
        this.f7326g = list;
        this.f7327h = list2;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector();
        Iterator<C3651d> it = this.f7326g.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(it.next().f12459a);
        }
        Iterator<CollectionItemView> it2 = this.f7327h.iterator();
        while (it2.hasNext()) {
            lookupItemPtrVector.put(C10492a.m15057a(it2.next()));
        }
        MediaChangeRequestResult.ChangeRequestResult pinState = this.f7325f.get().setPinState(itemInfoVectorNative, lookupItemPtrVector);
        C10516c c10516c = new C10516c(pinState);
        pinState.deallocate();
        m1455r(interfaceC25929o, c10516c, null);
    }
}
