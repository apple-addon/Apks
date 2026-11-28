package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19209a;

    public /* synthetic */ F(int r1) {
            r0 = this;
            r0.f19209a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r0 = this;
            int r0 = r0.f19209a
            switch(r0) {
                case 0: goto L22;
                case 1: goto L1d;
                case 2: goto L18;
                case 3: goto L11;
                case 4: goto Le;
                case 5: goto L9;
                default: goto L5;
            }
        L5:
            z0.E1 r0 = p331q0.C5797z0.f69348a
            r0 = 0
            return r0
        L9:
            bk.c r0 = com.apple.android.music.data.storeplatform.ProfileKind.a()
            return r0
        Le:
            java.lang.String r0 = "classical bubble tip"
            return r0
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            return r0
        L18:
            Ah.a r0 = com.apple.android.music.listennow.ListenNowEpoxyController.e()
            return r0
        L1d:
            androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel.f()
            return r0
        L22:
            kotlin.Unit r0 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.w()
            return r0
    }
}
