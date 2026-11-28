package I6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MediaLibrary.b f7234g;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        r(oVar, new com.apple.android.medialibrary.results.c(this.f7233f.get().setAddToPlaylistBehavior(this.f7234g.e())), null);
    }
}
