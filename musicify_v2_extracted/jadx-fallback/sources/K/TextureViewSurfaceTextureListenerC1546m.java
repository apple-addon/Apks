package K;

/* JADX INFO: renamed from: K.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC1546m extends K.A implements android.view.TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.view.Surface f9742e;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r7, int r8, int r9) {
            r6 = this;
            r0 = 0
            boolean r2 = O1.l.b(r0, r0)
            if (r2 != 0) goto Ld
            int r8 = (int) r0
            int r9 = (int) r0
            r7.setDefaultBufferSize(r8, r9)
        Ld:
            r3 = r8
            r4 = r9
            android.view.Surface r2 = new android.view.Surface
            r2.<init>(r7)
            r6.f9742e = r2
            Sb.V1$b r7 = r6.f9423b
            if (r7 == 0) goto L2d
            Nj.I r7 = Nj.I.UNDISPATCHED
            K.z r0 = new K.z
            r5 = 0
            r1 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r6 = 0
            r8 = 1
            Nj.G r9 = r1.f9422a
            Nj.J0 r6 = Nj.C1699g.c(r9, r6, r7, r0, r8)
            r1.f9425d = r6
        L2d:
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r2) {
            r1 = this;
            android.view.Surface r2 = r1.f9742e
            kotlin.jvm.internal.l.d(r2)
            Ck.d r0 = r1.f9424c
            if (r0 == 0) goto Lc
            r0.invoke(r2)
        Lc:
            Nj.J0 r2 = r1.f9425d
            r0 = 0
            if (r2 == 0) goto L14
            r2.a(r0)
        L14:
            r1.f9742e = r0
            r1 = 1
            return r1
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r2, int r3, int r4) {
            r1 = this;
            r3 = 0
            boolean r0 = O1.l.b(r3, r3)
            if (r0 != 0) goto Ld
            int r0 = (int) r3
            int r3 = (int) r3
            r2.setDefaultBufferSize(r0, r3)
        Ld:
            android.view.Surface r1 = r1.f9742e
            kotlin.jvm.internal.l.d(r1)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
            r0 = this;
            return
    }
}
