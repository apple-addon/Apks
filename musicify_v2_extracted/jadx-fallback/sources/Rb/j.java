package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17002a;

    public /* synthetic */ j(int r1) {
            r0 = this;
            r0.f17002a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f17002a
            switch(r3) {
                case 0: goto L45;
                case 1: goto L42;
                case 2: goto L3f;
                case 3: goto L3a;
                case 4: goto L33;
                case 5: goto L30;
                case 6: goto L28;
                case 7: goto Lf;
                case 8: goto La;
                default: goto L5;
            }
        L5:
            z0.E1 r3 = p331q0.Q.f68998a
            q0.B r3 = p331q0.B.f68929a
            return r3
        La:
            bk.c r3 = com.apple.mediaservices.amskit.purchase.commerceapi.UpdateTokenResponse.b()
            return r3
        Lf:
            com.apple.android.music.model.notifications.BannerTargetLocation r3 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            h8.a r3 = new h8.a
            r0 = 2131363388(0x7f0a063c, float:1.8346583E38)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131363386(0x7f0a063a, float:1.834658E38)
            r3.<init>(r2, r0, r1)
            h8.a[] r3 = new p160h8.a[]{r3}
            java.util.ArrayList r3 = p042bi.o.v(r3)
            return r3
        L28:
            int r3 = com.apple.android.music.library3.LibraryComposeContentFragment.f44381U
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            return r3
        L30:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L33:
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            z0.C0 r3 = C4.f.h(r3)
            return r3
        L3a:
            androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.groupings.EditorialGroupingPageViewModel.d()
            return r3
        L3f:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L42:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L45:
            java.lang.String r3 = "LocalScrollToTopSignalFlow"
            Rb.n.a(r3)
            r3 = 0
            throw r3
    }
}
