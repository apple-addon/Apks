package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7264f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7265g;

    @Override // I6.V
    public final boolean t() {
            r0 = this;
            G6.g r0 = r0.f7271c
            boolean r0 = r0.z()
            return r0
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r4) {
            r3 = this;
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            r0.<init>()
            M6.d r1 = r3.f7265g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r2 = r3.f7264f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r2 = r2.get()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r1 = r2.incrementPlayCount(r1)
            if (r1 == 0) goto L21
            com.apple.android.medialibrary.results.SVMediaError r0 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r1.errorCode()
            r0.<init>(r2)
            r1.deallocate()
        L21:
            r1 = 0
            r3.r(r4, r0, r1)
            return
    }
}
