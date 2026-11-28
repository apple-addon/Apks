package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22351a;

    public /* synthetic */ N(int r1) {
            r0 = this;
            r0.f22351a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r2 = r2.f22351a
            switch(r2) {
                case 0: goto L27;
                case 1: goto L1e;
                case 2: goto L19;
                case 3: goto L12;
                case 4: goto Ld;
                default: goto L5;
            }
        L5:
            r2 = 2131232648(0x7f080788, float:1.8081411E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        Ld:
            w9.a r2 = com.apple.android.music.radio3.RadioViewModel.a()
            return r2
        L12:
            ic.b r2 = new ic.b
            r0 = 0
            r2.<init>(r0)
            return r2
        L19:
            w9.a r2 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a()
            return r2
        L1e:
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment.f43335e
            java.lang.String r2 = ""
            z0.C0 r2 = C4.f.h(r2)
            return r2
        L27:
            Ua.c r2 = new Ua.c
            Ua.Q r0 = new Ua.Q
            r1 = 0
            r0.<init>(r1)
            r1 = 4
            r2.<init>(r0, r1)
            return r2
    }
}
