package I6;

import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: renamed from: I6.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1322s extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7342f;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        MediaErr.MediaError mediaErrorFlushPendingChanges = this.f7342f.get().flushPendingChanges();
        SVMediaError sVMediaError = new SVMediaError(mediaErrorFlushPendingChanges.errorCode());
        mediaErrorFlushPendingChanges.deallocate();
        r(oVar, sVMediaError, null);
    }
}
