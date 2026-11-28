package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class K implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19215a;

    public /* synthetic */ K(int r1) {
            r0 = this;
            r0.f19215a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f19215a
            switch(r1) {
                case 0: goto L14;
                case 1: goto Lf;
                case 2: goto Lc;
                default: goto L5;
            }
        L5:
            q0.C0 r1 = new q0.C0
            r0 = 0
            r1.<init>(r0)
            return r1
        Lc:
            java.lang.String r1 = "createProfile failed"
            return r1
        Lf:
            androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.profiles.GenericProfileViewModel.d()
            return r1
        L14:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.e()
            return r1
    }
}
