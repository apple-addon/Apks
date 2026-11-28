package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends I6.V<p434v6.e> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback f7367h;

    @Override // I6.V
    public final void u(p522zh.o<? super p434v6.e> r4) {
            r3 = this;
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback r0 = new com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback
            Ah.b r1 = r3.f7272d
            G6.g r2 = r3.f7271c
            r0.<init>(r4, r1, r2)
            r3.f7367h = r0
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r3.f7365f
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r4 = r4.get()
            M6.d r0 = r3.f7366g
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r0 = r0.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback r1 = r3.f7367h
            r4.publishPlaylist(r0, r1)
            com.apple.android.medialibrary.javanative.medialibrary.callbacks.PublishPlaylistCallback r4 = r3.f7367h
            r4.deallocate()
            r4 = 0
            r3.f7367h = r4
            return
    }
}
