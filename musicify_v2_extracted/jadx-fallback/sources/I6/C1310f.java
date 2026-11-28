package I6;

/* JADX INFO: renamed from: I6.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1310f extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f7292k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7293f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M6.d f7294g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f7295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.model.CollectionItemView> f7296i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.String f7297j;

    public C1310f(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, M6.d r3, java.util.List r4, G6.g r5, int r6, java.lang.String r7) {
            r1 = this;
            java.lang.String r0 = "f"
            r1.<init>(r6, r0, r5)
            r1.f7293f = r2
            r1.f7294g = r3
            r2 = 1
            r1.f7295h = r2
            r1.f7296i = r4
            r1.f7297j = r7
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r6) {
            r5 = this;
            java.util.List<com.apple.android.music.model.CollectionItemView> r0 = r5.f7296i
            int r1 = r0.size()
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r2 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[r1]
            java.util.Iterator r0 = r0.iterator()
            r3 = 0
        Ld:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r0.next()
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r4 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.a.a(r4)
            r2[r3] = r4
            int r3 = r3 + 1
            goto Ld
        L22:
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector r0 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtrVector
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r2, r1)
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr[] r1 = (com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr[]) r1
            r0.<init>(r1)
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r5.f7293f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            M6.d r2 = r5.f7294g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = r2.f12307a
            java.lang.String r3 = r5.f7297j
            if (r3 != 0) goto L3d
            java.lang.String r3 = ""
        L3d:
            boolean r4 = r5.f7295h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r1.addItemsToPlaylist(r2, r0, r3, r4)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r5.r(r6, r1, r0)
            return
    }
}
