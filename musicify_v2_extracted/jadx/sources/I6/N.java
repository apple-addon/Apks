package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7255g;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorUpdateEntitiesMetadata = this.f7254f.get().updateEntitiesMetadata(this.f7255g);
        SVMediaError sVMediaError = new SVMediaError(mediaErrorUpdateEntitiesMetadata.errorCode());
        mediaErrorUpdateEntitiesMetadata.deallocate();
        r(oVar, sVMediaError, null);
    }
}
