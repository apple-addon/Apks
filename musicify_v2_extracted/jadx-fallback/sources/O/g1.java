package O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14005b;

    public /* synthetic */ g1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14004a = r2
            r0.f14005b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r9.f14005b
            int r9 = r9.f14004a
            switch(r9) {
                case 0: goto L159;
                case 1: goto L13b;
                case 2: goto L12d;
                case 3: goto Lf7;
                case 4: goto Le1;
                case 5: goto Ld8;
                case 6: goto Lc6;
                case 7: goto L2c;
                case 8: goto L1f;
                default: goto L9;
            }
        L9:
            V0.M r10 = (V0.M) r10
            I.C0$d r2 = (I.C0.d) r2
            z0.C0 r9 = r2.f6585h
            java.lang.Object r9 = r9.getValue()
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            r10.r(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L1f:
            com.apple.mediaservices.amskit.webcontainers.IView r2 = (com.apple.mediaservices.amskit.webcontainers.IView) r2
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r10 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r10
            boolean r9 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.g(r2, r10)
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        L2c:
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r9 = r10.component1()
            android.content.Intent r9 = (android.content.Intent) r9
            java.lang.Object r10 = r10.component2()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r2 = (com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment) r2
            r0 = 32
            if (r10 != r0) goto Laf
            android.os.Bundle r5 = r9.getExtras()
            O4.w r9 = E1.M.g(r2)     // Catch: java.lang.Throwable -> L4d
            goto L53
        L4d:
            r0 = move-exception
            r9 = r0
            ai.q$a r9 = p020ai.r.a(r9)
        L53:
            boolean r10 = r9 instanceof ai.q.a
            if (r10 == 0) goto L58
            r9 = r1
        L58:
            r3 = r9
            O4.w r3 = (O4.C1812w) r3
            r9 = 0
            if (r3 == 0) goto L6c
            r2.showLoader(r9)
            r4 = 2131364288(0x7f0a09c0, float:1.8348409E38)
            r8 = 12
            r6 = 0
            r7 = 0
            M9.p.p(r3, r4, r5, r6, r7, r8)
            goto Lc3
        L6c:
            androidx.fragment.app.t r10 = r2.getActivity()
            if (r10 != 0) goto L73
            goto Lc3
        L73:
            androidx.fragment.app.H r0 = r10.M()
            boolean r0 = r0.Q()
            if (r0 == 0) goto L7e
            goto Lc3
        L7e:
            r2.showLoader(r9)
            r0 = 2131363655(0x7f0a0747, float:1.8347125E38)
            android.view.View r0 = r10.findViewById(r0)
            if (r0 != 0) goto L8b
            goto Lc3
        L8b:
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r2 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment
            r2.<init>()
            r2.setArguments(r5)
            androidx.fragment.app.H r10 = r10.M()
            r10.getClass()
            androidx.fragment.app.a r3 = new androidx.fragment.app.a
            r3.<init>(r10)
            int r10 = r0.getId()
            r3.e(r10, r2, r1)
            java.lang.String r10 = "DetailFragment"
            r3.c(r10)
            r3.h(r9)
            goto Lc3
        Laf:
            androidx.fragment.app.t r0 = r2.getActivity()
            boolean r3 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r3 == 0) goto Lba
            r1 = r0
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
        Lba:
            if (r1 == 0) goto Lc0
            r1.s0(r9, r10)
            goto Lc3
        Lc0:
            r2.startActivity(r9)
        Lc3:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lc6:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r9 = kotlin.jvm.internal.l.c(r10, r9)
            if (r9 == 0) goto Ld5
            com.apple.android.music.common.MainContentActivity r2 = (com.apple.android.music.common.MainContentActivity) r2
            r2.Z()
        Ld5:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Ld8:
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            kotlin.Unit r9 = com.apple.android.music.common.BaseActivityFragment.n1(r2, r10)
            return r9
        Le1:
            m1.A r10 = (p252m1.A) r10
            int r9 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            if (r10 == 0) goto Lef
            m1.A r9 = Gj.C1149a.m(r10)
            U0.d r1 = r9.N(r10, r0)
        Lef:
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lf7:
            java.lang.Integer r10 = (java.lang.Integer) r10
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            android.view.View r9 = r2.f38932c
            if (r9 == 0) goto L127
            android.view.ViewGroup$LayoutParams r0 = r9.getLayoutParams()
            if (r0 == 0) goto L11f
            android.view.ViewGroup$MarginLayoutParams r0 = (android.view.ViewGroup.MarginLayoutParams) r0
            r2.getContext()
            int r10 = r10.intValue()
            android.content.Context r1 = r2.requireContext()
            int r1 = com.apple.android.music.utils.f1.d(r1)
            int r1 = r1 + r10
            r0.topMargin = r1
            r9.setLayoutParams(r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L11f:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException
            java.lang.String r10 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r9.<init>(r10)
            throw r9
        L127:
            java.lang.String r9 = "collaborationToolbarTooltipViewLayout"
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L12d:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r9 = r10.intValue()
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L13b:
            r9.g r10 = (p359r9.g) r10
            java.util.Objects.toString(r10)
            com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment) r2
            com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel r9 = r2.d1()
            android.os.Bundle r10 = new android.os.Bundle
            r10.<init>()
            java.lang.String r1 = "leaveCollab"
            r10.putBoolean(r1, r0)
            r9.setResultBundle(r10)
            com.apple.android.music.utils.ExtensionsKt.w(r2)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L159:
            U0.c r10 = (U0.c) r10
            O.m1 r2 = (O.m1) r2
            O.O0 r9 = r2.f14100k
            long r0 = r10.f21743a
            int r10 = r2.f14099j
            long r9 = r2.c(r9, r0, r10)
            U0.c r0 = new U0.c
            r0.<init>(r9)
            return r0
    }
}
