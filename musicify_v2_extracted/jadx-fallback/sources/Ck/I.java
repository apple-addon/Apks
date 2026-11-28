package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class I implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2216c;

    public /* synthetic */ I(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2214a = r2
            r0.f2215b = r1
            r0.f2216c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r11.f2216c
            java.lang.Object r3 = r11.f2215b
            int r11 = r11.f2214a
            switch(r11) {
                case 0: goto L224;
                case 1: goto L217;
                case 2: goto L1dc;
                case 3: goto Lad;
                case 4: goto L33;
                case 5: goto L16;
                default: goto Lb;
            }
        Lb:
            java.lang.String r12 = (java.lang.String) r12
            com.apple.android.music.replayinapp.ReplayRoomFragment r3 = (com.apple.android.music.replayinapp.ReplayRoomFragment) r3
            java.io.File r2 = (java.io.File) r2
            kotlin.Unit r11 = com.apple.android.music.replayinapp.ReplayRoomFragment.J1(r3, r2, r12)
            return r11
        L16:
            z0.S r12 = (p506z0.S) r12
            java.lang.String r11 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r12, r11)
            k8.g1 r11 = new k8.g1
            com.apple.android.music.concerts.ConcertHubLocationPickerFragment$c r2 = (com.apple.android.music.concerts.ConcertHubLocationPickerFragment.c) r2
            r11.<init>(r2)
            androidx.lifecycle.C r3 = (androidx.lifecycle.C) r3
            androidx.lifecycle.u r12 = r3.getLifecycle()
            r12.a(r11)
            I0.c r12 = new I0.c
            r12.<init>(r3, r1, r11)
            return r12
        L33:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r12
            int r11 = com.apple.android.music.room.MultiRoomFragment.f48582f
            java.util.Objects.toString(r12)
            com.apple.android.music.room.MultiRoomFragment r3 = (com.apple.android.music.room.MultiRoomFragment) r3
            r3.showLoader(r0)
            if (r12 == 0) goto La7
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r12.getData()
            if (r11 == 0) goto Laa
            java.lang.Object r11 = p042bi.n.S(r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            if (r11 == 0) goto Laa
            com.apple.android.music.room.MultiRoomEpoxyController r2 = (com.apple.android.music.room.MultiRoomEpoxyController) r2
            r2.setData(r11)
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L5d
            r12.getName()
        L5d:
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r11.getAttributes()
            if (r12 == 0) goto L6c
            com.apple.android.music.mediaapi.models.internals.Title r12 = r12.getTitle()
            if (r12 == 0) goto L6c
            r12.getStringForDisplay()
        L6c:
            boolean r12 = r11.hasUber()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            if (r12 == 0) goto L8d
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r12 = r3.f48583a
            if (r12 == 0) goto La3
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r1, r2)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r2 = r2.getContainerBottomGradientOverlayColor()
            r4 = 24
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.c(r12, r1, r2, r0, r4)
            goto La3
        L8d:
            com.apple.android.music.common.recyclerview.ScrollInterceptingEpoxyRecyclerView r12 = r3.f48583a
            if (r12 == 0) goto La3
            androidx.lifecycle.C r0 = r3.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r0, r2)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r2 = r3.getFloatingElementsViewModel()
            androidx.lifecycle.H r2 = r2.getContainerBottomGradientOverlayColor()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.d(r12, r0, r2, r1)
        La3:
            r3.s1(r11)
            goto Laa
        La7:
            r3.showResponseErrorPage(r1)
        Laa:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lad:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            int r11 = com.apple.android.music.common.activity.BaseActivity.f41145R0
            r4 = r3
            com.apple.android.music.common.activity.BaseActivity r4 = (com.apple.android.music.common.activity.BaseActivity) r4
            r4.getClass()
            boolean r11 = r12.booleanValue()
            com.apple.android.music.utils.K0 r2 = (com.apple.android.music.utils.K0) r2
            r12 = 0
            if (r11 == 0) goto Lca
            java.lang.String r11 = r2.f51141a
            boolean r11 = com.apple.android.music.utils.J0.i(r11)
            if (r11 == 0) goto Lca
            goto L1db
        Lca:
            java.lang.String r11 = r2.f51141a
            boolean r11 = com.apple.android.music.utils.J0.i(r11)
            if (r11 == 0) goto Le6
            com.apple.android.music.utils.x r11 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR
            if (r11 != r0) goto Le6
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r11 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$c r11 = new com.apple.android.music.utils.StoreListener$c
            r11.<init>()
            com.apple.android.music.utils.StoreListener.c(r11)
            goto L1db
        Le6:
            java.lang.String r11 = r2.f51141a
            boolean r0 = com.apple.android.music.utils.J0.h(r4, r11)
            if (r0 == 0) goto Lf3
            r4.W(r2)
            goto L1db
        Lf3:
            gc.d r0 = p144gc.d.d()
            r0.getClass()
            boolean r0 = p144gc.d.f(r4)
            if (r0 == 0) goto L1d8
            androidx.fragment.app.H r0 = r4.M()
            boolean r0 = r0.Q()
            if (r0 != 0) goto L1db
            java.lang.String r0 = "subscribe"
            boolean r0 = r0.equals(r11)
            java.lang.String r1 = "reason"
            java.lang.String r3 = "request_params"
            if (r0 == 0) goto L134
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.String r11 = "splash"
            java.lang.String r6 = "splash"
            if (r6 != r11) goto L126
            java.lang.String r11 = "welcomeAppLaunch"
            r9.put(r1, r11)
        L126:
            java.lang.String r8 = "welcome"
            java.lang.String r5 = "subscribe"
            r7 = 0
            android.content.Intent r11 = com.apple.android.music.utils.J0.e(r4, r5, r6, r7, r8, r9)
            android.os.Bundle r11 = r11.getExtras()
            goto L1a2
        L134:
            java.lang.String r0 = "redeemsrv_success"
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L151
            com.apple.android.music.utils.J0 r11 = r4.f39973j0
            r11.getClass()
            r8 = 0
            r10 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = "upsell"
            r9 = 0
            android.content.Intent r11 = com.apple.android.music.utils.J0.d(r5, r6, r7, r8, r9, r10)
            android.os.Bundle r11 = r11.getExtras()
            goto L1a2
        L151:
            java.lang.String r0 = r2.f51143c
            java.lang.String r5 = r2.f51142b
            java.lang.String r6 = "sonosauth"
            boolean r7 = r11.equalsIgnoreCase(r6)
            java.lang.String r8 = "bag_key"
            if (r7 == 0) goto L16b
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            r11.putString(r8, r6)
            r11.putSerializable(r3, r12)
            goto L19d
        L16b:
            java.lang.String r7 = "welcome-carrier"
            boolean r7 = r11.equalsIgnoreCase(r7)
            if (r7 == 0) goto L18a
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            r11.putString(r8, r6)
            r11.putSerializable(r3, r12)
            android.os.Bundle r11 = new android.os.Bundle
            r11.<init>()
            r11.putString(r8, r6)
            r11.putSerializable(r3, r12)
            goto L19d
        L18a:
            java.lang.String r6 = "pipl_required"
            boolean r6 = r11.equalsIgnoreCase(r6)
            if (r6 == 0) goto L199
            java.lang.String r11 = "https://apps.mzstatic.com/content/e522f431ae254056b615da223530d623/privacy-consent"
            android.os.Bundle r11 = com.apple.android.music.utils.J0.c(r12, r11, r0)
            goto L19d
        L199:
            android.os.Bundle r11 = com.apple.android.music.utils.J0.c(r11, r12, r0)
        L19d:
            if (r5 == 0) goto L1a2
            r11.putString(r1, r5)
        L1a2:
            if (r11 == 0) goto L1d1
            java.lang.String r0 = "isTablet"
            boolean r1 = com.apple.android.music.utils.f1.j(r4)
            r11.putBoolean(r0, r1)
            java.lang.String r0 = "fragment_requestcode"
            r1 = 1001(0x3e9, float:1.403E-42)
            r11.putInt(r0, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r2.f51144d
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f51145e
            if (r1 == 0) goto L1cc
            if (r0 != 0) goto L1c1
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
        L1c1:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r2.f51145e
            java.lang.String r1 = r1.getId()
            java.lang.String r2 = "adamId"
            r0.put(r2, r1)
        L1cc:
            if (r0 == 0) goto L1d1
            r11.putSerializable(r3, r0)
        L1d1:
            r0 = 2131364443(0x7f0a0a5b, float:1.8348723E38)
            M9.p.b(r4, r0, r11)
            goto L1db
        L1d8:
            r4.Q0()
        L1db:
            return r12
        L1dc:
            m1.y0$a r12 = (m1.y0.a) r12
            b0.X0 r2 = (p024b0.X0) r2
            oi.a<java.lang.Boolean> r11 = r2.f34432a
            java.util.List r3 = (java.util.List) r3
            java.util.ArrayList r11 = p024b0.S.d(r3, r11)
            if (r11 == 0) goto L214
            int r2 = r11.size()
        L1ee:
            if (r0 >= r2) goto L214
            java.lang.Object r3 = r11.get(r0)
            kotlin.Pair r3 = (kotlin.Pair) r3
            java.lang.Object r4 = r3.component1()
            m1.y0 r4 = (p252m1.y0) r4
            java.lang.Object r3 = r3.component2()
            oi.a r3 = (p308oi.a) r3
            if (r3 == 0) goto L20d
            java.lang.Object r3 = r3.invoke()
            O1.j r3 = (O1.j) r3
            long r5 = r3.f14400a
            goto L20f
        L20d:
            r5 = 0
        L20f:
            m1.y0.a.j(r12, r4, r5)
            int r0 = r0 + r1
            goto L1ee
        L214:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L217:
            oi.l r3 = (p308oi.l) r3
            r3.invoke(r12)
            oi.l r2 = (p308oi.l) r2
            r2.invoke(r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L224:
            Ck.l r12 = (Ck.InterfaceC1027l) r12
            java.lang.String r11 = "item"
            kotlin.jvm.internal.l.g(r12, r11)
            Ck.K r3 = (Ck.K) r3
            java.util.HashSet<java.lang.Object> r11 = r3.f2234r
            java.lang.Object r4 = r12.getKey()
            boolean r11 = r11.contains(r4)
            if (r11 == 0) goto L28e
            int[] r11 = Ck.K.a.f2241d
            Ck.t0 r4 = r3.f2224g
            int r4 = r4.ordinal()
            r11 = r11[r4]
            r4 = 2
            if (r11 == r1) goto L24f
            if (r11 != r4) goto L249
            goto L28d
        L249:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L24f:
            O.D0 r11 = r3.f()
            int[] r3 = Ck.K.a.f2238a
            int r11 = r11.ordinal()
            r11 = r3[r11]
            Ck.l r2 = (Ck.InterfaceC1027l) r2
            if (r11 == r1) goto L27c
            if (r11 != r4) goto L276
            long r11 = r12.d()
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r3
            int r11 = (int) r11
            long r5 = r2.d()
            long r2 = r5 & r3
            int r12 = (int) r2
            if (r11 != r12) goto L28e
            goto L28d
        L276:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L27c:
            long r11 = r12.d()
            r3 = 32
            long r11 = r11 >> r3
            int r11 = (int) r11
            long r4 = r2.d()
            long r2 = r4 >> r3
            int r12 = (int) r2
            if (r11 != r12) goto L28e
        L28d:
            r0 = r1
        L28e:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r0)
            return r11
    }
}
