package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3911i0 implements com.apple.android.music.player.PlayerTransitionImageView.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46792a;

    public C3911i0(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46792a = r1
            return
    }

    @Override // com.apple.android.music.player.PlayerTransitionImageView.b
    public final void f(android.graphics.Bitmap r3) {
            r2 = this;
            if (r3 == 0) goto L34
            boolean r0 = r3.isRecycled()
            if (r0 != 0) goto L34
            android.graphics.Bitmap$Config r0 = r3.getConfig()
            android.graphics.Bitmap$Config r1 = android.graphics.Bitmap.Config.ARGB_8888
            if (r0 == r1) goto L27
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
            android.graphics.Bitmap$Config r0 = r3.getConfig()
            java.util.Objects.toString(r0)
            r0 = 1
            android.graphics.Bitmap r3 = r3.copy(r1, r0)
            if (r3 == 0) goto L26
            boolean r0 = r3.isRecycled()
            if (r0 == 0) goto L27
        L26:
            return
        L27:
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerMainFragment.f46629g0
            com.apple.android.music.player.fragment.PlayerMainFragment r2 = r2.f46792a
            com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel r0 = r2.f46640V
            J4.x r2 = r2.getMediaBrowser()
            r0.submitBitmap(r3, r2)
        L34:
            return
    }
}
