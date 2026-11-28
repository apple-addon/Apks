package Sa;

/* JADX INFO: renamed from: Sa.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2131e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19282a;

    public /* synthetic */ C2131e(int r1) {
            r0 = this;
            r0.f19282a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f19282a
            switch(r1) {
                case 0: goto L33;
                case 1: goto L2d;
                case 2: goto L28;
                case 3: goto L17;
                case 4: goto L10;
                case 5: goto L8;
                default: goto L5;
            }
        L5:
            K1.k r1 = p507z1.M.f86299d
            return r1
        L8:
            r1 = 2131232651(0x7f08078b, float:1.8081417E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L10:
            java.lang.String r1 = ""
            z0.C0 r1 = C4.f.h(r1)
            return r1
        L17:
            com.apple.android.music.library.fragments.h r1 = com.apple.android.music.library.fragments.C3625h.f44011a
            r1 = 2131361899(0x7f0a006b, float:1.8343563E38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            z0.C0 r0 = com.apple.android.music.library.fragments.C3625h.f44012b
            r0.setValue(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L28:
            androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.applecurator.AppleCuratorViewModel.b()
            return r1
        L2d:
            Ta.m0 r1 = new Ta.m0
            r1.<init>()
            return r1
        L33:
            kotlin.Unit r1 = com.apple.android.music.settings2.model.AccountSettingsViewModel.l()
            return r1
    }
}
