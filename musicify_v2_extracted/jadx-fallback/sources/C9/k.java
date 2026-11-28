package C9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2018b;

    public /* synthetic */ k(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2017a = r2
            r0.f2018b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            r0 = 2
            r1 = -1
            r2 = 0
            r3 = 0
            r4 = 1
            java.lang.Object r5 = r13.f2018b
            int r13 = r13.f2017a
            switch(r13) {
                case 0: goto L272;
                case 1: goto L269;
                case 2: goto L250;
                case 3: goto L241;
                case 4: goto L223;
                case 5: goto L219;
                case 6: goto L1df;
                case 7: goto L1c7;
                case 8: goto L178;
                case 9: goto L160;
                case 10: goto L154;
                case 11: goto Lbf;
                case 12: goto Lac;
                case 13: goto L16;
                default: goto Lc;
            }
        Lc:
            U0.c r14 = (U0.c) r14
            oi.a r5 = (p308oi.a) r5
            r5.invoke()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L16:
            z1.c r14 = (p507z1.C7015c) r14
            r13 = r5
            o0.o r13 = (p290o0.o) r13
            o0.o$a r2 = r13.f66415g0
            bi.x r8 = p042bi.x.f36258a
            if (r2 == 0) goto L72
            z1.c r4 = r2.f66417b
            boolean r4 = kotlin.jvm.internal.l.c(r14, r4)
            if (r4 == 0) goto L2a
            goto L98
        L2a:
            r2.f66417b = r14
            o0.e r2 = r2.f66419d
            if (r2 == 0) goto L98
            z1.X r4 = r13.f66400M
            D1.f$a r5 = r13.f66401Q
            int r6 = r13.f66403U
            boolean r7 = r13.f66404V
            int r9 = r13.f66405W
            int r10 = r13.f66406X
            r2.f66323a = r14
            z1.X r14 = r2.f66333k
            boolean r14 = r4.c(r14)
            r2.f66333k = r4
            if (r14 != 0) goto L55
            long r11 = r2.f66338q
            long r11 = r11 << r0
            r2.f66338q = r11
            r2.l = r3
            r2.f66335n = r3
            r2.f66337p = r1
            r2.f66336o = r1
        L55:
            r2.f66324b = r5
            r2.f66325c = r6
            r2.f66326d = r7
            r2.f66327e = r9
            r2.f66328f = r10
            r2.f66329g = r8
            long r4 = r2.f66338q
            long r4 = r4 << r0
            r6 = 2
            long r4 = r4 | r6
            r2.f66338q = r4
            r2.l = r3
            r2.f66335n = r3
            r2.f66337p = r1
            r2.f66336o = r1
            goto L98
        L72:
            o0.o$a r9 = new o0.o$a
            z1.c r0 = r13.f66399L
            r9.<init>(r0, r14)
            o0.e r0 = new o0.e
            z1.X r2 = r13.f66400M
            D1.f$a r3 = r13.f66401Q
            int r4 = r13.f66403U
            boolean r5 = r13.f66404V
            int r6 = r13.f66405W
            int r7 = r13.f66406X
            r1 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            o0.e r14 = r13.s2()
            O1.c r14 = r14.f66332j
            r0.d(r14)
            r9.f66419d = r0
            r13.f66415g0 = r9
        L98:
            o1.E r14 = p291o1.C5571k.g(r13)
            r14.Q()
            o1.E r14 = p291o1.C5571k.g(r13)
            r14.P()
            p291o1.C5583s.a(r13)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            return r13
        Lac:
            O1.l r14 = (O1.l) r14
            long r13 = r14.f14406a
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r13 = r13 & r0
            int r13 = (int) r13
            z0.r0 r5 = (p506z0.InterfaceC6996r0) r5
            r5.f(r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lbf:
            com.apple.android.music.common.T0 r14 = (com.apple.android.music.common.T0) r14
            int r13 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            kotlin.jvm.internal.l.d(r14)
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r5 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r5
            androidx.recyclerview.widget.RecyclerView r13 = r5.f2835T
            if (r13 == 0) goto Lcf
            r13.getVisibility()
        Lcf:
            com.apple.android.music.common.U0 r13 = r14.f40702a
            if (r13 != 0) goto Ld4
            goto Ldc
        Ld4:
            int[] r1 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.a.f48895a
            int r13 = r13.ordinal()
            r1 = r1[r13]
        Ldc:
            if (r1 == r4) goto L13c
            if (r1 == r0) goto Lee
            r13 = 3
            if (r1 == r13) goto Lee
            r13 = 4
            if (r1 == r13) goto Le8
            goto L151
        Le8:
            Da.a$a r13 = Da.a.EnumC0030a.LIBRARY
            r5.G1(r3, r13)
            goto L151
        Lee:
            r5.C1()
            T r13 = r14.f40704c
            com.apple.android.music.search.Search2PageResultsViewModel$d r13 = (com.apple.android.music.search.Search2PageResultsViewModel.d) r13
            if (r13 == 0) goto L100
            com.apple.android.music.mediaapi.models.internals.AppSearchResultsResponse r13 = r13.f48812a
            if (r13 == 0) goto L100
            com.apple.android.music.mediaapi.models.internals.SearchResultsResponse$SearchSectionResultResponse r13 = r13.getTop()
            goto L101
        L100:
            r13 = r3
        L101:
            if (r13 == 0) goto L108
            java.util.List r14 = r13.getData()
            goto L109
        L108:
            r14 = r3
        L109:
            java.util.Collection r14 = (java.util.Collection) r14
            if (r14 == 0) goto L12f
            boolean r14 = r14.isEmpty()
            if (r14 == 0) goto L114
            goto L12f
        L114:
            Da.a$a r14 = Da.a.EnumC0030a.LIBRARY
            r5.E1(r14)
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r14 = r5.f48889i0
            if (r14 == 0) goto L120
            r14.setData(r13)
        L120:
            android.view.View r13 = r5.getView()
            if (r13 == 0) goto L151
            com.apple.android.music.common.views.P r14 = new com.apple.android.music.common.views.P
            r14.<init>(r5, r4)
            r13.post(r14)
            goto L151
        L12f:
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r13 = r5.f48889i0
            if (r13 == 0) goto L136
            r13.setData(r3)
        L136:
            Da.a$a r13 = Da.a.EnumC0030a.LIBRARY
            r5.F1(r13)
            goto L151
        L13c:
            com.apple.android.music.search.fragments.viewpager.SearchLibraryTopHintsEpoxyController r13 = r5.f48889i0
            if (r13 == 0) goto L14a
            java.lang.Boolean r13 = r13.isLibraryHintsEmpty()
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.l.c(r13, r14)
        L14a:
            if (r2 == 0) goto L151
            Da.a$a r13 = Da.a.EnumC0030a.STORE
            r5.H1(r13)
        L151:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L154:
            android.view.View r14 = (android.view.View) r14
            com.apple.android.music.common.views.CustomTextView$c r13 = com.apple.android.music.common.views.CustomTextView.f42238T
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r5.i()
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L160:
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            android.os.Handler r13 = new android.os.Handler
            android.os.Looper r14 = android.os.Looper.getMainLooper()
            r13.<init>(r14)
            M5.I r14 = new M5.I
            com.apple.android.music.common.actionsheet.M r5 = (com.apple.android.music.common.actionsheet.M) r5
            r14.<init>(r5, r4)
            r13.post(r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L178:
            com.apple.android.music.viewmodel.h r14 = (com.apple.android.music.viewmodel.h) r14
            int r13 = com.apple.android.music.common.MainActivity.f40503n1
            com.apple.android.music.common.MainActivity r5 = (com.apple.android.music.common.MainActivity) r5
            android.view.Window r13 = r5.getWindow()
            android.view.Window r0 = r5.getWindow()
            android.view.View r0 = r0.getDecorView()
            x2.W r1 = new x2.W
            r1.<init>(r13, r0)
            com.apple.android.music.viewmodel.h r13 = com.apple.android.music.viewmodel.h.AUTO
            if (r14 != r13) goto L1b4
            android.content.res.Resources r13 = r5.getResources()
            java.lang.String r14 = "getResources(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            boolean r13 = com.apple.android.music.utils.ExtensionsKt.p(r13)
            r13 = r13 ^ r4
            r1.b(r13)
            android.content.res.Resources r13 = r5.getResources()
            kotlin.jvm.internal.l.f(r13, r14)
            boolean r13 = com.apple.android.music.utils.ExtensionsKt.p(r13)
            r13 = r13 ^ r4
            r1.a(r13)
            goto L1c4
        L1b4:
            com.apple.android.music.viewmodel.h r13 = com.apple.android.music.viewmodel.h.LIGHT
            if (r14 != r13) goto L1ba
            r0 = r4
            goto L1bb
        L1ba:
            r0 = r2
        L1bb:
            r1.b(r0)
            if (r14 != r13) goto L1c1
            r2 = r4
        L1c1:
            r1.a(r2)
        L1c4:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L1c7:
            w1.L r14 = (p447w1.L) r14
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r13 = "$this$semantics"
            kotlin.jvm.internal.l.g(r14, r13)
            r13 = 2132019186(0x7f1407f2, float:1.96767E38)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r5 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r5
            java.lang.String r13 = r5.getString(r13)
            p447w1.H.h(r13, r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L1df:
            java.lang.Float r14 = (java.lang.Float) r14
            float r13 = r14.floatValue()
            b0.J1 r5 = (p024b0.J1) r5
            z0.z0 r14 = r5.f34272a
            float r0 = r14.a()
            float r0 = r0 + r13
            z0.z0 r1 = r5.f34273b
            float r2 = r1.a()
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 <= 0) goto L202
            float r13 = r1.a()
            float r0 = r14.a()
            float r13 = r13 - r0
            goto L20c
        L202:
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L20c
            float r13 = r14.a()
            float r13 = -r13
        L20c:
            float r0 = r14.a()
            float r0 = r0 + r13
            r14.o(r0)
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            return r13
        L219:
            z0.S r14 = (p506z0.S) r14
            b0.y0 r13 = new b0.y0
            p0.p0 r5 = (p311p0.p0) r5
            r13.<init>(r5)
            return r13
        L223:
            P0.p r14 = (P0.p) r14
            java.lang.Boolean r13 = r14.b()
            if (r13 == 0) goto L23c
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L234
            y1.a r13 = p487y1.a.On
            goto L236
        L234:
            y1.a r13 = p487y1.a.Off
        L236:
            w1.L r5 = (p447w1.L) r5
            p447w1.H.q(r5, r13)
            r2 = r4
        L23c:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r2)
            return r13
        L241:
            w1.L r14 = (p447w1.L) r14
            java.lang.String r13 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r14, r13)
            java.lang.String r5 = (java.lang.String) r5
            p447w1.H.h(r5, r14)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L250:
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            I9.d r5 = (I9.d) r5
            Nj.G r13 = r5.f7396a
            boolean r13 = Nj.H.g(r13)
            if (r13 == 0) goto L266
            java.util.Objects.toString(r14)
            Nj.G r13 = r5.f7396a
            java.lang.String r14 = "MediaApiPlaylistSessionImpl released."
            Nj.H.c(r13, r14, r3)
        L266:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L269:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r5 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel) r5
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel$g r14 = (com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.g) r14
            androidx.lifecycle.H r13 = com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel.b(r5, r14)
            return r13
        L272:
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r13 = "type"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            boolean r13 = r5.shouldMergeRelationship(r14)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            return r13
    }
}
