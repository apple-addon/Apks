package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: renamed from: I6.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1311g extends V<SVMediaError> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f7298i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f7301h;

    public C1311g(int i10, M6.d dVar, SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar, String str) {
        super(i10, "g", aVar);
        this.f7299f = sVMediaLibraryPtr;
        this.f7300g = dVar;
        this.f7301h = str;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorAddArtworkRecipeToPlaylist = this.f7299f.get().addArtworkRecipeToPlaylist(this.f7300g.f12307a, this.f7301h, false);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorAddArtworkRecipeToPlaylist.errorCode());
        mediaErrorAddArtworkRecipeToPlaylist.deallocate();
        r(oVar, sVMediaError, null);
    }
}
