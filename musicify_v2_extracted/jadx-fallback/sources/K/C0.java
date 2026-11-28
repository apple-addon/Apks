package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9434a;

    public /* synthetic */ C0(int r1) {
            r0 = this;
            r0.f9434a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f9434a
            switch(r0) {
                case 0: goto L1a;
                case 1: goto L15;
                case 2: goto L10;
                case 3: goto Lb;
                default: goto L5;
            }
        L5:
            q0.p0 r0 = new q0.p0
            r0.<init>()
            return r0
        Lb:
            java.util.Set r0 = com.apple.android.music.search2.SearchLandingEpoxyController.a()
            return r0
        L10:
            java.util.Set r0 = com.apple.android.music.listennow.ListenNowEpoxyController.h()
            return r0
        L15:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.m()
            return r0
        L1a:
            z0.T r0 = K.E0.f9438a
            K.d0 r0 = K.C1529d0.f9642a
            return r0
    }
}
