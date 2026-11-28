package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: I6.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1317m extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f7328g;

    public static Mh.g v(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, ArrayList arrayList, com.apple.android.medialibrary.library.a aVar, E6.a aVar2, E5.b bVar) {
        C1317m c1317m = new C1317m(((AtomicInteger) bVar.f3194a).getAndIncrement(), "m", aVar);
        c1317m.f7327f = sVMediaLibraryPtr;
        c1317m.f7328g = arrayList;
        Oh.o oVar = Wh.a.f25060a;
        return new Mh.g(new Mh.d(new Mh.f(c1317m.l(new Oh.d(V.f7270e)), new G6.i(c1317m, aVar2)), new G6.h(c1317m, aVar2)), new G6.j(c1317m, aVar2));
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f7327f;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        ArrayList arrayList = this.f7328g;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                itemInfoVectorNative.pushBack(M6.d.a((CollectionItemView) it.next()).f12307a);
            }
        }
        MediaErr.MediaError mediaErrorClearDownloadedItems = sVMediaLibraryPtr.get().clearDownloadedItems(itemInfoVectorNative);
        itemInfoVectorNative.deallocate();
        SVMediaError sVMediaError = new SVMediaError(mediaErrorClearDownloadedItems.errorCode());
        mediaErrorClearDownloadedItems.deallocate();
        r(oVar, sVMediaError, null);
    }
}
