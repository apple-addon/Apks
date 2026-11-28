package F6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j extends F6.n<com.apple.android.medialibrary.library.MediaLibrary.b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f3932f;

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.library.MediaLibrary.b> r3) {
            r2 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r2.f3932f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            int r0 = r0.getAddToPlaylistBehavior()
            com.apple.android.medialibrary.library.MediaLibrary$b r0 = com.apple.android.medialibrary.library.MediaLibrary.b.a(r0)
            r1 = 0
            r2.r(r3, r0, r1)
            return
    }
}
