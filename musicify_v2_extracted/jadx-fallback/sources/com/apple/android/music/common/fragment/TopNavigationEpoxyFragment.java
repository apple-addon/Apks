package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;", "Lcom/apple/android/music/common/BaseActivityFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class TopNavigationEpoxyFragment extends com.apple.android.music.common.BaseActivityFragment {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f41512e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> f41513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Nj.J0 f41514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f41515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet f41516d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$loadContentOnStoreConfigurationAvailable$1", f = "TopNavigationEpoxyFragment.kt", l = {215}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41517a;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$a r0 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$a
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$a r0 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f41517a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f41517a = r2
                r1 = 30000(0x7530, double:1.4822E-319)
                java.lang.Object r3 = Nj.S.b(r1, r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends androidx.recyclerview.widget.RecyclerView.s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.TopNavigationEpoxyFragment f41518a;

        public b(com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r1) {
                r0 = this;
                r0.f41518a = r1
                r0.<init>()
                return
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void a(androidx.recyclerview.widget.RecyclerView r1, int r2) {
                r0 = this;
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r0 = r0.f41518a
                androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.f41513a
                if (r2 == 0) goto L8
                r1 = 1
                goto L9
            L8:
                r1 = 0
            L9:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0.setValue(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2", f = "TopNavigationEpoxyFragment.kt", l = {85}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f41519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.fragment.TopNavigationEpoxyFragment f41520b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2$2", f = "TopNavigationEpoxyFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<P9.a, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.fragment.TopNavigationEpoxyFragment f41521a;

            public a(com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c.a> r2) {
                    r0 = this;
                    r0.f41521a = r1
                    r1 = 2
                    r0.<init>(r1, r2)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                    r0 = this;
                    com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$a r1 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$a
                    com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r0 = r0.f41521a
                    r1.<init>(r0, r2)
                    return r1
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(P9.a r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$a r0 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r1 = r1.f41521a
                    r1.u1()
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements Qj.InterfaceC1832g<P9.a> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Qj.n0 f41522a;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a<T> implements Qj.InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Qj.InterfaceC1833h f41523a;

                /* JADX INFO: renamed from: com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @p150gi.e(c = "com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onViewCreated$2$invokeSuspend$$inlined$filter$1$2", f = "TopNavigationEpoxyFragment.kt", l = {50}, m = "emit")
                public static final class C0502a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ java.lang.Object f41524a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f41525b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c.b.a f41526c;

                    public C0502a(com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c.b.a r1, kotlin.coroutines.Continuation r2) {
                            r0 = this;
                            r0.f41526c = r1
                            r0.<init>(r2)
                            return
                    }

                    @Override // p150gi.a
                    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                            r1 = this;
                            r1.f41524a = r2
                            int r2 = r1.f41525b
                            r0 = -2147483648(0xffffffff80000000, float:-0.0)
                            r2 = r2 | r0
                            r1.f41525b = r2
                            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a r2 = r1.f41526c
                            r0 = 0
                            java.lang.Object r1 = r2.emit(r0, r1)
                            return r1
                    }
                }

                public a(Qj.InterfaceC1833h r1) {
                        r0 = this;
                        r0.<init>()
                        r0.f41523a = r1
                        return
                }

                @Override // Qj.InterfaceC1833h
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                        r4 = this;
                        boolean r0 = r6 instanceof com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c.b.a.C0502a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a$a r0 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c.b.a.C0502a) r0
                        int r1 = r0.f41525b
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f41525b = r1
                        goto L18
                    L13:
                        com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a$a r0 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a$a
                        r0.<init>(r4, r6)
                    L18:
                        java.lang.Object r6 = r0.f41524a
                        fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                        int r2 = r0.f41525b
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p020ai.r.b(r6)
                        goto L46
                    L27:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L2f:
                        p020ai.r.b(r6)
                        r6 = r5
                        P9.a r6 = (P9.a) r6
                        com.apple.android.music.viewmodel.e r6 = r6.f15327a
                        com.apple.android.music.viewmodel.e r2 = com.apple.android.music.viewmodel.e.SOCIAL_ONBOARDED_CHANGED
                        if (r6 != r2) goto L46
                        r0.f41525b = r3
                        Qj.h r4 = r4.f41523a
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L46
                        return r1
                    L46:
                        kotlin.Unit r4 = kotlin.Unit.f62964a
                        return r4
                }
            }

            public b(Qj.n0 r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f41522a = r1
                    return
            }

            @Override // Qj.InterfaceC1832g
            public final java.lang.Object collect(Qj.InterfaceC1833h<? super P9.a> r2, kotlin.coroutines.Continuation r3) {
                    r1 = this;
                    com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a r0 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b$a
                    r0.<init>(r2)
                    Qj.n0 r1 = r1.f41522a
                    java.lang.Object r1 = r1.collect(r0, r3)
                    fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
                    if (r1 != r2) goto L10
                    return r1
                L10:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public c(com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c> r2) {
                r0 = this;
                r0.f41520b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c r1 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r0 = r0.f41520b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c r0 = (com.apple.android.music.common.fragment.TopNavigationEpoxyFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f41519a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L35
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                P9.f r6 = P9.f.f15333a
                r6.getClass()
                Qj.k0 r6 = P9.f.f15342j
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b r1 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$b
                r1.<init>(r6)
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$a r6 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c$a
                com.apple.android.music.common.fragment.TopNavigationEpoxyFragment r3 = r5.f41520b
                r4 = 0
                r6.<init>(r3, r4)
                r5.f41519a = r2
                java.lang.Object r5 = com.apple.android.music.library3.Q0.k(r1, r6, r5)
                if (r5 != r0) goto L35
                return r0
            L35:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public TopNavigationEpoxyFragment() {
            r2 = this;
            r2.<init>()
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.<init>(r1)
            r2.f41513a = r0
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r2.f41516d = r0
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final boolean adapterAllowsExternalRefresh() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p160h8.b
    public final com.apple.android.music.common.I0.b getCallback() {
            r0 = this;
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
            r0 = this;
            r0 = 2131689483(0x7f0f000b, float:1.9007983E38)
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onBottomSheetExpanded() {
            r1 = this;
            super.onBottomSheetExpanded()
            boolean r0 = r1.isMetricEnabled()
            if (r0 == 0) goto L16
            boolean r0 = r1.f41515c
            if (r0 != 0) goto L16
            android.content.Context r0 = r1.getContext()
            N8.d r1 = r1.impressionLogger
            com.apple.android.music.metrics.b.B(r0, r1)
        L16:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            Nj.J0 r0 = r2.f41514b
            r1 = 0
            if (r0 == 0) goto Lb
            r0.a(r1)
        Lb:
            r2.f41514b = r1
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public void onFragmentHidden(boolean r2) {
            r1 = this;
            super.onFragmentHidden(r2)
            r1.f41515c = r2
            if (r2 == 0) goto L2c
            boolean r2 = r1.isMetricEnabled()
            if (r2 == 0) goto L2c
            N8.d r2 = r1.getMetricImpressionLogger()
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            if (r2 != 0) goto L16
            goto L2c
        L16:
            java.util.ArrayList r2 = r2.f()
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L2c
            com.apple.android.music.figarometrics.events.ImpressionEvent r0 = new com.apple.android.music.figarometrics.events.ImpressionEvent
            r0.<init>(r1, r2)
            N8.j r1 = N8.j.c()
            r1.d(r0)
        L2c:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            androidx.recyclerview.widget.RecyclerView r3 = r2.getRecyclerView()
            if (r3 == 0) goto L16
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$b r4 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$b
            r4.<init>(r2)
            r3.j(r4)
        L16:
            androidx.lifecycle.C r3 = r2.getViewLifecycleOwner()
            java.lang.String r4 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            androidx.lifecycle.x r3 = E.a.g(r3)
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c r4 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$c
            r0 = 0
            r4.<init>(r2, r0)
            r1 = 3
            Nj.J0 r3 = Nj.C1699g.c(r3, r0, r0, r4, r1)
            r2.f41514b = r3
            return
    }

    public final boolean r1() {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView r2 = r2.getRecyclerView()
            r0 = 0
            if (r2 == 0) goto Lc
            androidx.recyclerview.widget.RecyclerView$f r2 = r2.getAdapter()
            goto Ld
        Lc:
            r2 = r0
        Ld:
            boolean r1 = r2 instanceof com.airbnb.epoxy.C3241s
            if (r1 == 0) goto L14
            r0 = r2
            com.airbnb.epoxy.s r0 = (com.airbnb.epoxy.C3241s) r0
        L14:
            if (r0 == 0) goto L1c
            int r2 = r0.l
            if (r2 <= 0) goto L1c
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
    }

    public final void s1(com.apple.android.music.storeapi.model.BagConfig r12, p308oi.a<kotlin.Unit> r13) {
            r11 = this;
            java.util.LinkedHashSet r0 = r11.f41516d
            java.util.Iterator r1 = r0.iterator()
        L6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L18
            java.lang.Object r2 = r1.next()
            Nj.r0 r2 = (Nj.InterfaceC1721r0) r2
            java.lang.String r3 = "Reloading content; cancel the previous wait task"
            J3.I.a(r2, r3)
            goto L6
        L18:
            androidx.lifecycle.C r1 = r11.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$a r3 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$a
            r4 = 2
            r5 = 0
            r3.<init>(r4, r5)
            r4 = 3
            Nj.J0 r1 = Nj.C1699g.c(r1, r5, r5, r3, r4)
            r0.add(r1)
            Q5.c r0 = new Q5.c
            r0.<init>(r11, r1)
            r1.G(r0)
            if (r12 != 0) goto L42
            com.apple.android.music.storeapi.model.BagConfig r12 = H.C1151a.b()
        L42:
            if (r12 == 0) goto L48
            r13.invoke()
            return
        L48:
            Y9.b r5 = new Y9.b
            r12 = 1
            r5.<init>(r11, r12, r13)
            android.view.View r12 = r11.getView()
            if (r12 == 0) goto L83
            java.lang.Class r12 = r11.getClass()
            kotlin.jvm.internal.H r13 = kotlin.jvm.internal.G.f62970a
            vi.d r12 = r13.b(r12)
            r12.i()
            androidx.lifecycle.C r12 = r11.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r12, r2)
            lb.b r13 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r3 = r13.d()
            androidx.lifecycle.x r4 = E.a.g(r12)
            Aa.o r6 = new Aa.o
            r12 = 2
            r6.<init>(r11, r12)
            r7 = 0
            r9 = 8
            r10 = 0
            com.apple.android.music.storeapi.stores.ConfigurationStore.awaitBagConfigWithTimeout$default(r3, r4, r5, r6, r7, r9, r10)
            return
        L83:
            java.lang.Class r12 = r11.getClass()
            kotlin.jvm.internal.H r13 = kotlin.jvm.internal.G.f62970a
            vi.d r12 = r13.b(r12)
            r12.i()
            androidx.lifecycle.H r12 = r11.getViewLifecycleOwnerLiveData()
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1 r13 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onStoreConfigurationAvailable$1
            r13.<init>(r11, r5)
            r12.observe(r11, r13)
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final void scrollToTop() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView r1 = r1.getRecyclerView()
            if (r1 == 0) goto La
            r0 = 0
            r1.u0(r0)
        La:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public void showLoader(boolean r4) {
            r3 = this;
            if (r4 != 0) goto L1a
            java.util.LinkedHashSet r0 = r3.f41516d
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            java.lang.String r2 = "Loader is explicitly dismissed; cancel the page content wait task."
            J3.I.a(r1, r2)
            goto L8
        L1a:
            super.showLoader(r4)
            return
    }

    public final void t1(p308oi.a<kotlin.Unit> r4) {
            r3 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r3.f41513a
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 == 0) goto L1b
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onScrollIdle$1 r2 = new com.apple.android.music.common.fragment.TopNavigationEpoxyFragment$onScrollIdle$1
            r2.<init>(r3, r4)
            r0.observe(r1, r2)
            return
        L1b:
            r4.invoke()
            return
    }

    public abstract void u1();
}
