package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends n<com.apple.android.medialibrary.results.n> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f3947i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f3948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N6.g f3950h;

    public p(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, String str, N6.g gVar, com.apple.android.medialibrary.library.a aVar, int i10) {
        super(i10, "p", aVar);
        this.f3948f = sVMediaLibraryPtr;
        this.f3949g = str;
        this.f3950h = gVar;
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.n> oVar) {
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f3948f.get();
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI = this.f3950h.i();
        String str = this.f3949g;
        SVQueryResultsNativeVector sVQueryResultsNativeVectorSearchForPlaylistItemsWithPattern = sVMediaLibraryNative.searchForPlaylistItemsWithPattern(str, sVMediaLibraryQueryParamsPtrI);
        sVQueryResultsNativeVectorSearchForPlaylistItemsWithPattern.size();
        com.apple.android.medialibrary.results.n nVar = new com.apple.android.medialibrary.results.n();
        nVar.f37832b = sVQueryResultsNativeVectorSearchForPlaylistItemsWithPattern;
        nVar.f37831a = str;
        r(oVar, nVar, null);
    }
}
