package I6;

/* JADX INFO: renamed from: I6.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1308d extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7282k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f7286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f7287j;

    public C1308d(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, M6.d r3, boolean r4, com.apple.android.music.model.CollectionItemView r5, com.apple.android.medialibrary.library.a r6, int r7, java.lang.String r8) {
            r1 = this;
            java.lang.String r0 = "d"
            r1.<init>(r7, r0, r6)
            r1.f7283f = r2
            r1.f7284g = r3
            r1.f7285h = r4
            r1.f7286i = r5
            r1.f7287j = r8
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r6) {
            r5 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r5.f7283f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            M6.d r1 = r5.f7284g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            com.apple.android.music.model.CollectionItemView r2 = r5.f7286i
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r2 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r2)
            java.lang.String r3 = r5.f7287j
            if (r3 != 0) goto L16
            java.lang.String r3 = ""
        L16:
            boolean r4 = r5.f7285h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.addItemToPlaylist(r1, r2, r3, r4)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r5.r(r6, r1, r0)
            return
    }
}
