package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18651c;

    public /* synthetic */ P0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18649a = r2
            r0.f18650b = r1
            r0.f18651c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f18649a
            switch(r0) {
                case 0: goto L2d;
                case 1: goto L1a;
                default: goto L5;
            }
        L5:
            F.a r4 = (F.C1093a) r4
            java.lang.String r0 = "_tmpMap"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r3.f18650b
            U5.S r0 = (U5.S) r0
            java.lang.Object r3 = r3.f18651c
            o5.a r3 = (p295o5.a) r3
            r0.D(r3, r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1a:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            java.lang.Object r0 = r3.f18650b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r3 = r3.f18651c
            com.apple.android.music.settings2.model.RestrictionsSettingsViewModel r3 = (com.apple.android.music.settings2.model.RestrictionsSettingsViewModel) r3
            kotlin.Unit r3 = com.apple.android.music.settings2.model.RestrictionsSettingsViewModel.b(r0, r3, r4)
            return r3
        L2d:
            m1.y0$a r4 = (m1.y0.a) r4
            java.lang.Object r0 = r3.f18650b
            S.Q0 r0 = (S.Q0) r0
            boolean r1 = r0.f18658U
            java.lang.Object r3 = r3.f18651c
            m1.y0 r3 = (p252m1.y0) r3
            if (r1 == 0) goto L4b
            float r1 = r0.f18654L
            int r1 = r4.x0(r1)
            float r0 = r0.f18655M
            int r0 = r4.x0(r0)
            m1.y0.a.k(r4, r3, r1, r0)
            goto L5b
        L4b:
            float r1 = r0.f18654L
            int r1 = r4.x0(r1)
            float r0 = r0.f18655M
            int r0 = r4.x0(r0)
            r2 = 0
            r4.h(r3, r1, r0, r2)
        L5b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
