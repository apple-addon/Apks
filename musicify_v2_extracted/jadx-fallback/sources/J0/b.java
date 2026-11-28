package J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7836a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f7836a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ b(com.apple.android.music.pushclient.ChannelDatabase_Impl r1) {
            r0 = this;
            r1 = 4
            r0.f7836a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r1 = r1.f7836a
            switch(r1) {
                case 0: goto L2f;
                case 1: goto L29;
                case 2: goto L24;
                case 3: goto L1f;
                case 4: goto La;
                default: goto L5;
            }
        L5:
            z0.E1 r1 = p446w0.C6478q0.f79637a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        La:
            com.apple.android.music.library3.Q0 r1 = new com.apple.android.music.library3.Q0
            r1.<init>()
            na.c r0 = new na.c
            r0.<init>()
            na.d r0 = new na.d
            r0.<init>()
            na.e r0 = new na.e
            r0.<init>()
            return r1
        L1f:
            z0.r0 r1 = com.apple.mediaservices.amsuikit.ui.components.LargeButtonKt.b()
            return r1
        L24:
            z0.t0 r1 = com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt.f()
            return r1
        L29:
            androidx.lifecycle.W r1 = new androidx.lifecycle.W
            r1.<init>()
            return r1
        L2f:
            z0.E1 r1 = J0.c.f7837a
            J0.a r1 = J0.a.f7835a
            return r1
    }
}
