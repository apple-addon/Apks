package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B extends V<SVMediaError> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f7212i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7215h;

    public B(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, M6.d dVar, int i10, com.apple.android.medialibrary.library.a aVar, int i11) {
        super(i11, "B", aVar);
        this.f7213f = sVMediaLibraryPtr;
        this.f7214g = dVar;
        this.f7215h = i10;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorRemoveItemFromPlaylist = this.f7213f.get().removeItemFromPlaylist(this.f7214g.f12307a, this.f7215h);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorRemoveItemFromPlaylist.errorCode());
        mediaErrorRemoveItemFromPlaylist.deallocate();
        r(oVar, sVMediaError, null);
    }
}
