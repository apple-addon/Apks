package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8363b;

    public /* synthetic */ Z0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8362a = r2
            r0.f8363b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f8362a
            switch(r0) {
                case 0: goto L33;
                case 1: goto L21;
                case 2: goto L19;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f8363b
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient r2 = (com.apple.android.music.player.mediarouter.cast.CastRemoteClient) r2
            com.apple.android.music.player.mediarouter.cast.CastRemoteClient.a(r2)
            return
        Ld:
            java.lang.Object r2 = r2.f8363b
            com.apple.android.music.common.fragment.MusicContentFragment r2 = (com.apple.android.music.common.fragment.MusicContentFragment) r2
            com.apple.android.music.common.fragment.MusicContentFragment$i r2 = r2.f41445d
            if (r2 == 0) goto L18
            r2.c()
        L18:
            return
        L19:
            java.lang.Object r2 = r2.f8363b
            X3.J$a r2 = (X3.J.a) r2
            r2.a()
            return
        L21:
            java.lang.Object r2 = r2.f8363b
            J6.q r2 = (J6.q) r2
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r0 = r2.f9226g
            boolean r0 = r0.isNull()
            if (r0 != 0) goto L32
            com.apple.android.medialibrary.javanative.medialibrary.playlist.SVPlaylistSessionNative$SVPlaylistSessionSRef r2 = r2.f9226g
            r2.deallocate()
        L32:
            return
        L33:
            java.lang.Object r2 = r2.f8363b
            J4.e1 r2 = (J4.C1391e1) r2
            J4.m4 r0 = r2.f8495H
            if (r0 == 0) goto L40
            J4.m4$a r1 = J4.m4.a.f8821c
            r2.F0(r0, r1)
        L40:
            return
    }
}
