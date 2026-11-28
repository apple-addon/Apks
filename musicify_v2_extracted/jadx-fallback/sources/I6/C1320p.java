package I6;

/* JADX INFO: renamed from: I6.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1320p extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.music.download.b f7334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback f7335h;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r5) {
            r4 = this;
            com.apple.android.music.download.b r0 = r4.f7334g
            java.io.File r1 = r0.d()
            if (r1 == 0) goto L18
            boolean r1 = r1.isDirectory()
            if (r1 == 0) goto L18
            r1 = 0
            android.util.Pair r0 = r0.e(r1)
            java.lang.Object r0 = r0.first
            java.lang.String r0 = (java.lang.String) r0
            goto L1a
        L18:
            java.lang.String r0 = ""
        L1a:
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r1 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback
            Ea.m r2 = new Ea.m
            r3 = 3
            r2.<init>(r4, r3)
            r1.<init>(r2)
            r4.f7335h = r1
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.results.SVMediaError$a r2 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r1.<init>(r2)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L4d
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r4.f7333f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            r2 = 1
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r3 = r4.f7335h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r1.deorphanLibraryItems(r0, r2, r3)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
        L4d:
            r0 = 0
            r4.r(r5, r1, r0)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r4 = r4.f7335h
            r4.deallocate()
            return
    }
}
