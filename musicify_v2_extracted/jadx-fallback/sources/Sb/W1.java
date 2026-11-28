package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class W1 implements android.view.TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.view.Surface f19913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rb.q f19914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Rb.q, kotlin.Unit> f19915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.figarometrics.events.ComponentRenderEvent f19916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Sb.P1, kotlin.Unit> f19917e;

    public W1(Rb.q r1, p308oi.l<? super Rb.q, kotlin.Unit> r2, com.apple.android.music.figarometrics.events.ComponentRenderEvent r3, p308oi.l<? super Sb.P1, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>()
            r0.f19914b = r1
            r0.f19915c = r2
            r0.f19916d = r3
            r0.f19917e = r4
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "surfaceTexture"
            kotlin.jvm.internal.l.g(r2, r0)
            android.view.Surface r0 = new android.view.Surface
            r0.<init>(r2)
            r1.f19913a = r0
            Rb.q r2 = r1.f19914b
            r2.d(r0, r3, r4)
            oi.l<Rb.q, kotlin.Unit> r1 = r1.f19915c
            r1.invoke(r2)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r3) {
            r2 = this;
            java.lang.String r0 = "surfaceTexture"
            kotlin.jvm.internal.l.g(r3, r0)
            oi.l<Rb.q, kotlin.Unit> r3 = r2.f19915c
            r0 = 0
            r3.invoke(r0)
            android.view.Surface r3 = r2.f19913a
            Rb.q r1 = r2.f19914b
            if (r3 == 0) goto L14
            r1.e(r3)
        L14:
            r1.f()
            com.apple.android.music.metrics.b r3 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = r2.f19916d
            r3.collectData()
            com.apple.android.music.metrics.f r1 = com.apple.android.music.metrics.f.f()
            r1.d(r3)
            oi.l<Sb.P1, kotlin.Unit> r3 = r2.f19917e
            if (r3 == 0) goto L2e
            Sb.P1 r1 = Sb.P1.Pause
            r3.invoke(r1)
        L2e:
            android.view.Surface r3 = r2.f19913a
            if (r3 == 0) goto L35
            r3.release()
        L35:
            r2.f19913a = r0
            r2 = 1
            return r2
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r1, int r2, int r3) {
            r0 = this;
            java.lang.String r0 = "surfaceTexture"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
            r0 = this;
            java.lang.String r0 = "surfaceTexture"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
