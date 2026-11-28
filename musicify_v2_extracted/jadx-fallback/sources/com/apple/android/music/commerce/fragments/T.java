package com.apple.android.music.commerce.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1", f = "StorePageFragment.kt", l = {953}, m = "invokeSuspend")
public final class T extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40166b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1", f = "StorePageFragment.kt", l = {958}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f40167a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f40168b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40169c;

        /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0483a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.commerce.fragments.StorePageFragment f40170a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Nj.G f40171b;

            /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public /* synthetic */ class C0484a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f40172a = null;

                static {
                        com.apple.android.music.viewmodel.e[] r0 = com.apple.android.music.viewmodel.e.values()
                        int r0 = r0.length
                        int[] r0 = new int[r0]
                        com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE     // Catch: java.lang.NoSuchFieldError -> L10
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                        r2 = 1
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                    L10:
                        com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED     // Catch: java.lang.NoSuchFieldError -> L19
                        int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                        r2 = 2
                        r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                    L19:
                        com.apple.android.music.commerce.fragments.T.a.C0483a.C0484a.f40172a = r0
                        return
                }
            }

            /* JADX INFO: renamed from: com.apple.android.music.commerce.fragments.T$a$a$b */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.commerce.fragments.StorePageFragment$listenToAppEvents$1$1$2", f = "StorePageFragment.kt", l = {966}, m = "emit")
            public static final class b extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public com.apple.android.music.commerce.fragments.T.a.C0483a f40173a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f40174b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ com.apple.android.music.commerce.fragments.T.a.C0483a<T> f40175c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f40176d;

                public b(com.apple.android.music.commerce.fragments.T.a.C0483a<? super T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.T.a.C0483a.b> r2) {
                        r0 = this;
                        r0.f40175c = r1
                        r0.<init>(r2)
                        return
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                        r1 = this;
                        r1.f40174b = r2
                        int r2 = r1.f40176d
                        r0 = -2147483648(0xffffffff80000000, float:-0.0)
                        r2 = r2 | r0
                        r1.f40176d = r2
                        com.apple.android.music.commerce.fragments.T$a$a<T> r2 = r1.f40175c
                        r0 = 0
                        java.lang.Object r1 = r2.c(r0, r1)
                        return r1
                }
            }

            public C0483a(com.apple.android.music.commerce.fragments.StorePageFragment r1, Nj.G r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f40170a = r1
                    r0.f40171b = r2
                    return
            }

            public final java.lang.Object c(P9.a r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
                    r8 = this;
                    boolean r0 = r10 instanceof com.apple.android.music.commerce.fragments.T.a.C0483a.b
                    if (r0 == 0) goto L13
                    r0 = r10
                    com.apple.android.music.commerce.fragments.T$a$a$b r0 = (com.apple.android.music.commerce.fragments.T.a.C0483a.b) r0
                    int r1 = r0.f40176d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f40176d = r1
                    goto L18
                L13:
                    com.apple.android.music.commerce.fragments.T$a$a$b r0 = new com.apple.android.music.commerce.fragments.T$a$a$b
                    r0.<init>(r8, r10)
                L18:
                    java.lang.Object r10 = r0.f40174b
                    fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                    int r2 = r0.f40176d
                    r3 = 1
                    r4 = 0
                    if (r2 == 0) goto L33
                    if (r2 != r3) goto L2b
                    com.apple.android.music.commerce.fragments.T$a$a r8 = r0.f40173a
                    p020ai.r.b(r10)
                    goto L124
                L2b:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L33:
                    p020ai.r.b(r10)
                    com.apple.android.music.viewmodel.e r10 = r9.f15327a
                    int[] r2 = com.apple.android.music.commerce.fragments.T.a.C0483a.C0484a.f40172a
                    int r10 = r10.ordinal()
                    r10 = r2[r10]
                    com.apple.android.music.commerce.fragments.StorePageFragment r2 = r8.f40170a
                    r5 = 2
                    java.lang.String r6 = "StorePageFragment"
                    if (r10 == r3) goto Lf4
                    if (r10 == r5) goto L62
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder
                    java.lang.String r10 = "listenToAppEvents: unhandled event "
                    r8.<init>(r10)
                    com.apple.android.music.viewmodel.e r9 = r9.f15327a
                    r8.append(r9)
                    java.lang.String r8 = r8.toString()
                    int r8 = android.util.Log.e(r6, r8)
                    Nj.K.c(r8)
                    goto L133
                L62:
                    com.apple.android.music.commerce.WebViewModel r8 = r2.A1()
                    android.os.Bundle r8 = r8.getWaitForLatestSubStatusToCloseBundle()
                    if (r8 == 0) goto L89
                    androidx.lifecycle.MutableLiveData<java.lang.Boolean> r8 = com.apple.android.music.utils.StoreListener.f51181k
                    if (r8 == 0) goto L75
                    java.lang.Boolean r9 = java.lang.Boolean.TRUE
                    r8.setValue(r9)
                L75:
                    com.apple.android.music.commerce.WebViewModel r8 = r2.A1()
                    android.os.Bundle r8 = r8.getWaitForLatestSubStatusToCloseBundle()
                    r2.r1(r8)
                    com.apple.android.music.commerce.WebViewModel r8 = r2.A1()
                    r8.setWaitForLatestSubStatusToCloseBundle(r4)
                    goto L133
                L89:
                    java.lang.Object r8 = r9.f15328b
                    boolean r9 = r8 instanceof P9.i
                    if (r9 == 0) goto L92
                    r4 = r8
                    P9.i r4 = (P9.i) r4
                L92:
                    if (r4 != 0) goto L97
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
                L97:
                    com.apple.android.music.commerce.WebViewModel r8 = r2.A1()
                    r8.getSubscriptionCheckCallback()
                    com.apple.android.music.commerce.WebViewModel r8 = r2.A1()
                    java.lang.String r8 = r8.getSubscriptionCheckCallback()
                    com.apple.android.music.storeapi.model.responses.SubscriptionStatus r9 = r4.f15358c
                    if (r8 == 0) goto Lc3
                    java.lang.String r8 = com.apple.android.music.commerce.jsinterface.ITunes.getSubscriptionResponseWrapped(r9)
                    com.apple.android.music.commerce.WebViewModel r10 = r2.A1()
                    java.lang.String r10 = r10.getSubscriptionCheckCallback()
                    java.lang.String r0 = "javascript:"
                    java.lang.String r1 = "( '"
                    java.lang.String r3 = "');"
                    java.lang.String r8 = J3.C1344j.e(r0, r10, r1, r8, r3)
                    r2.M1(r8)
                Lc3:
                    r2.isVisible()
                    com.apple.android.music.commerce.WebViewModel r8 = r2.A1()
                    r8.getUrl()
                    java.util.Objects.toString(r2)
                    boolean r8 = r4.f15357b
                    if (r8 == 0) goto Ldc
                    r8 = 0
                    r2.showLoader(r8)
                    r2.P1(r9)
                    goto L133
                Ldc:
                    java.lang.StringBuilder r8 = new java.lang.StringBuilder
                    java.lang.String r9 = "onEvent: no change in subscription status.. status = "
                    r8.<init>(r9)
                    boolean r9 = r4.f15356a
                    r8.append(r9)
                    java.lang.String r8 = r8.toString()
                    int r8 = android.util.Log.d(r6, r8)
                    Nj.K.c(r8)
                    goto L133
                Lf4:
                    androidx.lifecycle.x r9 = E.a.g(r2)
                    com.apple.android.music.commerce.fragments.V r10 = new com.apple.android.music.commerce.fragments.V
                    r10.<init>(r5, r4)
                    r7 = 3
                    Nj.C1699g.c(r9, r4, r4, r10, r7)
                    java.lang.String r9 = "javascript:Android.accountChanged()"
                    r2.M1(r9)
                    lb.b r9 = D1.v.e()
                    com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r9.a()
                    boolean r9 = r9.isLoggedIn()
                    if (r9 == 0) goto L12a
                    Qb.a r9 = Qb.a.f15781a
                    r0.f40173a = r8
                    r0.f40176d = r3
                    r9.getClass()
                    java.lang.Object r9 = Qb.a.d(r9, r3, r0, r5)
                    if (r9 != r1) goto L124
                    return r1
                L124:
                    com.apple.android.music.commerce.fragments.StorePageFragment r8 = r8.f40170a
                    r8.g1(r4)
                    goto L133
                L12a:
                    java.lang.String r8 = " listenToAppEvents: not logged in"
                    int r8 = android.util.Log.d(r6, r8)
                    Nj.K.c(r8)
                L133:
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }

            @Override // Qj.InterfaceC1833h
            public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                    r0 = this;
                    P9.a r1 = (P9.a) r1
                    java.lang.Object r0 = r0.c(r1, r2)
                    return r0
            }
        }

        public a(com.apple.android.music.commerce.fragments.StorePageFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.T.a> r2) {
                r0 = this;
                r0.f40169c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.commerce.fragments.T$a r0 = new com.apple.android.music.commerce.fragments.T$a
                com.apple.android.music.commerce.fragments.StorePageFragment r1 = r1.f40169c
                r0.<init>(r1, r3)
                r0.f40168b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.commerce.fragments.T$a r0 = (com.apple.android.music.commerce.fragments.T.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f40167a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L3f
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                java.lang.Object r6 = r5.f40168b
                Nj.G r6 = (Nj.G) r6
                P9.f r1 = P9.f.f15333a
                r1.getClass()
                Qj.k0 r1 = P9.f.f15342j
                com.apple.android.music.commerce.fragments.T$a$a r3 = new com.apple.android.music.commerce.fragments.T$a$a
                com.apple.android.music.commerce.fragments.StorePageFragment r4 = r5.f40169c
                r3.<init>(r4, r6)
                r5.f40167a = r2
                com.apple.android.music.commerce.fragments.U r6 = new com.apple.android.music.commerce.fragments.U
                r6.<init>(r3)
                Qj.i0 r1 = r1.f16132a
                java.lang.Object r5 = r1.collect(r6, r5)
                if (r5 != r0) goto L3a
                goto L3c
            L3a:
                kotlin.Unit r5 = kotlin.Unit.f62964a
            L3c:
                if (r5 != r0) goto L3f
                return r0
            L3f:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public T(com.apple.android.music.commerce.fragments.StorePageFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.commerce.fragments.T> r2) {
            r0 = this;
            r0.f40166b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.commerce.fragments.T r1 = new com.apple.android.music.commerce.fragments.T
            com.apple.android.music.commerce.fragments.StorePageFragment r0 = r0.f40166b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.commerce.fragments.T r0 = (com.apple.android.music.commerce.fragments.T) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f40165a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            goto L34
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            com.apple.android.music.commerce.fragments.StorePageFragment r7 = r6.f40166b
            androidx.lifecycle.C r1 = r7.getViewLifecycleOwner()
            java.lang.String r3 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
            com.apple.android.music.commerce.fragments.T$a r4 = new com.apple.android.music.commerce.fragments.T$a
            r5 = 0
            r4.<init>(r7, r5)
            r6.f40165a = r2
            java.lang.Object r6 = androidx.lifecycle.P.b(r1, r3, r4, r6)
            if (r6 != r0) goto L34
            return r0
        L34:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
