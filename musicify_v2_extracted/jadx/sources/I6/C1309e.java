package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.AddToLibraryCallback;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: I6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1309e extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f7289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AddToLibraryCallback f7291i;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        ArrayList arrayList = this.f7289g;
        int size = arrayList.size();
        LookupItem.LookupItemPtr[] lookupItemPtrArr = new LookupItem.LookupItemPtr[size];
        Iterator it = arrayList.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            lookupItemPtrArr[i10] = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a((CollectionItemView) it.next());
            i10++;
        }
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector(lookupItemPtrArr);
        this.f7291i = new AddToLibraryCallback(oVar, this.f7272d, this.f7271c);
        this.f7288f.get().addItemsToLibrary(lookupItemPtrVector, this.f7290h, this.f7291i);
        lookupItemPtrVector.deallocate();
        for (int i11 = 0; i11 < size; i11++) {
            lookupItemPtrArr[i11].deallocate();
        }
        this.f7291i.deallocate();
        this.f7291i = null;
    }
}
