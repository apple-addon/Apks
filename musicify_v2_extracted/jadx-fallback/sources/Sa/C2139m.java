package Sa;

/* JADX INFO: renamed from: Sa.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2139m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19299a;

    public /* synthetic */ C2139m(int r1) {
            r0 = this;
            r0.f19299a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f19299a
            switch(r1) {
                case 0: goto L18;
                case 1: goto L13;
                case 2: goto L8;
                default: goto L5;
            }
        L5:
            w0.T2$a r1 = w0.T2.a.f78605a
            return r1
        L8:
            java.lang.String r1 = "yyyy"
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.time.format.DateTimeFormatter r1 = java.time.format.DateTimeFormatter.ofPattern(r1, r0)
            return r1
        L13:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.z()
            return r1
        L18:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.d()
            return r1
    }
}
