package Y9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26812c;

    public /* synthetic */ b(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f26810a = r2
            r0.f26811b = r1
            r0.f26812c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f26812c
            java.lang.Object r1 = r3.f26811b
            int r3 = r3.f26810a
            switch(r3) {
                case 0: goto L3f;
                case 1: goto L2c;
                default: goto L9;
            }
        L9:
            V0.M r4 = (V0.M) r4
            java.lang.String r3 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r4, r3)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r3 = r1.getValue()
            V0.b0 r3 = (V0.b0) r3
            r4.L(r3)
            z0.q0 r0 = (p506z0.InterfaceC6995q0) r0
            float r3 = r0.a()
            r0 = 0
            float r3 = java.lang.Math.max(r3, r0)
            r4.F(r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L2c:
            com.apple.android.music.storeapi.model.BagConfig r4 = (com.apple.android.music.storeapi.model.BagConfig) r4
            int r3 = com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.f41512e
            java.lang.String r3 = "availableBag"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r1 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment) r1
            oi.a r0 = (p308oi.a) r0
            r1.s1(r4, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L3f:
            com.apple.android.music.playback.controller.MediaPlayerController$Listener r4 = (com.apple.android.music.playback.controller.MediaPlayerController.Listener) r4
            java.lang.String r3 = "listener"
            kotlin.jvm.internal.l.g(r4, r3)
            com.apple.android.music.playback.model.MediaPlayerException r3 = new com.apple.android.music.playback.model.MediaPlayerException
            r2 = 12
            Y9.f$c r0 = (Y9.f.c) r0
            r3.<init>(r2, r0)
            Y9.f r1 = (Y9.f) r1
            r4.onPlaybackError(r1, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
