package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19264c;

    public /* synthetic */ b0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19262a = r2
            r0.f19263b = r1
            r0.f19264c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f19262a
            switch(r0) {
                case 0: goto L30;
                default: goto L5;
            }
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.settings.APPLICATION_DETAILS_SETTINGS"
            r0.<init>(r1)
            java.lang.Object r1 = r5.f19263b
            android.content.Context r1 = (android.content.Context) r1
            java.lang.String r2 = r1.getPackageName()
            r3 = 0
            java.lang.String r4 = "package"
            android.net.Uri r2 = android.net.Uri.fromParts(r4, r2, r3)
            r0.setData(r2)
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r2)
            r1.startActivity(r0)
            java.lang.Object r5 = r5.f19264c
            oi.a r5 = (p308oi.a) r5
            r5.invoke()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L30:
            java.lang.Object r0 = r5.f19264c
            com.apple.android.music.settings2.model.SettingsViewModel r0 = (com.apple.android.music.settings2.model.SettingsViewModel) r0
            java.lang.Object r5 = r5.f19263b
            oi.q r5 = (p308oi.q) r5
            kotlin.Unit r5 = com.apple.android.music.settings2.model.SettingsViewModel.w(r5, r0)
            return r5
    }
}
