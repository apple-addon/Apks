package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends F6.n<java.lang.Long> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N6.f f3936f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3937g;

    @Override // F6.n
    public final void t(p522zh.o<? super java.lang.Long> r5) {
            r4 = this;
            N6.f r0 = r4.f3936f
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r1 = r0.i()
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r4.f3937g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r2 = r2.get()
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = r0.i()
            long r2 = r2.queryTotalDownloadedSpace(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r1.deallocate()
            r1 = 0
            r4.r(r5, r0, r1)
            return
    }
}
