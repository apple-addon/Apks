package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends n<MediaLibrary.b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3932f;

    @Override // F6.n
    public final void t(p522zh.o<? super MediaLibrary.b> oVar) {
        r(oVar, MediaLibrary.b.a(this.f3932f.get().getAddToPlaylistBehavior()), null);
    }
}
