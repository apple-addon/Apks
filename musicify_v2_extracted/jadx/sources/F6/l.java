package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends n<Long> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N6.f f3936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3937g;

    @Override // F6.n
    public final void t(p522zh.o<? super Long> oVar) {
        N6.f fVar = this.f3936f;
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI = fVar.i();
        Long lValueOf = Long.valueOf(this.f3937g.get().queryTotalDownloadedSpace(fVar.i()));
        sVMediaLibraryQueryParamsPtrI.deallocate();
        r(oVar, lValueOf, null);
    }
}
