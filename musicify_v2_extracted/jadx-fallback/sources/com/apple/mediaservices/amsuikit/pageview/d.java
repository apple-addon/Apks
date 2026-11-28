package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f51938c;

    public /* synthetic */ d(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f51936a = r2
            r0.f51937b = r1
            r0.f51938c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            java.lang.Object r0 = r6.f51938c
            java.lang.Object r1 = r6.f51937b
            int r6 = r6.f51936a
            switch(r6) {
                case 0: goto L5a;
                case 1: goto L2a;
                default: goto L9;
            }
        L9:
            O1.l r7 = (O1.l) r7
            long r2 = r7.f14406a
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r6 = (int) r2
            float r6 = (float) r6
            z0.q0 r1 = (p506z0.InterfaceC6995q0) r1
            r1.o(r6)
            r6 = 32
            long r1 = r7.f14406a
            long r6 = r1 >> r6
            int r6 = (int) r6
            float r6 = (float) r6
            z0.q0 r0 = (p506z0.InterfaceC6995q0) r0
            r0.o(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L2a:
            w1.L r7 = (p447w1.L) r7
            vi.l<java.lang.Object>[] r6 = p447w1.H.f80111a
            w1.K<java.lang.Float> r6 = p447w1.D.f80084t
            vi.l<java.lang.Object>[] r2 = p447w1.H.f80111a
            r3 = 11
            r2 = r2[r3]
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r7.d(r6, r2)
            java.lang.String r1 = (java.lang.String) r1
            p447w1.H.h(r1, r7)
            w0.t2 r6 = new w0.t2
            oi.a r0 = (p308oi.a) r0
            r1 = 0
            r6.<init>(r1, r0)
            w1.K<w1.a<oi.a<java.lang.Boolean>>> r0 = p447w1.C6561p.f80154b
            w1.a r1 = new w1.a
            r2 = 0
            r1.<init>(r2, r6)
            r7.d(r0, r1)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L5a:
            com.apple.mediaservices.amsuikit.pageview.PageViewState$Dialog r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewState.Dialog) r0
            com.apple.mediaservices.amskit.bindings.Expected r7 = (com.apple.mediaservices.amskit.bindings.Expected) r7
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewState) r1
            kotlin.Unit r6 = com.apple.mediaservices.amsuikit.pageview.PageViewKt.e(r1, r0, r7)
            return r6
    }
}
