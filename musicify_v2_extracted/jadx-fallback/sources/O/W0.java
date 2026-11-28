package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f13912b;

    public /* synthetic */ W0(O.C1738a1 r2) {
            r1 = this;
            r0 = 0
            r1.f13911a = r0
            r1.<init>()
            r1.f13912b = r2
            return
    }

    public /* synthetic */ W0(p020ai.InterfaceC2826f r1, int r2, int r3) {
            r0 = this;
            r0.f13911a = r3
            r0.f13912b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f13911a
            switch(r0) {
                case 0: goto L31;
                case 1: goto L1b;
                default: goto L5;
            }
        L5:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 1
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r3 = r3.f13912b
            oi.a r3 = (p308oi.a) r3
            p453w7.I.b(r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1b:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r5 = 7
            int r5 = com.apple.android.music.library3.librarypin.o.m(r5)
            java.lang.Object r3 = r3.f13912b
            H0.h r3 = (H0.h) r3
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.b(r3, r4, r5)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L31:
            java.lang.Float r4 = (java.lang.Float) r4
            float r4 = r4.floatValue()
            java.lang.Float r5 = (java.lang.Float) r5
            float r5 = r5.floatValue()
            java.lang.Object r3 = r3.f13912b
            O.a1 r3 = (O.C1738a1) r3
            Nj.G r0 = r3.f2()
            O.c1 r1 = new O.c1
            r2 = 0
            r1.<init>(r3, r4, r5, r2)
            r3 = 3
            Nj.C1699g.c(r0, r2, r2, r1, r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
    }
}
