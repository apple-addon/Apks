package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class U implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19238a;

    public /* synthetic */ U(int r1) {
            r0 = this;
            r0.f19238a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            java.lang.String r0 = ""
            int r1 = r1.f19238a
            switch(r1) {
                case 0: goto L23;
                case 1: goto L22;
                case 2: goto L1b;
                case 3: goto L10;
                default: goto L7;
            }
        L7:
            z0.T r1 = p331q0.C5790w.f69320a
            r1 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            return r1
        L10:
            mc.O r1 = p263mc.O.f65263a
            r1.getClass()
            p263mc.O.j()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1b:
            int r1 = com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.f43411f
            z0.C0 r1 = C4.f.h(r0)
            return r1
        L22:
            return r0
        L23:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.SettingsViewModel.m()
            return r1
    }
}
