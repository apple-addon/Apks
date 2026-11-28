package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends n<MediaLibrary.a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3930g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f3931f;

    public i(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, com.apple.android.medialibrary.library.a aVar, int i10) {
        super(i10, "i", aVar);
        this.f3931f = sVMediaLibraryPtr;
    }

    @Override // F6.n
    public final void t(p522zh.o<? super MediaLibrary.a> oVar) {
        r(oVar, MediaLibrary.a.a(this.f3931f.get().getAddToFavoritesBehavior()), null);
    }
}
