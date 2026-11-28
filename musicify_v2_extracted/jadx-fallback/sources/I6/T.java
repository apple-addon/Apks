package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends I6.V<com.apple.android.medialibrary.results.j> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.content.Context f7266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.util.List<M6.d> f7268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.medialibrary.library.MediaLibrary.g f7269i;

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.j> r5) {
            r4 = this;
            com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative r0 = new com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector$ItemInfoVectorNative
            r0.<init>()
            java.util.List<M6.d> r1 = r4.f7268h
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            M6.d r2 = (M6.d) r2
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r2 = r2.f12307a
            r0.pushBack(r2)
            goto Lb
        L1d:
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r1 = r4.f7267g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r1 = r1.get()
            com.apple.android.medialibrary.library.MediaLibrary$g r2 = r4.f7269i
            int r2 = r2.a()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistUpdateResult r0 = r1.updateSubscribedPlaylist(r0, r2)
            com.apple.android.medialibrary.results.j r1 = new com.apple.android.medialibrary.results.j
            com.apple.android.medialibrary.results.SVMediaError r2 = new com.apple.android.medialibrary.results.SVMediaError
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r3 = r0.error()
            int r3 = r3.errorCode()
            r2.<init>(r3)
            boolean r3 = r0.wasPlaylistUpdated()
            r1.<init>(r2, r3)
            r0.deallocate()
            android.content.Context r0 = r4.f7266f
            Q6.c.a.a(r0)
            r0 = 0
            r4.r(r5, r1, r0)
            return
    }
}
