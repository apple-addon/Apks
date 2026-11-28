package com.apple.android.music.library2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y implements androidx.lifecycle.K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.BaseActivityFragment f44302b;

    public /* synthetic */ y(com.apple.android.music.common.BaseActivityFragment r1, int r2) {
            r0 = this;
            r0.f44301a = r2
            r0.f44302b = r1
            r0.<init>()
            return
    }

    @Override // androidx.lifecycle.K
    public final void onChanged(java.lang.Object r13) {
            r12 = this;
            r0 = 0
            r1 = 0
            r2 = -1
            r3 = 1
            com.apple.android.music.common.BaseActivityFragment r4 = r12.f44302b
            int r12 = r12.f44301a
            switch(r12) {
                case 0: goto L52;
                case 1: goto L13;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment r4 = (com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment) r4
            com.apple.android.music.common.T0 r13 = (com.apple.android.music.common.T0) r13
            com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.I1(r4, r13)
            return
        L13:
            com.apple.android.music.common.T0 r13 = (com.apple.android.music.common.T0) r13
            com.apple.android.music.model.notifications.BannerTargetLocation r12 = com.apple.android.music.radio2.w.f48228U
            java.lang.String r12 = "radioStationQueryResult"
            kotlin.jvm.internal.l.g(r13, r12)
            com.apple.android.music.common.U0 r12 = r13.f40702a
            if (r12 != 0) goto L21
            goto L29
        L21:
            int[] r0 = com.apple.android.music.radio2.w.a.f48241a
            int r2 = r12.ordinal()
            r2 = r0[r2]
        L29:
            if (r2 != r3) goto L4e
            T r12 = r13.f40704c
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            if (r12 == 0) goto L34
            r12.getId()
        L34:
            if (r12 == 0) goto L39
            r12.getTitle()
        L39:
            if (r12 == 0) goto L51
            com.apple.android.music.model.CollectionItemView r12 = r12.toCollectionItemView(r1)
            com.apple.android.music.radio2.w r4 = (com.apple.android.music.radio2.w) r4
            android.content.Context r13 = r4.requireContext()
            java.lang.String r0 = "requireContext(...)"
            kotlin.jvm.internal.l.f(r13, r0)
            com.apple.android.music.player.L0.G(r13, r12, r3)
            goto L51
        L4e:
            java.util.Objects.toString(r12)
        L51:
            return
        L52:
            Q7.e r13 = (Q7.e) r13
            int r12 = com.apple.android.music.library2.LibraryTabbedContentFragment.f44138W
            com.apple.android.music.library2.LibraryTabbedContentFragment r4 = (com.apple.android.music.library2.LibraryTabbedContentFragment) r4
            com.apple.android.music.library2.LibraryViewModel r12 = r4.getLibraryViewModel()
            com.apple.android.music.library.model.LibraryState r12 = r12.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryState r5 = com.apple.android.music.library.model.LibraryState.LIBRARY_EDIT_CATEGORIES
            if (r12 == r5) goto L285
            if (r13 == 0) goto L69
            Q7.e$a r12 = r13.f15698a
            goto L6a
        L69:
            r12 = r1
        L6a:
            if (r12 != 0) goto L6e
            r12 = r2
            goto L76
        L6e:
            int[] r5 = com.apple.android.music.library2.LibraryTabbedContentFragment.a.f44159b
            int r12 = r12.ordinal()
            r12 = r5[r12]
        L76:
            r5 = 4
            r6 = 3
            r7 = 2
            if (r12 == r2) goto L8a
            if (r12 == r3) goto L8a
            if (r12 == r7) goto L8a
            if (r12 == r6) goto L8a
            if (r12 != r5) goto L84
            goto L8a
        L84:
            ai.n r12 = new ai.n
            r12.<init>()
            throw r12
        L8a:
            android.content.Context r12 = r4.getContext()
            if (r12 != 0) goto L96
            com.apple.android.music.AppleMusicApplication r12 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r12 = com.apple.android.music.AppleMusicApplication.a.a()
        L96:
            q8.H4 r8 = r4.f44151f
            java.lang.String r9 = "binding"
            if (r8 == 0) goto L281
            android.widget.FrameLayout r8 = r8.f70081X
            java.lang.String r10 = "bannerHost"
            kotlin.jvm.internal.l.f(r8, r10)
            int r8 = r8.getChildCount()
            if (r8 == 0) goto Lc1
            q8.H4 r8 = r4.f44151f
            if (r8 == 0) goto Lbd
            android.widget.FrameLayout r8 = r8.f70081X
            kotlin.jvm.internal.l.f(r8, r10)
            android.view.View r8 = p468x2.K.a(r8)
            androidx.databinding.DataBinderMapperImpl r10 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r8 = androidx.databinding.ViewDataBinding.o(r8)
            goto Lc2
        Lbd:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        Lc1:
            r8 = r1
        Lc2:
            if (r13 == 0) goto Lc7
            Q7.e$a r10 = r13.f15698a
            goto Lc8
        Lc7:
            r10 = r1
        Lc8:
            if (r10 != 0) goto Lcc
            r10 = r2
            goto Ld4
        Lcc:
            int[] r11 = com.apple.android.music.library2.LibraryTabbedContentFragment.a.f44159b
            int r10 = r10.ordinal()
            r10 = r11[r10]
        Ld4:
            if (r10 == r2) goto L245
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            if (r10 == r3) goto L1c6
            r3 = 2131100744(0x7f060448, float:1.7813878E38)
            if (r10 == r7) goto L179
            if (r10 == r6) goto L13b
            if (r10 == r5) goto Leb
            Q7.e$a r12 = r13.f15698a
            java.util.Objects.toString(r12)
            goto L246
        Leb:
            boolean r3 = r8 instanceof p338q8.W1
            if (r3 != 0) goto L10d
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r12)
            q8.H4 r5 = r4.f44151f
            if (r5 == 0) goto L109
            q8.W2 r6 = androidx.databinding.g.f30585b
            r7 = 2131558848(0x7f0d01c0, float:1.8743023E38)
            android.widget.FrameLayout r5 = r5.f70081X
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r3, r7, r5, r0, r6)
            kotlin.jvm.internal.l.d(r3)
            q8.W1 r3 = (p338q8.W1) r3
            r8 = r3
            goto L10f
        L109:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L10d:
            q8.W1 r8 = (p338q8.W1) r8
        L10f:
            android.content.res.Resources r12 = r12.getResources()
            float r12 = r12.getDimension(r2)
            r8.r0(r12)
            java.lang.String r12 = r13.f15699b
            r8.setTitle(r12)
            java.lang.String r12 = r13.f15701d
            r8.setDescription(r12)
            java.lang.String r12 = r13.f15702e
            r8.p0(r12)
            com.apple.android.music.library2.v r12 = new com.apple.android.music.library2.v
            r12.<init>(r4, r13)
            r8.o0(r12)
            com.apple.android.music.library2.w r12 = new com.apple.android.music.library2.w
            r12.<init>(r13, r0)
            r8.q0(r12)
            goto L246
        L13b:
            boolean r5 = r8 instanceof p338q8.Ia
            if (r5 != 0) goto L15d
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r12)
            q8.H4 r6 = r4.f44151f
            if (r6 == 0) goto L159
            q8.W2 r7 = androidx.databinding.g.f30585b
            r8 = 2131559577(0x7f0d0499, float:1.8744502E38)
            android.widget.FrameLayout r6 = r6.f70081X
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r5, r8, r6, r0, r7)
            kotlin.jvm.internal.l.d(r0)
            q8.Ia r0 = (p338q8.Ia) r0
            r8 = r0
            goto L15f
        L159:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L15d:
            q8.Ia r8 = (p338q8.Ia) r8
        L15f:
            android.content.res.Resources r12 = r12.getResources()
            float r12 = r12.getDimension(r2)
            r8.o0(r12)
            java.lang.String r12 = r13.f15699b
            r8.setTitle(r12)
            java.lang.String r12 = r13.f15701d
            r8.q0(r12)
            r8.p0(r3)
            goto L246
        L179:
            boolean r5 = r8 instanceof p338q8.Kb
            if (r5 != 0) goto L19b
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r12)
            q8.H4 r6 = r4.f44151f
            if (r6 == 0) goto L197
            q8.W2 r7 = androidx.databinding.g.f30585b
            r8 = 2131559632(0x7f0d04d0, float:1.8744614E38)
            android.widget.FrameLayout r6 = r6.f70081X
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r5, r8, r6, r0, r7)
            kotlin.jvm.internal.l.d(r0)
            q8.Kb r0 = (p338q8.Kb) r0
            r8 = r0
            goto L19d
        L197:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L19b:
            q8.Kb r8 = (p338q8.Kb) r8
        L19d:
            android.content.res.Resources r12 = r12.getResources()
            float r12 = r12.getDimension(r2)
            r8.o0(r12)
            java.lang.String r12 = r13.f15699b
            r8.q0(r12)
            java.lang.Float r12 = r13.f15703f
            r8.r0(r12)
            if (r12 == 0) goto L246
            float r12 = r12.floatValue()
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 > 0) goto L1be
            goto L1c1
        L1be:
            r3 = 2131099919(0x7f06010f, float:1.7812205E38)
        L1c1:
            r8.p0(r3)
            goto L246
        L1c6:
            boolean r5 = r8 instanceof p338q8.AbstractC5866e
            if (r5 != 0) goto L1e8
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r12)
            q8.H4 r6 = r4.f44151f
            if (r6 == 0) goto L1e4
            q8.W2 r7 = androidx.databinding.g.f30585b
            r8 = 2131558430(0x7f0d001e, float:1.8742176E38)
            android.widget.FrameLayout r6 = r6.f70081X
            androidx.databinding.ViewDataBinding r0 = androidx.databinding.g.d(r5, r8, r6, r0, r7)
            kotlin.jvm.internal.l.d(r0)
            q8.e r0 = (p338q8.AbstractC5866e) r0
            r8 = r0
            goto L1ea
        L1e4:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L1e8:
            q8.e r8 = (p338q8.AbstractC5866e) r8
        L1ea:
            android.content.res.Resources r0 = r12.getResources()
            float r0 = r0.getDimension(r2)
            r8.r0(r0)
            android.content.res.Resources r0 = r12.getResources()
            r2 = 2131166712(0x7f0705f8, float:1.7947677E38)
            float r0 = r0.getDimension(r2)
            r8.v0(r0)
            android.content.res.Resources r0 = r12.getResources()
            float r0 = r0.getDimension(r2)
            r8.s0(r0)
            int r0 = r13.f15700c
            android.graphics.drawable.Drawable r0 = r12.getDrawable(r0)
            r8.t0(r0)
            r0 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r12 = r12.getColor(r0)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r8.u0(r12)
            java.lang.String r12 = r13.f15699b
            r8.setTitle(r12)
            java.lang.String r12 = r13.f15701d
            r8.setDescription(r12)
            java.lang.String r12 = r13.f15702e
            r8.p0(r12)
            com.apple.android.music.commerce.fragments.g r12 = new com.apple.android.music.commerce.fragments.g
            r12.<init>(r13, r3, r4)
            r8.o0(r12)
            com.apple.android.music.library2.z r12 = new com.apple.android.music.library2.z
            r12.<init>(r13)
            r8.q0(r12)
            goto L246
        L245:
            r8 = r1
        L246:
            if (r8 == 0) goto L251
            android.view.View r12 = r8.f30564d
            if (r12 == 0) goto L251
            android.view.ViewParent r12 = r12.getParent()
            goto L252
        L251:
            r12 = r1
        L252:
            q8.H4 r13 = r4.f44151f
            if (r13 == 0) goto L27d
            android.widget.FrameLayout r13 = r13.f70081X
            boolean r12 = kotlin.jvm.internal.l.c(r12, r13)
            if (r12 != 0) goto L285
            q8.H4 r12 = r4.f44151f
            if (r12 == 0) goto L279
            android.widget.FrameLayout r12 = r12.f70081X
            r12.removeAllViews()
            if (r8 == 0) goto L285
            q8.H4 r12 = r4.f44151f
            if (r12 == 0) goto L275
            android.widget.FrameLayout r12 = r12.f70081X
            android.view.View r13 = r8.f30564d
            r12.addView(r13)
            goto L285
        L275:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L279:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L27d:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L281:
            kotlin.jvm.internal.l.m(r9)
            throw r1
        L285:
            return
    }
}
