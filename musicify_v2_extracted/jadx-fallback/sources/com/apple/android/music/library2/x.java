package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44300b;

    public /* synthetic */ x(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f44299a = r2
            r0.f44300b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r10) {
            r9 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r9.f44300b
            r1 = 1
            r2 = 0
            int r9 = r9.f44299a
            switch(r9) {
                case 0: goto L93;
                default: goto L9;
            }
        L9:
            com.apple.android.music.common.T0 r10 = (com.apple.android.music.common.T0) r10
            com.apple.android.music.model.notifications.BannerTargetLocation r9 = com.apple.android.music.radio2.w.f48228U
            if (r10 == 0) goto L12
            com.apple.android.music.common.U0 r9 = r10.f40702a
            goto L13
        L12:
            r9 = r2
        L13:
            if (r9 != 0) goto L17
            r9 = -1
            goto L1f
        L17:
            int[] r3 = com.apple.android.music.radio2.w.a.f48241a
            int r9 = r9.ordinal()
            r9 = r3[r9]
        L1f:
            if (r9 != r1) goto L8b
            r4 = r0
            com.apple.android.music.radio2.w r4 = (com.apple.android.music.radio2.w) r4
            com.apple.android.music.radio2.RadioViewModel r9 = r4.y1()
            androidx.lifecycle.H r9 = r9.getRadioGroupingsLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            if (r9 == 0) goto L92
            T r10 = r10.f40704c
            r8 = r10
            R7.a r8 = (R7.a) r8
            T r9 = r9.f40704c
            r5 = r9
            java.util.List r5 = (java.util.List) r5
            com.apple.android.music.radio2.RadioViewModel r9 = r4.y1()
            androidx.lifecycle.H r9 = r9.getRadioRecentsLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            if (r9 == 0) goto L54
            T r9 = r9.f40704c
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r9
            r6 = r9
            goto L55
        L54:
            r6 = r2
        L55:
            com.apple.android.music.viewmodel.SocialBadgingViewModel r9 = r4.x1()
            androidx.lifecycle.H r9 = r9.getSocialBadgingLiveResult()
            java.lang.Object r9 = r9.getValue()
            com.apple.android.music.common.T0 r9 = (com.apple.android.music.common.T0) r9
            if (r9 == 0) goto L6a
            T r9 = r9.f40704c
            r2 = r9
            java.util.Map r2 = (java.util.Map) r2
        L6a:
            r7 = r2
            Ck.g r3 = new Ck.g
            r3.<init>(r4, r5, r6, r7, r8)
            r4.t1(r3)
            Q7.n$a r9 = Q7.n.f15730a
            r9.getClass()
            com.apple.android.music.model.BaseCollectionItemView r9 = Q7.n.a.e(r8)
            if (r9 == 0) goto L92
            com.apple.android.music.radio2.RadioEpoxyController r9 = r4.f48236h
            if (r9 == 0) goto L92
            com.apple.android.music.radio2.w$d r10 = new com.apple.android.music.radio2.w$d
            r10.<init>(r4)
            r9.addModelBuildListener(r10)
            goto L92
        L8b:
            if (r10 == 0) goto L8f
            com.apple.android.music.common.U0 r2 = r10.f40702a
        L8f:
            java.util.Objects.toString(r2)
        L92:
            return
        L93:
            com.apple.android.music.library.model.LibraryState r10 = (com.apple.android.music.library.model.LibraryState) r10
            int r9 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            java.lang.String r9 = "newState"
            kotlin.jvm.internal.l.g(r10, r9)
            int[] r9 = com.apple.android.music.library2.LibraryTabbedContentFragment.a.f44158a
            int r3 = r10.ordinal()
            r9 = r9[r3]
            if (r9 == r1) goto Lab
            r3 = 2
            if (r9 == r3) goto Lab
            goto L11b
        Lab:
            com.apple.android.music.library2.LibraryTabbedContentFragment r0 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r0
            r0.l(r1)
            r0.setToolbarCollapseViewVisible(r1)
            kc.a r9 = r0.t1()
            r0.initializeToolbarCollapseViewVisible(r9)
            com.apple.android.music.library.model.LibraryState r9 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            r3 = 0
            if (r10 != r9) goto Lc0
            goto Lc1
        Lc0:
            r1 = r3
        Lc1:
            q8.H4 r9 = r0.f44151f
            java.lang.String r10 = "binding"
            if (r9 == 0) goto L120
            java.lang.String r4 = "slidingTabs"
            com.google.android.material.tabs.TabLayout r9 = r9.f70085b0
            kotlin.jvm.internal.l.f(r9, r4)
            if (r1 != 0) goto Ld1
            goto Ld3
        Ld1:
            r3 = 8
        Ld3:
            r9.setVisibility(r3)
            if (r1 == 0) goto Lfd
            q8.H4 r9 = r0.f44151f
            if (r9 == 0) goto Lf9
            androidx.viewpager2.widget.ViewPager2 r9 = r9.f70084a0
            androidx.recyclerview.widget.RecyclerView$f r9 = r9.getAdapter()
            boolean r9 = r9 instanceof com.apple.android.music.library2.C3648f
            if (r9 != 0) goto L11b
            q8.H4 r9 = r0.f44151f
            if (r9 == 0) goto Lf5
            com.apple.android.music.library2.f r10 = new com.apple.android.music.library2.f
            r10.<init>(r0)
            androidx.viewpager2.widget.ViewPager2 r9 = r9.f70084a0
            r9.setAdapter(r10)
            goto L11b
        Lf5:
            kotlin.jvm.internal.l.m(r10)
            throw r2
        Lf9:
            kotlin.jvm.internal.l.m(r10)
            throw r2
        Lfd:
            q8.H4 r9 = r0.f44151f
            if (r9 == 0) goto L11c
            androidx.viewpager2.widget.ViewPager2 r9 = r9.f70084a0
            androidx.recyclerview.widget.RecyclerView$f r9 = r9.getAdapter()
            boolean r9 = r9 instanceof com.apple.android.music.library2.C3648f
            if (r9 == 0) goto L11b
            q8.H4 r9 = r0.f44151f
            if (r9 == 0) goto L117
            androidx.viewpager2.widget.ViewPager2 r9 = r9.f70084a0
            com.apple.android.music.library2.H r10 = r0.f44152g
            r9.setAdapter(r10)
            goto L11b
        L117:
            kotlin.jvm.internal.l.m(r10)
            throw r2
        L11b:
            return
        L11c:
            kotlin.jvm.internal.l.m(r10)
            throw r2
        L120:
            kotlin.jvm.internal.l.m(r10)
            throw r2
    }
}
