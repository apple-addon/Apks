package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7368k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M6.d f7371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f7372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f7373j;

    public z(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, M6.d r3, M6.d r4, java.lang.String r5, java.lang.String r6, com.apple.android.medialibrary.library.a r7, int r8) {
            r1 = this;
            java.lang.String r0 = "z"
            r1.<init>(r8, r0, r7)
            r1.f7369f = r2
            r1.f7370g = r3
            r1.f7371h = r4
            r1.f7372i = r5
            r1.f7373j = r6
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r6) {
            r5 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r5.f7369f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            M6.d r1 = r5.f7370g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            M6.d r2 = r5.f7371h
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = r2.f12307a
            java.lang.String r3 = r5.f7372i
            java.lang.String r4 = r5.f7373j
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.reactionToPlaylistItem(r1, r2, r3, r4)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r5.r(r6, r1, r0)
            return
    }
}
