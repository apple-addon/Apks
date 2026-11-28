package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$launchSearchFilterMode$1", f = "PlaylistFragment.kt", l = {439, 447, 450, 454}, m = "invokeSuspend")
public final class R1 extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f38991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38992c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment f38993a;

        public a(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38993a = r1
                return
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(android.view.View r1, int r2, int r3, int r4, int r5, int r6, int r7, int r8, int r9) {
                r0 = this;
                r1.removeOnLayoutChangeListener(r0)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
                com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r0 = r0.f38993a
                q8.R1 r1 = r0.A1()
                if (r1 == 0) goto L56
                boolean r2 = r0.f38945y
                r3 = 0
                if (r2 != 0) goto L22
                q8.tb r2 = r0.f38934d
                if (r2 == 0) goto L1c
                androidx.coordinatorlayout.widget.CoordinatorLayout r2 = r2.f73570f0
                r2.getPaddingTop()
                goto L3c
            L1c:
                java.lang.String r0 = "mBinding"
                kotlin.jvm.internal.l.m(r0)
                throw r3
            L22:
                androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f70977X
                r4 = 2131363972(0x7f0a0884, float:1.8347768E38)
                java.lang.Object r2 = r2.getTag(r4)
                boolean r4 = r2 instanceof java.lang.Integer
                if (r4 == 0) goto L32
                r3 = r2
                java.lang.Integer r3 = (java.lang.Integer) r3
            L32:
                if (r3 == 0) goto L3c
                int r2 = r3.intValue()
                r3 = 1
                r0.u1(r2, r3)
            L3c:
                com.apple.android.music.common.views.CustomTextView r2 = r1.f70978Y
                r2.performClick()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r2 = r0.B1()
                r2.getPlaylistSearchTerm()
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r0.B1()
                java.lang.String r0 = r0.getPlaylistSearchTerm()
                r2 = 0
                com.apple.android.music.common.views.CustomSearchView r1 = r1.f70981b0
                r1.s(r0, r2)
            L56:
                return
        }
    }

    public R1(com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.R1> r2) {
            r0 = this;
            r0.f38992c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.collection.mediaapi.fragment.R1 r0 = new com.apple.android.music.collection.mediaapi.fragment.R1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r1 = r1.f38992c
            r0.<init>(r1, r3)
            r0.f38991b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.collection.mediaapi.fragment.R1 r0 = (com.apple.android.music.collection.mediaapi.fragment.R1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f38990a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r2 = r11.f38992c
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            java.lang.String r8 = "mBinding"
            if (r1 == 0) goto L36
            if (r1 == r7) goto L2e
            if (r1 == r6) goto L29
            if (r1 == r5) goto L24
            if (r1 != r4) goto L1c
            p020ai.r.b(r12)
            goto L117
        L1c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L24:
            p020ai.r.b(r12)
            goto Ld3
        L29:
            p020ai.r.b(r12)
            goto Lb4
        L2e:
            java.lang.Object r1 = r11.f38991b
            Nj.G r1 = (Nj.G) r1
            p020ai.r.b(r12)
            goto L62
        L36:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f38991b
            r1 = r12
            Nj.G r1 = (Nj.G) r1
            com.apple.android.music.K r12 = new com.apple.android.music.K
            r12.<init>()
            java.lang.String r9 = "Header"
            r12.p(r9)
            long r9 = r12.f37592a
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r12 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r12 = r2.f38936e
            if (r12 == 0) goto L1b4
            androidx.recyclerview.widget.RecyclerView$f r12 = r12.getAdapter()
            if (r12 == 0) goto L65
            r11.f38991b = r1
            r11.f38990a = r7
            java.lang.Object r12 = com.apple.android.music.common.views.G.c(r12, r9, r11)
            if (r12 != r0) goto L62
            goto L116
        L62:
            java.lang.Integer r12 = (java.lang.Integer) r12
            goto L66
        L65:
            r12 = r3
        L66:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            if (r12 == 0) goto L1a7
            boolean r12 = r2.f38945y
            if (r12 != 0) goto Ld3
            q8.tb r12 = r2.f38934d
            if (r12 == 0) goto Lcf
            androidx.coordinatorlayout.widget.CoordinatorLayout r12 = r12.f73570f0
            int r12 = r12.getPaddingTop()
            if (r12 != 0) goto Ld3
            q8.tb r12 = r2.f38934d
            if (r12 == 0) goto Lcb
            boolean r12 = r12.v()
            if (r12 != 0) goto Ld3
            q8.tb r12 = r2.f38934d
            if (r12 == 0) goto Lc7
            r11.f38991b = r3
            r11.f38990a = r6
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r6 = com.apple.android.music.library3.W.c(r11)
            r1.<init>(r7, r6)
            r1.s()
            com.apple.android.music.common.views.w r6 = new com.apple.android.music.common.views.w
            r6.<init>(r12, r1)
            com.apple.android.music.common.views.v r9 = new com.apple.android.music.common.views.v
            r9.<init>(r12, r6)
            r1.u(r9)
            r12.addOnPropertyChangedCallback(r6)
            java.lang.Object r12 = r1.r()
            if (r12 != r0) goto Laf
            goto Lb1
        Laf:
            kotlin.Unit r12 = kotlin.Unit.f62964a
        Lb1:
            if (r12 != r0) goto Lb4
            goto L116
        Lb4:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r12 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            q8.tb r12 = r2.f38934d
            if (r12 == 0) goto Lc3
            r11.f38990a = r5
            java.lang.Object r12 = com.apple.android.music.common.views.G.e(r12, r11)
            if (r12 != r0) goto Ld3
            goto L116
        Lc3:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        Lc7:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        Lcb:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        Lcf:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        Ld3:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r12 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            com.apple.android.music.collection.mediaapi.controller.PlaylistPageController r12 = r2.f38940g
            if (r12 == 0) goto L1a1
            r11.f38991b = r3
            r11.f38990a = r4
            Nj.l r1 = new Nj.l
            kotlin.coroutines.Continuation r11 = com.apple.android.music.library3.W.c(r11)
            r1.<init>(r7, r11)
            r1.s()
            com.apple.android.music.common.views.s r11 = new com.apple.android.music.common.views.s
            r11.<init>(r12, r1)
            com.apple.android.music.common.views.r r4 = new com.apple.android.music.common.views.r
            r4.<init>(r12, r11)
            r1.u(r4)
            boolean r4 = r12.isBuildingModelsInProgress()
            if (r4 == 0) goto L100
            r12.addModelBuildListener(r11)
            goto L10b
        L100:
            boolean r11 = r1.isActive()
            if (r11 == 0) goto L10b
            kotlin.Unit r11 = kotlin.Unit.f62964a
            r1.resumeWith(r11)
        L10b:
            java.lang.Object r11 = r1.r()
            if (r11 != r0) goto L112
            goto L114
        L112:
            kotlin.Unit r11 = kotlin.Unit.f62964a
        L114:
            if (r11 != r0) goto L117
        L116:
            return r0
        L117:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r11 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            q8.tb r11 = r2.f38934d
            if (r11 == 0) goto L19d
            androidx.coordinatorlayout.widget.CoordinatorLayout r11 = r11.f73570f0
            java.lang.String r12 = "playlistFragmentContainer"
            kotlin.jvm.internal.l.f(r11, r12)
            boolean r12 = r11.isLaidOut()
            if (r12 == 0) goto L194
            boolean r12 = r11.isLayoutRequested()
            if (r12 != 0) goto L194
            q8.R1 r11 = r2.A1()
            if (r11 == 0) goto L1b1
            boolean r12 = r2.f38945y
            if (r12 != 0) goto L160
            q8.tb r12 = r2.f38934d
            if (r12 == 0) goto L15c
            androidx.coordinatorlayout.widget.CoordinatorLayout r12 = r12.f73570f0
            int r12 = r12.getPaddingTop()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "launchSearchFilterMode(): after layout, fragment root view padding: "
            r0.<init>(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            java.lang.String r0 = "PlaylistFragment"
            int r12 = android.util.Log.i(r0, r12)
            Nj.K.c(r12)
            goto L179
        L15c:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        L160:
            androidx.constraintlayout.widget.ConstraintLayout r12 = r11.f70977X
            r0 = 2131363972(0x7f0a0884, float:1.8347768E38)
            java.lang.Object r12 = r12.getTag(r0)
            boolean r0 = r12 instanceof java.lang.Integer
            if (r0 == 0) goto L170
            r3 = r12
            java.lang.Integer r3 = (java.lang.Integer) r3
        L170:
            if (r3 == 0) goto L179
            int r12 = r3.intValue()
            r2.u1(r12, r7)
        L179:
            com.apple.android.music.common.views.CustomTextView r12 = r11.f70978Y
            r12.performClick()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r12 = r2.B1()
            r12.getPlaylistSearchTerm()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r12 = r2.B1()
            java.lang.String r12 = r12.getPlaylistSearchTerm()
            r0 = 0
            com.apple.android.music.common.views.CustomSearchView r11 = r11.f70981b0
            r11.s(r12, r0)
            goto L1b1
        L194:
            com.apple.android.music.collection.mediaapi.fragment.R1$a r12 = new com.apple.android.music.collection.mediaapi.fragment.R1$a
            r12.<init>(r2)
            r11.addOnLayoutChangeListener(r12)
            goto L1b1
        L19d:
            kotlin.jvm.internal.l.m(r8)
            throw r3
        L1a1:
            java.lang.String r11 = "playlistPageController"
            kotlin.jvm.internal.l.m(r11)
            throw r3
        L1a7:
            java.util.concurrent.CancellationException r11 = new java.util.concurrent.CancellationException
            java.lang.String r12 = "recyclerView adapter is null. This should never happen!"
            r11.<init>(r12)
            Nj.H.d(r1, r11)
        L1b1:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L1b4:
            java.lang.String r11 = "recyclerView"
            kotlin.jvm.internal.l.m(r11)
            throw r3
    }
}
