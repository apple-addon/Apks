package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {
    public static final /* synthetic */ int l = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.Context f7258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.medialibrary.library.MediaLibrary.g f7260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Xh.c f7261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback f7262j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback f7263k;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback
            I6.O r1 = new I6.O
            r1.<init>(r3, r4)
            r0.<init>(r1)
            r3.f7262j = r0
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r4 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback
            I6.P r0 = new I6.P
            r0.<init>()
            r4.<init>(r0)
            r3.f7263k = r4
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r3.f7259g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r4 = r4.get()
            com.apple.android.medialibrary.library.MediaLibrary$g r0 = r3.f7260h
            int r0 = r0.a()
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r1 = r3.f7262j
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateProgressEventCallback r2 = r3.f7263k
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r4 = r4.updateLibrary(r0, r1, r2)
            r4.deallocate()
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.UpdateLibraryOperationCallback r3 = r3.f7262j
            r3.deallocate()
            return
    }
}
