package I6;

/* JADX INFO: renamed from: I6.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1319o extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7330f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7331g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f7332h;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r0 = r3.f7330f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r0 = r0.get()
            M6.d r1 = r3.f7331g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r1.f12307a
            boolean r2 = r3.f7332h
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult$ChangeRequestResult r0 = r0.deleteFromLibrary(r1, r2)
            r0.getCloudCommandID()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r1 = r0.getMediaError()
            java.util.Objects.toString(r1)
            com.apple.android.medialibrary.results.c r1 = new com.apple.android.medialibrary.results.c
            r1.<init>(r0)
            r0 = 0
            r3.r(r4, r1, r0)
            return
    }
}
