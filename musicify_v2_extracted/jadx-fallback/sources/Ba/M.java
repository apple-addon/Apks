package Ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class M implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1037b;

    public /* synthetic */ M(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1036a = r2
            r0.f1037b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 1
            r1 = 0
            int r2 = r8.f1036a
            switch(r2) {
                case 0: goto Ldd;
                case 1: goto Ld3;
                case 2: goto Lca;
                case 3: goto Lc1;
                case 4: goto Lb0;
                case 5: goto La3;
                case 6: goto L3f;
                case 7: goto L20;
                case 8: goto L11;
                default: goto L7;
            }
        L7:
            java.lang.Object r8 = r8.f1037b
            l0.t r8 = (p233l0.C5305t) r8
            p291o1.C5571k.d(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L11:
            java.lang.Object r8 = r8.f1037b
            U.L r8 = (U.L) r8
            O.D r8 = r8.f21611i
            boolean r8 = r8.b()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L20:
            int r0 = com.apple.android.music.social.fragments.SocialUpsellFragment.f50088c
            java.lang.Object r8 = r8.f1037b
            com.apple.android.music.social.fragments.SocialUpsellFragment r8 = (com.apple.android.music.social.fragments.SocialUpsellFragment) r8
            androidx.fragment.app.t r2 = r8.requireActivity()
            java.lang.String r3 = "subscriptionoffers"
            java.lang.String r4 = "offers"
            r5 = 0
            java.lang.String r6 = "socialUpsell"
            r7 = 0
            android.content.Intent r0 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
            r8.startActivityOrFragment(r0, r1)
            r8.finish()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L3f:
            java.lang.Object r8 = r8.f1037b
            com.apple.android.music.settings2.fragment.SettingsFragment r8 = (com.apple.android.music.settings2.fragment.SettingsFragment) r8
            int r1 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            boolean r1 = p202ja.C5143u0.b()
            if (r1 != 0) goto L9d
            androidx.fragment.app.t r1 = r8.getActivity()
            if (r1 == 0) goto La0
            com.apple.android.music.settings2.fragment.E r8 = r8.f49494T
            int r2 = Oa.o.f14912a
            boolean r2 = p202ja.C5143u0.b()
            if (r2 != 0) goto La0
            r2 = 2132018351(0x7f1404af, float:1.9675006E38)
            java.lang.String r2 = r1.getString(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r0)
            com.apple.android.music.commerce.fragments.b$d r4 = new com.apple.android.music.commerce.fragments.b$d
            r5 = 2132017390(0x7f1400ee, float:1.9673057E38)
            java.lang.String r5 = r1.getString(r5)
            r4.<init>(r5, r8)
            com.apple.android.music.commerce.fragments.b$c r8 = I6.P.d(r3, r4)
            r8.f40224b = r2
            r8.f40225c = r3
            r8.f40226d = r0
            com.apple.android.music.commerce.fragments.b r8 = com.apple.android.music.commerce.fragments.C3368b.e1(r8)
            androidx.fragment.app.H r0 = r1.M()
            java.lang.String r1 = "b"
            r8.show(r0, r1)
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            p202ja.C5143u0.w = r8
            ja.u0 r0 = p202ja.C5143u0.f60961a
            r0.getClass()
            ja.E0 r0 = p202ja.C5143u0.j()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5143u0.f60971k
            r0.h(r1, r8)
            goto La0
        L9d:
            r8.s1()
        La0:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        La3:
            java.lang.Object r8 = r8.f1037b
            com.google.android.exoplayer2.ExoPlayer r8 = (com.google.android.exoplayer2.ExoPlayer) r8
            long r0 = r8.getCurrentPositionExact()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            return r8
        Lb0:
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            java.lang.Object r8 = r8.f1037b
            com.apple.android.music.mediaapi.models.Album r8 = (com.apple.android.music.mediaapi.models.Album) r8
            java.lang.String r8 = r8.getTitle()
            java.lang.String r0 = "header title="
            java.lang.String r8 = A.b.e(r0, r8)
            return r8
        Lc1:
            java.lang.Object r8 = r8.f1037b
            com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment r8 = (com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment) r8
            ic.a r8 = com.apple.android.music.collection.mediaapi.fragment.SelectPlaylistFragment.r1(r8)
            return r8
        Lca:
            java.lang.Object r8 = r8.f1037b
            m0.q r8 = (p251m0.q) r8
            m0.e r8 = r8.p(r0, r1)
            return r8
        Ld3:
            java.lang.Object r8 = r8.f1037b
            oi.a r8 = (p308oi.a) r8
            r8.invoke()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Ldd:
            java.lang.Object r8 = r8.f1037b
            Ba.C$d r8 = (Ba.C.d) r8
            oi.a<kotlin.Unit> r8 = r8.f1006e
            r8.invoke()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
