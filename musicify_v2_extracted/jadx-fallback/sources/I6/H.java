package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.library.MediaLibrary.b f7234g;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r3) {
            r2 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r2.f7233f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = r2.f7234g
            int r1 = r1.e()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult$ChangeRequestResult r0 = r0.setAddToPlaylistBehavior(r1)
            com.apple.android.medialibrary.results.c r1 = new com.apple.android.medialibrary.results.c
            r1.<init>(r0)
            r0 = 0
            r2.r(r3, r1, r0)
            return
    }
}
