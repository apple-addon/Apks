package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p1000zh.InterfaceC25929o;
import p136G6.InterfaceC1568g;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2293f extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f7367k = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7368f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7369g;

    /* JADX INFO: renamed from: h */
    public final boolean f7370h;

    /* JADX INFO: renamed from: i */
    public final List<CollectionItemView> f7371i;

    /* JADX INFO: renamed from: j */
    public final String f7372j;

    public C2293f(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, List list, InterfaceC1568g interfaceC1568g, int i10, String str) {
        super(i10, "f", interfaceC1568g);
        this.f7368f = sVMediaLibraryPtr;
        this.f7369g = c3651d;
        this.f7370h = true;
        this.f7371i = list;
        this.f7372j = str;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        List<CollectionItemView> list = this.f7371i;
        int size = list.size();
        LookupItem.LookupItemPtr[] lookupItemPtrArr = new LookupItem.LookupItemPtr[size];
        Iterator<CollectionItemView> it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            lookupItemPtrArr[i10] = C10492a.m15057a(it.next());
            i10++;
        }
        LookupItem.LookupItemPtrVector lookupItemPtrVector = new LookupItem.LookupItemPtrVector((LookupItem.LookupItemPtr[]) Arrays.copyOf(lookupItemPtrArr, size));
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f7368f.get();
        SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.f7369g.f12459a;
        String str = this.f7372j;
        if (str == null) {
            str = "";
        }
        MediaErr.MediaError mediaErrorAddItemsToPlaylist = sVMediaLibraryNative.addItemsToPlaylist(sVItemInfoNativePtr, lookupItemPtrVector, str, this.f7370h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddItemsToPlaylist.errorCode());
        mediaErrorAddItemsToPlaylist.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
