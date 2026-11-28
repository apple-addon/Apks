package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3301m0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39221b;

    public /* synthetic */ C3301m0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f39220a = r2
            r0.f39221b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            r0 = 2
            r1 = 0
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r12.f39221b
            int r12 = r12.f39220a
            switch(r12) {
                case 0: goto L213;
                case 1: goto L20a;
                case 2: goto L1fa;
                case 3: goto L198;
                case 4: goto L10d;
                case 5: goto Lef;
                case 6: goto Le5;
                case 7: goto Lc6;
                case 8: goto L92;
                default: goto Lb;
            }
        Lb:
            S0.f r13 = (S0.f) r13
            w0.T1 r4 = (p446w0.T1) r4
            I.c<O1.f, I.o> r12 = r4.f78597c0
            java.lang.Object r12 = r12.d()
            O1.f r12 = (O1.f) r12
            float r12 = r12.f14397a
            float r1 = r13.getDensity()
            float r1 = r1 * r12
            V0.k r12 = V0.C2547m.a()
            V0.f0 r2 = r4.f78596b0
            if (r2 != 0) goto L34
            z0.E1 r2 = p446w0.C6391d4.f79061a
            java.lang.Object r2 = p291o1.C5567i.a(r4, r2)
            w0.c4 r2 = (p446w0.C6384c4) r2
            y0.J r5 = p486y0.C6899t.f84718d
            V0.f0 r2 = p446w0.C6391d4.a(r2, r5)
        L34:
            S0.b r5 = r13.f18920a
            long r5 = r5.c()
            S0.b r7 = r13.f18920a
            O1.n r7 = r7.getLayoutDirection()
            V0.U r2 = r2.a(r5, r7, r13)
            V0.V.a(r12, r2)
            V0.k r2 = V0.C2547m.a()
            U0.d r5 = new U0.d
            S0.b r6 = r13.f18920a
            long r6 = r6.c()
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r6 = r6 & r8
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            float r6 = r6 - r1
            S0.b r1 = r13.f18920a
            long r10 = r1.c()
            r1 = 32
            long r10 = r10 >> r1
            int r1 = (int) r10
            float r1 = java.lang.Float.intBitsToFloat(r1)
            S0.b r7 = r13.f18920a
            long r10 = r7.c()
            long r7 = r10 & r8
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            r8 = 0
            r5.<init>(r8, r6, r1, r7)
            V0.X.H(r2, r5)
            V0.k r1 = V0.C2547m.a()
            r1.b(r2, r12, r3)
            com.apple.android.music.collection.mediaapi.fragment.a1 r12 = new com.apple.android.music.collection.mediaapi.fragment.a1
            r12.<init>(r1, r0, r4)
            lh.f r12 = r13.d(r12)
            return r12
        L92:
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            java.lang.String r12 = "it"
            kotlin.jvm.internal.l.g(r13, r12)
            o7.B r4 = (p297o7.B) r4
            J9.a r12 = r4.f66872d
            if (r12 == 0) goto Lc0
            boolean r12 = r12.C()
            if (r12 != r3) goto Lc0
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r12 = r13.getLibraryAttributes()
            boolean r13 = r12 instanceof com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            if (r13 == 0) goto Lb0
            r2 = r12
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes) r2
        Lb0:
            if (r2 == 0) goto Lc0
            java.lang.Integer r12 = r2.getEndPointType()
            if (r12 != 0) goto Lb9
            goto Lc0
        Lb9:
            int r12 = r12.intValue()
            if (r12 != r0) goto Lc0
            goto Lc1
        Lc0:
            r1 = r3
        Lc1:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r1)
            return r12
        Lc6:
            U.E r13 = (U.E) r13
            int r12 = com.apple.android.music.concerts.ConcertHubRoomFragment.f42801e
            java.lang.String r12 = "$this$StackedListScreen"
            kotlin.jvm.internal.l.g(r13, r12)
            com.apple.android.music.concerts.ConcertHubRoomFragment$b r12 = new com.apple.android.music.concerts.ConcertHubRoomFragment$b
            java.lang.String r4 = (java.lang.String) r4
            r12.<init>(r4)
            H0.h r0 = new H0.h
            r1 = 796476336(0x2f7943b0, float:2.2670466E-10)
            r0.<init>(r1, r12, r3)
            r12 = 3
            U.E.f(r13, r2, r0, r12)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Le5:
            U0.c r13 = (U0.c) r13
            T0.o r4 = (T0.InterfaceC2347o) r4
            r4.x(r1)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        Lef:
            java.io.Serializable r13 = (java.io.Serializable) r13
            java.lang.String r12 = "value"
            kotlin.jvm.internal.l.g(r13, r12)
            boolean r12 = r13 instanceof com.apple.android.music.playback.model.AudioQuality
            if (r12 == 0) goto Lfd
            r2 = r13
            com.apple.android.music.playback.model.AudioQuality r2 = (com.apple.android.music.playback.model.AudioQuality) r2
        Lfd:
            if (r2 == 0) goto L10a
            int r12 = com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.f49300c
            com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment r4 = (com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment) r4
            com.apple.android.music.settings2.model.AudioQualityOptionsViewModel r12 = r4.s1()
            r12.onQualitySelected(r2)
        L10a:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L10d:
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.util.Objects.toString(r13)
            boolean r12 = r13 instanceof com.apple.android.music.model.ServerException
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r4 = (com.apple.android.music.settings.fragment.GiftCardRedeemDialog) r4
            if (r12 == 0) goto L185
            com.apple.android.music.model.ServerException r13 = (com.apple.android.music.model.ServerException) r13
            r13.getErrorCode()
            com.apple.android.music.model.BaseResponse r12 = r13.getErrorResponse()
            com.apple.android.music.model.BaseResponse r0 = r13.getErrorResponse()
            java.util.Objects.toString(r0)
            if (r12 == 0) goto L188
            java.lang.Object r0 = r12.getDialog()
            java.util.Objects.toString(r0)
            java.lang.Object r0 = r12.getDialog()
            if (r0 != 0) goto L17b
            androidx.fragment.app.t r0 = r4.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto L17b
            androidx.fragment.app.t r0 = r4.getActivity()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            r4.e1(r1)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            android.content.Context r7 = r4.getContext()
            if (r7 == 0) goto L15d
            r8 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r7 = r7.getString(r8)
            goto L15e
        L15d:
            r7 = r2
        L15e:
            com.apple.android.music.search.fragments.viewpager.k r8 = new com.apple.android.music.search.fragments.viewpager.k
            r8.<init>(r4, r3)
            r6.<init>(r7, r8)
            r5.add(r6)
            if (r0 == 0) goto L17b
            com.apple.android.music.commerce.fragments.b$c r3 = new com.apple.android.music.commerce.fragments.b$c
            r3.<init>()
            r3.f40223a = r2
            java.lang.String r12 = r12.getUserPresentableErrorMessage()
            r3.f40224b = r12
            r0.l0(r3)
        L17b:
            int r12 = r13.getErrorCode()
            if (r12 == 0) goto L188
            r4.e1(r1)
            goto L188
        L185:
            r4.e1(r1)
        L188:
            com.apple.android.music.amplify.AmplifyLoadingViewModel r12 = r4.d1()
            boolean r12 = r12.getDismissOnError()
            if (r12 == 0) goto L195
            com.apple.android.music.utils.ExtensionsKt.w(r4)
        L195:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L198:
            com.apple.android.music.storeapi.model.BagConfig r13 = (com.apple.android.music.storeapi.model.BagConfig) r13
            int r12 = com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment.f48948x
            java.lang.String r12 = "storeConfig"
            kotlin.jvm.internal.l.g(r13, r12)
            com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment r4 = (com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment) r4
            boolean r12 = r4.canLoadContent()
            if (r12 == 0) goto L1f7
            com.apple.android.music.common.views.CustomSearchView r12 = r4.f48950b
            if (r12 == 0) goto L1b2
            java.lang.CharSequence r12 = r12.getQuery()
            goto L1b3
        L1b2:
            r12 = r2
        L1b3:
            if (r12 == 0) goto L1f7
            boolean r12 = Gj.A.Q(r12)
            if (r12 == 0) goto L1bc
            goto L1f7
        L1bc:
            com.apple.android.music.common.views.CustomSearchView r12 = r4.f48950b
            if (r12 == 0) goto L1c4
            java.lang.CharSequence r2 = r12.getQuery()
        L1c4:
            java.lang.String r12 = java.lang.String.valueOf(r2)
            androidx.viewpager2.widget.ViewPager2 r13 = r4.v1()
            if (r13 == 0) goto L1e6
            int r13 = r13.getCurrentItem()
            if (r13 != 0) goto L1e6
            com.apple.android.music.search.fragments.viewpager.b r13 = r4.t1()
            if (r13 == 0) goto L1dc
            r13.f48986g0 = r3
        L1dc:
            com.apple.android.music.search.fragments.viewpager.b r13 = r4.t1()
            if (r13 == 0) goto L1f7
            r13.K1(r12)
            goto L1f7
        L1e6:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r13 = r4.s1()
            if (r13 == 0) goto L1ee
            r13.f48888h0 = r3
        L1ee:
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r13 = r4.s1()
            if (r13 == 0) goto L1f7
            r13.K1(r12)
        L1f7:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L1fa:
            android.os.Bundle r13 = (android.os.Bundle) r13
            java.lang.String r12 = "com.apple.android.music.playback.metadata.LIKE_STATE"
            com.apple.android.medialibrary.library.MediaLibrary$f r4 = (com.apple.android.medialibrary.library.MediaLibrary.f) r4
            int r0 = r4.e()
            r13.putInt(r12, r0)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L20a:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r4 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r4
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            com.apple.android.medialibrary.results.l r12 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.b(r4, r13)
            return r12
        L213:
            java.lang.String r13 = (java.lang.String) r13
            oi.l r4 = (p308oi.l) r4
            r4.invoke(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }
}
