package F7;

/* JADX INFO: renamed from: F7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1123b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3991b;

    public /* synthetic */ C1123b(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3990a = r2
            r0.f3991b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f3991b
            int r3 = r3.f3990a
            switch(r3) {
                case 0: goto L8d;
                case 1: goto L7e;
                case 2: goto L6d;
                case 3: goto L5c;
                case 4: goto L41;
                case 5: goto L32;
                case 6: goto L2a;
                case 7: goto L1f;
                default: goto L8;
            }
        L8:
            mc.s r1 = (p263mc.AbstractC5499s) r1
            androidx.fragment.app.t r3 = r1.getActivity()
            if (r3 == 0) goto L13
            r3.setResult(r0)
        L13:
            androidx.fragment.app.t r3 = r1.getActivity()
            if (r3 == 0) goto L1c
            r3.finish()
        L1c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1f:
            lb.b r1 = (p243lb.b) r1
            ai.t r3 = r1.f64296c
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.storeapi.stores.ConfigurationStore r3 = (com.apple.android.music.storeapi.stores.ConfigurationStore) r3
            return r3
        L2a:
            oi.a r1 = (p308oi.a) r1
            r1.invoke()
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L32:
            int r3 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            ic.b r3 = new ic.b
            com.apple.android.music.figarometrics.events.PageRenderEvent r0 = new com.apple.android.music.figarometrics.events.PageRenderEvent
            com.apple.android.music.social.fragments.SocialProfileFragment r1 = (com.apple.android.music.social.fragments.SocialProfileFragment) r1
            r0.<init>(r1)
            r3.<init>(r0)
            return r3
        L41:
            int r3 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r1 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r1
            com.apple.android.music.settings2.model.AccountSettingsViewModel r3 = r1.s1()
            r3.setSignOutDialogOpen(r0)
            com.apple.android.music.settings2.model.AccountSettingsViewModel r3 = r1.s1()
            F7.c r0 = new F7.c
            r2 = 7
            r0.<init>(r1, r2)
            r3.signOut(r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L5c:
            int r3 = com.apple.android.music.search2.RecentlySearchedFragment.f49053m0
            ic.a r3 = new ic.a
            com.apple.android.music.search2.RecentlySearchedFragment r1 = (com.apple.android.music.search2.RecentlySearchedFragment) r1
            androidx.fragment.app.t r0 = r1.getActivity()
            r1.getParentFragment()
            r3.<init>(r0)
            return r3
        L6d:
            int r3 = com.apple.android.music.search.fragments.viewpager.C4063b.f48984n0
            ic.a r3 = new ic.a
            com.apple.android.music.search.fragments.viewpager.b r1 = (com.apple.android.music.search.fragments.viewpager.C4063b) r1
            androidx.fragment.app.t r0 = r1.getActivity()
            r1.getParentFragment()
            r3.<init>(r0)
            return r3
        L7e:
            r3 = 2
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r3 = r1.get(r3)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r3, r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            return r3
        L8d:
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r1 = (com.apple.android.music.collection2.viewmodel.AlbumViewModel) r1
            Qj.x0 r3 = com.apple.android.music.collection2.viewmodel.AlbumViewModel.p(r1)
            return r3
    }
}
