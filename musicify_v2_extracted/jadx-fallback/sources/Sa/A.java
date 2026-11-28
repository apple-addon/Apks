package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19204a;

    public /* synthetic */ A(int r1) {
            r0 = this;
            r0.f19204a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f19204a
            switch(r3) {
                case 0: goto L57;
                case 1: goto L50;
                case 2: goto L1f;
                case 3: goto L19;
                case 4: goto L15;
                case 5: goto La;
                default: goto L5;
            }
        L5:
            com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorScheme r3 = com.apple.applemediaservices.onboardingkit.theme.OnBoardingKitColorSchemeKt.a()
            return r3
        La:
            mc.O r3 = p263mc.O.f65263a
            r3.getClass()
            p263mc.O.j()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L15:
            z0.T r3 = p311p0.C5617a0.f67574a
            r3 = 0
            return r3
        L19:
            com.apple.android.music.storeapi.stores.ConfigurationStore r3 = new com.apple.android.music.storeapi.stores.ConfigurationStore
            r3.<init>()
            return r3
        L1f:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r3 = r3.getResources()
            r0 = 2130903083(0x7f03002b, float:1.7412974E38)
            int[] r3 = r3.getIntArray(r0)
            java.lang.String r0 = "getIntArray(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2130903082(0x7f03002a, float:1.7412972E38)
            int[] r1 = r1.getIntArray(r2)
            kotlin.jvm.internal.l.f(r1, r0)
            Sb.d3 r0 = com.apple.android.music.utils.i1.f51304e
            java.lang.Object r3 = r0.invoke(r3, r1)
            java.util.NavigableMap r3 = (java.util.NavigableMap) r3
            return r3
        L50:
            bi.x r3 = p042bi.x.f36258a
            z0.C0 r3 = C4.f.h(r3)
            return r3
        L57:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.x()
            return r3
    }
}
