package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends F6.n<java.lang.Boolean> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N6.g f3914f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3915g;

    @Override // F6.n
    public final void t(p522zh.o<? super java.lang.Boolean> r3) {
            r2 = this;
            N6.g r0 = r2.f3914f
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = r0.i()
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r2.f3915g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            boolean r1 = r1.isEmpty(r0)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.deallocate()
            r0 = 0
            r2.r(r3, r1, r0)
            return
    }
}
