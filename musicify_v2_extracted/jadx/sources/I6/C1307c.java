package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: I6.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1307c extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f7280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7281h;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        Iterator it = this.f7280g.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(((M6.d) it.next()).f12307a);
        }
        MediaErr.MediaError mediaErrorAddStoreItemToLibrary = this.f7279f.get().addStoreItemToLibrary(itemInfoVectorNative, this.f7281h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddStoreItemToLibrary.errorCode());
        mediaErrorAddStoreItemToLibrary.deallocate();
        itemInfoVectorNative.deallocate();
        r(oVar, sVMediaError, null);
    }
}
