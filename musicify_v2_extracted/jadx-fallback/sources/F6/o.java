package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends F6.n<com.apple.android.medialibrary.results.n> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3942j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3943f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f3944g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N6.g f3945h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.MediaLibrary.e f3946i;

    public o(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, java.lang.String r3, N6.g r4, com.apple.android.medialibrary.library.a r5, int r6, com.apple.android.medialibrary.library.MediaLibrary.e r7) {
            r1 = this;
            java.lang.String r0 = "o"
            r1.<init>(r6, r0, r5)
            r1.f3943f = r2
            r1.f3944g = r3
            r1.f3945h = r4
            r1.f3946i = r7
            return
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.n> r7) {
            r6 = this;
            G6.g r0 = r6.f3940c
            java.lang.String r1 = r6.f3944g
            com.apple.android.medialibrary.library.MediaLibrary$e r2 = r6.f3946i
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r3 = r6.f3943f     // Catch: java.lang.Throwable -> L42
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r3 = r3.get()     // Catch: java.lang.Throwable -> L42
            int r4 = r2.e()     // Catch: java.lang.Throwable -> L42
            N6.g r5 = r6.f3945h     // Catch: java.lang.Throwable -> L42
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r5 = r5.i()     // Catch: java.lang.Throwable -> L42
            com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNativeVector r3 = r3.searchForPattern(r1, r4, r5)     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L31
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r6 = r0.state()
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r6)
            A6.b r6 = new A6.b
            java.lang.String r0 = "searchForPattern returned null vector"
            r6.<init>(r0)
            r7.onError(r6)
            return
        L31:
            r3.size()
            com.apple.android.medialibrary.results.n r0 = new com.apple.android.medialibrary.results.n
            r0.<init>()
            r0.f37832b = r3
            r0.f37831a = r1
            r1 = 0
            r6.r(r7, r0, r1)
            return
        L42:
            r6 = move-exception
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r0.state()
            java.util.Objects.toString(r2)
            java.util.Objects.toString(r0)
            A6.b r0 = new A6.b
            java.lang.String r6 = r6.getMessage()
            java.lang.String r1 = "searchForPattern failed: "
            java.lang.String r6 = A.b.e(r1, r6)
            r0.<init>(r6)
            r7.onError(r0)
            return
    }
}
