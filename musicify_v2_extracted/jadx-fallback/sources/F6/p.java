package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends F6.n<com.apple.android.medialibrary.results.n> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f3947i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3948f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f3949g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N6.g f3950h;

    public p(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, java.lang.String r3, N6.g r4, com.apple.android.medialibrary.library.a r5, int r6) {
            r1 = this;
            java.lang.String r0 = "p"
            r1.<init>(r6, r0, r5)
            r1.f3948f = r2
            r1.f3949g = r3
            r1.f3950h = r4
            return
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.n> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f3948f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            N6.g r1 = r3.f3950h
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r1 = r1.i()
            java.lang.String r2 = r3.f3949g
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r0 = r0.searchForPlaylistItemsWithPattern(r2, r1)
            r0.size()
            com.apple.android.medialibrary.results.n r1 = new com.apple.android.medialibrary.results.n
            r1.<init>()
            r1.f37832b = r0
            r1.f37831a = r2
            r0 = 0
            r3.r(r4, r1, r0)
            return
    }
}
