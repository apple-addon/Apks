package I;

/* JADX INFO: renamed from: I.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1263s0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6855b;

    public /* synthetic */ C1263s0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6854a = r2
            r0.f6855b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r5.f6855b
            int r5 = r5.f6854a
            switch(r5) {
                case 0: goto Lc6;
                case 1: goto Lbf;
                case 2: goto Lb5;
                case 3: goto La7;
                case 4: goto L8f;
                case 5: goto L75;
                case 6: goto L67;
                case 7: goto L2f;
                default: goto L9;
            }
        L9:
            int r5 = com.apple.android.music.replayinapp.ReplayInAppFragment.f48404e
            com.apple.android.music.ui.modal.a r5 = new com.apple.android.music.ui.modal.a
            com.apple.android.music.replayinapp.ReplayInAppFragment r2 = (com.apple.android.music.replayinapp.ReplayInAppFragment) r2
            android.content.Context r0 = r2.getContext()
            r1 = 0
            if (r0 == 0) goto L1e
            r3 = 2132019345(0x7f140891, float:1.9677022E38)
            java.lang.String r0 = r0.getString(r3)
            goto L1f
        L1e:
            r0 = r1
        L1f:
            N5.Q r3 = new N5.Q
            r4 = 10
            r3.<init>(r2, r4)
            r5.<init>(r0, r1, r3)
            r2.showAlertDialog(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L2f:
            l0.b1 r2 = (p233l0.b1) r2
            b0.T0 r5 = r2.f63158X
            int r5 = r5.a()
            r3 = 6
            if (r5 != r3) goto L46
            z0.E1 r5 = p312p1.C5675o0.f67967i
            java.lang.Object r5 = p291o1.C5567i.a(r2, r5)
            T0.o r5 = (T0.InterfaceC2347o) r5
            r5.d(r0)
            goto L62
        L46:
            r3 = 5
            if (r5 != r3) goto L56
            z0.E1 r5 = p312p1.C5675o0.f67967i
            java.lang.Object r5 = p291o1.C5567i.a(r2, r5)
            T0.o r5 = (T0.InterfaceC2347o) r5
            r1 = 2
            r5.d(r1)
            goto L62
        L56:
            r3 = 7
            if (r5 != r3) goto L61
            p1.a1 r5 = r2.x2()
            r5.b()
            goto L62
        L61:
            r0 = r1
        L62:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            return r5
        L67:
            int r5 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r2
            com.apple.android.music.settings2.model.AccountSettingsViewModel r5 = r2.s1()
            r5.setSignOutDialogOpen(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L75:
            com.apple.android.music.search.d r5 = com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment.l
            com.apple.android.music.search2.SearchLandingEpoxyController r5 = new com.apple.android.music.search2.SearchLandingEpoxyController
            com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment r2 = (com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment) r2
            android.content.Context r0 = r2.getContext()
            com.apple.android.music.search2.SearchLandingViewModel r1 = r2.t1()
            ai.t r2 = r2.f48843f
            java.lang.Object r2 = r2.getValue()
            Ga.c r2 = (Ga.c) r2
            r5.<init>(r0, r1, r2)
            return r5
        L8f:
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            ja.E0 r5 = new ja.E0
            vi.l<java.lang.Object>[] r0 = p202ja.C0.f60403a
            com.apple.android.music.AppleMusicApplication r2 = (com.apple.android.music.AppleMusicApplication) r2
            N2.c r0 = p202ja.C0.f60404b
            vi.l<java.lang.Object>[] r3 = p202ja.C0.f60403a
            r1 = r3[r1]
            java.lang.Object r0 = r0.a(r2, r1)
            K2.i r0 = (K2.InterfaceC1581i) r0
            r5.<init>(r0)
            return r5
        La7:
            int r5 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r2 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment) r2
            z0.C0 r0 = r2.f43439e
            r0.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lb5:
            int r5 = p033b9.AbstractC3088b.f35476d
            b9.b r2 = (p033b9.AbstractC3088b) r2
            r2.x1()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lbf:
            androidx.lifecycle.CoroutineLiveData r2 = (androidx.lifecycle.CoroutineLiveData) r2
            kotlin.Unit r5 = androidx.lifecycle.CoroutineLiveData.a(r2)
            return r5
        Lc6:
            I.n r2 = (I.C1253n) r2
            r2.f6807f = r1
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
