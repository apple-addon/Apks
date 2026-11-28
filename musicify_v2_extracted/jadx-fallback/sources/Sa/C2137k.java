package Sa;

/* JADX INFO: renamed from: Sa.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2137k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19297a;

    public /* synthetic */ C2137k(int r1) {
            r0 = this;
            r0.f19297a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f19297a
            switch(r0) {
                case 0: goto L1a;
                case 1: goto L15;
                case 2: goto Le;
                case 3: goto Lb;
                default: goto L5;
            }
        L5:
            r0 = 1
            java.lang.String r0 = p268mh.r.a(r0)
            return r0
        Lb:
            gk.f$a r0 = gk.f.f58906b
            return r0
        Le:
            java.lang.String r0 = ""
            z0.C0 r0 = C4.f.h(r0)
            return r0
        L15:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.SettingsViewModel.b()
            return r0
        L1a:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.AccountSettingsViewModel.j()
            return r0
    }
}
