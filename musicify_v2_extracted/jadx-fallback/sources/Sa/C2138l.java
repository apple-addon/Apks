package Sa;

/* JADX INFO: renamed from: Sa.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2138l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19298a;

    public /* synthetic */ C2138l(int r1) {
            r0 = this;
            r0.f19298a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            r0 = 0
            int r1 = r1.f19298a
            switch(r1) {
                case 0: goto L30;
                case 1: goto L2b;
                case 2: goto L25;
                case 3: goto L1f;
                case 4: goto L10;
                case 5: goto Lb;
                default: goto L6;
            }
        L6:
            z0.E1 r1 = p446w0.Z1.f78833a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            return r1
        Lb:
            java.lang.String r1 = p268mh.r.a(r0)
            return r1
        L10:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "yyyy"
            java.lang.String r0 = android.text.format.DateFormat.getBestDateTimePattern(r1, r0)
            java.time.format.DateTimeFormatter r1 = java.time.format.DateTimeFormatter.ofPattern(r0, r1)
            return r1
        L1f:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            return r1
        L25:
            z0.A0 r1 = new z0.A0
            r1.<init>(r0)
            return r1
        L2b:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.j()
            return r1
        L30:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.i()
            return r1
    }
}
