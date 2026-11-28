package p035bb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35596b;

    public /* synthetic */ b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35595a = r2
            r0.f35596b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r4.f35596b
            int r4 = r4.f35595a
            switch(r4) {
                case 0: goto La1;
                case 1: goto L90;
                case 2: goto L89;
                case 3: goto L7f;
                case 4: goto L6e;
                case 5: goto L63;
                case 6: goto L2a;
                case 7: goto L22;
                default: goto L9;
            }
        L9:
            I.C0$d r2 = (I.C0.d) r2
            z0.C0 r4 = r2.f6585h
            java.lang.Object r4 = r4.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            r2 = 0
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L1d
            r0 = r1
        L1d:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        L22:
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L2a:
            m0.i r2 = (p251m0.C5429i) r2
            boolean r4 = r2.f64707V
            if (r4 != 0) goto L49
            m0.q r4 = r2.f64705T
            z0.C0 r4 = r4.f64756r
            java.lang.Object r4 = r4.getValue()
            m0.q$a r4 = (m0.q.a) r4
            m0.q$a r0 = m0.q.a.Touch
            if (r4 == r0) goto L49
            U0.c r4 = new U0.c
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r4.<init>(r0)
            goto L62
        L49:
            l0.m1 r4 = r2.f64704Q
            m0.q r0 = r2.f64705T
            l0.l1 r1 = r2.f64706U
            z0.C0 r2 = r2.f64708W
            java.lang.Object r2 = r2.getValue()
            O1.l r2 = (O1.l) r2
            long r2 = r2.f14406a
            long r0 = p251m0.C5426f.a(r4, r0, r1, r2)
            U0.c r4 = new U0.c
            r4.<init>(r0)
        L62:
            return r4
        L63:
            lb.b r2 = (p243lb.b) r2
            ai.t r4 = r2.f64299f
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r4 = (com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface) r4
            return r4
        L6e:
            la.d r2 = (p242la.C5328d) r2
            bi.d r4 = r2.f63903m
            r0 = 2131361921(0x7f0a0081, float:1.8343608E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.invoke(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L7f:
            int r4 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r2 = (com.apple.android.music.social.fragments.SocialProfileFragment) r2
            r2.v1(r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L89:
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r4 = com.apple.android.music.profiles.CuratorViewModel.g(r2)
            return r4
        L90:
            com.apple.android.music.player2.m r4 = com.apple.android.music.player2.EnumC3996m.OVERFLOW
            int r4 = r4.getId()
            com.apple.android.music.player2.FullScreenVideoViewModel r2 = (com.apple.android.music.player2.FullScreenVideoViewModel) r2
            r2.setBottomSheetMenuId(r4)
            r2.setShowBottomSheet(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        La1:
            com.apple.android.music.social.lightidentity.a r2 = (com.apple.android.music.social.lightidentity.a) r2
            q8.i7 r4 = r2.f50289b
            if (r4 == 0) goto Lab
            r0 = 0
            r4.o0(r0)
        Lab:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
