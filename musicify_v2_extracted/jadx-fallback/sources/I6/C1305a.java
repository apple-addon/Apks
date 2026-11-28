package I6;

/* JADX INFO: renamed from: I6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1305a extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f7273i = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7275g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f7276h;

    public C1305a(int r2, M6.d r3, com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r4, com.apple.android.medialibrary.library.a r5, java.lang.String r6) {
            r1 = this;
            java.lang.String r0 = "a"
            r1.<init>(r2, r0, r5)
            r1.f7274f = r4
            r1.f7275g = r3
            r1.f7276h = r6
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f7274f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            M6.d r1 = r3.f7275g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            java.lang.String r2 = r3.f7276h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.addArtworkURLToPlaylist(r1, r2)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r3.r(r4, r1, r0)
            return
    }
}
