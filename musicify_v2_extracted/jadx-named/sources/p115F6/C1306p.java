package p115F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.C10527n;
import p1000zh.InterfaceC25929o;
import p280N6.InterfaceC3919g;

/* JADX INFO: renamed from: F6.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1306p extends AbstractC1304n<C10527n> {

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int f3960i = 0;

    /* JADX INFO: renamed from: f */
    public final SVMediaLibrary.SVMediaLibraryPtr f3961f;

    /* JADX INFO: renamed from: g */
    public final String f3962g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC3919g f3963h;

    public C1306p(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, String str, InterfaceC3919g interfaceC3919g, C10503a c10503a, int i10) {
        super(i10, "p", c10503a);
        this.f3961f = sVMediaLibraryPtr;
        this.f3962g = str;
        this.f3963h = interfaceC3919g;
    }

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super C10527n> interfaceC25929o) {
        SVMediaLibrary.SVMediaLibraryNative sVMediaLibraryNative = this.f3961f.get();
        SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrMo5988i = this.f3963h.mo5988i();
        String str = this.f3962g;
        SVQueryResultsNativeVector sVQueryResultsNativeVectorSearchForPlaylistItemsWithPattern = sVMediaLibraryNative.searchForPlaylistItemsWithPattern(str, sVMediaLibraryQueryParamsPtrMo5988i);
        sVQueryResultsNativeVectorSearchForPlaylistItemsWithPattern.size();
        C10527n c10527n = new C10527n();
        c10527n.f38427b = sVQueryResultsNativeVectorSearchForPlaylistItemsWithPattern;
        c10527n.f38426a = str;
        m1455r(interfaceC25929o, c10527n, null);
    }
}
