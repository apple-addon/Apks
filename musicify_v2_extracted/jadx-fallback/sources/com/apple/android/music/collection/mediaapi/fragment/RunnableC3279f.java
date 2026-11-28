package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC3279f implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.C3464a f39134b;

    public /* synthetic */ RunnableC3279f(com.apple.android.music.common.fragment.C3464a r1, int r2) {
            r0 = this;
            r0.f39133a = r2
            r0.f39134b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            com.apple.android.music.common.fragment.a r0 = r2.f39134b
            int r2 = r2.f39133a
            switch(r2) {
                case 0: goto Lf;
                default: goto L7;
            }
        L7:
            java.lang.String r2 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r0
            r0.O1()
            return
        Lf:
            int r2 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.AlbumFragment) r0
            boolean r2 = r0.isVisible()
            if (r2 == 0) goto L29
            android.view.View r2 = r0.getView()
            if (r2 == 0) goto L29
            boolean r2 = r2.isAttachedToWindow()
            r1 = 1
            if (r2 != r1) goto L29
            r0.invalidateOptionsMenu()
        L29:
            return
    }
}
