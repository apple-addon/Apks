package com.apple.android.music.player2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Z implements p308oi.l<java.lang.Float, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f47354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f47355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f47356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6998s0 f47357e;

    public Z(com.apple.android.music.player2.FullScreenVideoViewModel r1, long r2, p506z0.InterfaceC7000t0<java.lang.Boolean> r4, p506z0.InterfaceC7000t0<java.lang.Boolean> r5, p506z0.InterfaceC6998s0 r6) {
            r0 = this;
            r0.<init>()
            r0.f47353a = r1
            r0.f47354b = r2
            r0.f47355c = r4
            r0.f47356d = r5
            r0.f47357e = r6
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Float r4) {
            r3 = this;
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            z0.t0<java.lang.Boolean> r0 = r3.f47355c
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            z0.t0<java.lang.Boolean> r1 = r3.f47356d
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.setValue(r2)
            r0.setValue(r2)
            com.apple.android.music.player2.FullScreenVideoViewModel r0 = r3.f47353a
            r1 = 0
            r0.setArePlayerControlsVisible(r1)
            long r1 = r3.f47354b
            float r1 = (float) r1
            float r4 = r4 * r1
            double r1 = (double) r4
            long r1 = p347qi.a.c(r1)
            z0.s0 r3 = r3.f47357e
            r3.r(r1)
            r0.cancelIncrementPlaybackPositionJob()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
