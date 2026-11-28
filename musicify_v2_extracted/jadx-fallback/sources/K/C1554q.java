package K;

/* JADX INFO: renamed from: K.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1554q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9771d;

    public /* synthetic */ C1554q(K.TextureViewSurfaceTextureListenerC1546m r2, p308oi.l r3, boolean r4) {
            r1 = this;
            r0 = 0
            r1.f9768a = r0
            r1.<init>()
            r1.f9770c = r2
            r1.f9771d = r3
            r1.f9769b = r4
            return
    }

    public /* synthetic */ C1554q(boolean r2, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3, p506z0.InterfaceC7000t0 r4) {
            r1 = this;
            r0 = 1
            r1.f9768a = r0
            r1.<init>()
            r1.f9769b = r2
            r1.f9770c = r3
            r1.f9771d = r4
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = r6.f9770c
            boolean r1 = r6.f9769b
            java.lang.Object r2 = r6.f9771d
            int r6 = r6.f9768a
            switch(r6) {
                case 0: goto L3b;
                default: goto Lb;
            }
        Lb:
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r6 = "query"
            kotlin.jvm.internal.l.g(r7, r6)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            if (r1 == 0) goto L2d
            java.lang.Object r6 = r2.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r6
            com.apple.android.music.collection.mediaapi.viewmodel.j r1 = com.apple.android.music.collection.mediaapi.viewmodel.j.PRE_INPUT
            if (r6 != r1) goto L2d
            int r6 = r7.length()
            if (r6 <= 0) goto L2d
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = com.apple.android.music.collection.mediaapi.viewmodel.j.INPUT
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            r0.setEditState(r6)
        L2d:
            int r6 = p453w7.i0.f80492a
            java.lang.Object r6 = r2.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r6 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r6
            java.util.Objects.toString(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L3b:
            android.view.TextureView r7 = (android.view.TextureView) r7
            r3 = 0
            boolean r6 = O1.l.b(r3, r3)
            if (r6 != 0) goto L50
            android.graphics.SurfaceTexture r6 = r7.getSurfaceTexture()
            if (r6 == 0) goto L50
            int r5 = (int) r3
            int r3 = (int) r3
            r6.setDefaultBufferSize(r5, r3)
        L50:
            K.m r0 = (K.TextureViewSurfaceTextureListenerC1546m) r0
            r0.getClass()
            android.view.TextureView$SurfaceTextureListener r6 = r7.getSurfaceTextureListener()
            if (r6 == r0) goto L63
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r0)
            r7.setSurfaceTextureListener(r0)
        L63:
            r7.setOpaque(r1)
            r6 = 0
            r7.setTransform(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
