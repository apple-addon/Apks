package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;
import p1000zh.InterfaceC25929o;

/* JADX INFO: renamed from: I6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2292e extends AbstractC2287V<C10516c> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7363f;

    /* JADX INFO: renamed from: g */
    public ArrayList f7364g;

    /* JADX INFO: renamed from: h */
    public boolean f7365h;

    /* JADX INFO: renamed from: i */
    public AddToLibraryCallback f7366i;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super C10516c> interfaceC25929o) {
        ArrayList arrayList = this.f7364g;
        int size = arrayList.size();
        LookupItem.LookupItemPtr[] lookupItemPtrArr = new LookupItem.LookupItemPtr[size];
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            lookupItemPtrArr[i10] = C10492a.m15057a((CollectionItemView) it.next());
            i10++;
        }
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector(lookupItemPtrArr);
        this.f7366i = new AddToLibraryCallback(interfaceC25929o, this.f7347d, this.f7346c);
        this.f7363f.get().addItemsToLibrary(lookupItemPtrVector, this.f7365h, this.f7366i);
        lookupItemPtrVector.deallocate();
        for (int i11 = 0; i11 < size; i11++) {
            lookupItemPtrArr[i11].deallocate();
        }
        this.f7366i.deallocate();
        this.f7366i = null;
    }
}
