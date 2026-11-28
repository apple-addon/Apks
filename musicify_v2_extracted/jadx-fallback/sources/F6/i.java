package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends F6.n<com.apple.android.medialibrary.library.MediaLibrary.a> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f3930g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3931f;

    public i(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, com.apple.android.medialibrary.library.a r3, int r4) {
            r1 = this;
            java.lang.String r0 = "i"
            r1.<init>(r4, r0, r3)
            r1.f3931f = r2
            return
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.library.MediaLibrary.a> r3) {
            r2 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r2.f3931f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            int r0 = r0.getAddToFavoritesBehavior()
            com.apple.android.medialibrary.library.MediaLibrary$a r0 = com.apple.android.medialibrary.library.MediaLibrary.a.a(r0)
            r1 = 0
            r2.r(r3, r0, r1)
            return
    }
}
