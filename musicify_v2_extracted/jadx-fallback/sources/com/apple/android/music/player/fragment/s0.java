package com.apple.android.music.player.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements android.view.TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.PlayerMainFragment f46886a;

    public s0(com.apple.android.music.player.fragment.PlayerMainFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f46886a = r1
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r2, int r3, int r4) {
            r1 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment r1 = r1.f46886a
            boolean r3 = r1.l
            if (r3 != 0) goto L22
            r3 = 1
            r1.l = r3
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r4 = r1.f46649c
            if (r4 == 0) goto L10
            int r4 = r4.f54409n0
            goto L11
        L10:
            r4 = -1
        L11:
            r0 = 4
            if (r4 != r0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 == 0) goto L22
            if (r2 == 0) goto L22
            android.view.Surface r3 = new android.view.Surface
            r3.<init>(r2)
            r1.u1(r3)
        L22:
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r4) {
            r3 = this;
            com.apple.android.music.player.fragment.PlayerMainFragment r3 = r3.f46886a
            boolean r0 = r3.l
            r1 = 0
            if (r0 == 0) goto L1d
            r3.l = r1
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r0 = r3.f46649c
            if (r0 == 0) goto L10
            int r0 = r0.f54409n0
            goto L11
        L10:
            r0 = -1
        L11:
            r2 = 4
            if (r0 != r2) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = r1
        L17:
            if (r0 == 0) goto L1d
            r0 = 0
            r3.u1(r0)
        L1d:
            java.util.LinkedList r3 = com.apple.android.music.player.fragment.PlayerMainFragment.f46633k0
            r3.add(r4)
            return r1
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
            r0 = this;
            return
    }
}
