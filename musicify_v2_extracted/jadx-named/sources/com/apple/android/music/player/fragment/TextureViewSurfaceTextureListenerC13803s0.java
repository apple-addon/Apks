package com.apple.android.music.player.fragment;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class TextureViewSurfaceTextureListenerC13803s0 implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlayerMainFragment f48160a;

    public TextureViewSurfaceTextureListenerC13803s0(PlayerMainFragment playerMainFragment) {
        this.f48160a = playerMainFragment;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        PlayerMainFragment playerMainFragment = this.f48160a;
        if (playerMainFragment.f47932l) {
            return;
        }
        playerMainFragment.f47932l = true;
        BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f47920c;
        if (!((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 4) || surfaceTexture == null) {
            return;
        }
        playerMainFragment.m17403u1(new Surface(surfaceTexture));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        PlayerMainFragment playerMainFragment = this.f48160a;
        if (playerMainFragment.f47932l) {
            playerMainFragment.f47932l = false;
            BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f47920c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == 4) {
                playerMainFragment.m17403u1(null);
            }
        }
        PlayerMainFragment.f47904k0.add(surfaceTexture);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }
}
