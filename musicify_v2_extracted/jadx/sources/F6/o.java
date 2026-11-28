package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends n<com.apple.android.medialibrary.results.n> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3942j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SVMediaLibrary.SVMediaLibraryPtr f3943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N6.g f3945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MediaLibrary.e f3946i;

    public o(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, String str, N6.g gVar, com.apple.android.medialibrary.library.a aVar, int i10, MediaLibrary.e eVar) {
        super(i10, "o", aVar);
        this.f3943f = sVMediaLibraryPtr;
        this.f3944g = str;
        this.f3945h = gVar;
        this.f3946i = eVar;
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.n> oVar) {
        G6.g gVar = this.f3940c;
        String str = this.f3944g;
        MediaLibrary.e eVar = this.f3946i;
        try {
            SVQueryResultsNativeVector sVQueryResultsNativeVectorSearchForPattern = this.f3943f.get().searchForPattern(str, eVar.e(), this.f3945h.i());
            if (sVQueryResultsNativeVectorSearchForPattern == null) {
                MediaLibrary.MediaLibraryState mediaLibraryStateState = gVar.state();
                Objects.toString(eVar);
                Objects.toString(mediaLibraryStateState);
                oVar.onError(new A6.b("searchForPattern returned null vector"));
                return;
            }
            sVQueryResultsNativeVectorSearchForPattern.size();
            com.apple.android.medialibrary.results.n nVar = new com.apple.android.medialibrary.results.n();
            nVar.f37832b = sVQueryResultsNativeVectorSearchForPattern;
            nVar.f37831a = str;
            r(oVar, nVar, null);
        } catch (Throwable th2) {
            MediaLibrary.MediaLibraryState mediaLibraryStateState2 = gVar.state();
            Objects.toString(eVar);
            Objects.toString(mediaLibraryStateState2);
            oVar.onError(new A6.b(A.b.e("searchForPattern failed: ", th2.getMessage())));
        }
    }
}
