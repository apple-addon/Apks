package Ua;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22371a;

    public /* synthetic */ Q(int r1) {
            r0 = this;
            r0.f22371a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r2 = r2.f22371a
            switch(r2) {
                case 0: goto L1f;
                case 1: goto L17;
                case 2: goto L12;
                case 3: goto Ld;
                default: goto L5;
            }
        L5:
            r2 = 2131232649(0x7f080789, float:1.8081413E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
        Ld:
            androidx.lifecycle.MediatorLiveData r2 = com.apple.android.music.profiles.GenericProfileViewModel.b()
            return r2
        L12:
            Ah.a r2 = com.apple.android.music.listennow.ListenNowViewModel.c()
            return r2
        L17:
            O1.j r2 = new O1.j
            r0 = 0
            r2.<init>(r0)
            return r2
        L1f:
            z0.T r2 = Ua.X.f22387a
            java.lang.String r2 = ""
            return r2
    }
}
