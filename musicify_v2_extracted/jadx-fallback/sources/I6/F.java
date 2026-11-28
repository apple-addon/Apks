package I6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F extends I6.V<com.apple.android.medialibrary.results.c> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static java.util.ArrayList f7228g;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef f7229f;

    public F(com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative.SVPlaylistSessionSRef r2, com.apple.android.medialibrary.library.a r3, int r4, java.util.ArrayList r5) {
            r1 = this;
            java.lang.String r0 = "F"
            r1.<init>(r4, r0, r3)
            r1.f7229f = r2
            I6.F.f7228g = r5
            return
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.c> r6) {
            r5 = this;
            java.util.ArrayList r0 = I6.F.f7228g
            java.lang.String r1 = "playlistItemPersistentIdsToSaveList"
            r2 = 0
            if (r0 == 0) goto L43
            boolean r0 = r0.isEmpty()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r3 = r5.f7229f
            if (r0 != 0) goto L25
            com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative r0 = new com.apple.android.mediaservices.javanative.common.Int64Vector$Int64VectorNative
            java.util.ArrayList r4 = I6.F.f7228g
            if (r4 == 0) goto L21
            r0.<init>(r4)
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r1 = r3.get()
            r4 = 1
            r1.setIdsToAdd(r0, r4)
            goto L25
        L21:
            kotlin.jvm.internal.l.m(r1)
            throw r2
        L25:
            java.lang.System.currentTimeMillis()
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionNativeInstance r0 = r3.get()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult$ChangeRequestResult r0 = r0.save()
            java.lang.System.currentTimeMillis()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.getName()
            com.apple.android.medialibrary.results.c r1 = new com.apple.android.medialibrary.results.c
            r1.<init>(r0)
            r5.r(r6, r1, r2)
            return
        L43:
            kotlin.jvm.internal.l.m(r1)
            throw r2
    }
}
