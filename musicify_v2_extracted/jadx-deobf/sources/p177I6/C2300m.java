package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import p093E5.C1000b;
import p094E6.C1002a;
import p1000zh.InterfaceC25929o;
import p136G6.C1569h;
import p136G6.C1570i;
import p136G6.C1571j;
import p259M6.C3651d;
import p270Mh.C3750d;
import p270Mh.C3752f;
import p270Mh.C3753g;
import p311Oh.C4507d;
import p311Oh.C4518o;
import p475Wh.C7482a;

/* JADX INFO: renamed from: I6.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2300m extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: f */
    public SVMediaLibrary.SVMediaLibraryPtr f7403f;

    /* JADX INFO: renamed from: g */
    public ArrayList f7404g;

    /* JADX INFO: renamed from: v */
    public static C3753g m3640v(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, ArrayList arrayList, C10503a c10503a, C1002a c1002a, C1000b c1000b) {
        C2300m c2300m = new C2300m(((AtomicInteger) c1000b.f3199a).getAndIncrement(), "m", c10503a);
        c2300m.f7403f = sVMediaLibraryPtr;
        c2300m.f7404g = arrayList;
        C4518o c4518o = C7482a.f25397a;
        return new C3753g(new C3750d(new C3752f(c2300m.m32296l(new C4507d(AbstractC2287V.f7345e)), new C1570i(c2300m, c1002a)), new C1569h(c2300m, c1002a)), new C1571j(c2300m, c1002a));
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f7403f;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        ArrayList arrayList = this.f7404g;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                itemInfoVectorNative.pushBack(C3651d.m5646a((CollectionItemView) it.next()).f12459a);
            }
        }
        MediaErr.MediaError mediaErrorClearDownloadedItems = sVMediaLibraryPtr.get().clearDownloadedItems(itemInfoVectorNative);
        itemInfoVectorNative.deallocate();
        SVMediaError sVMediaError = new SVMediaError(mediaErrorClearDownloadedItems.errorCode());
        mediaErrorClearDownloadedItems.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
