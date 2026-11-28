package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.MainActivity$setupListeners$3", f = "MainActivity.kt", l = {539}, m = "invokeSuspend")
public final class X extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f40708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f40709b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.MainActivity f40710a;

        /* JADX INFO: renamed from: com.apple.android.music.common.X$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0492a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f40711a = null;

            static {
                    com.apple.android.music.viewmodel.e[] r0 = com.apple.android.music.viewmodel.e.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.ACCOUNT_CHANGE     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.APP_FOREGROUND     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.SUBSCRIPTION_STATUS_CHANGED     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r2 = 4
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    com.apple.android.music.viewmodel.e r1 = com.apple.android.music.viewmodel.e.STORE_FRONT_UPDATE     // Catch: java.lang.NoSuchFieldError -> L34
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                    r2 = 5
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
                L34:
                    com.apple.android.music.common.X.a.C0492a.f40711a = r0
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.common.MainActivity$setupListeners$3$1", f = "MainActivity.kt", l = {567, 588}, m = "emit")
        public static final class b extends p150gi.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.Object f40712a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public P9.a f40713b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f40714c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.common.X.a<T> f40715d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public int f40716e;

            public b(com.apple.android.music.common.X.a<? super T> r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.X.a.b> r2) {
                    r0 = this;
                    r0.f40715d = r1
                    r0.<init>(r2)
                    return
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    r1.f40714c = r2
                    int r2 = r1.f40716e
                    r0 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r2 | r0
                    r1.f40716e = r2
                    com.apple.android.music.common.X$a<T> r2 = r1.f40715d
                    r0 = 0
                    java.lang.Object r1 = r2.c(r0, r1)
                    return r1
            }
        }

        public a(com.apple.android.music.common.MainActivity r1) {
                r0 = this;
                r0.<init>()
                r0.f40710a = r1
                return
        }

        public final java.lang.Object c(P9.a r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                r7 = this;
                boolean r0 = r9 instanceof com.apple.android.music.common.X.a.b
                if (r0 == 0) goto L13
                r0 = r9
                com.apple.android.music.common.X$a$b r0 = (com.apple.android.music.common.X.a.b) r0
                int r1 = r0.f40716e
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f40716e = r1
                goto L18
            L13:
                com.apple.android.music.common.X$a$b r0 = new com.apple.android.music.common.X$a$b
                r0.<init>(r7, r9)
            L18:
                java.lang.Object r9 = r0.f40714c
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f40716e
                r3 = 1
                r4 = 2
                if (r2 == 0) goto L43
                if (r2 == r3) goto L38
                if (r2 != r4) goto L30
                java.lang.Object r7 = r0.f40712a
                r8 = r7
                P9.a r8 = (P9.a) r8
                p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L16d
            L30:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L38:
                P9.a r8 = r0.f40713b
                java.lang.Object r7 = r0.f40712a
                com.apple.android.music.common.X$a r7 = (com.apple.android.music.common.X.a) r7
                p020ai.r.b(r9)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto Lde
            L43:
                p020ai.r.b(r9)
                com.apple.android.music.viewmodel.e r9 = r8.f15327a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                int[] r2 = com.apple.android.music.common.X.a.C0492a.f40711a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                int r9 = r9.ordinal()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r9 = r2[r9]     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r2 = 3
                if (r9 == r3) goto L103
                r5 = 0
                if (r9 == r4) goto Lc1
                if (r9 == r2) goto La0
                r2 = 4
                if (r9 == r2) goto L7e
                r7 = 5
                if (r9 == r7) goto L60
                goto L16d
            L60:
                int r7 = com.apple.android.music.common.MainActivity.f40503n1     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                int r7 = com.apple.android.music.utils.C4153i.i()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r9 = p202ja.U.f60579a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r7 == 0) goto L76
                if (r7 == r3) goto L72
                if (r7 == r4) goto L72
                p202ja.U.a()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L79
            L72:
                p202ja.U.d(r5)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L79
            L76:
                p202ja.U.d(r3)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
            L79:
                p202ja.U.a()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L16d
            L7e:
                gc.d r9 = p144gc.d.d()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.common.MainActivity r2 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r9.getClass()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                boolean r9 = p144gc.d.f(r2)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.common.MainActivity r2 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                int r3 = com.apple.android.music.common.MainActivity.f40503n1     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.mli.MLIViewModel r2 = r2.h1()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.common.MainActivity r7 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f40712a = r8     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f40716e = r4     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                java.lang.Object r7 = r2.onNetworkStateChanged(r9, r7, r0)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r7 != r1) goto L16d
                goto Ldd
            La0:
                com.apple.android.music.playback.preferences.MediaPlaybackPreferences r7 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                java.lang.String r9 = "getInstance(...)"
                kotlin.jvm.internal.l.f(r7, r9)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                int r9 = r7.getSubscriptionStatus()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r9 != 0) goto L16d
                Qb.a r9 = Qb.a.f15781a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.model.subscription.MusicStatus r0 = p202ja.a1.i()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r9.getClass()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                int r9 = Qb.a.e(r0)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r7.setSubscriptionStatus(r9)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L16d
            Lc1:
                lb.b r9 = D1.v.e()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r9.a()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                boolean r9 = r9.isLoggedIn()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r9 == 0) goto Lde
                Qb.a r9 = Qb.a.f15781a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f40712a = r7     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f40713b = r8     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f40716e = r3     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                java.lang.Object r9 = Qb.a.d(r9, r5, r0, r2)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r9 != r1) goto Lde
            Ldd:
                return r1
            Lde:
                com.apple.android.music.common.MainActivity r9 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                boolean r0 = com.apple.android.music.utils.C4153i.v(r0)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r0 == 0) goto Lf9
                com.apple.android.music.common.MainActivity r7 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                androidx.lifecycle.d0 r7 = r7.f40511i1     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                java.lang.Object r7 = r7.getValue()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r7 = (com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel) r7     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r7.checkForPendingPanamaTasks(r9)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
            Lf9:
                Qb.a r7 = Qb.a.f15781a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r7.getClass()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                Qb.a.b()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L16d
            L103:
                lb.b r9 = D1.v.e()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r9 = r9.a()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                boolean r9 = r9.isLoggedIn()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r9 != 0) goto L125
                com.apple.android.music.download.controller.DownloadService$d r0 = com.apple.android.music.download.controller.a.f43027c     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r0 == 0) goto L142
                java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                java.lang.Object r0 = r0.get()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r0 == 0) goto L142
                int r1 = com.apple.android.music.download.controller.DownloadService.f43003M     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L142
            L125:
                com.apple.android.music.common.MainActivity r0 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                Nj.J0 r1 = r0.f40513k1     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r1 == 0) goto L132
                boolean r1 = r1.isActive()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r1 != r3) goto L132
                goto L142
            L132:
                androidx.lifecycle.x r1 = E.a.g(r0)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.common.c0 r3 = new com.apple.android.music.common.c0     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r4 = 0
                r3.<init>(r0, r4)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                Nj.J0 r1 = Nj.C1699g.c(r1, r4, r4, r3, r2)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r0.f40513k1 = r1     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
            L142:
                com.apple.android.music.common.MainActivity r7 = r7.f40710a     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r7.l1()     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                com.apple.android.music.navigation.deeplink.b r0 = new com.apple.android.music.navigation.deeplink.b     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                if (r9 == 0) goto L14f
                com.apple.android.music.common.z r7 = com.apple.android.music.common.EnumC3570z.HOME     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
            L14d:
                r3 = r7
                goto L152
            L14f:
                com.apple.android.music.common.z r7 = com.apple.android.music.common.EnumC3570z.NEW     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L14d
            L152:
                r4 = 0
                r5 = 0
                r6 = 26
                r1 = 2131361928(0x7f0a0088, float:1.8343622E38)
                r2 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                Pj.c r7 = M9.p.f12363f     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                r7.e(r0)     // Catch: java.util.concurrent.CancellationException -> L163 java.lang.Exception -> L166
                goto L16d
            L163:
                r0 = move-exception
                r7 = r0
                goto L170
            L166:
                int r7 = com.apple.android.music.common.MainActivity.f40503n1
                com.apple.android.music.viewmodel.e r7 = r8.f15327a
                java.util.Objects.toString(r7)
            L16d:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L170:
                throw r7
        }

        @Override // Qj.InterfaceC1833h
        public final /* bridge */ /* synthetic */ java.lang.Object emit(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
                r0 = this;
                P9.a r1 = (P9.a) r1
                java.lang.Object r0 = r0.c(r1, r2)
                return r0
        }
    }

    public X(com.apple.android.music.common.MainActivity r1, kotlin.coroutines.Continuation<? super com.apple.android.music.common.X> r2) {
            r0 = this;
            r0.f40709b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            com.apple.android.music.common.X r1 = new com.apple.android.music.common.X
            com.apple.android.music.common.MainActivity r0 = r0.f40709b
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.X r0 = (com.apple.android.music.common.X) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r4.f40708a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L11:
            p020ai.r.b(r5)
            goto L31
        L15:
            p020ai.r.b(r5)
            P9.f r5 = P9.f.f15333a
            r5.getClass()
            Qj.k0 r5 = P9.f.f15342j
            com.apple.android.music.common.X$a r1 = new com.apple.android.music.common.X$a
            com.apple.android.music.common.MainActivity r3 = r4.f40709b
            r1.<init>(r3)
            r4.f40708a = r2
            Qj.i0 r5 = r5.f16132a
            java.lang.Object r4 = r5.collect(r1, r4)
            if (r4 != r0) goto L31
            return r0
        L31:
            ai.h r4 = new ai.h
            r4.<init>()
            throw r4
    }
}
