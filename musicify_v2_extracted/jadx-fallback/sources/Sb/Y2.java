package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19968c;

    public /* synthetic */ Y2(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19966a = r2
            r0.f19967b = r1
            r0.f19968c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f19967b
            java.lang.Object r1 = r2.f19968c
            int r2 = r2.f19966a
            switch(r2) {
                case 0: goto L3d;
                case 1: goto L2a;
                default: goto L9;
            }
        L9:
            z0.S r3 = (p506z0.S) r3
            int r2 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.String r2 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r3, r2)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r2 = r1.getValue()
            wa.B0 r2 = (p456wa.B0) r2
            if (r2 == 0) goto L24
            com.apple.android.music.replayinapp.ReplayInAppFragment r0 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r0
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            r2 = 0
            com.apple.android.music.metrics.c.i(r0, r2)
        L24:
            com.apple.android.music.replayinapp.ReplayInAppFragment$d r2 = new com.apple.android.music.replayinapp.ReplayInAppFragment$d
            r2.<init>()
            return r2
        L2a:
            o5.a r3 = (p295o5.a) r3
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r3, r2)
            U5.f r0 = (U5.C2432f) r0
            U5.f$a r2 = r0.f22137b
            U5.a r1 = (U5.C2427a) r1
            r2.insert(r3, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L3d:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r2 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L4b
            p447w1.H.h(r0, r3)
        L4b:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L52
            p447w1.H.p(r1, r3)
        L52:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
