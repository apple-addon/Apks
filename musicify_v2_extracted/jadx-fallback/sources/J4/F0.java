package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F0 implements C3.C1004w.a, Dh.e, com.airbnb.epoxy.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8051a;

    public /* synthetic */ F0(java.lang.Object r1) {
            r0 = this;
            r0.f8051a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            java.lang.Long r5 = (java.lang.Long) r5
            int r0 = com.apple.android.music.settings.fragment.e.f49175Q
            java.lang.Object r4 = r4.f8051a
            com.apple.android.music.settings.fragment.e r4 = (com.apple.android.music.settings.fragment.e) r4
            r4.getClass()
            long r0 = r5.longValue()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L2f
            Ka.c r0 = r4.f49185g
            com.apple.android.music.settings.fragment.f r2 = new com.apple.android.music.settings.fragment.f
            r2.<init>(r4, r5)
            r0.getClass()
            Ka.b r5 = new Ka.b
            r5.<init>(r0, r2, r2)
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r0 = r0.f10748f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r1, r5)
            goto L43
        L2f:
            Ka.c r5 = r4.f49185g
            r5.getClass()
            Ka.b r0 = new Ka.b
            r2 = 0
            r0.<init>(r5, r2, r2)
            F.a<java.lang.Integer, com.apple.android.music.common.w0> r5 = r5.f10748f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.put(r1, r0)
        L43:
            r4.u1()
            return
    }

    @Override // com.airbnb.epoxy.g0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.E0 r1 = (com.apple.android.music.E0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8051a
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.g(r0, r1, r2)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8051a
            J4.m4 r0 = (J4.m4) r0
            int r0 = r0.f8820z
            r1.onPlaybackSuppressionReasonChanged(r0)
            return
    }
}
