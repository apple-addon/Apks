package com.apple.android.music.player.fragment;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.player.C13655e1;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class TextureViewSurfaceTextureListenerC13794o implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13790m f48140a;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            TextureViewSurfaceTextureListenerC13794o.this.f48140a.mo17326D1();
        }
    }

    public TextureViewSurfaceTextureListenerC13794o(AbstractC13790m abstractC13790m) {
        this.f48140a = abstractC13790m;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        MediaPlayerController mediaPlayerController;
        AbstractC13790m abstractC13790m = this.f48140a;
        if (!abstractC13790m.f48093f) {
            abstractC13790m.f48093f = true;
            if (abstractC13790m.m17446h1(3) || abstractC13790m.m17446h1(1)) {
                LinkedList linkedList = AbstractC13790m.f48078Y;
                C13655e1 c13655e1 = abstractC13790m.f48088a;
                c13655e1.getClass();
                if (surfaceTexture != null) {
                    Surface surface = new Surface(surfaceTexture);
                    if (c13655e1.getMediaBrowser() != null && (mediaPlayerController = C13635X.m17273a().f47560b) != null) {
                        mediaPlayerController.setVideoOutputSurface(surface);
                    }
                }
                if (!abstractC13790m.f48080L) {
                    abstractC13790m.f48085V.post(new a());
                }
            }
        }
        abstractC13790m.m17445g1();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        MediaPlayerController mediaPlayerController;
        AbstractC13790m abstractC13790m = this.f48140a;
        if (abstractC13790m.f48093f) {
            abstractC13790m.f48093f = false;
            if (abstractC13790m.m17446h1(3) || abstractC13790m.m17446h1(1)) {
                LinkedList linkedList = AbstractC13790m.f48078Y;
                if (abstractC13790m.f48088a.getMediaBrowser() != null && (mediaPlayerController = C13635X.m17273a().f47560b) != null) {
                    mediaPlayerController.setVideoOutputSurface(null);
                }
            }
        }
        AbstractC13790m.f48078Y.add(surfaceTexture);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }
}
