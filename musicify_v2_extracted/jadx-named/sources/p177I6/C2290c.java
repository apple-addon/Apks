package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.results.SVMediaError;
import java.util.ArrayList;
import java.util.Iterator;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2290c extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7354f;

    /* JADX INFO: renamed from: g */
    public ArrayList f7355g;

    /* JADX INFO: renamed from: h */
    public boolean f7356h;

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        Iterator it = this.f7355g.iterator();
        while (it.hasNext()) {
            itemInfoVectorNative.pushBack(((C3651d) it.next()).f12459a);
        }
        MediaErr.MediaError mediaErrorAddStoreItemToLibrary = this.f7354f.get().addStoreItemToLibrary(itemInfoVectorNative, this.f7356h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddStoreItemToLibrary.errorCode());
        mediaErrorAddStoreItemToLibrary.deallocate();
        itemInfoVectorNative.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
