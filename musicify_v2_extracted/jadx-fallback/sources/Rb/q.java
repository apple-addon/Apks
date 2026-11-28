package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements Y7.f {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f17021x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.playback.controller.SimpleMediaPlayerController f17022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f17023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Y7.a f17024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.figarometrics.events.ComponentRenderEvent f17025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f17026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p308oi.a<kotlin.Unit> f17027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f17028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17029h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f17030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f17031k;
    public final Rb.p l;

    public q() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public q(com.apple.android.music.playback.controller.SimpleMediaPlayerController r2, java.lang.String r3, Y7.a r4, com.apple.android.music.figarometrics.events.ComponentRenderEvent r5, java.lang.String r6, p308oi.a r7) {
            r1 = this;
            java.lang.String r0 = "mediaPlayer"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "registry"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f17022a = r2
            r1.f17023b = r3
            r1.f17024c = r4
            r1.f17025d = r5
            r1.f17026e = r6
            r1.f17027f = r7
            java.util.concurrent.atomic.AtomicBoolean r3 = new java.util.concurrent.atomic.AtomicBoolean
            r5 = 0
            r3.<init>(r5)
            r1.f17030j = r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f17031k = r3
            r4.b(r1)
            r2.enableAudioTrack(r5)
            r3 = 1
            r2.enableVideoTrack(r3)
            r3 = 2
            r2.setRepeatMode(r3)
            Rb.p r3 = new Rb.p
            r3.<init>(r1)
            r1.l = r3
            r2.addListener(r3)
            return
    }

    @Override // Y7.f
    public final void a() {
            r2 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r2.f17022a
            boolean r1 = r0.isPlaying()
            if (r1 == 0) goto Lb
            r0.pause()
        Lb:
            r0 = 0
            r2.f17029h = r0
            return
    }

    @Override // Y7.f
    public final void b() {
            r2 = this;
            boolean r0 = r2.f17028g
            if (r0 == 0) goto La
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r2.f17022a
            r0.play()
            goto Ld
        La:
            r0 = 1
            r2.f17029h = r0
        Ld:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r2 = r2.f17025d
            if (r2 == 0) goto L18
            long r0 = java.lang.System.currentTimeMillis()
            r2.setComponentMotionActivationTime(r0)
        L18:
            return
    }

    @Override // Y7.f
    public final boolean c() {
            r1 = this;
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r1.f17022a
            boolean r0 = r0.isPlaying()
            if (r0 != 0) goto Lf
            boolean r1 = r1.f17029h
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final void d(android.view.Surface r2, int r3, int r4) {
            r1 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r1.f17022a
            if (r3 <= 0) goto Le
            if (r4 <= 0) goto Le
            r0.setMaxVideoSize(r3, r4)
        Le:
            java.lang.String r3 = r1.f17023b     // Catch: java.lang.Exception -> L25
            if (r3 == 0) goto L29
            r0.setVideoOutputSurface(r2)     // Catch: java.lang.Exception -> L25
            r2 = 0
            r0.prepare(r3, r2)     // Catch: java.lang.Exception -> L25
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r1 = r1.f17025d     // Catch: java.lang.Exception -> L25
            if (r1 == 0) goto L29
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L25
            r1.setComponentRequestTime(r2)     // Catch: java.lang.Exception -> L25
            return
        L25:
            r1 = move-exception
            r1.getMessage()
        L29:
            return
    }

    public final void e(android.view.Surface r5) {
            r4 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r4.f17028g
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r1 = r4.f17022a
            if (r0 == 0) goto Lf
            r1.stop()
            goto L1a
        Lf:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r0 = r4.f17025d
            if (r0 == 0) goto L1a
            long r2 = java.lang.System.currentTimeMillis()
            r0.setComponentInterruptTime(r2)
        L1a:
            r1.reset()
            r0 = 0
            r4.f17028g = r0
            java.util.ArrayList r4 = r4.f17031k
            r4.add(r5)
            return
    }

    public final void f() {
            r5 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.f17030j
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            r0 = 0
            r5.f17027f = r0
            java.util.ArrayList r0 = r5.f17031k
            int r2 = p042bi.o.s(r0)
        L14:
            r3 = -1
            if (r3 >= r2) goto L23
            java.lang.Object r3 = r0.remove(r2)
            android.view.Surface r3 = (android.view.Surface) r3
            r3.release()
            int r2 = r2 + (-1)
            goto L14
        L23:
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r5.f17022a
            Rb.p r2 = r5.l
            r0.removeListener(r2)
            Y7.e r2 = Y7.e.f26802a
            r2.getClass()
            boolean r2 = Y7.e.f26804c
            if (r2 == 0) goto L3a
            w2.c<com.apple.android.music.playback.controller.SimpleMediaPlayerController> r2 = Y7.e.f26803b
            boolean r2 = r2.b(r0)
            goto L3b
        L3a:
            r2 = r1
        L3b:
            if (r2 == 0) goto L56
            boolean r2 = r5.f17028g
            if (r2 == 0) goto L45
            r0.stop()
            goto L50
        L45:
            com.apple.android.music.figarometrics.events.ComponentRenderEvent r2 = r5.f17025d
            if (r2 == 0) goto L50
            long r3 = java.lang.System.currentTimeMillis()
            r2.setComponentInterruptTime(r3)
        L50:
            r0.reset()
            r5.f17028g = r1
            goto L59
        L56:
            r0.release()
        L59:
            Y7.a r0 = r5.f17024c
            r0.a(r5)
            return
    }
}
