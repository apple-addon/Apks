package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6613a;

    public /* synthetic */ I0(int r1) {
            r0 = this;
            r0.f6613a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            int r4 = r4.f6613a
            switch(r4) {
                case 0: goto L38;
                case 1: goto L33;
                case 2: goto L2e;
                case 3: goto Ld;
                default: goto L6;
            }
        L6:
            com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy$Companion r4 = com.apple.android.music.storeapi.stores.proxy.AccountStoreProxy.Companion
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r4 = r4.create()
            return r4
        Ld:
            int r4 = com.apple.android.music.profiles.GenericProfileFragment.f47608y
            h8.a r4 = new h8.a
            r1 = 2131363373(0x7f0a062d, float:1.8346553E38)
            r2 = 2131363384(0x7f0a0638, float:1.8346575E38)
            r3 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r4.<init>(r1, r2, r3)
            h8.a r2 = new h8.a
            r3 = 2131363383(0x7f0a0637, float:1.8346573E38)
            r2.<init>(r1, r3, r0)
            h8.a[] r4 = new p160h8.a[]{r4, r2}
            java.util.ArrayList r4 = p042bi.o.v(r4)
            return r4
        L2e:
            java.util.Set r4 = com.apple.android.music.listennow.ListenNowEpoxyController.j()
            return r4
        L33:
            kotlin.Unit r4 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.f()
            return r4
        L38:
            M0.t r4 = new M0.t
            I.J0 r1 = new I.J0
            r1.<init>(r0)
            r4.<init>(r1)
            r4.d()
            return r4
    }
}
