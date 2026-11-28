package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;

/* JADX INFO: renamed from: I6.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1308d extends V<SVMediaError> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7282k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CollectionItemView f7286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f7287j;

    public C1308d(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, boolean z10, CollectionItemView collectionItemView, com.apple.android.medialibrary.library.a aVar, int i10, String str) {
        super(i10, "d", aVar);
        this.f7283f = sVMediaLibraryPtr;
        this.f7284g = dVar;
        this.f7285h = z10;
        this.f7286i = collectionItemView;
        this.f7287j = str;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f7283f.get();
        SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr = this.f7284g.f12307a;
        LookupItem.LookupItemPtr lookupItemPtrA = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(this.f7286i);
        String str = this.f7287j;
        if (str == null) {
            str = "";
        }
        MediaErr.MediaError mediaErrorAddItemToPlaylist = sVMediaLibraryNative.addItemToPlaylist(sVItemInfoNativePtr, lookupItemPtrA, str, this.f7285h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddItemToPlaylist.errorCode());
        mediaErrorAddItemToPlaylist.deallocate();
        r(oVar, sVMediaError, null);
    }
}
