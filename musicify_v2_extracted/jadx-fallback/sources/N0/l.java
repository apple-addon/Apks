package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12655a;

    public /* synthetic */ l(int r1) {
            r0 = this;
            r0.f12655a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            int r4 = r4.f12655a
            switch(r4) {
                case 0: goto L39;
                case 1: goto L34;
                case 2: goto L2f;
                case 3: goto Lc;
                default: goto L6;
            }
        L6:
            r4 = 0
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            return r4
        Lc:
            int r4 = com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment.f49374l0
            B9.h r4 = new B9.h
            r4.<init>()
            s9.c r1 = r4.f980a
            java.lang.String r2 = "musicAndroid"
            java.lang.String r3 = ""
            r1.b(r2, r3)
            B9.d r1 = new B9.d
            r1.<init>(r4, r0)
            C3.C0984b.d(r1)
            B9.f r1 = new B9.f
            r1.<init>(r4, r0)
            C3.C0984b.d(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L2f:
            bk.c r4 = com.apple.android.music.model.notifications.Payload.PayloadType.a()
            return r4
        L34:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            java.lang.String r4 = "Calling Google Play Age Signals failed"
            return r4
        L39:
            z0.E1 r4 = N0.m.f12656a
            return r0
    }
}
