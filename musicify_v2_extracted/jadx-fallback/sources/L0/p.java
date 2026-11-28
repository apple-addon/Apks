package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11350a;

    public /* synthetic */ p(int r1) {
            r0 = this;
            r0.f11350a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f11350a
            switch(r1) {
                case 0: goto L28;
                case 1: goto L23;
                case 2: goto L20;
                case 3: goto L1b;
                case 4: goto L16;
                case 5: goto L13;
                case 6: goto La;
                default: goto L5;
            }
        L5:
            Ah.a r1 = com.apple.android.music.room.epoxy.BaseMediaApiRoomEpoxyController.b()
            return r1
        La:
            r1 = 48
            float r1 = (float) r1
            O1.f r0 = new O1.f
            r0.<init>(r1)
            return r0
        L13:
            gk.A$a r1 = gk.A.f58893b
            return r1
        L16:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitWebContainerTheme r1 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.c()
            return r1
        L1b:
            com.apple.mediaservices.amskit.idms.IdMSBagService$Environment r1 = com.apple.mediaservices.amsfacade.AmsApiBuilder.a()
            return r1
        L20:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L23:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.s()
            return r1
        L28:
            z0.E1 r1 = L0.q.f11351a
            r1 = 0
            return r1
    }
}
