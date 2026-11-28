package p177I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.SVMediaError;
import p1000zh.InterfaceC25929o;
import p259M6.C3651d;

/* JADX INFO: renamed from: I6.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2277K extends AbstractC2287V<SVMediaError> {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int f7316h = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f7317f;

    /* JADX INFO: renamed from: g */
    public final C3651d f7318g;

    public C2277K(int i10, C3651d c3651d, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, C10503a c10503a) {
        super(i10, "K", c10503a);
        this.f7317f = sVMediaLibraryPtr;
        this.f7318g = c3651d;
    }

    @Override // p177I6.AbstractC2287V
    /* JADX INFO: renamed from: u */
    public final void mo3634u(InterfaceC25929o<? super SVMediaError> interfaceC25929o) {
        SVMediaError sVMediaError;
        MediaErr.MediaError mediaErrorUpdateAlbumItemsAvailability = this.f7317f.get().updateAlbumItemsAvailability(this.f7318g.f12459a);
        if (mediaErrorUpdateAlbumItemsAvailability != null) {
            int iErrorCode = mediaErrorUpdateAlbumItemsAvailability.errorCode();
            mediaErrorUpdateAlbumItemsAvailability.deallocate();
            sVMediaError = new SVMediaError(iErrorCode);
        } else {
            sVMediaError = new SVMediaError();
        }
        m1455r(interfaceC25929o, sVMediaError, null);
    }
}
