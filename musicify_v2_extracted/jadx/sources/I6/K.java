package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K extends V<SVMediaError> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f7242h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7244g;

    public K(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar) {
        super(i10, "K", aVar);
        this.f7243f = sVMediaLibraryPtr;
        this.f7244g = dVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        SVMediaError sVMediaError;
        MediaErr.MediaError mediaErrorUpdateAlbumItemsAvailability = this.f7243f.get().updateAlbumItemsAvailability(this.f7244g.f12307a);
        if (mediaErrorUpdateAlbumItemsAvailability != null) {
            int iErrorCode = mediaErrorUpdateAlbumItemsAvailability.errorCode();
            mediaErrorUpdateAlbumItemsAvailability.deallocate();
            sVMediaError = new SVMediaError(iErrorCode);
        } else {
            sVMediaError = new SVMediaError();
        }
        r(oVar, sVMediaError, null);
    }
}
