package com.apple.android.music.player.fragment;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class TextureViewSurfaceTextureListenerC3922o implements android.view.TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player.fragment.AbstractC3918m f46866a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.fragment.TextureViewSurfaceTextureListenerC3922o f46867a;

        public a(com.apple.android.music.player.fragment.TextureViewSurfaceTextureListenerC3922o r1) {
                r0 = this;
                r0.<init>()
                r0.f46867a = r1
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                com.apple.android.music.player.fragment.o r0 = r0.f46867a
                com.apple.android.music.player.fragment.m r0 = r0.f46866a
                r0.D1()
                return
        }
    }

    public TextureViewSurfaceTextureListenerC3922o(com.apple.android.music.player.fragment.AbstractC3918m r1) {
            r0 = this;
            r0.<init>()
            r0.f46866a = r1
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r2, int r3, int r4) {
            r1 = this;
            com.apple.android.music.player.fragment.m r3 = r1.f46866a
            boolean r4 = r3.f46821f
            if (r4 != 0) goto L43
            r4 = 1
            r3.f46821f = r4
            r0 = 3
            boolean r0 = r3.h1(r0)
            if (r0 != 0) goto L16
            boolean r4 = r3.h1(r4)
            if (r4 == 0) goto L43
        L16:
            java.util.LinkedList r4 = com.apple.android.music.player.fragment.AbstractC3918m.f46806Y
            com.apple.android.music.player.e1 r4 = r3.f46816a
            r4.getClass()
            if (r2 == 0) goto L35
            android.view.Surface r0 = new android.view.Surface
            r0.<init>(r2)
            J4.x r2 = r4.getMediaBrowser()
            if (r2 == 0) goto L35
            com.apple.android.music.player.X r2 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46290b
            if (r2 == 0) goto L35
            r2.setVideoOutputSurface(r0)
        L35:
            boolean r2 = r3.f46808L
            if (r2 != 0) goto L43
            android.os.Handler r2 = r3.f46813V
            com.apple.android.music.player.fragment.o$a r4 = new com.apple.android.music.player.fragment.o$a
            r4.<init>(r1)
            r2.post(r4)
        L43:
            r3.g1()
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r3) {
            r2 = this;
            com.apple.android.music.player.fragment.m r2 = r2.f46866a
            boolean r0 = r2.f46821f
            r1 = 0
            if (r0 == 0) goto L2d
            r2.f46821f = r1
            r0 = 3
            boolean r0 = r2.h1(r0)
            if (r0 != 0) goto L17
            r0 = 1
            boolean r0 = r2.h1(r0)
            if (r0 == 0) goto L2d
        L17:
            java.util.LinkedList r0 = com.apple.android.music.player.fragment.AbstractC3918m.f46806Y
            com.apple.android.music.player.e1 r2 = r2.f46816a
            J4.x r2 = r2.getMediaBrowser()
            if (r2 == 0) goto L2d
            com.apple.android.music.player.X r2 = com.apple.android.music.player.X.a()
            com.apple.android.music.playback.controller.MediaPlayerController r2 = r2.f46290b
            if (r2 == 0) goto L2d
            r0 = 0
            r2.setVideoOutputSurface(r0)
        L2d:
            java.util.LinkedList r2 = com.apple.android.music.player.fragment.AbstractC3918m.f46806Y
            r2.add(r3)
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
