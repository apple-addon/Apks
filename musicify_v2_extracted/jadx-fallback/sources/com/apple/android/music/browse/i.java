package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38373b;

    public /* synthetic */ i(com.apple.android.music.browse.m r1, int r2) {
            r0 = this;
            r2 = 0
            r0.f38372a = r2
            r0.<init>()
            r0.f38373b = r1
            return
    }

    public /* synthetic */ i(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f38372a = r2
            r0.f38373b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f38372a
            switch(r0) {
                case 0: goto L61;
                case 1: goto L54;
                case 2: goto L3d;
                default: goto L5;
            }
        L5:
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            boolean r2 = r3 instanceof p506z0.InterfaceC6980j
            java.lang.Object r1 = r1.f38373b
            H0.o r1 = (H0.o) r1
            if (r2 == 0) goto L27
            r2 = r3
            z0.j r2 = (p506z0.InterfaceC6980j) r2
            F.L<z0.j> r0 = r1.f5960h
            if (r0 != 0) goto L1f
            F.L r0 = F.Y.a()
            r1.f5960h = r0
        L1f:
            r0.k(r2)
            B0.c<java.lang.Object> r0 = r1.f5958f
            r0.e(r2)
        L27:
            boolean r2 = r3 instanceof p506z0.C6964d1
            if (r2 == 0) goto L31
            r2 = r3
            z0.d1 r2 = (p506z0.C6964d1) r2
            r1.e(r2)
        L31:
            boolean r1 = r3 instanceof p506z0.S0
            if (r1 == 0) goto L3a
            z0.S0 r3 = (p506z0.S0) r3
            r3.d()
        L3a:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L3d:
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            java.lang.Float r3 = (java.lang.Float) r3
            r3.getClass()
            java.lang.Object r1 = r1.f38373b
            u0.m r1 = (p410u0.m) r1
            z0.z0 r1 = r1.f76382e
            r1.o(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L54:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            Nj.G r3 = (Nj.G) r3
            java.lang.Object r1 = r1.f38373b
            com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl r1 = (com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl) r1
            kotlin.Unit r1 = com.apple.android.music.playback.configuration.PlaybackStoreConfigurationImpl.b(r1, r2, r3)
            return r1
        L61:
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r3 = 7
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            java.lang.Object r1 = r1.f38373b
            com.apple.android.music.browse.m r1 = (com.apple.android.music.browse.m) r1
            r1.b(r2, r3)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
