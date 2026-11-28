package Y7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
public final class d implements android.view.TextureView.SurfaceTextureListener, Y7.f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f26791x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y7.a f26793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.figarometrics.events.ComponentRenderEvent f26794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f26795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f26796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rb.C1878g f26797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26798g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26799h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.apple.android.music.playback.controller.SimpleMediaPlayerController f26800j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f26801k;
    public final Y7.c l;

    public /* synthetic */ d(java.lang.String r8, Y7.a r9, com.apple.android.music.figarometrics.events.ComponentRenderEvent r10, java.lang.String r11, int r12) {
            r7 = this;
            r12 = r12 & 4
            if (r12 == 0) goto L5
            r10 = 0
        L5:
            r3 = r10
            r5 = 0
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public d(java.lang.String r2, Y7.a r3, com.apple.android.music.figarometrics.events.ComponentRenderEvent r4, java.lang.String r5, p308oi.a r6, Rb.C1878g r7) {
            r1 = this;
            java.lang.String r0 = "registry"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f26792a = r2
            r1.f26793b = r3
            r1.f26794c = r4
            r1.f26795d = r5
            r1.f26796e = r6
            r1.f26797f = r7
            Y7.e r2 = Y7.e.f26802a
            r2.getClass()
            w2.c<com.apple.android.music.playback.controller.SimpleMediaPlayerController> r2 = Y7.e.f26803b
            java.lang.Object r2 = r2.a()
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = (com.apple.android.music.playback.controller.SimpleMediaPlayerController) r2
            if (r2 != 0) goto L28
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = new com.apple.android.music.playback.controller.SimpleMediaPlayerController
            r2.<init>()
        L28:
            r1.f26800j = r2
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r1.f26801k = r4
            r3.b(r1)
            r3 = 0
            r2.enableAudioTrack(r3)
            r3 = 1
            r2.enableVideoTrack(r3)
            r3 = 2
            r2.setRepeatMode(r3)
            Y7.c r3 = new Y7.c
            r3.<init>(r1)
            r1.l = r3
            r2.addListener(r3)
            return
    }

    @Override // Y7.f
    public final void a() {
            r2 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r2.f26800j
            boolean r1 = r0.isPlaying()
            if (r1 == 0) goto Lb
            r0.pause()
        Lb:
            r0 = 0
            r2.f26799h = r0
            return
    }

    @Override // Y7.f
    public final void b() {
            r2 = this;
            boolean r0 = r2.f26798g
            if (r0 == 0) goto La
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r2.f26800j
            r0.play()
            goto Ld
        La:
            r0 = 1
            r2.f26799h = r0
        Ld:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r2 = r2.f26794c
            if (r2 == 0) goto L18
            long r0 = java.lang.System.currentTimeMillis()
            r2.setComponentMotionActivationTime(r0)
        L18:
            return
    }

    @Override // Y7.f
    public final boolean c() {
            r1 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r1.f26800j
            boolean r0 = r0.isPlaying()
            if (r0 != 0) goto Lf
            boolean r1 = r1.f26799h
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final void d(android.graphics.SurfaceTexture r4) {
            r3 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r3.f26800j
            java.lang.String r1 = r3.f26792a     // Catch: java.lang.Exception -> L1e
            if (r1 == 0) goto L22
            android.view.Surface r2 = new android.view.Surface     // Catch: java.lang.Exception -> L1e
            r2.<init>(r4)     // Catch: java.lang.Exception -> L1e
            r0.setVideoOutputSurface(r2)     // Catch: java.lang.Exception -> L1e
            r4 = 0
            r0.prepare(r1, r4)     // Catch: java.lang.Exception -> L1e
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r3 = r3.f26794c     // Catch: java.lang.Exception -> L1e
            if (r3 == 0) goto L22
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L1e
            r3.setComponentRequestTime(r0)     // Catch: java.lang.Exception -> L1e
            return
        L1e:
            r3 = move-exception
            r3.getMessage()
        L22:
            return
    }

    public final void e() {
            r5 = this;
            r0 = 0
            r5.f26796e = r0
            r5.f26797f = r0
            java.util.ArrayList r0 = r5.f26801k
            int r1 = p042bi.o.s(r0)
        Lb:
            r2 = -1
            if (r2 >= r1) goto L1a
            java.lang.Object r2 = r0.remove(r1)
            android.graphics.SurfaceTexture r2 = (android.graphics.SurfaceTexture) r2
            r2.release()
            int r1 = r1 + (-1)
            goto Lb
        L1a:
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r5.f26800j
            Y7.c r1 = r5.l
            r0.removeListener(r1)
            Y7.e r1 = Y7.e.f26802a
            r1.getClass()
            boolean r1 = Y7.e.f26804c
            r2 = 0
            if (r1 == 0) goto L32
            w2.c<com.apple.android.music.playback.controller.SimpleMediaPlayerController> r1 = Y7.e.f26803b
            boolean r1 = r1.b(r0)
            goto L33
        L32:
            r1 = r2
        L33:
            if (r1 == 0) goto L4e
            boolean r1 = r5.f26798g
            if (r1 == 0) goto L3d
            r0.stop()
            goto L48
        L3d:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r1 = r5.f26794c
            if (r1 == 0) goto L48
            long r3 = java.lang.System.currentTimeMillis()
            r1.setComponentInterruptTime(r3)
        L48:
            r0.reset()
            r5.f26798g = r2
            goto L51
        L4e:
            r0.release()
        L51:
            Y7.a r0 = r5.f26793b
            r0.a(r5)
            return
    }

    public final void f(int r1, int r2) {
            r0 = this;
            if (r1 <= 0) goto L9
            if (r2 <= 0) goto L9
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r0.f26800j
            r0.setMaxVideoSize(r1, r2)
        L9:
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(android.graphics.SurfaceTexture r1, int r2, int r3) {
            r0 = this;
            java.lang.String r2 = "surface"
            kotlin.jvm.internal.l.g(r1, r2)
            r0.d(r1)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(android.graphics.SurfaceTexture r4) {
            r3 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r4 = r3.f26798g
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r3.f26800j
            if (r4 == 0) goto Lf
            r0.stop()
            goto L1a
        Lf:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r4 = r3.f26794c
            if (r4 == 0) goto L1a
            long r1 = java.lang.System.currentTimeMillis()
            r4.setComponentInterruptTime(r1)
        L1a:
            r0.reset()
            r4 = 0
            r3.f26798g = r4
            r3 = 1
            return r3
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(android.graphics.SurfaceTexture r1, int r2, int r3) {
            r0 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(android.graphics.SurfaceTexture r1) {
            r0 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }
}
