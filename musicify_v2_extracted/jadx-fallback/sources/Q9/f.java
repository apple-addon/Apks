package Q9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15749b;

    public /* synthetic */ f(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f15748a = r2
            r0.f15749b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r7 = this;
            java.lang.Object r0 = r7.f15749b
            int r7 = r7.f15748a
            switch(r7) {
                case 0: goto L8e;
                case 1: goto L74;
                case 2: goto L69;
                case 3: goto L5a;
                case 4: goto L49;
                case 5: goto L42;
                case 6: goto L35;
                case 7: goto L1e;
                case 8: goto Le;
                default: goto L7;
            }
        L7:
            l0.b1 r0 = (p233l0.b1) r0
            M.a r7 = M.c.a(r0)
            return r7
        Le:
            com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment r0 = (com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment) r0
            Sb.s1 r7 = r0.f50044f
            if (r7 == 0) goto L1b
            androidx.fragment.app.o r0 = r7.f20447a
            kotlin.jvm.internal.F<h.c<android.net.Uri>> r7 = r7.f20451e
            Sb.C2266q1.b(r0, r7)
        L1b:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L1e:
            int r7 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r0 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r0
            O4.w r1 = E1.M.g(r0)
            O4.L r4 = r0.f49257b
            r5 = 0
            r2 = 2131364288(0x7f0a09c0, float:1.8348409E38)
            r3 = 0
            r6 = 10
            M9.p.p(r1, r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L35:
            java.lang.String r7 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            r7 = 1
            r1 = 1065353216(0x3f800000, float:1.0)
            com.apple.android.music.player.fragment.PlayerSongViewFragment r0 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r0
            r0.M1(r1, r7, r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L42:
            com.apple.android.music.listennow.ListenNowFragment r0 = (com.apple.android.music.listennow.ListenNowFragment) r0
            kotlin.Unit r7 = com.apple.android.music.listennow.ListenNowFragment.v1(r0)
            return r7
        L49:
            com.apple.android.music.foothill.impl.a r0 = (com.apple.android.music.foothill.impl.a) r0
            java.lang.Class r7 = r0.getClass()
            java.lang.String r7 = r7.getSimpleName()
            java.lang.String r0 = "-StoreApi"
            java.lang.String r7 = r7.concat(r0)
            return r7
        L5a:
            int r7 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r0 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r0
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r7 = r0.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.peekAutoPlay()
            com.apple.android.music.mediaapi.models.Album r7 = (com.apple.android.music.mediaapi.models.Album) r7
            return r7
        L69:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            r7 = 0
            android.view.View r0 = (android.view.View) r0
            r0.setBackgroundColor(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L74:
            r7 = r0
            b7.i r0 = new b7.i
            b7.b r7 = (p031b7.C3064b) r7
            com.apple.android.music.player.MediaPlaybackService r1 = r7.f35245a
            ai.t r2 = r7.f35249e
            java.lang.Object r2 = r2.getValue()
            r3 = r2
            w9.a r3 = (p455w9.InterfaceC6589a) r3
            java.util.LinkedHashMap r4 = p031b7.C3064b.f35243g
            java.util.LinkedHashMap r5 = p031b7.C3064b.f35244h
            b7.H r2 = r7.f35250f
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        L8e:
            r7 = r0
            r0 = r7
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
