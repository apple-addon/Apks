package Rb;

/* JADX INFO: renamed from: Rb.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1879h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17000a;

    public /* synthetic */ C1879h(int r1) {
            r0 = this;
            r0.f17000a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r3 = r3.f17000a
            switch(r3) {
                case 0: goto L5d;
                case 1: goto L55;
                case 2: goto L3c;
                case 3: goto L35;
                case 4: goto L2a;
                case 5: goto L15;
                case 6: goto L10;
                default: goto L5;
            }
        L5:
            java.lang.String r3 = "com.apple.android.music.mediaapi.others.SearchSectionType"
            z9.f[] r0 = p515z9.f.values()
            fk.y r3 = L0.a.k(r3, r0)
            return r3
        L10:
            bk.c r3 = com.apple.mediaservices.amskit.purchase.commerceapi.DeviceOffersResponse.b()
            return r3
        L15:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            java.lang.String r0 = "power"
            java.lang.Object r3 = r3.getSystemService(r0)
            boolean r0 = r3 instanceof android.os.PowerManager
            if (r0 == 0) goto L28
            android.os.PowerManager r3 = (android.os.PowerManager) r3
            goto L29
        L28:
            r3 = 0
        L29:
            return r3
        L2a:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r3 = r3.e()
            return r3
        L35:
            java.lang.String r3 = ""
            z0.C0 r3 = C4.f.h(r3)
            return r3
        L3c:
            com.apple.android.music.search.d r3 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            h8.a r3 = new h8.a
            r0 = 2131363388(0x7f0a063c, float:1.8346583E38)
            r1 = 2131362002(0x7f0a00d2, float:1.8343772E38)
            r2 = 2131363386(0x7f0a063a, float:1.834658E38)
            r3.<init>(r2, r0, r1)
            h8.a[] r3 = new p160h8.a[]{r3}
            java.util.ArrayList r3 = p042bi.o.v(r3)
            return r3
        L55:
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin r3 = new com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.PlaylistDialogJNIConnectorKotlin
            r3.<init>()
            return r3
        L5d:
            z0.E1 r3 = Rb.n.f17006a
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
    }
}
