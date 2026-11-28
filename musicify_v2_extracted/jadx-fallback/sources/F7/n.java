package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4010b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4009a = r2
            r0.f4010b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            java.lang.Object r0 = r2.f4010b
            int r2 = r2.f4009a
            switch(r2) {
                case 0: goto Lab;
                case 1: goto L9b;
                case 2: goto L8e;
                case 3: goto L7c;
                case 4: goto L69;
                case 5: goto L52;
                case 6: goto L48;
                case 7: goto L38;
                case 8: goto L30;
                case 9: goto L24;
                case 10: goto L12;
                default: goto L7;
            }
        L7:
            z0.q0 r0 = (p506z0.InterfaceC6995q0) r0
            float r2 = r0.a()
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
        L12:
            int r2 = com.apple.android.music.replayinapp.MilestoneFullScreenFragment.f48385c
            com.apple.android.music.common.views.b0 r2 = new com.apple.android.music.common.views.b0
            r1 = 2131364295(0x7f0a09c7, float:1.8348423E38)
            r2.<init>(r1)
            com.apple.android.music.replayinapp.MilestoneFullScreenFragment r0 = (com.apple.android.music.replayinapp.MilestoneFullScreenFragment) r0
            r0.onOptionsItemSelected(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L24:
            la.v0 r0 = (p242la.C5382v0) r0
            oi.a<kotlin.Unit> r2 = r0.f64199h
            if (r2 == 0) goto L2d
            r2.invoke()
        L2d:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L30:
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L38:
            com.apple.android.music.common.views.b0 r2 = new com.apple.android.music.common.views.b0
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            r2.<init>(r1)
            com.apple.android.music.concerts.ConcertDetailsFragment r0 = (com.apple.android.music.concerts.ConcertDetailsFragment) r0
            r0.onOptionsItemSelected(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L48:
            int r2 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r0 = (com.apple.android.music.social.fragments.SocialProfileFragment) r0
            r0.u1()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L52:
            int r2 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            boolean r2 = F9.o.t()
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r0
            if (r2 == 0) goto L60
            r0.F()
            goto L63
        L60:
            r0.Z0()
        L63:
            r0.u()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L69:
            int r2 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.navigation.deeplink.z r2 = new com.apple.android.music.navigation.deeplink.z
            com.apple.android.music.common.MainActivity r0 = (com.apple.android.music.common.MainActivity) r0
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r1 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            r2.<init>(r0)
            return r2
        L7c:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.common.views.b0 r2 = new com.apple.android.music.common.views.b0
            r1 = 2131364299(0x7f0a09cb, float:1.8348431E38)
            r2.<init>(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r0
            r0.onOptionsItemSelected(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L8e:
            db.b r0 = (p079db.b) r0
            boolean r2 = r0.f56693d
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            z0.C0 r2 = C4.f.h(r2)
            return r2
        L9b:
            O4.E r0 = (O4.E) r0
            java.lang.String r2 = r0.f14611e
            if (r2 == 0) goto La9
            Gj.n r0 = new Gj.n
            Gj.q r1 = Gj.q.IGNORE_CASE
            r0.<init>(r2, r1)
            goto Laa
        La9:
            r0 = 0
        Laa:
            return r0
        Lab:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r0
            Qj.x0 r2 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.e(r0)
            return r2
    }
}
