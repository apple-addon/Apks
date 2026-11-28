package I6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends V<SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f7364f;

    @Override // I6.V
    public final void u(p522zh.o<? super SVMediaError> oVar) {
        r(oVar, new SVMediaError(this.f7364f.get().lookupAndRefreshCatalogItemsInLibrary().errorCode()), null);
    }
}
