package com.apple.android.music.player.fragment;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.player.e1;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class TextureViewSurfaceTextureListenerC3922o implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3918m f46866a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextureViewSurfaceTextureListenerC3922o.this.f46866a.D1();
        }
    }

    public TextureViewSurfaceTextureListenerC3922o(AbstractC3918m abstractC3918m) {
        this.f46866a = abstractC3918m;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        MediaPlayerController mediaPlayerController;
        AbstractC3918m abstractC3918m = this.f46866a;
        if (!abstractC3918m.f46821f) {
            abstractC3918m.f46821f = true;
            if (abstractC3918m.h1(3) || abstractC3918m.h1(1)) {
                LinkedList linkedList = AbstractC3918m.f46806Y;
                e1 e1Var = abstractC3918m.f46816a;
                e1Var.getClass();
                if (surfaceTexture != null) {
                    Surface surface = new Surface(surfaceTexture);
                    if (e1Var.getMediaBrowser() != null && (mediaPlayerController = com.apple.android.music.player.X.a().f46290b) != null) {
                        mediaPlayerController.setVideoOutputSurface(surface);
                    }
                }
                if (!abstractC3918m.f46808L) {
                    abstractC3918m.f46813V.post(new a());
                }
            }
        }
        abstractC3918m.g1();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        MediaPlayerController mediaPlayerController;
        AbstractC3918m abstractC3918m = this.f46866a;
        if (abstractC3918m.f46821f) {
            abstractC3918m.f46821f = false;
            if (abstractC3918m.h1(3) || abstractC3918m.h1(1)) {
                LinkedList linkedList = AbstractC3918m.f46806Y;
                if (abstractC3918m.f46816a.getMediaBrowser() != null && (mediaPlayerController = com.apple.android.music.player.X.a().f46290b) != null) {
                    mediaPlayerController.setVideoOutputSurface(null);
                }
            }
        }
        AbstractC3918m.f46806Y.add(surfaceTexture);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }
}
