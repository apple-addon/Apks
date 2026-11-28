package I6;

/* JADX INFO: renamed from: I6.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1306b extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7278g;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f7277f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            M6.d r1 = r3.f7278g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r0 = r0.addItemToHistoryPlaylist(r1)
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r0.errorCode()
            r1.<init>(r2)
            r0.deallocate()
            r0 = 0
            r3.r(r4, r1, r0)
            return
    }
}
