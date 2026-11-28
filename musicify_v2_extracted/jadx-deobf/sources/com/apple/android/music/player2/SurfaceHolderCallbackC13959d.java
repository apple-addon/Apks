package com.apple.android.music.player2;

import android.view.SurfaceHolder;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: com.apple.android.music.player2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SurfaceHolderCallbackC13959d implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenVideoActivity f48670a;

    public SurfaceHolderCallbackC13959d(FullScreenVideoActivity fullScreenVideoActivity) {
        this.f48670a = fullScreenVideoActivity;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i10, int i11, int i12) {
        C19981l.m26525g(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        C19981l.m26525g(holder, "holder");
        FullScreenVideoActivity fullScreenVideoActivity = this.f48670a;
        fullScreenVideoActivity.f48498g0 = true;
        fullScreenVideoActivity.m17539Z(holder.getSurface());
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        C19981l.m26525g(holder, "holder");
        FullScreenVideoActivity fullScreenVideoActivity = this.f48670a;
        fullScreenVideoActivity.f48498g0 = false;
        if (fullScreenVideoActivity.f48499h0) {
            fullScreenVideoActivity.m17539Z(null);
        }
    }
}
