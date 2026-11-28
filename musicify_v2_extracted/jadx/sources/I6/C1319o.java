package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import java.util.Objects;

/* JADX INFO: renamed from: I6.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1319o extends V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7332h;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> oVar) {
        MediaChangeRequestResult.ChangeRequestResult changeRequestResultDeleteFromLibrary = this.f7330f.get().deleteFromLibrary(this.f7331g.f12307a, this.f7332h);
        changeRequestResultDeleteFromLibrary.getCloudCommandID();
        Objects.toString(changeRequestResultDeleteFromLibrary.getMediaError());
        r(oVar, new com.apple.android.medialibrary.results.c(changeRequestResultDeleteFromLibrary), null);
    }
}
