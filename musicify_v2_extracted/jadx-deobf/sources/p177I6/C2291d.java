package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.C10492a;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2291d extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f7357k = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7358f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7359g;

    /* JADX INFO: renamed from: h */
    public final boolean f7360h;

    /* JADX INFO: renamed from: i */
    public final CollectionItemView f7361i;

    /* JADX INFO: renamed from: j */
    public final String f7362j;

    public C2291d(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C3651d c3651d, boolean z10, CollectionItemView collectionItemView, C10503a c10503a, int i10, String str) {
        super(i10, "d", c10503a);
        this.f7358f = sVMediaLibraryPtr;
        this.f7359g = c3651d;
        this.f7360h = z10;
        this.f7361i = collectionItemView;
        this.f7362j = str;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f7358f.get();
        SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.f7359g.f12459a;
        LookupItem.LookupItemPtr lookupItemPtrM15057a = C10492a.m15057a(this.f7361i);
        String str = this.f7362j;
        if (str == null) {
            str = "";
        }
        MediaErr.MediaError mediaErrorAddItemToPlaylist = sVMediaLibraryNative.addItemToPlaylist(sVItemInfoNativePtr, lookupItemPtrM15057a, str, this.f7360h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddItemToPlaylist.errorCode());
        mediaErrorAddItemToPlaylist.deallocate();
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
