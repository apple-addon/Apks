package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n<Boolean> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N6.g f3914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3915g;

    @Override // F6.n
    public final void t(p522zh.o<? super Boolean> oVar) {
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI = this.f3914f.i();
        Boolean boolValueOf = Boolean.valueOf(this.f3915g.get().isEmpty(sVMediaLibraryQueryParamsPtrI));
        sVMediaLibraryQueryParamsPtrI.deallocate();
        r(oVar, boolValueOf, null);
    }
}
