package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/apple/android/music/common/fragment/MusicContentFragment$initializePlayerUI$1", "Landroidx/lifecycle/K;", "Landroidx/lifecycle/C;", "value", "", "onChanged", "(Landroidx/lifecycle/C;)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MusicContentFragment$initializePlayerUI$1 implements androidx.lifecycle.K<androidx.lifecycle.C> {
    final /* synthetic */ J4.C1483x $browser;
    final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment this$0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$onChanged$1", f = "MusicContentFragment.kt", l = {1924}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f41478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.C f41479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41480d;

        /* JADX INFO: renamed from: com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0500a implements p308oi.a<kotlin.Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41481a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f41482b;

            public C0500a(com.apple.android.music.common.fragment.MusicContentFragment r1, Nj.G r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f41481a = r1
                    r0.f41482b = r2
                    return
            }

            @Override // p308oi.a
            public final kotlin.Unit invoke() {
                    r0 = this;
                    com.apple.android.music.common.fragment.MusicContentFragment r0 = r0.f41481a
                    com.apple.android.music.player.fragment.PlayerMainFragment r0 = r0.q1()
                    if (r0 == 0) goto Lc
                    r0.r1()
                    goto L13
                Lc:
                    java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                    r0.<init>()
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                L13:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public a(androidx.lifecycle.C r1, com.apple.android.music.common.fragment.MusicContentFragment r2, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1.a> r3) {
                r0 = this;
                r0.f41479c = r1
                r0.f41480d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a r0 = new com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a
                androidx.lifecycle.C r1 = r2.f41479c
                com.apple.android.music.common.fragment.MusicContentFragment r2 = r2.f41480d
                r0.<init>(r1, r2, r4)
                r0.f41478b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a r0 = (com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f41477a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r10)
                goto L74
            Ld:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L15:
                p020ai.r.b(r10)
                java.lang.Object r10 = r9.f41478b
                Nj.G r10 = (Nj.G) r10
                androidx.lifecycle.C r1 = r9.f41479c
                androidx.lifecycle.u r3 = r1.getLifecycle()
                androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.CREATED
                Xj.c r1 = Nj.Y.f13596a
                Oj.e r1 = Uj.q.f22955a
                Oj.e r6 = r1.z0()
                ei.e r1 = r9.getContext()
                boolean r5 = r6.o0(r1)
                com.apple.android.music.common.fragment.MusicContentFragment r1 = r9.f41480d
                if (r5 != 0) goto L65
                androidx.lifecycle.u$b r7 = r3.b()
                androidx.lifecycle.u$b r8 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r7 == r8) goto L5e
                androidx.lifecycle.u$b r7 = r3.b()
                int r7 = r7.compareTo(r4)
                if (r7 < 0) goto L65
                com.apple.android.music.player.fragment.PlayerMainFragment r9 = r1.q1()
                if (r9 == 0) goto L54
                r9.r1()
                goto L5b
            L54:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                r9.<init>()
                kotlin.Unit r9 = kotlin.Unit.f62964a
            L5b:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                goto L74
            L5e:
                androidx.lifecycle.y r9 = new androidx.lifecycle.y
                r10 = 0
                r9.<init>(r10)
                throw r9
            L65:
                com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a$a r7 = new com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a$a
                r7.<init>(r1, r10)
                r9.f41477a = r2
                r8 = r9
                java.lang.Object r9 = androidx.lifecycle.k0.a(r3, r4, r5, r6, r7, r8)
                if (r9 != r0) goto L74
                return r0
            L74:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public MusicContentFragment$initializePlayerUI$1(com.apple.android.music.common.fragment.MusicContentFragment r1, J4.C1483x r2) {
            r0 = this;
            r0.this$0 = r1
            r0.$browser = r2
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(com.apple.android.music.common.fragment.MusicContentFragment r0, java.lang.Integer r1) {
            kotlin.Unit r0 = onChanged$lambda$1(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit b(com.apple.android.music.common.fragment.MusicContentFragment r0, java.lang.Integer r1) {
            kotlin.Unit r0 = onChanged$lambda$2(r0, r1)
            return r0
    }

    public static /* synthetic */ kotlin.Unit c(com.apple.android.music.common.fragment.MusicContentFragment r0, java.lang.Integer r1) {
            kotlin.Unit r0 = onChanged$lambda$0(r0, r1)
            return r0
    }

    private static final kotlin.Unit onChanged$lambda$0(com.apple.android.music.common.fragment.MusicContentFragment r3, java.lang.Integer r4) {
            com.apple.android.music.common.MainActivityViewModel r0 = r3.r1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavTabsHeight()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 0
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            goto L17
        L16:
            r0 = r1
        L17:
            com.apple.android.music.common.MainActivityViewModel r2 = r3.r1()
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveNavBarHeight()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L2c
            int r2 = r2.intValue()
            goto L2d
        L2c:
            r2 = r1
        L2d:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41444c
            if (r3 == 0) goto L3a
            int r4 = r4.intValue()
            int r4 = r4 + r0
            int r4 = r4 + r2
            r3.L(r4, r1)
        L3a:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit onChanged$lambda$1(com.apple.android.music.common.fragment.MusicContentFragment r3, java.lang.Integer r4) {
            com.apple.android.music.common.MainActivityViewModel r0 = r3.r1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveMiniPlayerHeight()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 0
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            goto L17
        L16:
            r0 = r1
        L17:
            com.apple.android.music.common.MainActivityViewModel r2 = r3.r1()
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveNavBarHeight()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L2c
            int r2 = r2.intValue()
            goto L2d
        L2c:
            r2 = r1
        L2d:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41444c
            if (r3 == 0) goto L3d
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.intValue()
            int r4 = r4 + r0
            int r4 = r4 + r2
            r3.L(r4, r1)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    private static final kotlin.Unit onChanged$lambda$2(com.apple.android.music.common.fragment.MusicContentFragment r3, java.lang.Integer r4) {
            com.apple.android.music.common.MainActivityViewModel r0 = r3.r1()
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveMiniPlayerHeight()
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r1 = 0
            if (r0 == 0) goto L16
            int r0 = r0.intValue()
            goto L17
        L16:
            r0 = r1
        L17:
            com.apple.android.music.common.MainActivityViewModel r2 = r3.r1()
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveNavTabsHeight()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L2c
            int r2 = r2.intValue()
            goto L2d
        L2c:
            r2 = r1
        L2d:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r3 = r3.f41444c
            if (r3 == 0) goto L3d
            int r0 = r0 + r2
            kotlin.jvm.internal.l.d(r4)
            int r4 = r4.intValue()
            int r4 = r4 + r0
            r3.L(r4, r1)
        L3d:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    /* JADX INFO: renamed from: onChanged, reason: avoid collision after fix types in other method */
    public void onChanged2(androidx.lifecycle.C r6) {
            r5 = this;
            r0 = 4
            java.lang.String r1 = "value"
            kotlin.jvm.internal.l.g(r6, r1)
            androidx.lifecycle.x r1 = E.a.g(r6)
            com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a r2 = new com.apple.android.music.common.fragment.MusicContentFragment$initializePlayerUI$1$a
            com.apple.android.music.common.fragment.MusicContentFragment r3 = r5.this$0
            r4 = 0
            r2.<init>(r6, r3, r4)
            r3 = 3
            Nj.C1699g.c(r1, r4, r4, r2, r3)
            com.apple.android.music.common.fragment.MusicContentFragment r1 = r5.this$0
            com.apple.android.music.common.MainActivityViewModel r1 = r1.r1()
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveMiniPlayerHeight()
            com.apple.android.music.common.fragment.MusicContentFragment r2 = r5.this$0
            R4.i r3 = new R4.i
            r4 = 6
            r3.<init>(r2, r4)
            com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r3)
            r1.observe(r6, r2)
            com.apple.android.music.common.fragment.MusicContentFragment r1 = r5.this$0
            com.apple.android.music.common.MainActivityViewModel r1 = r1.r1()
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveNavTabsHeight()
            com.apple.android.music.common.fragment.MusicContentFragment r2 = r5.this$0
            L0.g r3 = new L0.g
            r3.<init>(r2, r0)
            com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0
            r2.<init>(r3)
            r1.observe(r6, r2)
            com.apple.android.music.common.fragment.MusicContentFragment r1 = r5.this$0
            com.apple.android.music.common.MainActivityViewModel r1 = r1.r1()
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveNavBarHeight()
            com.apple.android.music.common.fragment.MusicContentFragment r2 = r5.this$0
            R4.j r3 = new R4.j
            r3.<init>(r2, r0)
            com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.fragment.MusicContentFragment$sam$androidx_lifecycle_Observer$0
            r0.<init>(r3)
            r1.observe(r6, r0)
            com.apple.android.music.common.fragment.MusicContentFragment r6 = r5.this$0
            boolean r0 = A.b.g()
            if (r0 == 0) goto L74
            J4.x r5 = r5.$browser
            z3.w r5 = r5.c()
            if (r5 == 0) goto L74
            r5 = 1
            goto L75
        L74:
            r5 = 0
        L75:
            com.apple.android.music.common.fragment.MusicContentFragment.j1(r6, r5)
            return
    }

    @Override // androidx.lifecycle.K
    public /* bridge */ /* synthetic */ void onChanged(androidx.lifecycle.C r1) {
            r0 = this;
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            r0.onChanged2(r1)
            return
    }
}
