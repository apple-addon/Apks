package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class SurfaceHolderCallbackC3986d implements android.view.SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoActivity f47385a;

    public SurfaceHolderCallbackC3986d(com.apple.android.music.player2.FullScreenVideoActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f47385a = r1
            return
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(android.view.SurfaceHolder r1, int r2, int r3, int r4) {
            r0 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(android.view.SurfaceHolder r2) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47385a
            r0 = 1
            r1.f47218g0 = r0
            android.view.Surface r2 = r2.getSurface()
            r1.Z(r2)
            return
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(android.view.SurfaceHolder r2) {
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.player2.FullScreenVideoActivity r1 = r1.f47385a
            r2 = 0
            r1.f47218g0 = r2
            boolean r2 = r1.f47219h0
            if (r2 == 0) goto L12
            r2 = 0
            r1.Z(r2)
        L12:
            return
    }
}
