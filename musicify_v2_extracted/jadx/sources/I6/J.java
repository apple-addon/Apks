package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J extends V<SVMediaError> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f7239h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7241g;

    public J(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar) {
        super(i10, "J", aVar);
        this.f7240f = sVMediaLibraryPtr;
        this.f7241g = dVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorSyncPlaylistToCloud = this.f7240f.get().syncPlaylistToCloud(this.f7241g.f12307a);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorSyncPlaylistToCloud.errorCode());
        mediaErrorSyncPlaylistToCloud.deallocate();
        r(oVar, sVMediaError, null);
    }
}
