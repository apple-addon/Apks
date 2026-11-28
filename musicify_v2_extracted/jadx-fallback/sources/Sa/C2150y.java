package Sa;

/* JADX INFO: renamed from: Sa.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2150y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19322a;

    public /* synthetic */ C2150y(int r1) {
            r0 = this;
            r0.f19322a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f19322a
            switch(r1) {
                case 0: goto L3a;
                case 1: goto L27;
                case 2: goto L20;
                case 3: goto L18;
                case 4: goto La;
                default: goto L5;
            }
        L5:
            w1.L r2 = (p447w1.L) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        La:
            V0.M r2 = (V0.M) r2
            java.lang.String r1 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 1
            r2.P(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L18:
            java.lang.Long r2 = (java.lang.Long) r2
            r2.longValue()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L20:
            com.apple.mediaservices.amskit.bindings.Session r2 = (com.apple.mediaservices.amskit.bindings.Session) r2
            com.apple.mediaservices.amskit.bindings.IMetricsProvider r1 = com.apple.mediaservices.amskit.AMSKit.i(r2)
            return r1
        L27:
            V.x r2 = (V.InterfaceC2532x) r2
            java.lang.String r1 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 12
            long r1 = Gj.C1149a.b(r1)
            V.c r0 = new V.c
            r0.<init>(r1)
            return r0
        L3a:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            kotlin.Unit r1 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.l(r1)
            return r1
    }
}
