package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7265g;

    @Override // I6.V
    public final boolean t() {
        return this.f7271c.z();
    }

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        SVMediaError sVMediaError = new SVMediaError();
        MediaErr.MediaError mediaErrorIncrementPlayCount = this.f7264f.get().incrementPlayCount(this.f7265g.f12307a);
        if (mediaErrorIncrementPlayCount != null) {
            sVMediaError = new SVMediaError(mediaErrorIncrementPlayCount.errorCode());
            mediaErrorIncrementPlayCount.deallocate();
        }
        r(oVar, sVMediaError, null);
    }
}
