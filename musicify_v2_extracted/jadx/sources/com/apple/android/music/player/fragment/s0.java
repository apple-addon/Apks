package com.apple.android.music.player.fragment;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlayerMainFragment f46886a;

    public s0(PlayerMainFragment playerMainFragment) {
        this.f46886a = playerMainFragment;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        PlayerMainFragment playerMainFragment = this.f46886a;
        if (playerMainFragment.l) {
            return;
        }
        playerMainFragment.l = true;
        BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f46649c;
        if (!((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 4) || surfaceTexture == null) {
            return;
        }
        playerMainFragment.u1(new Surface(surfaceTexture));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        PlayerMainFragment playerMainFragment = this.f46886a;
        if (playerMainFragment.l) {
            playerMainFragment.l = false;
            BottomSheetBehavior<View> bottomSheetBehavior = playerMainFragment.f46649c;
            if ((bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == 4) {
                playerMainFragment.u1(null);
            }
        }
        PlayerMainFragment.f46633k0.add(surfaceTexture);
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
    }
}
