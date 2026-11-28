package p033b9;

/* JADX INFO: renamed from: b9.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3099m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35544b;

    public /* synthetic */ C3099m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f35543a = r2
            r0.f35544b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.Object r0 = r3.f35544b
            int r3 = r3.f35543a
            switch(r3) {
                case 0: goto Ld8;
                case 1: goto Lca;
                case 2: goto Lc1;
                case 3: goto L8d;
                case 4: goto L7c;
                case 5: goto L69;
                case 6: goto L3c;
                case 7: goto L2f;
                case 8: goto L12;
                default: goto L7;
            }
        L7:
            O1.c r4 = (O1.c) r4
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r3 = r0.invoke()
            U0.c r3 = (U0.c) r3
            return r3
        L12:
            z0.S r4 = (p506z0.S) r4
            java.lang.String r3 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r4, r3)
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.String r4 = "name"
            java.lang.String r1 = "Artist Upcoming Concerts"
            r3.<init>(r4, r1)
            java.util.Map r3 = p042bi.G.o(r3)
            com.apple.android.music.metrics.c.i(r0, r3)
            k8.h r3 = new k8.h
            r3.<init>()
            return r3
        L2f:
            com.apple.android.music.storeapi.model.UserProfile r0 = (com.apple.android.music.storeapi.model.UserProfile) r0
            com.apple.android.music.storeapi.model.UserProfile r4 = (com.apple.android.music.storeapi.model.UserProfile) r4
            boolean r3 = com.apple.android.music.storeapi.stores.UserProfileStore.a(r0, r4)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L3c:
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            int r1 = com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment.f49481b
            com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment r0 = (com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment) r0
            android.content.Context r0 = r0.getContext()
            if (r0 != 0) goto L4f
            kotlin.Unit r3 = kotlin.Unit.f62964a
            goto L68
        L4f:
            android.content.res.Resources r1 = r0.getResources()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r2 = 2131886118(0x7f120026, float:1.9406806E38)
            java.lang.String r3 = r1.getQuantityString(r2, r3, r4)
            r4 = 0
            android.widget.Toast r3 = android.widget.Toast.makeText(r0, r3, r4)
            r3.show()
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L68:
            return r3
        L69:
            com.apple.android.music.utils.K0 r4 = (com.apple.android.music.utils.K0) r4
            int r3 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.f49111U0
            r3 = 1
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r0 = (com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity) r0
            r0.o0(r3)
            kotlin.jvm.internal.l.d(r4)
            r0.W(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L7c:
            com.apple.android.music.player.a r4 = (com.apple.android.music.player.C3882a) r4
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment r0 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment) r0
            com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController r3 = r0.f48910i0
            if (r3 == 0) goto L8a
            kotlin.jvm.internal.l.d(r4)
            r3.setPlaybackState(r4)
        L8a:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L8d:
            java.lang.Integer r4 = (java.lang.Integer) r4
            com.apple.android.music.profiles.GenericProfileFragment r0 = (com.apple.android.music.profiles.GenericProfileFragment) r0
            android.view.View r3 = r0.f47612d
            if (r3 == 0) goto Lba
            android.view.ViewGroup$LayoutParams r1 = r3.getLayoutParams()
            if (r1 == 0) goto Lb2
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            int r4 = r4.intValue()
            android.content.Context r0 = r0.requireContext()
            int r0 = com.apple.android.music.utils.f1.d(r0)
            int r0 = r0 + r4
            r1.topMargin = r0
            r3.setLayoutParams(r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Lb2:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r3.<init>(r4)
            throw r3
        Lba:
            java.lang.String r3 = "classicalPrestoTooltipViewLayout"
            kotlin.jvm.internal.l.m(r3)
            r3 = 0
            throw r3
        Lc1:
            com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider r0 = (com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider) r0
            com.apple.android.music.common.v0 r4 = (com.apple.android.music.common.v0) r4
            kotlin.Unit r3 = com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider.a(r0, r4)
            return r3
        Lca:
            java.util.List r4 = (java.util.List) r4
            com.google.android.material.tabs.c r0 = (com.google.android.material.tabs.c) r0
            boolean r3 = r0.f55180g
            if (r3 != 0) goto Ld5
            r0.a()
        Ld5:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Ld8:
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r4, r3)
            int r3 = com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment.f43335e
            z0.t0 r0 = (p506z0.InterfaceC7000t0) r0
            r0.setValue(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
