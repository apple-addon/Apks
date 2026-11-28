package Sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19206a;

    public /* synthetic */ C(int r1) {
            r0 = this;
            r0.f19206a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f19206a
            switch(r1) {
                case 0: goto L46;
                case 1: goto L3f;
                case 2: goto L2a;
                case 3: goto L23;
                case 4: goto L1c;
                case 5: goto L15;
                case 6: goto La;
                default: goto L5;
            }
        L5:
            E1.L r2 = (E1.L) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        La:
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            kotlin.Unit r1 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBar.k(r1)
            return r1
        L15:
            com.apple.mediaservices.amskit.bindings.JSAccountOption r2 = (com.apple.mediaservices.amskit.bindings.JSAccountOption) r2
            com.apple.mediaservices.amskit.webcontainers.JSAccountOption r1 = com.apple.mediaservices.amskit.webcontainers.JSAccountOption.Companion.a(r2)
            return r1
        L1c:
            com.apple.mediaservices.amskit.bindings.AMSURL r2 = (com.apple.mediaservices.amskit.bindings.AMSURL) r2
            java.net.URL r1 = com.apple.mediaservices.amskit.bag.BagImpl.a(r2)
            return r1
        L23:
            gk.g r2 = (gk.g) r2
            kotlin.Unit r1 = com.apple.android.music.model.notifications.Button.a(r2)
            return r1
        L2a:
            V.x r2 = (V.InterfaceC2532x) r2
            int r1 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.lang.String r1 = "$this$item"
            kotlin.jvm.internal.l.g(r2, r1)
            r1 = 12
            long r1 = Gj.C1149a.b(r1)
            V.c r0 = new V.c
            r0.<init>(r1)
            return r0
        L3f:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            int r1 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L46:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            kotlin.Unit r1 = com.apple.android.music.settings2.model.InternalDebugSettingsViewModel.k(r1)
            return r1
    }
}
