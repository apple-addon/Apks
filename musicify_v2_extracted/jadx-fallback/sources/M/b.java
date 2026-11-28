package M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11849a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f11849a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f11849a
            switch(r0) {
                case 0: goto L2d;
                case 1: goto L28;
                case 2: goto L22;
                case 3: goto L1d;
                case 4: goto L18;
                case 5: goto L15;
                case 6: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "Unexpected call to default provider"
            p506z0.C7003v.b(r0)
            ai.h r0 = new ai.h
            r0.<init>()
            throw r0
        L10:
            android.os.Bundle r0 = com.apple.android.music.profiles2.GenericProfileViewModel.f()
            return r0
        L15:
            dk.f r0 = gk.C.f58898b
            return r0
        L18:
            android.os.Bundle r0 = com.apple.android.music.songcredits.SongCreditsViewModel.c()
            return r0
        L1d:
            com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitConstants r0 = com.apple.mediaservices.amsuikit.ui.theme.AMSUIKitThemeKt.e()
            return r0
        L22:
            com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter r0 = new com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter
            r0.<init>()
            return r0
        L28:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.o()
            return r0
        L2d:
            r0 = 0
            return r0
    }
}
