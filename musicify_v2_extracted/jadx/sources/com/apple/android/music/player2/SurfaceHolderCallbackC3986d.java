package com.apple.android.music.player2;

import android.view.SurfaceHolder;

/* JADX INFO: renamed from: com.apple.android.music.player2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SurfaceHolderCallbackC3986d implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoActivity f47385a;

    public SurfaceHolderCallbackC3986d(FullScreenVideoActivity fullScreenVideoActivity) {
        this.f47385a = fullScreenVideoActivity;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i10, int i11, int i12) {
        kotlin.jvm.internal.l.g(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        kotlin.jvm.internal.l.g(holder, "holder");
        FullScreenVideoActivity fullScreenVideoActivity = this.f47385a;
        fullScreenVideoActivity.f47218g0 = true;
        fullScreenVideoActivity.Z(holder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        kotlin.jvm.internal.l.g(holder, "holder");
        FullScreenVideoActivity fullScreenVideoActivity = this.f47385a;
        fullScreenVideoActivity.f47218g0 = false;
        if (fullScreenVideoActivity.f47219h0) {
            fullScreenVideoActivity.Z(null);
        }
    }
}
