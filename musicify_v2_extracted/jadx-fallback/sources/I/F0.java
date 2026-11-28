package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6604c;

    public /* synthetic */ F0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f6602a = r2
            r0.f6603b = r1
            r0.f6604c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            r0 = 3
            r1 = 0
            java.lang.Object r2 = r12.f6603b
            java.lang.Object r3 = r12.f6604c
            int r12 = r12.f6602a
            switch(r12) {
                case 0: goto L111;
                case 1: goto Le5;
                case 2: goto Lc6;
                case 3: goto Lbb;
                case 4: goto L26;
                case 5: goto L1b;
                default: goto Lb;
            }
        Lb:
            X0.e r13 = (X0.e) r13
            w0.B5$a r3 = (w0.B5.a) r3
            long r0 = r3.a()
            V0.U r2 = (V0.U) r2
            V0.V.b(r13, r2, r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L1b:
            org.bytedeco.javacpp.tools.InfoMap r3 = (org.bytedeco.javacpp.tools.InfoMap) r3
            com.apple.mediaservices.amskit.bindings.CollectInfoMaps r13 = (com.apple.mediaservices.amskit.bindings.CollectInfoMaps) r13
            com.apple.mediaservices.amskit.bindings.NativeLibraryConfig r2 = (com.apple.mediaservices.amskit.bindings.NativeLibraryConfig) r2
            kotlin.Unit r12 = com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.a(r2, r3, r13)
            return r12
        L26:
            U.E r13 = (U.E) r13
            int r12 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            java.lang.String r12 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r13, r12)
            H0.h r12 = com.apple.android.music.settings2.fragment.o.f49559a
            U.E.f(r13, r1, r12, r0)
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r12 = r3.getValue()
            Sa.g0 r12 = (Sa.g0) r12
            java.util.List<Sa.e0> r12 = r12.f19292b
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r12 = r12.isEmpty()
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r2 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r2
            r4 = 1
            if (r12 != 0) goto L64
            java.lang.Object r12 = r3.getValue()
            Sa.g0 r12 = (Sa.g0) r12
            java.util.List<Sa.e0> r12 = r12.f19292b
            com.apple.android.music.settings2.fragment.j r3 = new com.apple.android.music.settings2.fragment.j
            F7.e r2 = r2.f49283e
            r3.<init>(r12, r2)
            H0.h r12 = new H0.h
            r2 = 1437098918(0x55a863a6, float:2.3143243E13)
            r12.<init>(r2, r3, r4)
            U.E.f(r13, r1, r12, r0)
            goto Lb8
        L64:
            java.lang.Object r12 = r3.getValue()
            Sa.g0 r12 = (Sa.g0) r12
            Sa.d0 r12 = r12.f19293c
            if (r12 == 0) goto Lb8
            com.apple.android.music.settings2.fragment.f r3 = new com.apple.android.music.settings2.fragment.f
            r3.<init>(r12)
            H0.h r5 = new H0.h
            r6 = 1062087352(0x3f4e2ab8, float:0.80533934)
            r5.<init>(r6, r3, r4)
            U.E.f(r13, r1, r5, r0)
            java.lang.String r3 = r12.f19278f
            if (r3 != 0) goto L8c
            java.lang.Object r3 = r12.f19279g
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L9e
        L8c:
            com.apple.android.music.settings2.fragment.g r3 = new com.apple.android.music.settings2.fragment.g
            Sb.w r5 = r2.f49284f
            r3.<init>(r12, r5)
            H0.h r5 = new H0.h
            r6 = -772942467(0xffffffffd1edd57d, float:-1.2768612E11)
            r5.<init>(r6, r3, r4)
            U.E.f(r13, r1, r5, r0)
        L9e:
            java.lang.String r3 = r12.f19280h
            if (r3 != 0) goto La6
            java.lang.String r3 = r12.f19281i
            if (r3 == 0) goto Lb8
        La6:
            com.apple.android.music.settings2.fragment.h r3 = new com.apple.android.music.settings2.fragment.h
            F7.g r2 = r2.f49285g
            r3.<init>(r12, r2)
            H0.h r12 = new H0.h
            r2 = 1450137510(0x566f57a6, float:6.578993E13)
            r12.<init>(r2, r3, r4)
            U.E.f(r13, r1, r12, r0)
        Lb8:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lbb:
            androidx.lifecycle.MutableLiveData r3 = (androidx.lifecycle.MutableLiveData) r3
            com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse r13 = (com.apple.android.music.mediaapi.repository.MediaApiEngagementResponse) r13
            com.apple.android.music.listennow.ListenNowUnsubscribedViewModel r2 = (com.apple.android.music.listennow.ListenNowUnsubscribedViewModel) r2
            kotlin.Unit r12 = com.apple.android.music.listennow.ListenNowUnsubscribedViewModel.a(r2, r3, r13)
            return r12
        Lc6:
            z0.S r13 = (p506z0.S) r13
            int r12 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            java.lang.String r12 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r13, r12)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r12 = r2.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.booleanValue()
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            r3.setValue(r12)
            com.apple.android.music.library.fragments.LibraryPinsFragment$c r12 = new com.apple.android.music.library.fragments.LibraryPinsFragment$c
            r12.<init>()
            return r12
        Le5:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r12 = r13.booleanValue()
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.x1 r13 = new com.apple.android.music.collection.mediaapi.fragment.x1
            r4 = r3
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r4
            r13.<init>(r4, r12, r1)
            Nj.G r2 = (Nj.G) r2
            Nj.C1699g.c(r2, r1, r1, r13, r0)
            r4.D1()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHOW_ON_PROFILE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            java.lang.String r8 = r4.getMetricPageId()
            r9 = 0
            r10 = 0
            java.lang.String r7 = "contextualAction"
            r11 = 488(0x1e8, float:6.84E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L111:
            z0.S r13 = (p506z0.S) r13
            I.C0 r2 = (I.C0) r2
            M0.q<I.C0<?>> r12 = r2.f6567j
            I.C0 r3 = (I.C0) r3
            r12.add(r3)
            I.L0 r12 = new I.L0
            r12.<init>(r2, r3)
            return r12
    }
}
