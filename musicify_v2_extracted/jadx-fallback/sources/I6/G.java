package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f7230h = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.MediaLibrary.a f7232g;

    public G(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, com.apple.android.medialibrary.library.MediaLibrary.a r3, com.apple.android.medialibrary.library.a r4, int r5) {
            r1 = this;
            java.lang.String r0 = "SetAddToFavoritesBehavior"
            r1.<init>(r5, r0, r4)
            r1.f7231f = r2
            r1.f7232g = r3
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r3) {
            r2 = this;
            com.apple.android.medialibrary.library.MediaLibrary$a r0 = r2.f7232g
            r0.ordinal()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r2.f7231f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            int r0 = r0.ordinal()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult$ChangeRequestResult r0 = r1.setAddToFavoritesBehavior(r0)
            com.apple.android.medialibrary.results.c r1 = new com.apple.android.medialibrary.results.c
            r1.<init>(r0)
            r0 = 0
            r2.r(r3, r1, r0)
            return
    }
}
