package Sa;

/* JADX INFO: renamed from: Sa.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2130d implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19272a;

    public /* synthetic */ C2130d(int r1) {
            r0 = this;
            r0.f19272a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f19272a
            switch(r3) {
                case 0: goto L3d;
                case 1: goto L38;
                case 2: goto L1f;
                case 3: goto L19;
                case 4: goto L14;
                case 5: goto L11;
                case 6: goto L9;
                default: goto L5;
            }
        L5:
            z0.T r3 = p393t3.a.f75870a
            r3 = 0
            return r3
        L9:
            r3 = 2131232653(0x7f08078d, float:1.8081421E38)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
        L11:
            java.lang.String r3 = "reload(): MediaApi returned no profile data"
            return r3
        L14:
            Ah.a r3 = com.apple.android.music.radio2.RadioViewModel.c()
            return r3
        L19:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            return r3
        L1f:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r3 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            h8.a r3 = new h8.a
            r0 = 2131362425(0x7f0a0279, float:1.834463E38)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131362427(0x7f0a027b, float:1.8344634E38)
            r3.<init>(r2, r0, r1)
            h8.a[] r3 = new p160h8.a[]{r3}
            java.util.ArrayList r3 = p042bi.o.v(r3)
            return r3
        L38:
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.applecurator.AppleCuratorViewModel.a()
            return r3
        L3d:
            kotlin.Unit r3 = com.apple.android.music.settings2.model.AccountSettingsViewModel.r()
            return r3
    }
}
