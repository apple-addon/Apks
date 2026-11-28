package I6;

import com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback;
import com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;
import java.io.File;

/* JADX INFO: renamed from: I6.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1320p extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.download.b f7334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public UpdateLibraryOperationCallback f7335h;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        com.apple.android.music.download.b bVar = this.f7334g;
        File fileD = bVar.d();
        String str = (fileD == null || !fileD.isDirectory()) ? "" : (String) bVar.e(false).first;
        this.f7335h = new UpdateLibraryOperationCallback(new Ea.m(this, 3));
        SVMediaError sVMediaError = new SVMediaError(SVMediaError.a.NoError);
        if (!str.isEmpty()) {
            MediaErr.MediaError mediaErrorDeorphanLibraryItems = this.f7333f.get().deorphanLibraryItems(str, true, this.f7335h);
            sVMediaError = new SVMediaError(mediaErrorDeorphanLibraryItems.errorCode());
            mediaErrorDeorphanLibraryItems.deallocate();
        }
        r(oVar, sVMediaError, null);
        this.f7335h.deallocate();
    }
}
