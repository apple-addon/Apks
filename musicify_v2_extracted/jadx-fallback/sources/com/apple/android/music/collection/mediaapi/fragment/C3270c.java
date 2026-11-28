package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3270c implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f39095b;

    public /* synthetic */ C3270c(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f39094a = r2
            r0.f39095b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            r1 = 0
            com.apple.android.music.common.BaseActivityFragment r2 = r5.f39095b
            int r5 = r5.f39094a
            switch(r5) {
                case 0: goto L25e;
                case 1: goto L8d;
                default: goto L9;
            }
        L9:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r2
            com.google.android.material.appbar.AppBarLayout r5 = r2.f43813h0
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L1a
            com.google.android.material.appbar.AppBarLayout r5 = r2.f43813h0
            r5.setVisibility(r1)
        L1a:
            com.apple.android.music.library.LibraryDetailsViewModel r5 = r2.f43810e0
            boolean r5 = r5.isArtistDetailPage()
            if (r5 != 0) goto L23
            goto L8c
        L23:
            boolean r5 = r6.booleanValue()
            r6 = 8
            if (r5 == 0) goto L53
            android.widget.LinearLayout r5 = r2.f43817l0
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L38
            android.widget.LinearLayout r5 = r2.f43817l0
            r5.setVisibility(r1)
        L38:
            androidx.constraintlayout.widget.ConstraintLayout r5 = r2.f43816k0
            int r5 = r5.getVisibility()
            if (r5 == r6) goto L45
            androidx.constraintlayout.widget.ConstraintLayout r5 = r2.f43816k0
            r5.setVisibility(r6)
        L45:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r2.f43796L
            int r5 = r5.getVisibility()
            if (r5 == r6) goto L7a
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r2.f43796L
            r5.setVisibility(r6)
            goto L7a
        L53:
            android.widget.LinearLayout r5 = r2.f43817l0
            int r5 = r5.getVisibility()
            if (r5 == r6) goto L60
            android.widget.LinearLayout r5 = r2.f43817l0
            r5.setVisibility(r6)
        L60:
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r2.f43796L
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L6d
            com.apple.android.music.common.recyclerview.SafeRecyclerView r5 = r2.f43796L
            r5.setVisibility(r1)
        L6d:
            androidx.constraintlayout.widget.ConstraintLayout r5 = r2.f43816k0
            int r5 = r5.getVisibility()
            if (r5 == 0) goto L7a
            androidx.constraintlayout.widget.ConstraintLayout r5 = r2.f43816k0
            r5.setVisibility(r1)
        L7a:
            q8.s8 r5 = r2.f43820o0
            com.apple.android.music.common.views.CustomTextView r5 = r5.f73448i0
            android.view.ViewGroup$LayoutParams r5 = r5.getLayoutParams()
            r6 = -2
            r5.height = r6
            q8.s8 r6 = r2.f43820o0
            com.apple.android.music.common.views.CustomTextView r6 = r6.f73448i0
            r6.setLayoutParams(r5)
        L8c:
            return
        L8d:
            com.apple.android.music.collection.mediaapi.viewmodel.i r6 = (com.apple.android.music.collection.mediaapi.viewmodel.i) r6
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.collection.mediaapi.viewmodel.h r5 = r6.f39620a
            java.util.Objects.toString(r5)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r2
            com.apple.android.music.common.views.Loader r5 = r2.getLoader()
            boolean r5 = r5.isShown()
            if (r5 == 0) goto Lae
            com.apple.android.music.common.views.Loader r5 = r2.getLoader()
            r5.b()
        Lae:
            com.apple.android.music.collection.mediaapi.viewmodel.h r5 = r6.a()
            if (r5 != 0) goto Lb6
            r5 = -1
            goto Lbe
        Lb6:
            int[] r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.b.f38946a
            int r5 = r5.ordinal()
            r5 = r6[r5]
        Lbe:
            r6 = 0
            r3 = 2132019111(0x7f1407a7, float:1.9676548E38)
            switch(r5) {
                case 1: goto L200;
                case 2: goto L1f8;
                case 3: goto L1f4;
                case 4: goto L1e6;
                case 5: goto L1e1;
                case 6: goto L1b2;
                case 7: goto L183;
                case 8: goto L154;
                case 9: goto L125;
                case 10: goto Lf6;
                case 11: goto Lc7;
                default: goto Lc5;
            }
        Lc5:
            goto L25d
        Lc7:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r0 = 2132017953(0x7f140321, float:1.9674199E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40223a = r0
            r0 = 2132017946(0x7f14031a, float:1.9674185E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40224b = r0
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            r0.<init>(r1, r6)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r0}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
            goto L25d
        Lf6:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r0 = 2132017948(0x7f14031c, float:1.9674189E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40223a = r0
            r0 = 2132017941(0x7f140315, float:1.9674175E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40224b = r0
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            r0.<init>(r1, r6)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r0}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
            goto L25d
        L125:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r0 = 2132017954(0x7f140322, float:1.96742E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40223a = r0
            r0 = 2132017947(0x7f14031b, float:1.9674187E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40224b = r0
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            r0.<init>(r1, r6)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r0}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
            goto L25d
        L154:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r0 = 2132017950(0x7f14031e, float:1.9674193E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40223a = r0
            r0 = 2132017943(0x7f140317, float:1.9674179E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40224b = r0
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            r0.<init>(r1, r6)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r0}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
            goto L25d
        L183:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r0 = 2132017951(0x7f14031f, float:1.9674195E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40223a = r0
            r0 = 2132017944(0x7f140318, float:1.967418E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40224b = r0
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            r0.<init>(r1, r6)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r0}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
            goto L25d
        L1b2:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r0 = 2132017952(0x7f140320, float:1.9674197E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40223a = r0
            r0 = 2132017945(0x7f140319, float:1.9674183E38)
            java.lang.String r0 = r2.getString(r0)
            r5.f40224b = r0
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            r0.<init>(r1, r6)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r0}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
            goto L25d
        L1e1:
            r2.showResponseErrorPage(r0)
            goto L25d
        L1e6:
            boolean r5 = r2.isAdded()
            if (r5 == 0) goto L25d
            O4.w r5 = E1.M.g(r2)
            r5.f()
            goto L25d
        L1f4:
            r2.showUpsell()
            goto L25d
        L1f8:
            androidx.fragment.app.t r5 = r2.requireActivity()
            com.apple.android.music.common.r.u0(r5)
            goto L25d
        L200:
            android.content.Context r5 = r2.getContext()
            boolean r5 = r5 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r5 == 0) goto L25d
            android.content.Context r5 = r2.getContext()
            java.lang.String r4 = "null cannot be cast to non-null type com.apple.android.music.common.activity.BaseActivity"
            kotlin.jvm.internal.l.e(r5, r4)
            com.apple.android.music.common.activity.BaseActivity r5 = (com.apple.android.music.common.activity.BaseActivity) r5
            androidx.fragment.app.H r5 = r5.M()
            java.lang.String r4 = "b"
            androidx.fragment.app.o r5 = r5.E(r4)
            boolean r4 = r5 instanceof com.apple.android.music.commerce.fragments.C3368b
            if (r4 == 0) goto L224
            r6 = r5
            com.apple.android.music.commerce.fragments.b r6 = (com.apple.android.music.commerce.fragments.C3368b) r6
        L224:
            if (r6 == 0) goto L229
            r6.dismissAllowingStateLoss()
        L229:
            com.apple.android.music.commerce.fragments.b$c r5 = new com.apple.android.music.commerce.fragments.b$c
            r5.<init>()
            r6 = 2132019131(0x7f1407bb, float:1.9676588E38)
            java.lang.String r6 = r2.getString(r6)
            r5.f40223a = r6
            r6 = 2132019091(0x7f140793, float:1.9676507E38)
            java.lang.String r6 = r2.getString(r6)
            r5.f40224b = r6
            r5.f40226d = r1
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            java.lang.String r1 = r2.getString(r3)
            a7.h r3 = new a7.h
            r3.<init>(r2, r0)
            r6.<init>(r1, r3)
            com.apple.android.music.commerce.fragments.b$d[] r6 = new com.apple.android.music.commerce.fragments.C3368b.d[]{r6}
            java.util.ArrayList r6 = p042bi.o.p(r6)
            r5.f40225c = r6
            r2.showCommonDialog(r5)
        L25d:
            return
        L25e:
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment) r2
            java.util.List r6 = (java.util.List) r6
            com.apple.android.music.collection.mediaapi.fragment.AddMusicPickerSheetFragment.v1(r2, r6)
            return
    }
}
