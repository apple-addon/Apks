package I6;

/* JADX INFO: renamed from: I6.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1315k extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f7319j = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7320f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7321g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f7322h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final N6.l.b f7323i;

    public C1315k(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, M6.d r3, int r4, N6.l.b r5, com.apple.android.medialibrary.library.a r6, int r7) {
            r1 = this;
            java.lang.String r0 = "ChangePlistSortDesc"
            r1.<init>(r7, r0, r6)
            r1.f7320f = r2
            r1.f7321g = r3
            r1.f7322h = r4
            r1.f7323i = r5
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r5) {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r4.f7320f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            M6.d r1 = r4.f7321g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            N6.l$b r2 = r4.f7323i
            int r2 = r2.ordinal()
            int r3 = r4.f7322h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.changePlaylistSortDescriptor(r1, r3, r2)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r4.r(r5, r1, r0)
            return
    }
}
