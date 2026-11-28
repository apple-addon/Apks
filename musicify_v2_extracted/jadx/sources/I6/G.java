package I6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f7230h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f7231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediaLibrary.a f7232g;

    public G(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, MediaLibrary.a aVar, com.apple.android.medialibrary.library.a aVar2, int i10) {
        super(i10, "SetAddToFavoritesBehavior", aVar2);
        this.f7231f = sVMediaLibraryPtr;
        this.f7232g = aVar;
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        MediaLibrary.a aVar = this.f7232g;
        aVar.ordinal();
        Objects.toString(aVar);
        r(oVar, new com.apple.android.medialibrary.results.c(this.f7231f.get().setAddToFavoritesBehavior(aVar.ordinal())), null);
    }
}
