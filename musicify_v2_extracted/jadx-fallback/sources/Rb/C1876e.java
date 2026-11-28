package Rb;

/* JADX INFO: renamed from: Rb.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1876e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16997a;

    public /* synthetic */ C1876e(int r1) {
            r0 = this;
            r0.f16997a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            r0 = 0
            int r1 = r1.f16997a
            switch(r1) {
                case 0: goto L25;
                case 1: goto L22;
                case 2: goto L1d;
                case 3: goto L10;
                case 4: goto Lb;
                default: goto L6;
            }
        L6:
            bk.c r1 = com.apple.android.music.mediaapi.models.anthem.PositionType.a()
            return r1
        Lb:
            bk.c r1 = com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponse.a()
            return r1
        L10:
            com.apple.android.music.model.notifications.BannerTargetLocation r1 = com.apple.android.music.listennow.ListenNowFragment.f45070d0
            com.apple.android.music.common.Q0 r1 = new com.apple.android.music.common.Q0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.a()
            r1.<init>()
            return r1
        L1d:
            int r1 = p033b9.d0.f35500d
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L22:
            z0.E1 r1 = X2.j.f25516a
            return r0
        L25:
            java.lang.String r1 = "LocalMediaEntityLockupFactory"
            Rb.n.a(r1)
            throw r0
    }
}
