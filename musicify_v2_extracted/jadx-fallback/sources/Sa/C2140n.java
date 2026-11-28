package Sa;

/* JADX INFO: renamed from: Sa.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2140n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19300a;

    public /* synthetic */ C2140n(int r1) {
            r0 = this;
            r0.f19300a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f19300a
            switch(r1) {
                case 0: goto L2f;
                case 1: goto L2a;
                case 2: goto L19;
                case 3: goto L14;
                case 4: goto Ld;
                case 5: goto L8;
                default: goto L5;
            }
        L5:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L8:
            O0.i r1 = p435v7.E.f77433a
            t7.b r1 = p397t7.b.f76109e
            return r1
        Ld:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            z0.C0 r1 = C4.f.h(r1)
            return r1
        L14:
            com.apple.android.music.mediaapi.repository.WidgetRecommendationsRepositoryImpl r1 = com.apple.android.music.mediaapi.repository.WidgetRecommendationsMediaApiRepositoryHolder.a()
            return r1
        L19:
            com.apple.android.music.library.fragments.h r1 = com.apple.android.music.library.fragments.C3625h.f44011a
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            z0.C0 r0 = com.apple.android.music.library.fragments.C3625h.f44012b
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L2a:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.x()
            return r1
        L2f:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.e()
            return r1
    }
}
