package Sb;

/* JADX INFO: renamed from: Sb.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2307w1 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f20528b;

    public /* synthetic */ C2307w1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f20527a = r2
            r0.f20528b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r10 = this;
            r0 = 0
            int r1 = r10.f20527a
            switch(r1) {
                case 0: goto L131;
                case 1: goto L125;
                case 2: goto L108;
                case 3: goto Lfb;
                case 4: goto Leb;
                case 5: goto Ldf;
                case 6: goto Lc6;
                case 7: goto Lb0;
                case 8: goto La1;
                case 9: goto L8f;
                case 10: goto L4c;
                case 11: goto L42;
                case 12: goto L2e;
                case 13: goto L1d;
                default: goto L6;
            }
        L6:
            int r0 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.replayinapp.ReplayInAppFragment r10 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r10
            r10.dismissAlertDialog()
            androidx.lifecycle.d0 r10 = r10.f48406b
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.replayinapp.ReplayShareViewModel r10 = (com.apple.android.music.replayinapp.ReplayShareViewModel) r10
            r10.cancelDownloading()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L1d:
            java.lang.Object r10 = r10.f20528b
            mc.H r10 = (p263mc.H) r10
            java.lang.String r1 = r10.f65232b
            mc.O r1 = p263mc.O.f65263a
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r10.f65234d
            r2 = 6
            p263mc.O.k(r1, r10, r0, r0, r2)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L2e:
            I.p r0 = p311p0.X.f67568a
            java.lang.Object r10 = r10.f20528b
            z0.D1 r10 = (p506z0.D1) r10
            java.lang.Object r10 = r10.getValue()
            U0.c r10 = (U0.c) r10
            long r0 = r10.f21743a
            U0.c r10 = new U0.c
            r10.<init>(r0)
            return r10
        L42:
            java.lang.Object r10 = r10.f20528b
            java.util.concurrent.atomic.AtomicInteger r10 = (java.util.concurrent.atomic.AtomicInteger) r10
            r10.decrementAndGet()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L4c:
            java.lang.Object r10 = r10.f20528b
            r3 = r10
            j3.h r3 = (p195j3.C5088h) r3
            Qa.b r10 = r3.f60070e
            java.lang.Object r10 = r10.invoke()
            java.lang.Number r10 = (java.lang.Number) r10
            long r4 = r10.longValue()
            kotlin.jvm.internal.E r1 = new kotlin.jvm.internal.E
            r1.<init>()
            kotlin.jvm.internal.E r2 = new kotlin.jvm.internal.E
            r2.<init>()
            java.lang.Object r10 = r3.f60072g
            monitor-enter(r10)
            long r6 = r3.f60074j     // Catch: java.lang.Throwable -> L8c
            long r6 = r4 - r6
            r1.f62968a = r6     // Catch: java.lang.Throwable -> L8c
            int r0 = r3.f60073h     // Catch: java.lang.Throwable -> L8c
            long r6 = (long) r0     // Catch: java.lang.Throwable -> L8c
            r8 = 1000000000(0x3b9aca00, double:4.94065646E-315)
            long r8 = r8 / r6
            r2.f62968a = r8     // Catch: java.lang.Throwable -> L8c
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r10)
            j3.G r10 = r3.f60066a
            j3.f r0 = new j3.f
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r6)
            r1 = 3
            r2 = 0
            Nj.C1699g.c(r10, r2, r2, r0, r1)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L8c:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        L8f:
            com.apple.android.music.common.views.b0 r0 = new com.apple.android.music.common.views.b0
            r1 = 2131361921(0x7f0a0081, float:1.8343608E38)
            r0.<init>(r1)
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.songcredits2.SongCreditsFragment r10 = (com.apple.android.music.songcredits2.SongCreditsFragment) r10
            r10.onOptionsItemSelected(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        La1:
            java.lang.Object r10 = r10.f20528b
            java.lang.Exception r10 = (java.lang.Exception) r10
            java.lang.String r10 = r10.getMessage()
            java.lang.String r0 = "loadUserProfileWithHandleSuggestion() - Error loading handle suggestions: "
            java.lang.String r10 = A.b.e(r0, r10)
            return r10
        Lb0:
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment r10 = (com.apple.android.music.social.fragments.SocialProfileFollowRequestsFragment) r10
            androidx.fragment.app.t r10 = r10.getActivity()
            if (r10 == 0) goto Lc3
            e.y r10 = r10.m0()
            if (r10 == 0) goto Lc3
            r10.d()
        Lc3:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Lc6:
            int r0 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r10 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r10
            O4.w r0 = E1.M.g(r10)
            O4.L r3 = r10.f49257b
            r4 = 0
            r1 = 2131364292(0x7f0a09c4, float:1.8348417E38)
            r2 = 0
            r5 = 10
            M9.p.p(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        Ldf:
            com.apple.android.music.search.d r0 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            Ga.c r0 = new Ga.c
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r10 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r10
            r0.<init>(r10)
            return r0
        Leb:
            java.lang.Object r10 = r10.f20528b
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            r0 = 1120403456(0x42c80000, float:100.0)
            float r10 = r10 / r0
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            return r10
        Lfb:
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r10
            boolean r10 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.a(r10)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
        L108:
            java.lang.Object r10 = r10.f20528b
            V.Z r10 = (V.Z) r10
            V.E r10 = r10.i()
            java.util.List r10 = r10.h()
            java.lang.Object r10 = p042bi.v.m0(r10)
            V.n r10 = (V.InterfaceC2523n) r10
            if (r10 == 0) goto L120
            int r0 = r10.getIndex()
        L120:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
            return r10
        L125:
            int r0 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            java.lang.Object r10 = r10.f20528b
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r10 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment) r10
            r10.finish()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L131:
            java.lang.Object r10 = r10.f20528b
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            java.lang.Object r0 = r10.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r10.setValue(r0)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
